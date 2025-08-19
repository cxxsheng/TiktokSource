package X;

import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.im.abtest.ShareMergeMsgPart3;
import com.ss.android.ugc.aweme.im.business.chat.platform.bullet.xbridge.idlbridges.XSetBulletContentStorageMethod$handle2$1;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ImBulletViewContent;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* renamed from: X.18k6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21411918k6 extends AbstractC21296718Fu {
    public long d;

    public static void LIZ(Message message, boolean z) {
        String itemId;
        ImBulletViewContent imBulletViewContent = (ImBulletViewContent) GsonUtil.LJII(ImBulletViewContent.class, message.getContent());
        if (imBulletViewContent != null && (itemId = imBulletViewContent.getItemId()) != null) {
            C576700Mcr.LIZ.getClass();
            C576700Mcr.LIZIZ.LIZJ(itemId, Boolean.valueOf(z));
            EventBusWrapper.post(new C1715390udC(0));
        }
    }

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
        final InterfaceC21296818Fv params = (InterfaceC21296818Fv) xBaseParamModel;
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (((C1705690uNY) ShareMergeMsgPart3.LIZIZ.getValue()).LIZ()) {
            this.d = System.currentTimeMillis();
            String bulletContent = params.getBulletContent();
            Map<String, Object> extra = params.getExtra();
            if (bulletContent.length() == 0 && (extra == null || extra.isEmpty())) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("params=");
                sb.append(params);
                IMLog.LIZJ(StringBuilderCache.release(sb));
                CompletionBlock.DefaultImpls.onFailure$default(callback, -1, "参数错误", null, 4, null);
                C553401yz.LIZ(1, this.a, System.currentTimeMillis() - this.d, String.valueOf(params.toJSON()), "参数错误", null);
                return;
            }
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(ProcessLifecycleOwner.Companion.get()), null, null, new XSetBulletContentStorageMethod$handle2$1(extra, this, params, bulletContent, null), 3, null);
            CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC21296918Fw.class)), null, 2, null);
            C553401yz.LIZ(0, this.a, System.currentTimeMillis() - this.d, String.valueOf(params.toJSON()), null, null);
            return;
        }
        this.d = System.currentTimeMillis();
        final String bulletContent2 = params.getBulletContent();
        final Map<String, Object> extra2 = params.getExtra();
        if (bulletContent2.length() == 0 && (extra2 == null || extra2.isEmpty())) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("params=");
            sb2.append(params);
            IMLog.LIZJ(StringBuilderCache.release(sb2));
            CompletionBlock.DefaultImpls.onFailure$default(callback, -1, "参数错误", null, 4, null);
            C553401yz.LIZ(1, this.a, System.currentTimeMillis() - this.d, String.valueOf(params.toJSON()), "参数错误", null);
            return;
        }
        C1745320vPT.LIZ().LJIIIIZZ(params.getConversationID(), params.getMessageUuid(), new IRequestListener<Message>() { // from class: X.0MjM
            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onFailure(IMError iMError) {
                String checkMsg;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("XSetBulletContentStorageMethod:getMsgByUuidAsync fail:");
                String statusMsg = null;
                if (iMError != null) {
                    checkMsg = iMError.getCheckMsg();
                } else {
                    checkMsg = null;
                }
                sb3.append(checkMsg);
                if (iMError != null) {
                    statusMsg = iMError.getStatusMsg();
                }
                sb3.append(statusMsg);
                IMLog.LIZJ(StringBuilderCache.release(sb3));
                C553401yz.LIZ(1, this.a, System.currentTimeMillis() - this.d, String.valueOf(params.toJSON()), String.valueOf(iMError), null);
            }

            /* JADX WARN: Removed duplicated region for block: B:34:0x00a7  */
            @Override // com.bytedance.im.core.client.callback.IRequestListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onSuccess(com.bytedance.im.core.model.Message r10) {
                /*
                    r9 = this;
                    com.bytedance.im.core.model.Message r10 = (com.bytedance.im.core.model.Message) r10
                    if (r10 == 0) goto L94
                    java.lang.String r0 = r1
                    int r0 = r0.length()
                    r4 = 0
                    r3 = 1
                    if (r0 <= 0) goto La7
                    java.lang.String r2 = "bulletContentCache"
                    java.lang.String r1 = r10.getLocalExtValue(r2)
                    if (r1 != 0) goto L18
                    java.lang.String r1 = ""
                L18:
                    java.lang.String r0 = r1
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                    if (r0 != 0) goto La7
                    java.lang.String r0 = r1
                    r10.addLocalExt(r2, r0)
                    r5 = 1
                L26:
                    java.util.Map<java.lang.String, java.lang.Object> r2 = r2
                    r1 = 0
                    if (r2 == 0) goto L37
                    java.lang.String r0 = "awemeStatus"
                    java.lang.Object r0 = r2.get(r0)
                    if (r0 == 0) goto L37
                    java.lang.String r1 = r0.toString()
                L37:
                    java.lang.String r0 = "normal"
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                    if (r0 == 0) goto L95
                    java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
                L43:
                    if (r0 == 0) goto La4
                    java.lang.String r2 = r0.toString()
                    if (r2 == 0) goto La4
                    java.lang.String r1 = "l:aweme_state"
                    java.lang.String r0 = r10.getLocalExtValue(r1)
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
                    if (r0 != 0) goto La4
                    r10.addLocalExt(r1, r2)
                    X.18k6 r1 = r3
                    java.lang.String r0 = "0"
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
                    r1.getClass()
                    X.C21411918k6.LIZ(r10, r0)
                    r4 = 1
                L69:
                    com.bytedance.ies.im.core.client.MessageOperatorImpl r0 = X.C1745320vPT.LIZ()
                    r0.getClass()
                    com.bytedance.im.core.internal.utils.IMessageUtils r0 = X.C20433614qh.LJIIZILJ()
                    r0.LLLIILIL(r10, r4, r3)
                L77:
                    X.18k6 r0 = r3
                    java.lang.String r3 = r0.a
                    X.18Fv r0 = r4
                    org.json.JSONObject r0 = r0.toJSON()
                    java.lang.String r6 = java.lang.String.valueOf(r0)
                    r2 = 0
                    r7 = 0
                    long r4 = java.lang.System.currentTimeMillis()
                    X.18k6 r0 = r3
                    long r0 = r0.d
                    long r4 = r4 - r0
                    r8 = r7
                    X.C553401yz.LIZ(r2, r3, r4, r6, r7, r8)
                L94:
                    return
                L95:
                    java.lang.String r0 = "error"
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                    if (r0 == 0) goto La4
                    r0 = 10
                    java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                    goto L43
                La4:
                    if (r5 == 0) goto L77
                    goto L69
                La7:
                    r5 = 0
                    goto L26
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C580730MjM.onSuccess(java.lang.Object):void");
            }
        });
        CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC21296918Fw.class)), null, 2, null);
        C553401yz.LIZ(0, this.a, System.currentTimeMillis() - this.d, String.valueOf(params.toJSON()), null, null);
    }
}
