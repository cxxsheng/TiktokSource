package X;

import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0y1w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1846050y1w extends AbstractC1846060y1x {
    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, final CompletionBlock callback) {
        final InterfaceC1846070y1y params = (InterfaceC1846070y1y) xBaseParamModel;
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("zyh snackBar IMShowSnackBarMethod");
        sb.append(params.getContentText());
        sb.append(' ');
        sb.append(params.getRightText());
        sb.append(' ');
        sb.append(params.getConversationId());
        IMLog.LIZ(StringBuilderCache.release(sb));
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(params.getConversationId());
        if (conversationLJII == null) {
            C1723450uqC.LIZ().LJIIIZ(params.getConversationId(), true, new IRequestListener<Conversation>() { // from class: X.0y1z
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError iMError) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, -1, "conversation fetch error", null, 4, null);
                }

                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onSuccess(Conversation conversation) {
                    Conversation conversation2 = conversation;
                    if (conversation2 == null) {
                        CompletionBlock.DefaultImpls.onFailure$default(callback, -1, "conversation fetch success but conversation is null", null, 4, null);
                        return;
                    }
                    C1846050y1w c1846050y1w = this;
                    InterfaceC1846070y1y interfaceC1846070y1y = params;
                    CompletionBlock<InterfaceC1846090y20> completionBlock = callback;
                    c1846050y1w.getClass();
                    C1846050y1w.LIZ(interfaceC1846070y1y, completionBlock, conversation2);
                }
            });
        } else {
            LIZ(params, callback, conversationLJII);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00c9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(X.InterfaceC1846070y1y r16, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock r17, com.bytedance.im.core.model.Conversation r18) {
        /*
            com.ss.android.ugc.aweme.im.service.model.IMContact r3 = X.C1841960xvL.LIZLLL(r18)
            r12 = r17
            if (r3 != 0) goto L14
            r13 = -1
            java.lang.String r14 = "conversationContact is null"
            r15 = 0
            r16 = 4
            r17 = r15
            com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock.DefaultImpls.onFailure$default(r12, r13, r14, r15, r16, r17)
            return
        L14:
            android.content.Context r13 = X.C1740710vI2.LIZJ()
            android.app.Activity r2 = X.C1740710vI2.LJ()
            com.ss.android.ugc.aweme.im.service.model.FloatingTipsParams r4 = new com.ss.android.ugc.aweme.im.service.model.FloatingTipsParams
            r1 = 1
            if (r2 == 0) goto L8a
            android.view.Window r0 = r2.getWindow()
            if (r0 == 0) goto L8a
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(r0)
            if (r0 == 0) goto L8a
            boolean r0 = r0.hasWindowFocus()
            if (r0 != r1) goto L8a
            android.view.Window r0 = r2.getWindow()
            if (r0 == 0) goto Lc9
            android.view.View r5 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(r0)
        L3d:
            r6 = 0
            java.lang.String r8 = r16.getContentText()
            java.lang.String r9 = r16.getRightText()
            r11 = 38
            r7 = r6
            r10 = r6
            r4.<init>(r5, r6, r7, r8, r9, r10, r11)
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            r2.<init>()
            java.lang.String r0 = r16.getSchema()
            boolean r0 = com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt.isNonNullOrEmpty(r0)
            if (r0 == 0) goto L6f
            java.lang.String r1 = r16.getSchema()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            java.lang.String r0 = "key_snack_bar_open_schema"
            r2.put(r0, r1)
            java.lang.String r1 = "key_snack_bar_show_from"
            java.lang.String r0 = "key_snack_bar_show_from_jsb"
            r2.put(r1, r0)
        L6f:
            java.util.List r17 = kotlin.collections.CollectionsKt.listOf(r3)
            r14 = r6
            r15 = r4
            r16 = r6
            r18 = r2
            X.C1845850y1c.LIZJ(r13, r14, r15, r16, r17, r18)
            java.lang.Class<X.0y20> r0 = X.InterfaceC1846090y20.class
            com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel r1 = com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt.createXModel(r0)
            com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel r1 = (com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel) r1
            java.lang.String r0 = "success"
            r12.onSuccess(r1, r0)
            return
        L8a:
            boolean r0 = r2 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto Lc9
            androidx.fragment.app.FragmentActivity r2 = (androidx.fragment.app.FragmentActivity) r2
            androidx.fragment.app.FragmentManager r0 = r2.getSupportFragmentManager()
            java.util.List r0 = r0.getFragments()
            if (r0 == 0) goto Lc9
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto Lc9
            androidx.fragment.app.FragmentManager r0 = r2.getSupportFragmentManager()
            java.util.List r1 = r0.getFragments()
            java.lang.String r0 = "getFragments(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.util.Iterator r1 = r1.iterator()
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto Lc9
            java.lang.Object r0 = r1.next()
            androidx.fragment.app.Fragment r0 = (androidx.fragment.app.Fragment) r0
            android.view.View r0 = r0.getView()
            if (r0 == 0) goto Lc9
            android.view.View r5 = r0.getRootView()
            goto L3d
        Lc9:
            r5 = 0
            goto L3d
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1846050y1w.LIZ(X.0y1y, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock, com.bytedance.im.core.model.Conversation):void");
    }
}
