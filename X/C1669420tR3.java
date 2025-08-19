package X;

import android.content.Context;
import android.content.res.Resources;
import android.os.Looper;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.ab.AdLongPressClearScreenBrandExp;
import com.ss.android.ugc.aweme.ad.ab.AdLongPressClearScreenExp;
import com.ss.android.ugc.aweme.ad.ab.AdLongPressSpeedControlBrandExp;
import com.ss.android.ugc.aweme.ad.ab.AdLongPressSpeedControlExp;
import com.ss.android.ugc.aweme.api.IHomepageService;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdUtilsKt;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.control.speed.experiment.LongPressFastSpeedToastStyle;
import com.ss.android.ugc.aweme.control.speed.experiment.PinchLongPressHotAreaOptAB;
import com.ss.android.ugc.aweme.control.speed.module.FeedLongPressFastSpeedModule;
import com.ss.android.ugc.aweme.control.speed.util.LongPressSpeedSupportType;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import com.ss.android.ugc.aweme.familiar.feed.speed.LongPressFastSpeedLockOrientation;
import com.ss.android.ugc.aweme.familiar.feed.speed.LongPressFastSpeedModeSource;
import com.ss.android.ugc.aweme.familiar.feed.speed.LongPressFastSpeedTipsStyle;
import com.ss.android.ugc.aweme.feed.long_press.play_control_modal.ab.LongPressPlayControlModalExp;
import com.ss.android.ugc.aweme.feed.long_press.play_control_modal.ab.LongPressPlayControlModalFastSpeedExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeAdData;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.pad_api.experiment.PadLongPressSpeedExperiment;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.service.HomepageCommonService;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import com.ss.android.ugc.tools.utils.UIUtils;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tR3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1669420tR3 implements InterfaceC1669460tR7 {
    public static final C1669420tR3 LIZ = new C1669420tR3();

    @Override // X.InterfaceC1669460tR7
    public final void LJFF() {
    }

    @Override // X.InterfaceC1669460tR7
    public final void LJII() {
    }

    @Override // X.InterfaceC1669460tR7
    public final void LJIILL() {
    }

    @Override // X.InterfaceC1669460tR7
    public final boolean LIZ() {
        boolean z = C1669350tQw.LIZ;
        return C1669350tQw.LIZ;
    }

    @Override // X.InterfaceC1669460tR7
    public final LongPressFastSpeedLockOrientation LJIIL() {
        if (LongPressPlayControlModalExp.LIZ("") && ((Boolean) LongPressPlayControlModalFastSpeedExp.LIZ.getValue()).booleanValue()) {
            return LongPressFastSpeedLockOrientation.SWIPE_UP;
        }
        return LongPressFastSpeedLockOrientation.SWIPE_DOWN;
    }

    @Override // X.InterfaceC1669460tR7
    public final LongPressFastSpeedTipsStyle LJIJJLI() {
        Lazy lazy = LongPressFastSpeedToastStyle.LIZ;
        if (((Boolean) LongPressFastSpeedToastStyle.LIZ.getValue()).booleanValue()) {
            return LongPressFastSpeedTipsStyle.TOP;
        }
        return LongPressFastSpeedTipsStyle.BOTTOM;
    }

    @Override // X.InterfaceC1669460tR7
    public final void LJIILLIIL(String str) {
        C1658240t91.LIZ = str;
    }

    @Override // X.InterfaceC1669460tR7
    public final FeedLongPressFastSpeedModule LJIJ(View view) {
        return new FeedLongPressFastSpeedModule(view);
    }

    @Override // X.InterfaceC1669460tR7
    public final boolean LJIILJJIL(VideoItemParams videoItemParams) {
        Aweme aweme;
        if (!(videoItemParams instanceof VideoItemParams) || (aweme = videoItemParams.getAweme()) == null || !videoItemParams.LJJJLL() || !C21629519e6.LJJLI(aweme) || !aweme.isStory()) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1669460tR7
    public final C1656370t60 LJ(FragmentActivity fragmentActivity, String str) {
        return C1072590duQ.LIZ(fragmentActivity, str);
    }

    @Override // X.InterfaceC1669460tR7
    public final String LJIIJ(Aweme aweme, String str) {
        return C1659840tBb.LIZ(aweme, str);
    }

    @Override // X.InterfaceC1669460tR7
    public final boolean LIZLLL(Aweme aweme, String str) {
        if (LongPressSpeedSupportType.LIZ(aweme, str) != LongPressSpeedSupportType.Type.NOT_SUPPORT) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1669460tR7
    public final String LJIIIZ(Aweme aweme, String str) {
        return LongPressSpeedSupportType.LIZ(aweme, str).toString();
    }

    @Override // X.InterfaceC1669460tR7
    public final void LJIJI(LongPressFastSpeedModeSource source, boolean z) {
        Intrinsics.checkNotNullParameter(source, "source");
        boolean z2 = C1669350tQw.LIZ;
        C1669350tQw.LIZIZ = source;
        C1669350tQw.LIZ = z;
    }

    @Override // X.InterfaceC1669460tR7
    public final boolean LJIIIIZZ(Context context, String str) {
        boolean z;
        Aweme awemeBB;
        float f = C1669430tR4.LIZ;
        IPinchViewModel iPinchViewModelLIZ = C1072620duT.LIZ(ObjectExtKt.tryAsFragmentActivity(context), str);
        if (iPinchViewModelLIZ != null && iPinchViewModelLIZ.Eg1()) {
            z = true;
        } else {
            z = false;
        }
        if (PinchLongPressHotAreaOptAB.LIZ() && z && iPinchViewModelLIZ != null && (awemeBB = iPinchViewModelLIZ.bB()) != null && !C21629519e6.LJJJIL(awemeBB) && !C21629519e6.LJIJI(awemeBB)) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1669460tR7
    public final boolean LIZJ(Aweme aweme, String str) {
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeRawAd awemeRawAdLIZIZ2;
        if (C1975207hj.LIZ(aweme)) {
            if (!CommonAdDataBaseUtils.LJJJ(aweme)) {
                if ((((Boolean) AdLongPressClearScreenExp.LIZ.getValue()).booleanValue() && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ2.isHardAd() && !CommonAdUtilsKt.LJIIJ(aweme) && !C193I.LJIIJJI(str)) || (((Boolean) AdLongPressClearScreenBrandExp.LIZ.getValue()).booleanValue() && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ.isHardAd() && CommonAdUtilsKt.LJIIJ(aweme) && !CommonAdUtilsKt.LIZIZ(aweme) && !C193I.LJIIJJI(str))) {
                    return false;
                }
                AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme);
                if (awemeRawAdLIZIZ3 != null && awemeRawAdLIZIZ3.isHardAd() && !CommonAdDataBaseUtils.LJI(aweme)) {
                    return true;
                }
                Boolean boolLJIILL = CommonAdUtilsKt.LJIILL(aweme);
                if (boolLJIILL == null || boolLJIILL.booleanValue()) {
                    return false;
                }
                return true;
            }
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1669460tR7
    public final boolean LJIILIIL(Aweme aweme, String str) {
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeRawAd awemeRawAdLIZIZ2;
        if (C1975207hj.LIZ(aweme)) {
            if (!CommonAdDataBaseUtils.LJJJ(aweme)) {
                if (!CommonAdDataBaseUtils.LJI(aweme)) {
                    Boolean boolLJIILL = CommonAdUtilsKt.LJIILL(aweme);
                    if (boolLJIILL != null) {
                        if (!boolLJIILL.booleanValue()) {
                            return true;
                        }
                    } else {
                        if (CommonAdDataBaseUtils.LJJJJLI(aweme) && !C193I.LJIIJJI(str)) {
                            return false;
                        }
                        if (!SettingsManager.getInstance().getBooleanValue("use_system_origin_for_dou_plus_speed_control", true) && !C193I.LJIIJJI(str)) {
                            if (aweme != null) {
                                AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme);
                                if (awemeRawAdLIZIZ3 != null && awemeRawAdLIZIZ3.getDouPlusType() == 2) {
                                    return false;
                                }
                                AwemeRawAd awemeRawAdLIZIZ4 = AwemeRawAdExtensions.LIZIZ(aweme);
                                if (awemeRawAdLIZIZ4 != null && awemeRawAdLIZIZ4.getDouPlusType() == 1) {
                                    return false;
                                }
                            }
                        } else if (CommonAdDataBaseUtils.LJJJJL(aweme)) {
                            return false;
                        }
                        if (((Boolean) AdLongPressSpeedControlExp.LIZ.getValue()).booleanValue() && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ2.isHardAd() && !CommonAdUtilsKt.LJIIJ(aweme) && !C193I.LJIIJJI(str)) {
                            return false;
                        }
                        if (((Boolean) AdLongPressSpeedControlBrandExp.LIZ.getValue()).booleanValue() && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ.isHardAd() && CommonAdUtilsKt.LJIIJ(aweme) && !CommonAdUtilsKt.LIZIZ(aweme) && !C193I.LJIIJJI(str)) {
                            return false;
                        }
                        return true;
                    }
                }
            } else {
                return true;
            }
        }
        return false;
    }

    @Override // X.InterfaceC1669460tR7
    public final boolean LJIIJJI(Aweme aweme, Aweme aweme2, String str) {
        return C2049707tk.LIZ(aweme);
    }

    @Override // X.InterfaceC1669460tR7
    public final CharSequence LJIIZILJ(Context context, Aweme aweme, boolean z) throws Resources.NotFoundException {
        String string;
        Intrinsics.checkNotNullParameter(context, "context");
        if (C21629519e6.LJJJJZI(aweme)) {
            String string2 = context.getResources().getString(R.string.__res_0x7f112e0f);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            return string2;
        }
        if (C21629519e6.LJJJLIIL(aweme) && !C21629519e6.LJJLIIIJ(aweme)) {
            String string3 = context.getResources().getString(R.string.__res_0x7f112e9f);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            return string3;
        }
        if (C21629519e6.LJIJI(aweme)) {
            string = context.getResources().getString(R.string.__res_0x7f112cd5);
        } else if (z || C21629519e6.LJJIJL(aweme)) {
            string = context.getResources().getString(R.string.__res_0x7f112dab);
        } else if (C21629519e6.LJJJIL(aweme)) {
            if (!PhotosService.LIZIZ.LJJJ().isSlides(aweme) && !C21629519e6.LJJLIIIJ(aweme)) {
                string = context.getResources().getString(R.string.__res_0x7f112eaf);
            } else {
                string = context.getResources().getString(R.string.__res_0x7f112cd5);
            }
        } else {
            string = context.getResources().getString(R.string.__res_0x7f112ee1);
        }
        Intrinsics.checkNotNull(string);
        String string4 = context.getResources().getString(R.string.__res_0x7f112e11, string);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        return string4;
    }

    @Override // X.InterfaceC1669460tR7
    public final void LIZIZ(FragmentActivity fragmentActivity, String str, LifecycleOwner lifecycleOwner, Observer<Pair<String, Boolean>> observer) {
        MutableLiveData<Pair<String, Boolean>> mutableLiveData;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        C1656370t60 c1656370t60LIZ = C1072590duQ.LIZ(fragmentActivity, str);
        if (c1656370t60LIZ != null && (mutableLiveData = c1656370t60LIZ.e) != null) {
            mutableLiveData.observe(lifecycleOwner, observer);
        }
    }

    @Override // X.InterfaceC1669460tR7
    public final void LJI(FragmentActivity fragmentActivity, String str, C781220Udx c781220Udx, C781220Udx c781220Udx2) {
        MutableLiveData<Pair<C781220Udx, C781220Udx>> mutableLiveData;
        MutableLiveData<Pair<C781220Udx, C781220Udx>> mutableLiveData2;
        if (!Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            C1656370t60 c1656370t60LIZ = C1072590duQ.LIZ(fragmentActivity, str);
            if (c1656370t60LIZ != null && (mutableLiveData2 = c1656370t60LIZ.d) != null) {
                mutableLiveData2.postValue(TuplesKt.to(c781220Udx, c781220Udx2));
                return;
            }
            return;
        }
        C1656370t60 c1656370t60LIZ2 = C1072590duQ.LIZ(fragmentActivity, str);
        if (c1656370t60LIZ2 == null || (mutableLiveData = c1656370t60LIZ2.d) == null) {
            return;
        }
        mutableLiveData.setValue(TuplesKt.to(c781220Udx, c781220Udx2));
    }

    @Override // X.InterfaceC1669460tR7
    public final boolean LJIJJ(Aweme aweme, Context context, float f, float f2, String str, String str2, boolean z) {
        boolean z2;
        boolean z3;
        float fDip2Px;
        float f3;
        float f4;
        float fDip2Px2;
        Aweme awemeBB;
        float fDip2Px3;
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeAdData awemeAdData;
        String aid;
        float f5 = C1669430tR4.LIZ;
        if (context != null) {
            Map<String, Float> map = CommonAdUtilsKt.LIZ;
            if (CommonAdDataBaseUtils.LJI(aweme) && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (awemeAdData = awemeRawAdLIZIZ.adData) != null && awemeAdData.getDisableSpeedUpLeft()) {
                C1240980iI1 c1240980iI1 = C1240980iI1.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("disableAdSpeedUpLeft, ");
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                sb.append(aid);
                c1240980iI1.i("supportLongPress", StringBuilderCache.release(sb));
                return false;
            }
            if (!z) {
                if (C1669430tR4.LIZJ == 0) {
                    C1669430tR4.LIZJ = ScreenUtils.getNavigationBarHeight(context);
                }
                if (PadLongPressSpeedExperiment.LIZ().LIZLLL()) {
                    IHomepageService iHomepageServiceLJII = HomepageCommonService.LJII();
                    if (iHomepageServiceLJII != null) {
                        fDip2Px3 = iHomepageServiceLJII.LIZIZ();
                    } else {
                        int i = C14HE.LJIIL;
                        C920003bv.LIZ.getClass();
                        fDip2Px3 = UIUtils.dip2Px(C14HE.LJIIJ(context));
                    }
                    float screenHeight = (ScreenUtils.getScreenHeight(context) - C1669430tR4.LIZJ) - fDip2Px3;
                    if (screenHeight <= 0.0f || screenHeight <= f2) {
                        return false;
                    }
                    return true;
                }
                IPinchViewModel iPinchViewModelLIZ = C1072620duT.LIZ(ObjectExtKt.tryAsFragmentActivity(context), str);
                boolean zLIZJ = C1669430tR4.LIZJ();
                int iLIZIZ = C1669430tR4.LIZIZ(context);
                int screenHeight2 = ScreenUtils.getScreenHeight(context) - C1669430tR4.LIZJ;
                if (PadCommonServiceImpl.LIZJ().isPad() && context.getResources().getConfiguration().orientation == 2) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2 ? screenHeight2 > iLIZIZ : iLIZIZ > screenHeight2) {
                    C1240980iI1 c1240980iI12 = C1240980iI1.LIZIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("need correct screen size: ");
                    sb2.append(z2);
                    sb2.append(", ");
                    sb2.append(iLIZIZ);
                    sb2.append(", ");
                    sb2.append(screenHeight2);
                    c1240980iI12.i("touchAreaControl", StringBuilderCache.release(sb2));
                    ScreenUtils.clearScreenCache();
                    iLIZIZ = C1669430tR4.LIZIZ(context);
                    screenHeight2 = ScreenUtils.getScreenHeight(context) - C1669430tR4.LIZJ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("after correct screen size: ");
                    sb3.append(iLIZIZ);
                    sb3.append(", ");
                    sb3.append(screenHeight2);
                    c1240980iI12.i("touchAreaControl", StringBuilderCache.release(sb3));
                }
                if (iPinchViewModelLIZ != null && iPinchViewModelLIZ.Eg1()) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                float fDip2Px4 = 150.0f;
                if (zLIZJ) {
                    fDip2Px = 150.0f;
                    f4 = iLIZIZ;
                } else {
                    float f6 = C1669430tR4.LIZIZ;
                    if (f6 > 0.0f) {
                        if (iLIZIZ <= 320) {
                            fDip2Px = C1669430tR4.LIZ(0.69f, context);
                        } else {
                            fDip2Px = C1669430tR4.LIZ(f6, context);
                        }
                    } else {
                        float f7 = C1669430tR4.LIZ;
                        if (f7 > 0.0f) {
                            if (iLIZIZ <= 320) {
                                fDip2Px = UIUtils.dip2Px(44.0f);
                            } else {
                                fDip2Px = UIUtils.dip2Px(f7);
                            }
                        } else {
                            fDip2Px = iLIZIZ * 0.12f;
                        }
                    }
                    float f8 = C1669430tR4.LIZIZ;
                    if (f8 > 0.0f) {
                        if (iLIZIZ <= 320) {
                            f4 = iLIZIZ;
                            fDip2Px4 = C1669430tR4.LIZ(0.69f, context);
                        } else {
                            f4 = iLIZIZ;
                            fDip2Px4 = C1669430tR4.LIZ(f8, context);
                        }
                    } else {
                        float f9 = C1669430tR4.LIZ;
                        if (f9 > 0.0f) {
                            if (iLIZIZ <= 320) {
                                f4 = iLIZIZ;
                                fDip2Px4 = UIUtils.dip2Px(44.0f);
                            } else {
                                f4 = iLIZIZ;
                                fDip2Px4 = UIUtils.dip2Px(f9);
                            }
                        } else {
                            f3 = iLIZIZ * 0.88f;
                            if (PinchLongPressHotAreaOptAB.LIZ() && z3 && iPinchViewModelLIZ != null && (awemeBB = iPinchViewModelLIZ.bB()) != null && !C21629519e6.LJJJIL(awemeBB) && !C21629519e6.LJIJI(awemeBB)) {
                                fDip2Px = iLIZIZ;
                                f3 = 0.0f;
                            }
                            int i2 = C14HE.LJIIL;
                            C920003bv.LIZ.getClass();
                            fDip2Px2 = screenHeight2 - UIUtils.dip2Px(C14HE.LJIIJ(context));
                            if (fDip2Px <= 0.0f && fDip2Px2 > 0.0f && fDip2Px2 > f2 && (f < fDip2Px || f > f3)) {
                                return true;
                            }
                            C1240980iI1 c1240980iI13 = C1240980iI1.LIZIZ;
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append('(');
                            sb4.append(fDip2Px);
                            sb4.append(", ");
                            sb4.append(f3);
                            sb4.append("), ");
                            sb4.append(fDip2Px2);
                            sb4.append(", ");
                            sb4.append(f);
                            sb4.append(", ");
                            sb4.append(f2);
                            sb4.append(", ");
                            sb4.append(iLIZIZ);
                            c1240980iI13.i("touchAreaControl", StringBuilderCache.release(sb4));
                            return false;
                        }
                    }
                }
                f3 = f4 - fDip2Px4;
                if (PinchLongPressHotAreaOptAB.LIZ()) {
                    fDip2Px = iLIZIZ;
                    f3 = 0.0f;
                }
                int i22 = C14HE.LJIIL;
                C920003bv.LIZ.getClass();
                fDip2Px2 = screenHeight2 - UIUtils.dip2Px(C14HE.LJIIJ(context));
                if (fDip2Px <= 0.0f) {
                }
                C1240980iI1 c1240980iI132 = C1240980iI1.LIZIZ;
                StringBuilder sb42 = StringBuilderCache.get();
                sb42.append('(');
                sb42.append(fDip2Px);
                sb42.append(", ");
                sb42.append(f3);
                sb42.append("), ");
                sb42.append(fDip2Px2);
                sb42.append(", ");
                sb42.append(f);
                sb42.append(", ");
                sb42.append(f2);
                sb42.append(", ");
                sb42.append(iLIZIZ);
                c1240980iI132.i("touchAreaControl", StringBuilderCache.release(sb42));
                return false;
            }
            return true;
        }
        return false;
    }
}
