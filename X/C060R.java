package X;

import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget;
import com.bytedance.android.livesdk.utils.ab.CleanScreenABUtils;
import com.bytedance.android.livesdk.widget.GestureDetectLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import t.TimonTransmit;

/* renamed from: X.060R, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C060R extends MiddlewareRoomWidget implements InterfaceC1550705vS {
    public C060Q a;
    public RunnableC15945066a b;
    public InterfaceC1540405tn c;
    public InterfaceC1558805wl d;
    public C06N2 e;

    @Override // com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC1445020nb7
    public final /* synthetic */ void qh1() {
    }

    public final ViewGroup Ig() {
        GestureDetectLayout gestureDetectLayoutXS;
        InterfaceC1558805wl interfaceC1558805wl = this.d;
        if (interfaceC1558805wl != null) {
            gestureDetectLayoutXS = interfaceC1558805wl.XS();
        } else {
            gestureDetectLayoutXS = null;
        }
        if (!(gestureDetectLayoutXS instanceof ViewGroup)) {
            return null;
        }
        return gestureDetectLayoutXS;
    }

    public final void Jg() {
        C06N2 c06n2 = this.e;
        if (c06n2 != null) {
            c06n2.LJ();
            ViewGroup viewGroupIg = Ig();
            if (viewGroupIg != null) {
                TimonTransmit.android_view_View_postDelayed(viewGroupIg, new Runnable() { // from class: X.060U
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (this.a.isViewValid()) {
                            C060R c060r = this.a;
                            if (c060r.e != null) {
                                ViewGroup viewGroupIg2 = c060r.Ig();
                                if (viewGroupIg2 != null) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroupIg2, this.a.e);
                                }
                                C06N2 c06n22 = this.a.e;
                                if (c06n22 != null) {
                                    c06n22.LIZIZ();
                                }
                                this.a.e = null;
                            }
                        }
                    }
                }, 320L);
            }
        }
        C1774606qT.LIZIZ().LIZLLL();
        CleanScreenABUtils.onSlideTipHide();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        super.onCreate();
        C1633706Lc.LIZJ(this);
        LayerContext componentContext = getComponentContext();
        if (componentContext != null) {
            C1572805z1.LJIILJJIL(componentContext, InterfaceC1550705vS.class, this);
        }
        this.c = C1572805z1.LIZIZ(getComponentContext());
        this.d = C1572805z1.LJI(getComponentContext());
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        ViewGroup viewGroupIg;
        ViewGroup viewGroupIg2;
        super.onDestroy();
        C1633706Lc.LIZLLL(this);
        if (Ig() != null) {
            if (this.a != null && (viewGroupIg2 = Ig()) != null) {
                TimonTransmit.android_view_View_removeCallbacks(viewGroupIg2, this.a);
            }
            if (this.b != null && (viewGroupIg = Ig()) != null) {
                TimonTransmit.android_view_View_removeCallbacks(viewGroupIg, this.b);
            }
        }
        this.a = null;
        this.b = null;
        LayerContext componentContext = getComponentContext();
        if (componentContext != null) {
            C1572805z1.LJIILL(componentContext, InterfaceC1550705vS.class);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a4  */
    /* JADX WARN: Type inference failed for: r0v16, types: [X.060Q] */
    /* JADX WARN: Type inference failed for: r0v28, types: [X.066a] */
    @Override // X.InterfaceC1550705vS
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Dk0(int r6) {
        /*
            r5 = this;
            r3 = 0
            r2 = 8
            if (r6 != r2) goto La4
            kotlin.Lazy r0 = com.bytedance.android.livesdk.clearscreen.utils.ClearScreenHelper.LIZ
            com.bytedance.ies.sdk.widgets.DataCenter r1 = r5.dataCenter
            java.lang.String r0 = "dataCenter"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            boolean r0 = com.bytedance.android.livesdk.clearscreen.utils.ClearScreenHelper.LJIIIIZZ(r1)
            if (r0 == 0) goto La4
            android.content.Context r0 = r5.getContext()
            com.bytedance.ies.utility.SharedPrefHelper r1 = com.bytedance.ies.utility.SharedPrefHelper.LIZIZ(r0)
            java.lang.String r0 = "live.pref.PREF_CLEARSCREEN_ZOOM_GUIDE"
            int r0 = r1.LJFF(r0, r3)
            if (r0 != 0) goto L4d
            android.view.ViewGroup r0 = r5.Ig()
            if (r0 == 0) goto L39
            X.066a r0 = r5.b
            if (r0 == 0) goto L39
            android.view.ViewGroup r1 = r5.Ig()
            if (r1 == 0) goto L39
            X.066a r0 = r5.b
            t.TimonTransmit.android_view_View_removeCallbacks(r1, r0)
        L39:
            X.066a r0 = new X.066a
            r0.<init>()
            r5.b = r0
            android.view.ViewGroup r4 = r5.Ig()
            if (r4 == 0) goto L4d
            X.066a r2 = r5.b
            r0 = 30000(0x7530, double:1.4822E-319)
            t.TimonTransmit.android_view_View_postDelayed(r4, r2, r0)
        L4d:
            X.05tn r0 = r5.c
            if (r0 == 0) goto La2
            boolean r1 = r0.LP0()
            r0 = 1
            if (r1 != r0) goto La2
        L58:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            boolean r0 = com.bytedance.android.livesdk.utils.ab.CleanScreenABUtils.enableNewClear(r0)
            if (r0 == 0) goto Lbc
            boolean r0 = com.bytedance.android.livesdk.utils.ab.CleanScreenABUtils.enableClearModeCheck()
            if (r0 == 0) goto Lbc
            android.content.Context r0 = r5.getContext()
            com.bytedance.ies.utility.SharedPrefHelper r2 = com.bytedance.ies.utility.SharedPrefHelper.LIZIZ(r0)
            java.lang.String r0 = "live.pref.SHOW_CLEARSCREEN_MODE_CHECK_TIPS"
            int r0 = r2.LJFF(r0, r3)
            if (r0 != 0) goto La1
            android.view.ViewGroup r0 = r5.Ig()
            if (r0 == 0) goto L8d
            X.060Q r0 = r5.a
            if (r0 == 0) goto L8d
            android.view.ViewGroup r1 = r5.Ig()
            if (r1 == 0) goto L8d
            X.060Q r0 = r5.a
            t.TimonTransmit.android_view_View_removeCallbacks(r1, r0)
        L8d:
            X.060Q r0 = new X.060Q
            r0.<init>()
            r5.a = r0
            android.view.ViewGroup r3 = r5.Ig()
            if (r3 == 0) goto La1
            X.060Q r2 = r5.a
            r0 = 6000(0x1770, double:2.9644E-320)
            t.TimonTransmit.android_view_View_postDelayed(r3, r2, r0)
        La1:
            return
        La2:
            r0 = 0
            goto L58
        La4:
            android.view.ViewGroup r0 = r5.Ig()
            if (r0 == 0) goto Lb9
            X.066a r0 = r5.b
            if (r0 == 0) goto Lb9
            android.view.ViewGroup r1 = r5.Ig()
            if (r1 == 0) goto Lb9
            X.066a r0 = r5.b
            t.TimonTransmit.android_view_View_removeCallbacks(r1, r0)
        Lb9:
            if (r6 != r2) goto Lbc
            goto L4d
        Lbc:
            android.view.ViewGroup r0 = r5.Ig()
            if (r0 == 0) goto La1
            X.060Q r0 = r5.a
            if (r0 == 0) goto La1
            android.view.ViewGroup r1 = r5.Ig()
            if (r1 == 0) goto La1
            X.060Q r0 = r5.a
            t.TimonTransmit.android_view_View_removeCallbacks(r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C060R.Dk0(int):void");
    }
}
