package X;

import Y.ACListenerS58S0100000_21;
import Y.AObjectS159S0100000_21;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XpD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C864640XpD extends AbstractC870630Xys<SearchCardParams, C864660XpF> {
    public C2296751EoQ d;
    public View e;
    public ImageView f;
    public TextView g;
    public C864660XpF h;
    public final AObjectS159S0100000_21 i;
    public final AObjectS159S0100000_21 j;
    public final AObjectS159S0100000_21 k;
    public final C864630XpC l;

    @Override // X.AbstractC870630Xys, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        C864480Xox c864480Xox = (C864480Xox) getQContext().vmOfManager(C864480Xox.class);
        if (c864480Xox != null) {
            c864480Xox.d.removeObserver(this.k);
            c864480Xox.b.removeObserver(this.i);
            c864480Xox.c.removeObserver(this.j);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0XpC] */
    public C864640XpD(InterfaceC864550Xp4<SearchCardParams, C864660XpF> modelProvider) {
        super(modelProvider);
        Intrinsics.checkNotNullParameter(modelProvider, "modelProvider");
        this.i = new AObjectS159S0100000_21(this, 370);
        this.j = new AObjectS159S0100000_21(this, 369);
        this.k = new AObjectS159S0100000_21(this, 368);
        this.l = new C0CXW() { // from class: X.0XpC
            @Override // X.C0CXW
            public final void LIZ(int i, String str, long j, Map<String, String> map) {
                QLiveData<C862130XlA> qLiveData;
                C862130XlA c862130XlA;
                C864480Xox c864480Xox = (C864480Xox) this.LIZ.getQContext().vmOfManager(C864480Xox.class);
                if (c864480Xox != null && (qLiveData = c864480Xox.a) != null) {
                    C864640XpD c864640XpD = this.LIZ;
                    if (c864640XpD.d != null) {
                        c862130XlA = new C862130XlA(c864640XpD.e, i, str, j, map);
                    } else {
                        c862130XlA = null;
                    }
                    qLiveData.postValue(c862130XlA);
                }
            }
        };
    }

    public final void V(C864660XpF c864660XpF) {
        C2296751EoQ c2296751EoQ = this.d;
        if (c2296751EoQ != null) {
            if (c2296751EoQ.LJJIJIIJIL) {
                View view = this.e;
                if (view != null) {
                    view.setContentDescription(getView().getContext().getString(R.string.__res_0x7f1130e2));
                }
            } else {
                View view2 = this.e;
                if (view2 != null) {
                    view2.setContentDescription(getView().getContext().getString(R.string.__res_0x7f1130e3));
                }
            }
        }
        if (c864660XpF != null) {
            C2296751EoQ c2296751EoQ2 = this.d;
            if (c2296751EoQ2 != null) {
                String str = c864660XpF.d;
                C864680XpH c864680XpH = c864660XpF.a;
                C399860FfJ c399860FfJ = new C399860FfJ(c864680XpH.LIZIZ, str, Integer.valueOf(c864680XpH.LIZJ), c864680XpH.LIZ);
                c2296751EoQ2.LJJIIJZLJL = c399860FfJ.LIZIZ;
                c2296751EoQ2.LJJIIZI = c399860FfJ.LIZ;
                c2296751EoQ2.LJJIIJ = Long.valueOf(c399860FfJ.LIZJ);
                c2296751EoQ2.LJJIIZ = c399860FfJ.LIZLLL;
                c2296751EoQ2.LIZIZ(null);
            }
            C861630XkM.LIZ(this.e, Integer.valueOf((int) C938603ev.LIZ(48)), "digg");
        }
    }

    @Override // X.AbstractC870630Xys
    public final void T(C864660XpF c864660XpF) {
        C864660XpF moduleModel = c864660XpF;
        Intrinsics.checkNotNullParameter(moduleModel, "moduleModel");
        this.h = moduleModel;
        C864480Xox c864480Xox = (C864480Xox) getQContext().vmOfManager(C864480Xox.class);
        if (c864480Xox != null) {
            c864480Xox.d.observe(getQContext().lifecycleOwner(), this.k);
            c864480Xox.b.observe(getQContext().lifecycleOwner(), this.i);
            c864480Xox.c.observe(getQContext().lifecycleOwner(), this.j);
        }
        View view = getView();
        Intrinsics.checkNotNullParameter(view, "view");
        this.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.oa8);
        this.f = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.f55);
        this.g = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._15j_res_0x7f0ab6b6);
        View view2 = this.e;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS58S0100000_21(this, 80));
        }
        ImageView imageView = this.f;
        if (imageView != null) {
            this.d = new C2296751EoQ(moduleModel.b, this.e, imageView, this.g, this.l, 20);
        }
        C0Y0K c0y0k = new C0Y0K(R.string.__res_0x7f11788a, this.g, new C0Y0J() { // from class: X.0XpE
            @Override // X.C0Y0J
            public final int get() {
                C2296751EoQ c2296751EoQ = this.LIZ.d;
                if (c2296751EoQ != null && c2296751EoQ.LJJIJIIJIL) {
                    return R.string.__res_0x7f11788a;
                }
                return R.string.__res_0x7f11788b;
            }
        });
        View view3 = this.e;
        if (view3 != null) {
            ViewCompat.setAccessibilityDelegate(view3, c0y0k);
        }
        V(moduleModel);
    }
}
