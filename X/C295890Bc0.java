package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.model.IMicPosTagInfo;
import com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt;
import com.ss.android.ugc.aweme.R;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Bc0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C295890Bc0 implements InterfaceC295990BcA<AbstractC296070BcI, ILinkPlayerInfoBridge> {
    public static final C295890Bc0 LIZ = new C295890Bc0();
    public static final C296100BcL LIZIZ = C296100BcL.LIZ;
    public static WeakReference<ILinkPlayerInfoBridge> LIZJ;

    @Override // X.InterfaceC295990BcA
    public final /* synthetic */ String LIZLLL() {
        return "";
    }

    @Override // X.InterfaceC295990BcA
    public final AbstractC296050BcG LIZIZ() {
        return LIZIZ;
    }

    public final boolean LJ() {
        IMicPosTagInfo micPosTagInfo;
        WeakReference<ILinkPlayerInfoBridge> weakReference = LIZJ;
        if (weakReference == null) {
            Intrinsics.throwUninitializedPropertyAccessException("data");
            weakReference = null;
        }
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge = weakReference.get();
        if (iLinkPlayerInfoBridge == null || (micPosTagInfo = iLinkPlayerInfoBridge.getMicPosTagInfo()) == null || micPosTagInfo.getTagType() <= 0 || !IsNotNullOrEmptyKt.isNotNullOrEmpty(micPosTagInfo.getPositionTagName())) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC295990BcA
    public final View LIZ(Context context, ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d37fa, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    @Override // X.InterfaceC295990BcA
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(android.view.View r6, kotlin.jvm.functions.Function1<? super android.view.View, kotlin.Unit> r7) {
        /*
            r5 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.ref.WeakReference<com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge> r0 = X.C295890Bc0.LIZJ
            if (r0 != 0) goto Lf
            java.lang.String r0 = "data"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = 0
        Lf:
            java.lang.Object r4 = r0.get()
            com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge r4 = (com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge) r4
            if (r4 != 0) goto L18
            return
        L18:
            com.bytedance.android.live.liveinteract.plantform.model.IMicPosTagInfo r3 = r4.getMicPosTagInfo()
            if (r3 != 0) goto L1f
            return
        L1f:
            r0 = 2131401774(0x7f0a9c2e, float:1.842444E38)
            android.view.View r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r6, r0)
            android.widget.TextView r2 = (android.widget.TextView) r2
            if (r2 == 0) goto L31
            java.lang.String r0 = r3.getPositionTagName()
            r2.setText(r0)
        L31:
            com.bytedance.android.live.liveinteract.linkpanel.util.LinkPanelUtilKt.LIZ(r2, r3)
            java.lang.String r0 = r3.getTextColor()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L4b
            if (r2 == 0) goto L57
            java.lang.String r0 = r3.getTextColor()
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(r0)
            r2.setTextColor(r0)
        L4b:
            r1 = 0
            if (r2 == 0) goto L57
            int r0 = r2.getVisibility()
            if (r0 == 0) goto L64
            r2.setVisibility(r1)
        L57:
            boolean r0 = r4.isHasExposed()
            if (r0 != 0) goto L62
            java.lang.String r0 = "apply_list"
            X.C295180Bar.LJIILJJIL(r0, r3)
        L62:
            if (r2 == 0) goto L6e
        L64:
            Y.ACListenerS40S0100000_2 r1 = new Y.ACListenerS40S0100000_2
            r0 = 398(0x18e, float:5.58E-43)
            r1.<init>(r7, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r2, r1)
        L6e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C295890Bc0.LIZJ(android.view.View, kotlin.jvm.functions.Function1):void");
    }
}
