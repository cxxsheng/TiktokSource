package X;

import android.graphics.drawable.GradientDrawable;
import android.util.TypedValue;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.bytedance.dux.popupNotice.NoticeExtra;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.dux.toast.IDuxToastOperation;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.model.poi.resp.PoiDetail;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.ALambdaS265S0300000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.160Y, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C160Y extends AbstractC832020Wdh {
    public final int LIZJ;
    public final String LIZLLL;
    public final String LJ;

    @Override // X.AbstractC832020Wdh
    public final String LIZ() {
        return this.LJ;
    }

    @Override // X.AbstractC832020Wdh
    public final String LIZJ() {
        return this.LIZLLL;
    }

    @Override // X.AbstractC832020Wdh
    public final Integer LIZIZ() {
        return Integer.valueOf(this.LIZJ);
    }

    @Override // X.AbstractC832020Wdh
    public final boolean LIZLLL() {
        return !this.LIZ.LJ;
    }

    @Override // X.AbstractC832020Wdh
    public final void LJ() {
        if (HostServiceUtilsKt.LJI().isLogin()) {
            LJFF();
            return;
        }
        FragmentActivity fragmentActivityLIZ = this.LIZ.LIZ();
        if (fragmentActivityLIZ == null) {
            return;
        }
        HostServiceUtilsKt.LJI().LIZ(fragmentActivityLIZ, "poi_page", "click_screenshot_tab", new C161Z() { // from class: X.160b
            @Override // X.C161Z
            public final void LIZ() {
            }

            @Override // X.C161Z
            public final void onResultOK() {
                this.LIZ.LJFF();
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [X.15zl] */
    public final void LJFF() {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        PoiBundle poiBundle = this.LIZ.LIZIZ;
        C1909230zfq c1909230zfq = new C1909230zfq();
        c1909230zfq.LJ("enter_from", "poi_page");
        c1909230zfq.LJ("enter_method", "click_screenshot_tab");
        String str11 = null;
        if (poiBundle != null) {
            str = poiBundle.poiId;
        } else {
            str = null;
        }
        c1909230zfq.LJ("poi_id", str);
        if (poiBundle != null) {
            str2 = poiBundle.backendType;
        } else {
            str2 = null;
        }
        c1909230zfq.LJ("poi_backend_type", str2);
        InterfaceC207658167p interfaceC207658167pLJIILL = HostServiceUtilsKt.LJIILL();
        if (poiBundle != null) {
            str3 = poiBundle.cityCode;
        } else {
            str3 = null;
        }
        if (interfaceC207658167pLJIILL.LIZ(str3)) {
            str4 = ProfileManager.VERSION;
        } else {
            str4 = "0";
        }
        c1909230zfq.LJ("poi_device_samecity", str4);
        if (poiBundle != null) {
            str5 = poiBundle.enterId;
        } else {
            str5 = null;
        }
        c1909230zfq.LJ("poi_enter_id", str5);
        if (poiBundle != null) {
            str6 = poiBundle.from;
        } else {
            str6 = null;
        }
        c1909230zfq.LJ("poi_enter_page", str6);
        if (poiBundle != null) {
            String str12 = poiBundle.coiReqId;
            if (str12 != null) {
                c1909230zfq.LJ("coi_req_id", str12);
            }
            if (poiBundle != null) {
                String str13 = poiBundle.sortId;
                if (str13 != null) {
                    c1909230zfq.LJ("sort_id", str13);
                }
                if (poiBundle != null && (str10 = poiBundle.prePoiEnterId) != null) {
                    c1909230zfq.LJ("pre_poi_enter_id", str10);
                }
            }
        }
        Map<String, String> map = c1909230zfq.LIZ;
        Intrinsics.checkNotNullExpressionValue(map, "newBuilder()\n           …               .builder()");
        C1015280cPz.LIZJ("favourite_poi", map);
        C0HE0 c0he0LJJJJJ = HostServiceUtilsKt.LJJJJJ();
        if (poiBundle == null || (str7 = poiBundle.poiId) == null) {
            str7 = "";
        }
        if (poiBundle != null) {
            str8 = poiBundle.fTask;
            str9 = poiBundle.fToken;
            str11 = poiBundle.fSceneName;
        } else {
            str8 = null;
            str9 = null;
        }
        c0he0LJJJJJ.LJI(str7, str8, str9, str11, new InterfaceC20688515qi() { // from class: X.15zl
            @Override // X.InterfaceC20688515qi
            public final void onError() {
                IDuxToastOperation iDuxToastOperationMakeShowSystemToast$default;
                FragmentActivity fragmentActivityLIZ = this.LIZ.LIZ.LIZ();
                if (fragmentActivityLIZ != null && (iDuxToastOperationMakeShowSystemToast$default = DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, fragmentActivityLIZ, C20645815jp.LIZ(R.string.__res_0x7f1168b3), null, null, 0, false, null, false, 252, null)) != null) {
                    iDuxToastOperationMakeShowSystemToast$default.makeShow(3000, 17);
                }
            }

            @Override // X.InterfaceC20688515qi
            public final void onSuccess() {
                String poiId;
                View view;
                String str14;
                String str15;
                String str16;
                String str17;
                String str18;
                HostServiceUtilsKt.LJIILLIIL().LJIIIZ();
                InterfaceC1918030zu2 interfaceC1918030zu2LJIILLIIL = HostServiceUtilsKt.LJIILLIIL();
                PoiDetail poiDetail = this.LIZ.LIZ.LIZJ;
                String str19 = null;
                if (poiDetail == null || (poiId = poiDetail.getPoiId()) == null) {
                    poiId = "";
                }
                interfaceC1918030zu2LJIILLIIL.LJJJJ(poiId, 1);
                C160Y c160y = this.LIZ;
                FragmentActivity fragmentActivityLIZ = c160y.LIZ.LIZ();
                if (fragmentActivityLIZ != null) {
                    WeakReference<View> weakReference = c160y.LIZ.LJFF;
                    if (weakReference != null) {
                        view = weakReference.get();
                    } else {
                        view = null;
                    }
                    PoiBundle poiBundle2 = c160y.LIZ.LIZIZ;
                    NoticeExtra noticeExtraLJII = HostServiceUtilsKt.LJJJJJ().LJII();
                    if (noticeExtraLJII == null) {
                        noticeExtraLJII = new C15MM() { // from class: X.15MN
                        };
                    }
                    DuxPopupNotice.Companion companion = DuxPopupNotice.Companion;
                    Intrinsics.checkNotNull(noticeExtraLJII, "null cannot be cast to non-null type com.bytedance.dux.popupNotice.NoticeExtra");
                    DuxPopupNotice.Builder builder = new DuxPopupNotice.Builder(fragmentActivityLIZ, noticeExtraLJII);
                    builder.setYOffset(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 42, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    builder.setParentView(view);
                    GradientDrawable gradientDrawable = new GradientDrawable();
                    gradientDrawable.setCornerRadius(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(fragmentActivityLIZ, R.color.__res_0x7f060221));
                    gradientDrawable.setStroke(1, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(fragmentActivityLIZ, R.color.__res_0x7f060232));
                    builder.setBackground(gradientDrawable);
                    builder.setLeftIconAttrs(AFLambdaS353S0000000_1.get$arr$(41));
                    builder.setLeftTextAttrs(AFLambdaS353S0000000_1.get$arr$(42));
                    builder.setRightIconAttrs(AFLambdaS353S0000000_1.get$arr$(43));
                    builder.setPopViewClickAction(new ALambdaS265S0300000_42(poiBundle2, c160y, fragmentActivityLIZ, 5));
                    builder.build().show();
                    C1909230zfq c1909230zfq2 = new C1909230zfq();
                    c1909230zfq2.LJ("enter_from", "screenshot_tab");
                    if (poiBundle2 != null) {
                        str14 = poiBundle2.poiId;
                    } else {
                        str14 = null;
                    }
                    c1909230zfq2.LJ("poi_id", str14);
                    if (poiBundle2 != null) {
                        str15 = poiBundle2.backendType;
                    } else {
                        str15 = null;
                    }
                    c1909230zfq2.LJ("poi_backend_type", str15);
                    InterfaceC207658167p interfaceC207658167pLJIILL2 = HostServiceUtilsKt.LJIILL();
                    if (poiBundle2 != null) {
                        str16 = poiBundle2.cityCode;
                    } else {
                        str16 = null;
                    }
                    if (interfaceC207658167pLJIILL2.LIZ(str16)) {
                        str17 = ProfileManager.VERSION;
                    } else {
                        str17 = "0";
                    }
                    c1909230zfq2.LJ("poi_device_samecity", str17);
                    if (poiBundle2 != null) {
                        str18 = poiBundle2.enterId;
                    } else {
                        str18 = null;
                    }
                    c1909230zfq2.LJ("poi_enter_id", str18);
                    if (poiBundle2 != null) {
                        str19 = poiBundle2.from;
                    }
                    c1909230zfq2.LJ("poi_enter_page", str19);
                    Map<String, String> map2 = c1909230zfq2.LIZ;
                    Intrinsics.checkNotNullExpressionValue(map2, "newBuilder()\n           …               .builder()");
                    C1015280cPz.LIZJ("show_personal_favourite_info", map2);
                }
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C160Y(C207461160a env) {
        super(env);
        Intrinsics.checkNotNullParameter(env, "env");
        this.LIZJ = R.drawable.__res_0x7f0852ff;
        this.LIZLLL = "收藏地点";
        this.LJ = "favourite_icon";
    }
}
