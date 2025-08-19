package X;

import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent;
import com.ss.android.ugc.aweme.ad.similaradvert.AdSimilarAdvertView;
import com.ss.android.ugc.aweme.ad.similaradvert.multimaterialadvert.AdMultiMaterialComponent;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.log.IAdLogService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.199u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public abstract class AbstractC215359199u extends BaseAdFeedComponent {
    public AdSimilarAdvertView A;
    public List<Aweme> B;
    public boolean C;
    public boolean D;
    public boolean E;
    public boolean F;
    public int G;
    public boolean H;
    public InterfaceC541560L5r I;

    /* renamed from: J, reason: collision with root package name */
    public View f4494J;
    public final Map<Integer, Boolean> K;
    public boolean L;
    public InterfaceC541490L5k M;
    public final C215358199t N;

    public abstract void LJJLIIIJL(int i, String str);

    public final void LJJLIIIJLLLLLLLZ() {
        Map<Integer, Boolean> map = this.K;
        Boolean bool = Boolean.FALSE;
        map.put(0, bool);
        this.K.put(1, bool);
        this.K.put(2, bool);
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public void LJJIJLIJ() {
        FragmentActivity activity;
        Aweme aweme;
        AwemeRawAd awemeRawAdLIZIZ;
        super.LJJIJLIJ();
        Fragment fragment = this.a.getFragment();
        if (fragment != null && (activity = fragment.getActivity()) != null && (aweme = this.a.getAweme()) != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
            this.G = awemeRawAdLIZIZ.getGetAdStatus();
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.getRootView(), R.id._2h_res_0x7f0a04c8);
            this.f4494J = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            if (this.A == null) {
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "null cannot be cast to non-null type android.widget.FrameLayout");
                AdSimilarAdvertView adSimilarAdvertView = new AdSimilarAdvertView(activity);
                this.A = adSimilarAdvertView;
                ((ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById).addView(adSimilarAdvertView);
            }
            AdMultiMaterialComponent adMultiMaterialComponent = (AdMultiMaterialComponent) this;
            adMultiMaterialComponent.M = adMultiMaterialComponent.T;
            adMultiMaterialComponent.I = new InterfaceC541560L5r() { // from class: X.199y
                @Override // X.InterfaceC541560L5r
                public final void LIZ() {
                }

                @Override // X.InterfaceC541560L5r
                public final void onComplete(int i) {
                }

                @Override // X.InterfaceC541560L5r
                public final void onFailed(int i) {
                }
            };
            AdSimilarAdvertView adSimilarAdvertView2 = this.A;
            if (adSimilarAdvertView2 != null) {
                adSimilarAdvertView2.setId(R.id._2i_res_0x7f0a04c9);
                SceneContextHookUtil.setViewInvokePoint(adSimilarAdvertView2, "com.ss.android.ugc.aweme.ad.similaradvert.AbsSimilarTypeComponent.bindView()");
                adSimilarAdvertView2.setCallback(this.M);
                adSimilarAdvertView2.setItemViewLoadCallback(this.N);
                adSimilarAdvertView2.LJ();
                adSimilarAdvertView2.setAdStatus(this.G);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJIZ(int i) {
        AdSimilarAdvertView adSimilarAdvertView = this.A;
        if (adSimilarAdvertView != null) {
            adSimilarAdvertView.g += System.currentTimeMillis() - adSimilarAdvertView.f;
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJJJIZL(int i) {
        AdSimilarAdvertView adSimilarAdvertView = this.A;
        if (adSimilarAdvertView != null && adSimilarAdvertView.g != 0) {
            adSimilarAdvertView.f = System.currentTimeMillis();
        }
    }

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public void LJJIL(C21401518iQ command) {
        Intrinsics.checkNotNullParameter(command, "command");
        super.LJJIL(command);
        boolean z = command.LIZ;
        if (!z) {
            if (this.L) {
                AdSimilarAdvertView adSimilarAdvertView = this.A;
                if (adSimilarAdvertView != null) {
                    adSimilarAdvertView.setVisibility(0);
                }
                this.L = z;
                return;
            }
            return;
        }
        AdSimilarAdvertView adSimilarAdvertView2 = this.A;
        if (adSimilarAdvertView2 == null || adSimilarAdvertView2.getVisibility() != 0) {
            return;
        }
        AdSimilarAdvertView adSimilarAdvertView3 = this.A;
        if (adSimilarAdvertView3 != null) {
            adSimilarAdvertView3.setVisibility(8);
        }
        this.L = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v10, types: [X.199t] */
    public AbstractC215359199u(C146D provider) {
        super(provider);
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.B = new ArrayList();
        this.C = true;
        Boolean bool = Boolean.FALSE;
        this.K = MapsKt__MapsKt.mutableMapOf(TuplesKt.to(0, bool), TuplesKt.to(1, bool), TuplesKt.to(2, bool));
        this.N = new InterfaceC541560L5r() { // from class: X.199t
            @Override // X.InterfaceC541560L5r
            public final void LIZ() {
                String str;
                InterfaceC541560L5r interfaceC541560L5r = this.LIZ.I;
                if (interfaceC541560L5r != null) {
                    interfaceC541560L5r.LIZ();
                }
                AbstractC215359199u abstractC215359199u = this.LIZ;
                abstractC215359199u.C = false;
                if (abstractC215359199u.F && !abstractC215359199u.E) {
                    int i = abstractC215359199u.G;
                    if (i != 1) {
                        if (i != 2) {
                            str = "unknown";
                        } else {
                            str = "additional_area";
                        }
                    } else {
                        str = "similar_area";
                    }
                    abstractC215359199u.LJJLIIIJLJLI(str);
                }
            }

            @Override // X.InterfaceC541560L5r
            public final void onFailed(int i) {
                InterfaceC541560L5r interfaceC541560L5r = this.LIZ.I;
                if (interfaceC541560L5r != null) {
                    interfaceC541560L5r.onFailed(i);
                }
                this.LIZ.C = true;
            }

            @Override // X.InterfaceC541560L5r
            public final void onComplete(int i) {
                String str;
                InterfaceC541560L5r interfaceC541560L5r = this.LIZ.I;
                if (interfaceC541560L5r != null) {
                    interfaceC541560L5r.onComplete(i);
                }
                if (Intrinsics.areEqual(this.LIZ.K.get(Integer.valueOf(i)), Boolean.TRUE)) {
                    AbstractC215359199u abstractC215359199u = this.LIZ;
                    int i2 = abstractC215359199u.G;
                    abstractC215359199u.getClass();
                    if (i2 != 1) {
                        if (i2 != 2) {
                            str = "unknown";
                        } else {
                            str = "additional_ads";
                        }
                    } else {
                        str = "similar_ads";
                    }
                    abstractC215359199u.LJJLIIIJL(i, str);
                }
            }
        };
    }

    public final void LJJLIIIJJIZ(String msg) {
        AwemeRawAd awemeRawAdLIZIZ;
        String str;
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (this.H) {
            return;
        }
        this.H = true;
        IAdLogService iAdLogServiceLJI = AdLogService.LJI();
        Aweme aweme = this.a.getAweme();
        if (aweme != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        } else {
            awemeRawAdLIZIZ = null;
        }
        C19818112Zc c19818112ZcLJ = iAdLogServiceLJI.LJ("draw_ad", awemeRawAdLIZIZ, "othershow_fail", null);
        int i = this.G;
        if (i != 1) {
            if (i != 2) {
                str = "unknown";
            } else {
                str = "additional_area";
            }
        } else {
            str = "similar_area";
        }
        c19818112ZcLJ.LIZLLL(str, "refer");
        c19818112ZcLJ.LIZJ(msg, "fail_reason");
        c19818112ZcLJ.LJIIIZ();
    }

    public final void LJJLIIIJLJLI(String refer) {
        AwemeRawAd awemeRawAdLIZIZ;
        long jCurrentTimeMillis;
        Intrinsics.checkNotNullParameter(refer, "refer");
        IAdLogService iAdLogServiceLJI = AdLogService.LJI();
        Aweme aweme = this.a.getAweme();
        if (aweme != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        } else {
            awemeRawAdLIZIZ = null;
        }
        C19818112Zc c19818112ZcLJ = iAdLogServiceLJI.LJ("draw_ad", awemeRawAdLIZIZ, "othershow_over", null);
        c19818112ZcLJ.LIZLLL(refer, "refer");
        AdSimilarAdvertView adSimilarAdvertView = this.A;
        if (adSimilarAdvertView != null) {
            jCurrentTimeMillis = System.currentTimeMillis() - adSimilarAdvertView.getShowStartTime();
        } else {
            jCurrentTimeMillis = 0;
        }
        c19818112ZcLJ.LIZJ(Long.valueOf(jCurrentTimeMillis), "duration");
        c19818112ZcLJ.LJIIIZ();
        this.E = true;
    }
}
