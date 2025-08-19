package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.SecUidOfIMUserManager;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0p3Q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1501010p3Q extends AbstractC1499440p0t {
    public static void LIZ(String str, String str2, CompletionBlock completionBlock) {
        XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC1499430p0s.class);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("conversationShortId", str);
        linkedHashMap.put("secTargetUid", str2);
        ((InterfaceC1499430p0s) xBaseModelCreateXModel).setConversationInfo(linkedHashMap);
        CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("conversationShortId: ");
        sb.append(str);
        sb.append(", secTargetUid: ");
        sb.append(str2);
        C0MRZ.LIZ("XTtcjpayGetConversationInfoMethod", StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, final CompletionBlock callback) {
        Long lValueOf;
        InterfaceC1499450p0u params = (InterfaceC1499450p0u) xBaseParamModel;
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        try {
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(params.getConversationId());
            if (conversationLJII != null) {
                lValueOf = Long.valueOf(conversationLJII.getConversationShortId());
            } else {
                lValueOf = null;
            }
            String strValueOf = String.valueOf(lValueOf);
            if (conversationLJII != null && conversationLJII.isGroupChat()) {
                LIZ(strValueOf, "", callback);
                return;
            }
            String strLJIJ = ConversationExtKt.LJIJ(conversationLJII);
            if (strLJIJ != null && strLJIJ.length() != 0) {
                LIZ(strValueOf, strLJIJ, callback);
            } else {
                final String strValueOf2 = String.valueOf(C1754620veT.LJ(params.getConversationId()));
                C1723450uqC.LIZ().LIZJ(strValueOf2, new IRequestListener<Conversation>() { // from class: X.0p3R
                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onFailure(IMError iMError) {
                        String statusMsg;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("createSingleConversation failed: ");
                        if (iMError != null) {
                            statusMsg = iMError.getStatusMsg();
                        } else {
                            statusMsg = null;
                        }
                        sb.append(statusMsg);
                        C0MRZ.LIZ("XTtcjpayGetConversationInfoMethod", StringBuilderCache.release(sb));
                        C1501010p3Q c1501010p3Q = this.a;
                        CompletionBlock<InterfaceC1499430p0s> completionBlock = callback;
                        c1501010p3Q.getClass();
                        C1501010p3Q.LIZ("", "", completionBlock);
                    }

                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onSuccess(Conversation conversation) {
                        Conversation conversation2 = conversation;
                        String str = "";
                        if (conversation2 == null) {
                            C0MRZ.LIZ("XTtcjpayGetConversationInfoMethod", "createSingleConversation failed: result is null");
                            C1501010p3Q c1501010p3Q = this.a;
                            CompletionBlock<InterfaceC1499430p0s> completionBlock = callback;
                            c1501010p3Q.getClass();
                            C1501010p3Q.LIZ("", "", completionBlock);
                            return;
                        }
                        String strValueOf3 = String.valueOf(conversation2.getConversationShortId());
                        if (strValueOf3 == null) {
                            strValueOf3 = "";
                        }
                        String strLJ = SecUidOfIMUserManager.LJ(strValueOf2, "XTtcjpayGetConversationInfoMethod");
                        if (strLJ != null) {
                            str = strLJ;
                        }
                        C1501010p3Q c1501010p3Q2 = this.a;
                        CompletionBlock<InterfaceC1499430p0s> completionBlock2 = callback;
                        c1501010p3Q2.getClass();
                        C1501010p3Q.LIZ(strValueOf3, str, completionBlock2);
                    }
                });
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fun.tra.xb.idl.xtt1", "h", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("handle exception: ");
            sb.append(th.getMessage());
            C0MRZ.LIZIZ("XTtcjpayGetConversationInfoMethod", StringBuilderCache.release(sb));
            LIZ("", "", callback);
        }
    }
}
