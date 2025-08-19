package X;

import android.content.res.Resources;
import android.view.View;
import bytekn.foundation.logger.Log;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt;
import com.bytedance.locallife.aweme.groupon.api.NearbyHalfType;
import com.bytedance.locallife.aweme.groupon.struct.ArrowStyleConfigStruct;
import com.bytedance.locallife.aweme.groupon.struct.NearbyOpenSubPageStruct;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0c4s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1002190c4s {
    public static InterfaceC987520bhD LIZ(final NearbyOpenSubPageStruct nearbyOpenSubPageStruct, final NearbyHalfType type) {
        Integer arrowStyle;
        AbstractC1002180c4r abstractC1002180c4r;
        UrlModel targetImgUrl;
        Intrinsics.checkNotNullParameter(type, "type");
        if (nearbyOpenSubPageStruct == null) {
            return new InterfaceC987520bhD() { // from class: X.0c4u
                @Override // X.InterfaceC987520bhD
                public final Float LIZ() {
                    return null;
                }

                @Override // X.InterfaceC987520bhD
                public final Integer LIZIZ() {
                    return null;
                }
            };
        }
        if (nearbyOpenSubPageStruct.getUiStyle() == 0) {
            return new InterfaceC987520bhD() { // from class: X.0c4u
                @Override // X.InterfaceC987520bhD
                public final Float LIZ() {
                    return null;
                }

                @Override // X.InterfaceC987520bhD
                public final Integer LIZIZ() {
                    return null;
                }
            };
        }
        if (nearbyOpenSubPageStruct.getUiStyle() == 1) {
            if (nearbyOpenSubPageStruct.getStyle() == 1) {
                ArrowStyleConfigStruct arrowStyleConfig = nearbyOpenSubPageStruct.getArrowStyleConfig();
                if (arrowStyleConfig != null && (arrowStyle = arrowStyleConfig.getArrowStyle()) != null && arrowStyle.intValue() == 0) {
                    if (type != NearbyHalfType.POI_HALF && type != NearbyHalfType.GOODS_HALF) {
                        abstractC1002180c4r = new AbstractC1002180c4r() { // from class: X.0c4t
                            @Override // X.AbstractC1002180c4r
                            public final int LIZJ() {
                                return DimensUtilKt.LIZIZ(8);
                            }
                        };
                    } else {
                        abstractC1002180c4r = new AbstractC1002180c4r(nearbyOpenSubPageStruct, type) { // from class: X.0c4q
                            public final NearbyOpenSubPageStruct LIZIZ;
                            public final NearbyHalfType LIZJ;

                            @Override // X.AbstractC1002180c4r
                            public final int LIZJ() {
                                NearbyOpenSubPageStruct nearbyOpenSubPageStruct2 = this.LIZIZ;
                                if (nearbyOpenSubPageStruct2 == null || nearbyOpenSubPageStruct2.getUiStyle() != 1 || this.LIZIZ.getStyle() != 1) {
                                    return 0;
                                }
                                return DimensUtilKt.LIZIZ(8);
                            }

                            @Override // X.AbstractC1002180c4r, X.InterfaceC987520bhD
                            public final Float LIZ() throws Resources.NotFoundException {
                                View tabView;
                                int iLIZIZ = C840900Ws1.LIZIZ();
                                int iLIZIZ2 = iLIZIZ - C547560LSt.LIZIZ(0, C0NGV.LIZ());
                                ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
                                if (topTabAbility != null && (tabView = topTabAbility.getTabView("homepage_groupon")) != null) {
                                    int[] iArr = new int[2];
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(tabView, iArr);
                                    int i = iArr[1];
                                    int statusBarHeight = ScreenUtils.getStatusBarHeight();
                                    if (i == 0) {
                                        i = statusBarHeight;
                                    }
                                    int height = tabView.getHeight();
                                    int dimensionPixelSize = AppContextManager.INSTANCE.getApplicationContext().getResources().getDimensionPixelSize(R.dimen.__res_0x7f070748);
                                    if (height == 0) {
                                        height = dimensionPixelSize;
                                    }
                                    int i2 = this.LIZ;
                                    if (i2 > 0) {
                                        i += height / 2;
                                        height = DuxUnitExtensionKt.dp2px(i2) / 2;
                                    }
                                    float f = iLIZIZ;
                                    Float fValueOf = Float.valueOf(1 - (((i + height) + LIZJ()) / f));
                                    float f2 = iLIZIZ2 / f;
                                    float fFloatValue = fValueOf.floatValue() - f2;
                                    NearbyOpenSubPageStruct nearbyOpenSubPageStruct2 = this.LIZIZ;
                                    if (nearbyOpenSubPageStruct2 != null) {
                                        nearbyOpenSubPageStruct2.setHeight(Integer.valueOf((int) Math.floor(fValueOf.floatValue() * f)));
                                    }
                                    Log log = Log.INSTANCE;
                                    String simpleName = C1002170c4q.class.getSimpleName();
                                    Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append(" calculateHeightRationFloat: contentRatio = ");
                                    sb.append(fValueOf);
                                    sb.append("   navRatio: ");
                                    sb.append(f2);
                                    sb.append("  result: ");
                                    sb.append(fFloatValue);
                                    log.d(simpleName, StringBuilderCache.release(sb));
                                    return Float.valueOf(fFloatValue);
                                }
                                return null;
                            }

                            @Override // X.AbstractC1002180c4r, X.InterfaceC987520bhD
                            public final Integer LIZIZ() throws Resources.NotFoundException {
                                View tabView;
                                int iLIZIZ = C840900Ws1.LIZIZ();
                                int iLIZIZ2 = iLIZIZ - C547560LSt.LIZIZ(0, C0NGV.LIZ());
                                ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
                                if (topTabAbility != null && (tabView = topTabAbility.getTabView("homepage_groupon")) != null) {
                                    int[] iArr = new int[2];
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(tabView, iArr);
                                    int i = iArr[1];
                                    int statusBarHeight = ScreenUtils.getStatusBarHeight();
                                    if (i == 0) {
                                        i = statusBarHeight;
                                    }
                                    int height = tabView.getHeight();
                                    int dimensionPixelSize = AppContextManager.INSTANCE.getApplicationContext().getResources().getDimensionPixelSize(R.dimen.__res_0x7f070748);
                                    if (height == 0) {
                                        height = dimensionPixelSize;
                                    }
                                    int i2 = this.LIZ;
                                    if (i2 > 0) {
                                        i += height / 2;
                                        height = DuxUnitExtensionKt.dp2px(i2) / 2;
                                    }
                                    float f = iLIZIZ;
                                    float f2 = 100;
                                    Float fValueOf = Float.valueOf((1 - (((i + height) + LIZJ()) / f)) * f2);
                                    float f3 = (iLIZIZ2 / f) * f2;
                                    int iRoundToInt = MathKt__MathJVMKt.roundToInt(fValueOf.floatValue() - f3);
                                    if (iRoundToInt == 84 && this.LIZJ == NearbyHalfType.GOODS_HALF) {
                                        iRoundToInt = 83;
                                    }
                                    NearbyOpenSubPageStruct nearbyOpenSubPageStruct2 = this.LIZIZ;
                                    if (nearbyOpenSubPageStruct2 != null) {
                                        nearbyOpenSubPageStruct2.setHeight(Integer.valueOf(MathKt__MathJVMKt.roundToInt(((iRoundToInt + f3) * f) / f2)));
                                    }
                                    Log log = Log.INSTANCE;
                                    String simpleName = C1002170c4q.class.getSimpleName();
                                    Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("contentRatio = ");
                                    sb.append(fValueOf);
                                    sb.append("   navRatio: ");
                                    sb.append(f3);
                                    sb.append("  result: ");
                                    sb.append(iRoundToInt);
                                    log.d(simpleName, StringBuilderCache.release(sb));
                                    return Integer.valueOf(iRoundToInt);
                                }
                                return null;
                            }

                            {
                                Intrinsics.checkNotNullParameter(type, "halfType");
                                this.LIZIZ = nearbyOpenSubPageStruct;
                                this.LIZJ = type;
                            }
                        };
                    }
                    ArrowStyleConfigStruct arrowStyleConfig2 = nearbyOpenSubPageStruct.getArrowStyleConfig();
                    if (arrowStyleConfig2 != null && (targetImgUrl = arrowStyleConfig2.getTargetImgUrl()) != null && targetImgUrl.getHeight().intValue() > 0) {
                        Integer height = targetImgUrl.getHeight();
                        Intrinsics.checkNotNullExpressionValue(height, "getHeight(...)");
                        abstractC1002180c4r.LIZ = height.intValue();
                    }
                    return abstractC1002180c4r;
                }
                return new AbstractC1002180c4r() { // from class: X.0c4v
                    @Override // X.AbstractC1002180c4r
                    public final int LIZJ() {
                        return 0;
                    }
                };
            }
            if (type != NearbyHalfType.POI_HALF && type != NearbyHalfType.GOODS_HALF) {
                return new AbstractC1002180c4r() { // from class: X.0c4v
                    @Override // X.AbstractC1002180c4r
                    public final int LIZJ() {
                        return 0;
                    }
                };
            }
            return new AbstractC1002180c4r(nearbyOpenSubPageStruct, type) { // from class: X.0c4q
                public final NearbyOpenSubPageStruct LIZIZ;
                public final NearbyHalfType LIZJ;

                @Override // X.AbstractC1002180c4r
                public final int LIZJ() {
                    NearbyOpenSubPageStruct nearbyOpenSubPageStruct2 = this.LIZIZ;
                    if (nearbyOpenSubPageStruct2 == null || nearbyOpenSubPageStruct2.getUiStyle() != 1 || this.LIZIZ.getStyle() != 1) {
                        return 0;
                    }
                    return DimensUtilKt.LIZIZ(8);
                }

                @Override // X.AbstractC1002180c4r, X.InterfaceC987520bhD
                public final Float LIZ() throws Resources.NotFoundException {
                    View tabView;
                    int iLIZIZ = C840900Ws1.LIZIZ();
                    int iLIZIZ2 = iLIZIZ - C547560LSt.LIZIZ(0, C0NGV.LIZ());
                    ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
                    if (topTabAbility != null && (tabView = topTabAbility.getTabView("homepage_groupon")) != null) {
                        int[] iArr = new int[2];
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(tabView, iArr);
                        int i = iArr[1];
                        int statusBarHeight = ScreenUtils.getStatusBarHeight();
                        if (i == 0) {
                            i = statusBarHeight;
                        }
                        int height2 = tabView.getHeight();
                        int dimensionPixelSize = AppContextManager.INSTANCE.getApplicationContext().getResources().getDimensionPixelSize(R.dimen.__res_0x7f070748);
                        if (height2 == 0) {
                            height2 = dimensionPixelSize;
                        }
                        int i2 = this.LIZ;
                        if (i2 > 0) {
                            i += height2 / 2;
                            height2 = DuxUnitExtensionKt.dp2px(i2) / 2;
                        }
                        float f = iLIZIZ;
                        Float fValueOf = Float.valueOf(1 - (((i + height2) + LIZJ()) / f));
                        float f2 = iLIZIZ2 / f;
                        float fFloatValue = fValueOf.floatValue() - f2;
                        NearbyOpenSubPageStruct nearbyOpenSubPageStruct2 = this.LIZIZ;
                        if (nearbyOpenSubPageStruct2 != null) {
                            nearbyOpenSubPageStruct2.setHeight(Integer.valueOf((int) Math.floor(fValueOf.floatValue() * f)));
                        }
                        Log log = Log.INSTANCE;
                        String simpleName = C1002170c4q.class.getSimpleName();
                        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(" calculateHeightRationFloat: contentRatio = ");
                        sb.append(fValueOf);
                        sb.append("   navRatio: ");
                        sb.append(f2);
                        sb.append("  result: ");
                        sb.append(fFloatValue);
                        log.d(simpleName, StringBuilderCache.release(sb));
                        return Float.valueOf(fFloatValue);
                    }
                    return null;
                }

                @Override // X.AbstractC1002180c4r, X.InterfaceC987520bhD
                public final Integer LIZIZ() throws Resources.NotFoundException {
                    View tabView;
                    int iLIZIZ = C840900Ws1.LIZIZ();
                    int iLIZIZ2 = iLIZIZ - C547560LSt.LIZIZ(0, C0NGV.LIZ());
                    ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
                    if (topTabAbility != null && (tabView = topTabAbility.getTabView("homepage_groupon")) != null) {
                        int[] iArr = new int[2];
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(tabView, iArr);
                        int i = iArr[1];
                        int statusBarHeight = ScreenUtils.getStatusBarHeight();
                        if (i == 0) {
                            i = statusBarHeight;
                        }
                        int height2 = tabView.getHeight();
                        int dimensionPixelSize = AppContextManager.INSTANCE.getApplicationContext().getResources().getDimensionPixelSize(R.dimen.__res_0x7f070748);
                        if (height2 == 0) {
                            height2 = dimensionPixelSize;
                        }
                        int i2 = this.LIZ;
                        if (i2 > 0) {
                            i += height2 / 2;
                            height2 = DuxUnitExtensionKt.dp2px(i2) / 2;
                        }
                        float f = iLIZIZ;
                        float f2 = 100;
                        Float fValueOf = Float.valueOf((1 - (((i + height2) + LIZJ()) / f)) * f2);
                        float f3 = (iLIZIZ2 / f) * f2;
                        int iRoundToInt = MathKt__MathJVMKt.roundToInt(fValueOf.floatValue() - f3);
                        if (iRoundToInt == 84 && this.LIZJ == NearbyHalfType.GOODS_HALF) {
                            iRoundToInt = 83;
                        }
                        NearbyOpenSubPageStruct nearbyOpenSubPageStruct2 = this.LIZIZ;
                        if (nearbyOpenSubPageStruct2 != null) {
                            nearbyOpenSubPageStruct2.setHeight(Integer.valueOf(MathKt__MathJVMKt.roundToInt(((iRoundToInt + f3) * f) / f2)));
                        }
                        Log log = Log.INSTANCE;
                        String simpleName = C1002170c4q.class.getSimpleName();
                        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("contentRatio = ");
                        sb.append(fValueOf);
                        sb.append("   navRatio: ");
                        sb.append(f3);
                        sb.append("  result: ");
                        sb.append(iRoundToInt);
                        log.d(simpleName, StringBuilderCache.release(sb));
                        return Integer.valueOf(iRoundToInt);
                    }
                    return null;
                }

                {
                    Intrinsics.checkNotNullParameter(type, "halfType");
                    this.LIZIZ = nearbyOpenSubPageStruct;
                    this.LIZJ = type;
                }
            };
        }
        return new InterfaceC987520bhD() { // from class: X.0c4u
            @Override // X.InterfaceC987520bhD
            public final Float LIZ() {
                return null;
            }

            @Override // X.InterfaceC987520bhD
            public final Integer LIZIZ() {
                return null;
            }
        };
    }
}
