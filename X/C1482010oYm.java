package X;

import android.net.Uri;
import android.os.Parcelable;
import com.bytedance.android.live.schema.convert.PopupGraType;
import com.bytedance.android.live.schema.vo.BaseHybridParamVo;
import com.bytedance.android.live.schema.vo.LynxHybridParamVo;
import com.bytedance.android.live.schema.vo.PopupHybridParamVo;
import com.bytedance.android.live.schema.vo.WebHybridParamVo;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oYm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1482010oYm {
    /* JADX WARN: Type inference failed for: r0v39, types: [X.0oYl] */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.0oYo] */
    /* JADX WARN: Type inference failed for: r0v72, types: [X.0oYn] */
    /* JADX WARN: Type inference failed for: r12v4, types: [X.0oYl] */
    @JvmStatic
    public static final Parcelable LIZ(C1482040oYp c1482040oYp, C1481750oYM hybridParams, boolean z) {
        Parcelable parcelableLIZ;
        String string;
        Parcelable parcelable;
        Parcelable parcelableLIZ2;
        String string2;
        Parcelable parcelableLIZ3;
        BaseHybridParamVo.HybridType hybridType;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        boolean z10;
        Intrinsics.checkNotNullParameter(hybridParams, "hybridParams");
        int i = C0UN3.LIZ[hybridParams.LIZ.ordinal()];
        String str = "";
        String string3 = null;
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    int i2 = C0UN3.LIZIZ[hybridParams.LIZIZ.ordinal()];
                    if (i2 != 1) {
                        if (i2 == 2) {
                            Intrinsics.checkNotNullParameter(hybridParams.LIZJ, "popType");
                            C18D2 c18d2 = c1482040oYp.LIZLLL;
                            if (c18d2 == null) {
                                c18d2 = new C18D2(c1482040oYp.LIZ, c1482040oYp.LIZIZ, c1482040oYp.LIZJ);
                            }
                            if (((Number) c18d2.LIZ(0, "use_host")).intValue() == 1) {
                                hybridType = BaseHybridParamVo.HybridType.HOST_H5;
                            } else {
                                hybridType = BaseHybridParamVo.HybridType.H5;
                            }
                            int iIntValue = ((Number) c18d2.LIZ(8, "radius")).intValue();
                            int iIntValue2 = ((Number) c18d2.LIZ(-1, "horizontal_radius")).intValue();
                            int iIntValue3 = ((Number) c18d2.LIZ(400, "height")).intValue();
                            int iIntValue4 = ((Number) c18d2.LIZ(300, "width")).intValue();
                            int iIntValue5 = ((Number) c18d2.LIZ(0, "margin")).intValue();
                            int iIntValue6 = ((Number) c18d2.LIZ(0, "height_percent")).intValue();
                            int iIntValue7 = ((Number) c18d2.LIZ(0, "width_percent")).intValue();
                            int iIntValue8 = ((Number) c18d2.LIZ(0, "horizontal_height")).intValue();
                            int iIntValue9 = ((Number) c18d2.LIZ(0, "horizontal_width")).intValue();
                            int iIntValue10 = ((Number) c18d2.LIZ(0, "horizontal_height_percent")).intValue();
                            int iIntValue11 = ((Number) c18d2.LIZ(0, "horizontal_width_percent")).intValue();
                            float fFloatValue = ((Number) c18d2.LIZ(Float.valueOf(0.0f), "mask_alpha")).floatValue();
                            int iIntValue12 = ((Number) c18d2.LIZ(0, "close_type")).intValue();
                            if (((Number) c18d2.LIZ(0, "show_dim")).intValue() == 1) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (((Number) c18d2.LIZ(0, "mask_click_disable")).intValue() == 0) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            if (((Number) c18d2.LIZ(1, "open_animate")).intValue() == 1) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            if (((Number) c18d2.LIZ(0, "landscape_custom_gravity")).intValue() == 1) {
                                z5 = true;
                            } else {
                                z5 = false;
                            }
                            if (((Number) c18d2.LIZ(0, "landscape_custom_height")).intValue() == 1) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            int iIntValue13 = ((Number) c18d2.LIZ(-1, "rate_height")).intValue();
                            String str2 = (String) c18d2.LIZ("", "up_status_bar_bg_color");
                            if (((Number) c18d2.LIZ(0, "landscape_custom_width")).intValue() == 1) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            if (((Number) c18d2.LIZ(0, "up_full_screen")).intValue() == 1) {
                                z8 = true;
                            } else {
                                z8 = false;
                            }
                            int iIntValue14 = ((Number) c18d2.LIZ(-1, "up_offset_height")).intValue();
                            int iIntValue15 = ((Number) c18d2.LIZ(70, "up_height_percent")).intValue();
                            int iIntValue16 = ((Number) c18d2.LIZ(0, "close_icon_position")).intValue();
                            if (((Number) c18d2.LIZ(1, "window_floating")).intValue() == 1) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            String str3 = (String) c18d2.LIZ("bottom", "show_animation_type");
                            if (((Number) c18d2.LIZ(0, "auto_show_nav_bar")).intValue() == 1) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            BaseHybridParamVo baseHybridParamVoLIZ = C1481740oYL.LIZ(c1482040oYp.LIZ, c1482040oYp.LIZIZ, null, c18d2);
                            if (baseHybridParamVoLIZ != null) {
                                Intrinsics.checkNotNullParameter(hybridType, "<set-?>");
                                baseHybridParamVoLIZ.b = hybridType;
                                baseHybridParamVoLIZ.r = true;
                            }
                            PopupHybridParamVo popupHybridParamVo = new PopupHybridParamVo(iIntValue4, iIntValue3, iIntValue9, iIntValue8, iIntValue10, iIntValue11, iIntValue5, iIntValue, iIntValue2, 0, 0, 0, 0, 17, false, z6, z7, z5, z2, 0, z2, z3, iIntValue6, iIntValue7, iIntValue13, z8, iIntValue14, iIntValue15, 0, null, str2, null, "", z4, z9, false, fFloatValue, iIntValue12, "right".equals(Integer.valueOf(iIntValue16)), iIntValue16, null, baseHybridParamVoLIZ, z10, str3);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("CommonParamsParse->getWebPopVo: ");
                            sb.append(popupHybridParamVo);
                            String strRelease = StringBuilderCache.release(sb);
                            if (strRelease != null) {
                                str = strRelease;
                            }
                            C937270aOA.LIZLLL("tag_hybrid_parse", str);
                            parcelableLIZ3 = popupHybridParamVo;
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                    } else {
                        parcelableLIZ3 = new Object() { // from class: X.0oYn
                            public final Parcelable LIZ(C1482040oYp c1482040oYp2, boolean z11) {
                                boolean z12;
                                boolean z13;
                                boolean z14;
                                boolean z15;
                                boolean z16;
                                boolean z17;
                                boolean z18;
                                boolean z19;
                                boolean z20;
                                boolean z21;
                                boolean z22;
                                boolean z23;
                                String string4;
                                C18D2 c18d22 = c1482040oYp2.LIZLLL;
                                if (c18d22 == null) {
                                    c18d22 = new C18D2(c1482040oYp2.LIZ, c1482040oYp2.LIZIZ, c1482040oYp2.LIZJ);
                                }
                                String str4 = c1482040oYp2.LIZ;
                                String str5 = "";
                                if (str4 == null) {
                                    str4 = (String) c18d22.LIZ("", "url");
                                }
                                String str6 = (String) c18d22.LIZ("", "status_bar_color");
                                String str7 = (String) c18d22.LIZ("", "inject_json_url");
                                String str8 = (String) c18d22.LIZ("", "status_bar_bg_color");
                                boolean z24 = false;
                                int iIntValue17 = ((Number) c18d22.LIZ(0, "request_code")).intValue();
                                Object objLIZ = c18d22.LIZ("", "enter_from");
                                Object objLIZ2 = c18d22.LIZ("", "is_out_url");
                                String str9 = (String) c18d22.LIZ("", "is_out_scene");
                                int iIntValue18 = ((Number) c18d22.LIZ(-1, "bundle_web_view_background_color")).intValue();
                                String str10 = (String) c18d22.LIZ("", "web_bg_color");
                                String str11 = (String) c18d22.LIZ("", "pull_down_indicator_color");
                                int iIntValue19 = ((Number) c18d22.LIZ(0, "pull_down_height")).intValue();
                                boolean zBooleanValue = ((Boolean) c18d22.LIZ(Boolean.FALSE, "is_fullScreen")).booleanValue();
                                String str12 = (String) c18d22.LIZ("", MiPushMessage.KEY_TITLE);
                                if (((Number) c18d22.LIZ(0, "pull_down_indicator_not_show")).intValue() == 1) {
                                    z12 = true;
                                } else {
                                    z12 = false;
                                }
                                if (((Number) c18d22.LIZ(1, "hide_loading")).intValue() == 1) {
                                    z13 = true;
                                } else {
                                    z13 = false;
                                }
                                if (((Number) c18d22.LIZ(0, "show_close")).intValue() == 1) {
                                    z14 = true;
                                } else {
                                    z14 = false;
                                }
                                if (((Number) c18d22.LIZ(0, "hide_system_video_poster")).intValue() == 1) {
                                    z15 = true;
                                } else {
                                    z15 = false;
                                }
                                if (((Number) c18d22.LIZ(0, "hide_status_bar")).intValue() == 1) {
                                    z16 = true;
                                } else {
                                    z16 = false;
                                }
                                if (((Number) c18d22.LIZ(0, "hide_nav_bar")).intValue() == 1) {
                                    z17 = true;
                                } else {
                                    z17 = false;
                                }
                                if (((Number) c18d22.LIZ(0, "enable_share")).intValue() == 1) {
                                    z18 = true;
                                } else {
                                    z18 = false;
                                }
                                if (((Number) c18d22.LIZ(0, "show_back")).intValue() == 1) {
                                    z19 = true;
                                } else {
                                    z19 = false;
                                }
                                if (((Number) c18d22.LIZ(0, "trans_status_bar")).intValue() == 1) {
                                    z20 = true;
                                } else {
                                    z20 = false;
                                }
                                if (((Number) c18d22.LIZ(0, "pull_down_close")).intValue() == 1) {
                                    z21 = true;
                                } else {
                                    z21 = false;
                                }
                                if (((Number) c18d22.LIZ(0, "forbid_right_back")).intValue() == 1) {
                                    z22 = true;
                                } else {
                                    z22 = false;
                                }
                                if (((Number) c18d22.LIZ(0, "support_exchange_theme")).intValue() == 1) {
                                    z23 = true;
                                } else {
                                    z23 = false;
                                }
                                Uri uri = c1482040oYp2.LIZIZ;
                                if (uri != null && (string4 = uri.toString()) != null) {
                                    str5 = string4;
                                }
                                if (Intrinsics.areEqual("is_from_out_scene", objLIZ2) || Intrinsics.areEqual("deeplink", objLIZ)) {
                                    z24 = true;
                                }
                                return new BaseHybridParamVo(z16, BaseHybridParamVo.HybridType.H5, null, "", z21, iIntValue19, z12, str11, z15, z14, z19, z18, z22, null, false, z17, "", false, false, zBooleanValue, z20, str6, str8, Boolean.valueOf(z24), str9, str12, iIntValue18, str10, z13, iIntValue17, z23, str7, str4, str5);
                            }
                        }.LIZ(c1482040oYp, false);
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("HybridParamsFactory->getCommonParams: ");
                    sb2.append(parcelableLIZ3.toString());
                    C937270aOA.LIZLLL("tag_hybrid_parse", StringBuilderCache.release(sb2));
                    parcelable = parcelableLIZ3;
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                int i3 = C0UN3.LIZIZ[hybridParams.LIZIZ.ordinal()];
                if (i3 != 1) {
                    if (i3 == 2) {
                        ?? r12 = new Object() { // from class: X.0oYl
                            public final Parcelable LIZ(C1482040oYp c1482040oYp2, boolean z11) {
                                BaseHybridParamVo baseHybridParamVoLIZ2;
                                boolean z12;
                                boolean z13;
                                boolean z14;
                                C18D2 c18d22 = c1482040oYp2.LIZLLL;
                                if (c18d22 == null) {
                                    c18d22 = new C18D2(c1482040oYp2.LIZ, c1482040oYp2.LIZIZ, c1482040oYp2.LIZJ);
                                }
                                if (z11) {
                                    baseHybridParamVoLIZ2 = null;
                                } else {
                                    baseHybridParamVoLIZ2 = C1481740oYL.LIZ(c1482040oYp2.LIZ, c1482040oYp2.LIZIZ, c1482040oYp2.LIZJ, c18d22);
                                }
                                BaseHybridParamVo.HybridType hybridType2 = BaseHybridParamVo.HybridType.LYNX;
                                if (baseHybridParamVoLIZ2 != null) {
                                    Intrinsics.checkNotNullParameter(hybridType2, "<set-?>");
                                    baseHybridParamVoLIZ2.b = hybridType2;
                                }
                                String str4 = (String) c18d22.LIZ("", "fallback_url");
                                if (((Number) c18d22.LIZ(0, "abandon_coordinate")).intValue() == 1) {
                                    z12 = true;
                                } else {
                                    z12 = false;
                                }
                                if (((Number) c18d22.LIZ(0, "is_slide_center")).intValue() == 1) {
                                    z13 = true;
                                } else {
                                    z13 = false;
                                }
                                String str5 = (String) c18d22.LIZ("", "bundle_fallback_url");
                                int iIntValue17 = ((Number) c18d22.LIZ(0, "lynx_thread")).intValue();
                                if (((Number) c18d22.LIZ(0, "enable_lynx_bg")).intValue() == 1) {
                                    z14 = true;
                                } else {
                                    z14 = false;
                                }
                                if (str4.length() != 0) {
                                    str5 = str4;
                                }
                                return new LynxHybridParamVo(str5, iIntValue17, z14, 0, z12, z13, baseHybridParamVoLIZ2);
                            }
                        };
                        PopupGraType popType = hybridParams.LIZJ;
                        Intrinsics.checkNotNullParameter(popType, "popType");
                        int i4 = C0UIW.LIZ[popType.ordinal()];
                        if (i4 != 1) {
                            if (i4 == 2) {
                                PopupHybridParamVo popupHybridParamVoLIZIZ = C1481740oYL.LIZIZ(c1482040oYp.LIZ, c1482040oYp.LIZIZ, c1482040oYp.LIZJ);
                                parcelableLIZ2 = popupHybridParamVoLIZIZ;
                                if (popupHybridParamVoLIZIZ != null) {
                                    BaseHybridParamVo commonHybridParam = popupHybridParamVoLIZIZ.getCommonHybridParam();
                                    if (commonHybridParam != null) {
                                        commonHybridParam.r = true;
                                    }
                                    BaseHybridParamVo commonHybridParam2 = popupHybridParamVoLIZIZ.getCommonHybridParam();
                                    if (commonHybridParam2 != null) {
                                        BaseHybridParamVo.HybridType hybridType2 = BaseHybridParamVo.HybridType.LYNX;
                                        Intrinsics.checkNotNullParameter(hybridType2, "<set-?>");
                                        commonHybridParam2.b = hybridType2;
                                    }
                                    Parcelable parcelableLIZ4 = r12.LIZ(c1482040oYp, false);
                                    Intrinsics.checkNotNull(parcelableLIZ4, "null cannot be cast to non-null type com.bytedance.android.live.schema.vo.LynxHybridParamVo");
                                    popupHybridParamVoLIZIZ.setLynxHybridParamVo((LynxHybridParamVo) parcelableLIZ4);
                                    parcelableLIZ2 = popupHybridParamVoLIZIZ;
                                }
                            } else {
                                throw new NoWhenBranchMatchedException();
                            }
                        } else {
                            C18D2 c18d22 = new C18D2(c1482040oYp.LIZ, c1482040oYp.LIZIZ, null);
                            PopupHybridParamVo popupHybridParamVoLIZLLL = C1481740oYL.LIZLLL(c1482040oYp.LIZ, c1482040oYp.LIZIZ, c1482040oYp.LIZJ);
                            if (popupHybridParamVoLIZLLL != null) {
                                BaseHybridParamVo commonHybridParam3 = popupHybridParamVoLIZLLL.getCommonHybridParam();
                                if (commonHybridParam3 != null) {
                                    commonHybridParam3.r = true;
                                }
                                popupHybridParamVoLIZLLL.setWidth((int) C1621630sBy.LJJIJ(C1621630sBy.LJJI()));
                                popupHybridParamVoLIZLLL.setGravity(80);
                                popupHybridParamVoLIZLLL.setRadiusTopRight(popupHybridParamVoLIZLLL.getRadius());
                                popupHybridParamVoLIZLLL.setRadiusTopLeft(popupHybridParamVoLIZLLL.getRadius());
                                popupHybridParamVoLIZLLL.setRadiusBottomLeft(0);
                                popupHybridParamVoLIZLLL.setRadiusBottomRight(0);
                                popupHybridParamVoLIZLLL.setRadius(0);
                                popupHybridParamVoLIZLLL.setUsePlayerBottomHeight(((Number) c18d22.LIZ(0, "use_player_bottom_height")).intValue());
                            }
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("getLynxPopVo: ");
                            sb3.append(popupHybridParamVoLIZLLL);
                            String strRelease2 = StringBuilderCache.release(sb3);
                            if (strRelease2 != null) {
                                str = strRelease2;
                            }
                            C937270aOA.LIZLLL("HybridParamHelper", str);
                            parcelableLIZ2 = popupHybridParamVoLIZLLL;
                        }
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    parcelableLIZ2 = new Object() { // from class: X.0oYl
                        public final Parcelable LIZ(C1482040oYp c1482040oYp2, boolean z11) {
                            BaseHybridParamVo baseHybridParamVoLIZ2;
                            boolean z12;
                            boolean z13;
                            boolean z14;
                            C18D2 c18d222 = c1482040oYp2.LIZLLL;
                            if (c18d222 == null) {
                                c18d222 = new C18D2(c1482040oYp2.LIZ, c1482040oYp2.LIZIZ, c1482040oYp2.LIZJ);
                            }
                            if (z11) {
                                baseHybridParamVoLIZ2 = null;
                            } else {
                                baseHybridParamVoLIZ2 = C1481740oYL.LIZ(c1482040oYp2.LIZ, c1482040oYp2.LIZIZ, c1482040oYp2.LIZJ, c18d222);
                            }
                            BaseHybridParamVo.HybridType hybridType22 = BaseHybridParamVo.HybridType.LYNX;
                            if (baseHybridParamVoLIZ2 != null) {
                                Intrinsics.checkNotNullParameter(hybridType22, "<set-?>");
                                baseHybridParamVoLIZ2.b = hybridType22;
                            }
                            String str4 = (String) c18d222.LIZ("", "fallback_url");
                            if (((Number) c18d222.LIZ(0, "abandon_coordinate")).intValue() == 1) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            if (((Number) c18d222.LIZ(0, "is_slide_center")).intValue() == 1) {
                                z13 = true;
                            } else {
                                z13 = false;
                            }
                            String str5 = (String) c18d222.LIZ("", "bundle_fallback_url");
                            int iIntValue17 = ((Number) c18d222.LIZ(0, "lynx_thread")).intValue();
                            if (((Number) c18d222.LIZ(0, "enable_lynx_bg")).intValue() == 1) {
                                z14 = true;
                            } else {
                                z14 = false;
                            }
                            if (str4.length() != 0) {
                                str5 = str4;
                            }
                            return new LynxHybridParamVo(str5, iIntValue17, z14, 0, z12, z13, baseHybridParamVoLIZ2);
                        }
                    }.LIZ(c1482040oYp, z);
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("HybridParamsFactory->getLynxParams: ");
                if (parcelableLIZ2 != null) {
                    string2 = parcelableLIZ2.toString();
                } else {
                    string2 = null;
                }
                sb4.append(string2);
                C937270aOA.LIZLLL("tag_hybrid_parse", StringBuilderCache.release(sb4));
                parcelable = parcelableLIZ2;
            }
        } else {
            int i5 = C0UN3.LIZIZ[hybridParams.LIZIZ.ordinal()];
            if (i5 != 1) {
                if (i5 == 2) {
                    PopupGraType popType2 = hybridParams.LIZJ;
                    Intrinsics.checkNotNullParameter(popType2, "popType");
                    int i6 = C0UIV.LIZ[popType2.ordinal()];
                    if (i6 != 1) {
                        if (i6 == 2) {
                            parcelableLIZ = C1481740oYL.LIZIZ(c1482040oYp.LIZ, c1482040oYp.LIZIZ, c1482040oYp.LIZJ);
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                    } else {
                        C18D2 c18d23 = new C18D2(c1482040oYp.LIZ, c1482040oYp.LIZIZ, null);
                        PopupHybridParamVo popupHybridParamVoLIZIZ2 = C1481740oYL.LIZIZ(c1482040oYp.LIZ, c1482040oYp.LIZIZ, c1482040oYp.LIZJ);
                        if (popupHybridParamVoLIZIZ2 != null) {
                            popupHybridParamVoLIZIZ2.setWidth((int) C1621630sBy.LJJIJ(C1621630sBy.LJJI()));
                            popupHybridParamVoLIZIZ2.setRadiusTopRight(popupHybridParamVoLIZIZ2.getRadius());
                            popupHybridParamVoLIZIZ2.setRadiusTopLeft(popupHybridParamVoLIZIZ2.getRadius());
                            popupHybridParamVoLIZIZ2.setRadiusBottomLeft(0);
                            popupHybridParamVoLIZIZ2.setRadiusBottomRight(0);
                            popupHybridParamVoLIZIZ2.setRadius(0);
                            popupHybridParamVoLIZIZ2.setGravity(80);
                            popupHybridParamVoLIZIZ2.setUsePlayerBottomHeight(((Number) c18d23.LIZ(0, "use_player_bottom_height")).intValue());
                        }
                        String str4 = (String) c18d23.LIZ("", "show_from");
                        BaseHybridParamVo baseHybridParamVoLIZ2 = C1481740oYL.LIZ(c1482040oYp.LIZ, c1482040oYp.LIZIZ, null, c18d23);
                        if (baseHybridParamVoLIZ2 != null) {
                            baseHybridParamVoLIZ2.r = true;
                        }
                        if (popupHybridParamVoLIZIZ2 != null) {
                            popupHybridParamVoLIZIZ2.setCommonHybridParam(baseHybridParamVoLIZ2);
                            popupHybridParamVoLIZIZ2.setPopUpType(str4);
                        }
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("H5ParamsParse->bottomPopParams: ");
                        sb5.append(popupHybridParamVoLIZIZ2);
                        String strRelease3 = StringBuilderCache.release(sb5);
                        if (strRelease3 != null) {
                            str = strRelease3;
                        }
                        C937270aOA.LIZLLL("tag_hybrid_parse", str);
                        parcelableLIZ = popupHybridParamVoLIZIZ2;
                    }
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                parcelableLIZ = new Object() { // from class: X.0oYo
                    public final Parcelable LIZ(C1482040oYp c1482040oYp2, boolean z11) {
                        BaseHybridParamVo baseHybridParamVoLIZ3;
                        C18D2 c18d24 = c1482040oYp2.LIZLLL;
                        if (c18d24 == null) {
                            c18d24 = new C18D2(c1482040oYp2.LIZ, c1482040oYp2.LIZIZ, c1482040oYp2.LIZJ);
                        }
                        String str5 = "";
                        String str6 = (String) c18d24.LIZ("", "referer");
                        int iIntValue17 = ((Number) c18d24.LIZ(-1, "bundle_sale_show_status")).intValue();
                        Boolean bool = Boolean.FALSE;
                        boolean zBooleanValue = ((Boolean) c18d24.LIZ(bool, "bundle_no_hw_acceleration")).booleanValue();
                        boolean zBooleanValue2 = ((Boolean) c18d24.LIZ(bool, "bundle_enable_app_cache")).booleanValue();
                        boolean zBooleanValue3 = ((Boolean) c18d24.LIZ(bool, "bundle_user_webview_title")).booleanValue();
                        String str7 = (String) c18d24.LIZ("", "wap_headers");
                        boolean zBooleanValue4 = ((Boolean) c18d24.LIZ(bool, "bundle_load_no_cache")).booleanValue();
                        boolean zBooleanValue5 = ((Boolean) c18d24.LIZ(Boolean.TRUE, "bundle_live_webview_offline_enable")).booleanValue();
                        if (z11) {
                            baseHybridParamVoLIZ3 = null;
                        } else {
                            baseHybridParamVoLIZ3 = C1481740oYL.LIZ(c1482040oYp2.LIZ, c1482040oYp2.LIZIZ, c1482040oYp2.LIZJ, c18d24);
                        }
                        WebHybridParamVo webHybridParamVo = new WebHybridParamVo(iIntValue17, zBooleanValue, zBooleanValue2, zBooleanValue3, str7, zBooleanValue4, zBooleanValue5, str6, baseHybridParamVoLIZ3, false);
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append("H5ParamsParse->getFullScreenVo: ");
                        sb6.append(webHybridParamVo);
                        String strRelease4 = StringBuilderCache.release(sb6);
                        if (strRelease4 != null) {
                            str5 = strRelease4;
                        }
                        C937270aOA.LIZLLL("tag_hybrid_parse", str5);
                        return webHybridParamVo;
                    }
                }.LIZ(c1482040oYp, z);
            }
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("HybridParamsFactory->getH5Params: ");
            if (parcelableLIZ != null) {
                string = parcelableLIZ.toString();
            } else {
                string = null;
            }
            sb6.append(string);
            C937270aOA.LIZLLL("tag_hybrid_parse", StringBuilderCache.release(sb6));
            parcelable = parcelableLIZ;
        }
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append("HybridParamsFactory->getHybridParams: ");
        if (parcelable != null) {
            string3 = parcelable.toString();
        }
        sb7.append(string3);
        C937270aOA.LIZLLL("tag_hybrid_parse", StringBuilderCache.release(sb7));
        return parcelable;
    }
}
