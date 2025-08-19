package X;

import android.content.Context;
import android.view.View;
import android.view.ViewStub;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent;
import com.ss.android.ugc.aweme.ad.feed.summercharge.IAdSummerChargeService;
import com.ss.android.ugc.aweme.ad.feed.summercharge.alphavideo.uimodule.AdSummerChargeVideoModule;
import com.ss.android.ugc.aweme.ad.feed.summercharge.card.uimodule.AdSummerChargeCardModule;
import com.ss.android.ugc.aweme.ad.feed.summercharge.click.uimodule.AdSummerChargeClickModule;
import com.ss.android.ugc.aweme.ad.feed.summercharge.turnaround.AdSummerChargeTurnaroundComponent;
import com.ss.android.ugc.aweme.commercialize.feed.AdFeedComponentEnum;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.SummerCharge;
import com.ss.android.ugc.aweme.feed.model.effect.CouponInfo;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS318S0300000_44;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.18hF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21394218hF extends BaseAdFeedComponent {
    public C21417918l4 A;
    public C21418118l6 B;
    public C21418018l5 C;
    public AdSummerChargeTurnaroundComponent D;

    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent
    public final InterfaceC944310aZW LJJL() {
        return AdFeedComponentEnum.SummerCharge;
    }

    /* JADX WARN: Type inference failed for: r0v20, types: [X.18l5] */
    /* JADX WARN: Type inference failed for: r0v21, types: [X.18l6] */
    /* JADX WARN: Type inference failed for: r0v22, types: [X.18l4] */
    @Override // com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent, com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher
    public final void LJJIJLIJ() {
        super.LJJIJLIJ();
        IAdSummerChargeService.LIZ.getClass();
        if (IAdSummerChargeService.Companion.LIZIZ.getValue() != null) {
            if (this.A == null) {
                this.A = new AbstractC1573420qwD<C21407818jR>() { // from class: X.18l4
                    public QUIManager LJFF;
                    public AdSummerChargeCardModule LJI;

                    @Override // X.AbstractC1573420qwD
                    public final void LIZLLL() throws JSONException {
                        QUIManager qUIManager = this.LJFF;
                        if (qUIManager != null) {
                            qUIManager.unbind(AdSummerChargeCardModule.class);
                        }
                        this.LJFF = null;
                    }

                    @Override // X.AbstractC1573420qwD
                    public final void LIZJ() {
                        Fragment fragment;
                        Context context;
                        C21407818jR c21407818jR = (C21407818jR) this.LJ;
                        if (c21407818jR != null && (fragment = this.LIZ) != null && (context = fragment.getContext()) != null) {
                            if (this.LJI == null) {
                                ViewStub viewStub = c21407818jR.d;
                                if (viewStub == null) {
                                    return;
                                } else {
                                    this.LJI = new AdSummerChargeCardModule(viewStub);
                                }
                            }
                            QUIManager qUIManager = new QUIManager();
                            this.LJFF = qUIManager;
                            qUIManager.setFragment(fragment);
                            AdSummerChargeCardModule adSummerChargeCardModule = this.LJI;
                            if (adSummerChargeCardModule != null) {
                                QUIManager qUIManager2 = this.LJFF;
                                if (qUIManager2 != null) {
                                    qUIManager2.init((QUIModule) adSummerChargeCardModule, context, true);
                                }
                                QUIManager qUIManager3 = this.LJFF;
                                if (qUIManager3 != null) {
                                    qUIManager3.bind(AdSummerChargeCardModule.class, c21407818jR);
                                }
                            }
                        }
                    }
                };
            }
            if (this.B == null) {
                this.B = new AbstractC1573420qwD<C21406118jA>() { // from class: X.18l6
                    public QUIManager LJFF;
                    public AdSummerChargeVideoModule LJI;

                    @Override // X.AbstractC1573420qwD
                    public final void LIZLLL() throws JSONException {
                        QUIManager qUIManager = this.LJFF;
                        if (qUIManager != null) {
                            qUIManager.unbind(AdSummerChargeVideoModule.class);
                        }
                        this.LJFF = null;
                    }

                    @Override // X.AbstractC1573420qwD
                    public final void LIZJ() {
                        Fragment fragment;
                        Context context;
                        C21406118jA c21406118jA = (C21406118jA) this.LJ;
                        if (c21406118jA != null && (fragment = this.LIZ) != null && (context = fragment.getContext()) != null) {
                            if (this.LJI == null) {
                                ViewStub viewStub = c21406118jA.d;
                                if (viewStub == null) {
                                    return;
                                } else {
                                    this.LJI = new AdSummerChargeVideoModule(viewStub);
                                }
                            }
                            QUIManager qUIManager = new QUIManager();
                            this.LJFF = qUIManager;
                            qUIManager.setFragment(fragment);
                            AdSummerChargeVideoModule adSummerChargeVideoModule = this.LJI;
                            if (adSummerChargeVideoModule != null) {
                                QUIManager qUIManager2 = this.LJFF;
                                if (qUIManager2 != null) {
                                    qUIManager2.init((QUIModule) adSummerChargeVideoModule, context, true);
                                }
                                QUIManager qUIManager3 = this.LJFF;
                                if (qUIManager3 != null) {
                                    qUIManager3.bind(AdSummerChargeVideoModule.class, c21406118jA);
                                }
                            }
                        }
                    }
                };
            }
            if (this.C == null) {
                this.C = new AbstractC1573420qwD<C21407918jS>() { // from class: X.18l5
                    public QUIManager LJFF;
                    public AdSummerChargeClickModule LJI;

                    @Override // X.AbstractC1573420qwD
                    public final void LIZLLL() throws JSONException {
                        QUIManager qUIManager = this.LJFF;
                        if (qUIManager != null) {
                            qUIManager.unbind(AdSummerChargeClickModule.class);
                        }
                        this.LJFF = null;
                    }

                    @Override // X.AbstractC1573420qwD
                    public final void LIZJ() {
                        Fragment fragment;
                        Context context;
                        C21407918jS c21407918jS = (C21407918jS) this.LJ;
                        if (c21407918jS != null && (fragment = this.LIZ) != null && (context = fragment.getContext()) != null) {
                            if (this.LJI == null) {
                                ViewStub viewStub = c21407918jS.d;
                                if (viewStub == null) {
                                    return;
                                } else {
                                    this.LJI = new AdSummerChargeClickModule(viewStub);
                                }
                            }
                            QUIManager qUIManager = new QUIManager();
                            this.LJFF = qUIManager;
                            qUIManager.setFragment(fragment);
                            AdSummerChargeClickModule adSummerChargeClickModule = this.LJI;
                            if (adSummerChargeClickModule != null) {
                                QUIManager qUIManager2 = this.LJFF;
                                if (qUIManager2 != null) {
                                    qUIManager2.init((QUIModule) adSummerChargeClickModule, context, true);
                                }
                                QUIManager qUIManager3 = this.LJFF;
                                if (qUIManager3 != null) {
                                    qUIManager3.bind(AdSummerChargeClickModule.class, c21407918jS);
                                }
                            }
                        }
                    }
                };
            }
        }
        if (this.A != null && this.B != null && this.C != null) {
            Context context = this.a.getContext();
            Fragment fragment = this.a.getFragment();
            if (fragment != null) {
                C21417918l4 c21417918l4 = this.A;
                if (c21417918l4 != null) {
                    AbstractC1573430qwE.LIZ(c21417918l4, fragment, new ALambdaS318S0300000_44(context, fragment, this, 3));
                }
                C21418118l6 c21418118l6 = this.B;
                if (c21418118l6 != null) {
                    AbstractC1573430qwE.LIZ(c21418118l6, fragment, new ALambdaS318S0300000_44(context, fragment, this, 4));
                }
                C21418018l5 c21418018l5 = this.C;
                if (c21418018l5 != null) {
                    AbstractC1573430qwE.LIZ(c21418018l5, fragment, new ALambdaS318S0300000_44(context, fragment, this, 5));
                }
                if (C21393418h7.LIZJ(this.a.getAweme())) {
                    if (this.D == null) {
                        this.D = new AdSummerChargeTurnaroundComponent(this.a);
                    }
                    AdSummerChargeTurnaroundComponent adSummerChargeTurnaroundComponent = this.D;
                    if (adSummerChargeTurnaroundComponent != null) {
                        adSummerChargeTurnaroundComponent.LJJIIZ();
                    }
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21394218hF(C146D provider) {
        super(provider);
        Intrinsics.checkNotNullParameter(provider, "provider");
    }

    public static void LJJLIIIJJIZ(View view, final Aweme aweme) {
        CouponInfo couponInfo;
        SummerCharge summerCharge;
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ != null && (summerCharge = awemeRawAdLIZIZ.getSummerCharge()) != null) {
            couponInfo = summerCharge.getCouponInfo();
        } else {
            couponInfo = null;
        }
        C0G0W.LIZ(view, aweme, couponInfo, new C0G0X() { // from class: X.0G35
            @Override // X.C0G0X
            public final void LIZ() {
                C21317118Nq.LIZ(aweme, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("result", 0)));
            }

            @Override // X.C0G0X
            public final void LIZIZ(Object errorMsg) {
                Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
                C21317118Nq.LIZ(aweme, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("result", 1), TuplesKt.to("error", errorMsg)));
            }
        });
    }
}
