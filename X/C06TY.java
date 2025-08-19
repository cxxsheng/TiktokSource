package X;

import Y.ACListenerS41S0100000_3;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.castscreen.utils.LivePadAndPcPlayUtil;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposables;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.06TY, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06TY implements C07HJ {
    public LinearLayout LIZ;
    public View LIZIZ;
    public View LIZJ;
    public View LIZLLL;
    public View LJ;
    public View LJFF;
    public View LJI;
    public View LJII;
    public View LJIIIIZZ;
    public View LJIIIZ;
    public View LJIIJ;
    public final CompositeDisposable LJIIJJI;

    @Override // X.C07HJ
    public final boolean canShowGuide() {
        return !LivePadAndPcPlayUtil.LJII();
    }

    @Override // X.C07HJ
    public final void release() {
        this.LJIIJJI.clear();
    }

    public C06TY() {
        AFLambdaS299S0000000_3.get$arr$(65);
        this.LJIIJJI = new CompositeDisposable();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v8, types: [io.reactivex.disposables.Disposable, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v9, types: [io.reactivex.disposables.Disposable, java.lang.Object] */
    @Override // X.C07HJ
    public final void LIZ(ViewGroup viewGroup) throws Throwable {
        CompositeDisposable compositeDisposable;
        CompositeDisposable compositeDisposable2;
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d3e83, viewGroup, true);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
                this.LIZ = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.pby);
                this.LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.pb2);
                this.LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.itq);
                this.LIZLLL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.mhj);
                this.LJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.f_s);
                this.LJFF = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.zkm);
                this.LJI = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.pb3);
                this.LJII = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.itr);
                this.LJIIIIZZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.mho);
                this.LJIIIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.f_t);
                this.LJIIJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.zkn);
                LinearLayout linearLayout = this.LIZ;
                int i = C1617230s4s.LIZ;
                if (linearLayout == null) {
                    ?? Empty = Disposables.empty();
                    Intrinsics.checkNotNullExpressionValue(Empty, "empty(...)");
                    compositeDisposable = Empty;
                } else {
                    CompositeDisposable compositeDisposable3 = new CompositeDisposable();
                    TimonTransmit.android_view_View_post(linearLayout, new RunnableC1617250s4u(linearLayout, compositeDisposable3));
                    compositeDisposable = compositeDisposable3;
                }
                RxUtilKt.LIZIZ(compositeDisposable, this.LJIIJJI);
                LinearLayout linearLayout2 = this.LIZ;
                if (linearLayout2 == null) {
                    ?? Empty2 = Disposables.empty();
                    Intrinsics.checkNotNullExpressionValue(Empty2, "empty(...)");
                    compositeDisposable2 = Empty2;
                } else {
                    CompositeDisposable compositeDisposable4 = new CompositeDisposable();
                    TimonTransmit.android_view_View_post(linearLayout2, new RunnableC1617240s4t(linearLayout2, compositeDisposable4));
                    compositeDisposable2 = compositeDisposable4;
                }
                RxUtilKt.LIZIZ(compositeDisposable2, this.LJIIJJI);
            }
            View view = this.LIZJ;
            if (view != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS41S0100000_3(this, 97));
            }
            View view2 = this.LJII;
            if (view2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS41S0100000_3(this, 98));
            }
        }
    }

    public final void LIZIZ(View view, View view2, View view3, View view4) {
        LinearLayout.LayoutParams layoutParams;
        int i;
        if (view != null) {
            boolean z = false;
            if (view2 != null && view2.getVisibility() == 0) {
                z = true;
            }
            boolean z2 = true ^ z;
            LinearLayout linearLayout = this.LIZ;
            if (linearLayout != null) {
                ViewGroup.LayoutParams layoutParams2 = linearLayout.getLayoutParams();
                if ((layoutParams2 instanceof LinearLayout.LayoutParams) && (layoutParams = (LinearLayout.LayoutParams) layoutParams2) != null) {
                    if (z2) {
                        i = 48;
                    } else {
                        i = 80;
                    }
                    layoutParams.gravity = i;
                }
                for (View view5 : UtilityKotlinExtentionsKt.LJII(linearLayout)) {
                    if (z2) {
                        if (Intrinsics.areEqual(view5, view)) {
                            UtilityKotlinExtentionsKt.LJIL(view5);
                        } else {
                            UtilityKotlinExtentionsKt.LJIJI(view5);
                        }
                    } else {
                        UtilityKotlinExtentionsKt.LJIL(view5);
                    }
                }
            }
            if (z2) {
                if (view2 != null) {
                    UtilityKotlinExtentionsKt.LJIL(view2);
                }
                if (view3 != null) {
                    UtilityKotlinExtentionsKt.LJIJI(view3);
                }
                if (view4 != null) {
                    view4.setRotation(180.0f);
                    return;
                }
                return;
            }
            if (view2 != null) {
                UtilityKotlinExtentionsKt.LJIJI(view2);
            }
            if (view3 != null) {
                UtilityKotlinExtentionsKt.LJIL(view3);
            }
            if (view4 == null) {
                return;
            }
            view4.setRotation(0.0f);
        }
    }
}
