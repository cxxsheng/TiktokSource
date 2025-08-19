package X;

import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0uqS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1723610uqS {
    public final InterfaceC1718760uid LIZ;
    public final List<PopupWindow> LIZIZ;
    public LinearLayout LIZJ;
    public ImageView LIZLLL;
    public final ViewTreeObserverOnGlobalLayoutListenerC1723620uqT LJ;

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0uqT] */
    public C1723610uqS(C1723980ur3 rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.LIZ = rootView;
        this.LIZIZ = new ArrayList();
        this.LJ = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0uqT
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                final C1723610uqS c1723610uqS = this.a;
                ImageView imageView = c1723610uqS.LIZLLL;
                if (imageView != null) {
                    TimonTransmit.android_view_View_post(imageView, new Runnable() { // from class: X.0uqU
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C1723610uqS c1723610uqS2 = c1723610uqS;
                            ImageView imageView2 = c1723610uqS2.LIZLLL;
                            if (imageView2 != null) {
                                imageView2.setActivated(c1723610uqS2.LIZ.LIZJ());
                            }
                        }
                    });
                }
            }
        };
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0081  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(java.util.List r14) {
        /*
            r13 = this;
            r8 = 1
            if (r14 == 0) goto Lac
            boolean r0 = r14.isEmpty()
            if (r0 != 0) goto Lac
            X.0uid r0 = r13.LIZ
            android.widget.LinearLayout r0 = r0.LIZ()
            android.content.Context r0 = r0.getContext()
            android.view.LayoutInflater r9 = android.view.LayoutInflater.from(r0)
            X.0uid r1 = r13.LIZ
            kotlin.jvm.internal.Intrinsics.checkNotNull(r9)
            android.widget.LinearLayout r0 = r13.LIZJ
            android.widget.LinearLayout r1 = X.C1718740uib.LIZ(r1, r8, r9, r0)
            r13.LIZJ = r1
            X.0uid r7 = r13.LIZ
            boolean r10 = r7.LJFF()
            android.widget.ImageView r11 = r13.LIZLLL
            X.0uqT r12 = r13.LJ
            android.widget.ImageView r0 = X.C1718740uib.LIZLLL(r7, r8, r9, r10, r11, r12)
            r13.LIZLLL = r0
            if (r14 == 0) goto Lab
            java.util.Iterator r7 = r14.iterator()
            r5 = 0
        L3b:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto Lab
            java.lang.Object r4 = r7.next()
            int r6 = r5 + 1
            if (r5 >= 0) goto L4c
            kotlin.collections.CollectionsKt.throwIndexOverflow()
        L4c:
            X.0uuv r4 = (X.C1726380uuv) r4
            java.lang.Integer r0 = r4.LIZLLL()
            if (r0 == 0) goto L68
            int r0 = r0.intValue()
            if (r0 != r8) goto L68
            java.util.List r0 = r4.LJ()
            if (r0 == 0) goto L66
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L68
        L66:
            r5 = r6
            goto L3b
        L68:
            X.0uuu r0 = r4.LIZ()
            if (r0 == 0) goto L81
            java.lang.Integer r3 = r0.LIZ()
            com.ss.android.ugc.aweme.im.sdk.chat.menu.bean.MenuBarAuditStatus r0 = com.ss.android.ugc.aweme.im.sdk.chat.menu.bean.MenuBarAuditStatus.FAILED
            int r2 = r0.getStatus()
            if (r3 == 0) goto L81
            int r0 = r3.intValue()
            if (r0 != r2) goto L81
            goto L66
        L81:
            X.0uid r0 = r13.LIZ
            com.ss.android.ugc.aweme.im.sdk.chat.menu.view.ItemInputMenu r3 = X.C1718740uib.LIZIZ(r0, r1, r8)
            java.lang.String r2 = r4.LJI()
            java.util.List r0 = r4.LJ()
            if (r0 == 0) goto La9
            r0 = 1
        L92:
            X.C1718740uib.LJ(r3, r2, r0)
            X.08QL r0 = new X.08QL
            r0.<init>()
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r3, r0)
            r1.addView(r3)
            X.0uqV r0 = new X.0uqV
            r0.<init>()
            t.TimonTransmit.android_view_View_post(r3, r0)
            goto L66
        La9:
            r0 = 0
            goto L92
        Lab:
            return
        Lac:
            java.lang.String r0 = "menuList is Empty or NULL!"
            com.ss.android.ugc.aweme.im.service.utils.IMLog.i(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1723610uqS.LIZIZ(java.util.List):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01a6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.widget.PopupWindow LIZ(com.ss.android.ugc.aweme.im.sdk.chat.menu.view.ItemInputMenu r25, X.C1726380uuv r26, final boolean r27, boolean r28, final com.ss.android.ugc.aweme.im.service.model.IMUser r29, final java.lang.String r30, java.lang.String r31, final int r32, int r33) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 560
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1723610uqS.LIZ(com.ss.android.ugc.aweme.im.sdk.chat.menu.view.ItemInputMenu, X.0uuv, boolean, boolean, com.ss.android.ugc.aweme.im.service.model.IMUser, java.lang.String, java.lang.String, int, int):android.widget.PopupWindow");
    }
}
