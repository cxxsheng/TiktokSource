package X;

import com.bytedance.android.annie.scheme.vo.refactor.BaseHybridParamVoNew;
import com.bytedance.android.annie.scheme.vo.refactor.CardParamVoNew;
import com.bytedance.android.annie.scheme.vo.refactor.FragmentParamVoNew;
import com.bytedance.android.annie.scheme.vo.refactor.PageType;
import com.bytedance.android.annie.scheme.vo.refactor.PopupHybridParamVoNew;
import com.bytedance.scene.Scene;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0q1y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1538550q1y {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static void LIZ(String str, Object obj, CardParamVoNew cardParamVoNew) {
        String str2;
        String str3;
        String str4;
        Boolean bool;
        Boolean bool2;
        PageType pageType;
        Boolean bool3;
        Boolean bool4;
        Boolean bool5;
        String str5;
        Boolean bool6;
        String str6;
        Boolean bool7;
        Boolean bool8;
        String str7;
        Boolean bool9;
        Boolean bool10;
        LIZIZ(str, obj, cardParamVoNew);
        switch (str.hashCode()) {
            case -1786654558:
                if (str.equals("lock_resource") && (obj instanceof Boolean) && (bool10 = (Boolean) obj) != null) {
                    cardParamVoNew.LJJLIIIIJ(bool10.booleanValue());
                    break;
                }
                break;
            case -1763635643:
                if (str.equals("bundle_enable_app_cache") && (obj instanceof Boolean) && (bool9 = (Boolean) obj) != null) {
                    cardParamVoNew.LJJJZ(bool9.booleanValue());
                    break;
                }
                break;
            case -1547314257:
                if (str.equals("monitor_report_perf") && (obj instanceof String) && (str7 = (String) obj) != null) {
                    cardParamVoNew.LJJLIIIJLJLI(str7);
                    break;
                }
                break;
            case -994846351:
                if (str.equals("enable_view_zoom") && (obj instanceof Boolean) && (bool8 = (Boolean) obj) != null) {
                    cardParamVoNew.LJJLIIIJ(bool8.booleanValue());
                    break;
                }
                break;
            case -12378297:
                if (str.equals("disable_host_jsb_method") && (obj instanceof Boolean) && (bool7 = (Boolean) obj) != null) {
                    cardParamVoNew.LJJJLL(bool7.booleanValue());
                    break;
                }
                break;
            case 109254796:
                if (str.equals(Scene.SCENE_SERVICE) && (obj instanceof String) && (str6 = (String) obj) != null) {
                    cardParamVoNew.LJJLIL(str6);
                    break;
                }
                break;
            case 143821548:
                if (str.equals("enable_code_cache") && (obj instanceof Boolean) && (bool6 = (Boolean) obj) != null) {
                    cardParamVoNew.LJJL(bool6.booleanValue());
                    break;
                }
                break;
            case 245002646:
                if (str.equals("enable_font_scale") && (obj instanceof String) && (str5 = (String) obj) != null) {
                    cardParamVoNew.LJJLI(str5);
                    break;
                }
                break;
            case 513905088:
                if (str.equals("bundle_load_no_cache") && (obj instanceof Boolean) && (bool5 = (Boolean) obj) != null) {
                    cardParamVoNew.LJJLIIIJL(bool5.booleanValue());
                    break;
                }
                break;
            case 604333860:
                if (str.equals("hide_system_video_poster") && (obj instanceof Boolean) && (bool4 = (Boolean) obj) != null) {
                    cardParamVoNew.LJJLIIIJJIZ(bool4.booleanValue());
                    break;
                }
                break;
            case 732733489:
                if (str.equals("disable_thread_spread") && (obj instanceof Boolean) && (bool3 = (Boolean) obj) != null) {
                    cardParamVoNew.LJJJLZIJ(bool3.booleanValue());
                    break;
                }
                break;
            case 883893994:
                if (str.equals("page_type") && (obj instanceof PageType) && (pageType = (PageType) obj) != null) {
                    cardParamVoNew.LJJLIIIJLLLLLLLZ(pageType);
                    break;
                }
                break;
            case 1065093234:
                if (str.equals("create_view_sync") && (obj instanceof Boolean) && (bool2 = (Boolean) obj) != null) {
                    cardParamVoNew.LJJJLIIL(bool2.booleanValue());
                    break;
                }
                break;
            case 1077502526:
                if (str.equals("screen_size_adaptation") && (obj instanceof Boolean) && (bool = (Boolean) obj) != null) {
                    cardParamVoNew.LJJLJ(bool.booleanValue());
                    break;
                }
                break;
            case 1085069613:
                if (str.equals("referer") && (obj instanceof String) && (str4 = (String) obj) != null) {
                    cardParamVoNew.LJJLIIJ(str4);
                    break;
                }
                break;
            case 1466602694:
                if (str.equals("forest_session_id") && (obj instanceof String) && (str3 = (String) obj) != null) {
                    cardParamVoNew.LJJLIIIJILLIZJL(str3);
                    break;
                }
                break;
            case 1611307821:
                if (str.equals("wap_headers") && (obj instanceof String) && (str2 = (String) obj) != null) {
                    cardParamVoNew.LJJLIIIJJI(str2);
                    break;
                }
                break;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static void LIZIZ(String str, Object obj, BaseHybridParamVoNew baseHybridParamVoNew) {
        Integer num;
        String str2;
        Boolean bool;
        String str3;
        String str4;
        Integer num2;
        Boolean bool2;
        String str5;
        String str6;
        Boolean bool3;
        String str7;
        Boolean bool4;
        String str8;
        Integer num3;
        String str9;
        Boolean bool5;
        switch (str.hashCode()) {
            case -1896450665:
                if (str.equals("_close_after_open_success") && (obj instanceof Boolean) && (bool5 = (Boolean) obj) != null) {
                    baseHybridParamVoNew.LJIJ(bool5.booleanValue());
                    break;
                }
                break;
            case -1880523916:
                if (str.equals("web_bg_color") && (obj instanceof String) && (str9 = (String) obj) != null) {
                    baseHybridParamVoNew.LJJIIZI(str9);
                    break;
                }
                break;
            case -1787150207:
                if (str.equals("preset_width_px") && (obj instanceof Integer) && (num3 = (Integer) obj) != null) {
                    baseHybridParamVoNew.y = num3.intValue();
                    break;
                }
                break;
            case -1782949230:
                if (str.equals("fallback_url") && (obj instanceof String) && (str8 = (String) obj) != null) {
                    baseHybridParamVoNew.getClass();
                    baseHybridParamVoNew.c = str8;
                    break;
                }
                break;
            case -1458885277:
                if (str.equals("hide_status_bar") && (obj instanceof Boolean) && (bool4 = (Boolean) obj) != null) {
                    baseHybridParamVoNew.LJJI(bool4.booleanValue());
                    break;
                }
                break;
            case 116079:
                if (str.equals("url") && (obj instanceof String) && (str7 = (String) obj) != null) {
                    baseHybridParamVoNew.getClass();
                    baseHybridParamVoNew.b = str7;
                    break;
                }
                break;
            case 204103253:
                if (str.equals("pull_down_close") && (obj instanceof Boolean) && (bool3 = (Boolean) obj) != null) {
                    baseHybridParamVoNew.LJJIIJZLJL(bool3.booleanValue());
                    break;
                }
                break;
            case 285033136:
                if (str.equals("error_page_theme") && (obj instanceof String) && (str6 = (String) obj) != null) {
                    baseHybridParamVoNew.LJIJJ(str6);
                    break;
                }
                break;
            case 292113626:
                if (str.equals("origin_schema") && (obj instanceof String) && (str5 = (String) obj) != null) {
                    baseHybridParamVoNew.LJJIII(str5);
                    break;
                }
                break;
            case 393688809:
                if (str.equals("is_out_url") && (obj instanceof Boolean) && (bool2 = (Boolean) obj) != null) {
                    baseHybridParamVoNew.LJJIIJ(Boolean.valueOf(bool2.booleanValue()));
                    break;
                }
                break;
            case 460826418:
                if (str.equals("lynx_thread") && (obj instanceof Integer) && (num2 = (Integer) obj) != null) {
                    baseHybridParamVoNew.D = num2.intValue();
                    break;
                }
                break;
            case 515866351:
                if (str.equals("_open_container_id") && (obj instanceof String) && (str4 = (String) obj) != null) {
                    baseHybridParamVoNew.LJJII(str4);
                    break;
                }
                break;
            case 620959543:
                if (str.equals("loader_name") && (obj instanceof String) && (str3 = (String) obj) != null) {
                    baseHybridParamVoNew.LJJIFFI(str3);
                    break;
                }
                break;
            case 1447687381:
                if (str.equals("live_enable_view_remove") && (obj instanceof Boolean) && (bool = (Boolean) obj) != null) {
                    baseHybridParamVoNew.LJIJI(bool.booleanValue());
                    break;
                }
                break;
            case 1886447384:
                if (str.equals("gradient_bg_color") && (obj instanceof String) && (str2 = (String) obj) != null) {
                    baseHybridParamVoNew.LJIL(str2);
                    break;
                }
                break;
            case 2024053914:
                if (str.equals("gradient_color_percent") && (obj instanceof Integer) && (num = (Integer) obj) != null) {
                    baseHybridParamVoNew.LJJ(num.intValue());
                    break;
                }
                break;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static void LIZJ(String str, Object obj, FragmentParamVoNew fragmentParamVoNew) {
        Integer num;
        Boolean bool;
        Integer num2;
        Boolean bool2;
        Boolean bool3;
        Boolean bool4;
        Boolean bool5;
        String str2;
        Boolean bool6;
        Boolean bool7;
        String str3;
        Boolean bool8;
        String str4;
        Boolean bool9;
        String str5;
        Integer num3;
        Boolean bool10;
        String str6;
        String str7;
        Boolean bool11;
        Boolean bool12;
        Boolean bool13;
        Boolean bool14;
        Boolean bool15;
        Boolean bool16;
        Boolean bool17;
        Boolean bool18;
        String str8;
        Boolean bool19;
        Boolean bool20;
        Float f;
        LIZ(str, obj, fragmentParamVoNew);
        switch (str.hashCode()) {
            case -1933416097:
                if (str.equals("pad_ratio") && (obj instanceof Float) && (f = (Float) obj) != null) {
                    fragmentParamVoNew.LLILLL(f.floatValue());
                    break;
                }
                break;
            case -1907769275:
                if (str.equals("auto_show_nav_bar") && (obj instanceof Boolean) && (bool20 = (Boolean) obj) != null) {
                    fragmentParamVoNew.LLIIII(bool20.booleanValue());
                    break;
                }
                break;
            case -1903871767:
                if (str.equals("show_back") && (obj instanceof Boolean) && (bool19 = (Boolean) obj) != null) {
                    fragmentParamVoNew.LLJ(bool19.booleanValue());
                    break;
                }
                break;
            case -1707868953:
                if (str.equals("container_bg_color") && (obj instanceof String) && (str8 = (String) obj) != null) {
                    fragmentParamVoNew.LLIIIL(str8);
                    break;
                }
                break;
            case -1377184773:
                if (str.equals("bundle_user_webview_title") && (obj instanceof Boolean) && (bool18 = (Boolean) obj) != null) {
                    bool18.booleanValue();
                    fragmentParamVoNew.LLJJI(((Boolean) obj).booleanValue());
                    break;
                }
                break;
            case -1344837085:
                if (str.equals("enable_share") && (obj instanceof Boolean) && (bool17 = (Boolean) obj) != null) {
                    fragmentParamVoNew.LLIILII(bool17.booleanValue());
                    break;
                }
                break;
            case -1120890771:
                if (str.equals("is_pull_up_popup") && (obj instanceof Boolean) && (bool16 = (Boolean) obj) != null) {
                    fragmentParamVoNew.LLIZ(bool16.booleanValue());
                    break;
                }
                break;
            case -1102511297:
                if (str.equals("hide_loading") && (obj instanceof Boolean) && (bool15 = (Boolean) obj) != null) {
                    fragmentParamVoNew.LLIIZ(bool15.booleanValue());
                    break;
                }
                break;
            case -749844516:
                if (str.equals("pull_down_indicator_not_show") && (obj instanceof Boolean) && (bool14 = (Boolean) obj) != null) {
                    fragmentParamVoNew.LLILZLL(bool14.booleanValue());
                    break;
                }
                break;
            case -672179027:
                if (str.equals("close_position_right") && (obj instanceof Boolean) && (bool13 = (Boolean) obj) != null) {
                    fragmentParamVoNew.LLIIIJ(bool13.booleanValue());
                    break;
                }
                break;
            case -663792423:
                if (str.equals("disable_input_scroll") && (obj instanceof Boolean) && (bool12 = (Boolean) obj) != null) {
                    fragmentParamVoNew.LLIIJI(bool12.booleanValue());
                    break;
                }
                break;
            case -518520834:
                if (str.equals("is_pop_up") && (obj instanceof Boolean) && (bool11 = (Boolean) obj) != null) {
                    fragmentParamVoNew.LLILZIL(bool11.booleanValue());
                    break;
                }
                break;
            case -243025584:
                if (str.equals("pull_down_indicator_color") && (obj instanceof String) && (str7 = (String) obj) != null) {
                    fragmentParamVoNew.LLILL(str7);
                    break;
                }
                break;
            case -230283601:
                if (str.equals("launch_mode") && (obj instanceof String) && (str6 = (String) obj) != null) {
                    fragmentParamVoNew.LLILLIZIL(str6);
                    break;
                }
                break;
            case -221187375:
                if (str.equals("lazy_load") && (obj instanceof Boolean) && (bool10 = (Boolean) obj) != null) {
                    fragmentParamVoNew.LLILLJJLI(bool10.booleanValue());
                    break;
                }
                break;
            case -153741693:
                if (str.equals("icon_theme") && (obj instanceof Integer) && (num3 = (Integer) obj) != null) {
                    fragmentParamVoNew.LLILIL(num3.intValue());
                    break;
                }
                break;
            case 110371416:
                if (str.equals(MiPushMessage.KEY_TITLE) && (obj instanceof String) && (str5 = (String) obj) != null) {
                    fragmentParamVoNew.LLJJ(str5);
                    break;
                }
                break;
            case 290925818:
                if (str.equals("hide_nav_bar") && (obj instanceof Boolean) && (bool9 = (Boolean) obj) != null) {
                    fragmentParamVoNew.LLIL(bool9.booleanValue());
                    break;
                }
                break;
            case 391608362:
                if (str.equals("status_bar_color") && (obj instanceof String) && (str4 = (String) obj) != null) {
                    fragmentParamVoNew.LLJILJILJ(str4);
                    break;
                }
                break;
            case 575474545:
                if (str.equals("show_float_live") && (obj instanceof Boolean) && (bool8 = (Boolean) obj) != null) {
                    fragmentParamVoNew.LLJIJIL(bool8.booleanValue());
                    break;
                }
                break;
            case 637387970:
                if (str.equals("status_bar_bg_color") && (obj instanceof String) && (str3 = (String) obj) != null) {
                    fragmentParamVoNew.LLJILJIL(str3);
                    break;
                }
                break;
            case 798979869:
                if (str.equals("support_exchange_theme") && (obj instanceof Boolean) && (bool7 = (Boolean) obj) != null) {
                    fragmentParamVoNew.LLJILLL(bool7.booleanValue());
                    break;
                }
                break;
            case 801943221:
                if (str.equals("forbid_right_back") && (obj instanceof Boolean) && (bool6 = (Boolean) obj) != null) {
                    fragmentParamVoNew.LLIILZL(bool6.booleanValue());
                    break;
                }
                break;
            case 859795946:
                if (str.equals("page_tag") && (obj instanceof String) && (str2 = (String) obj) != null) {
                    fragmentParamVoNew.LLILZ(str2);
                    break;
                }
                break;
            case 966266599:
                if (str.equals("enable_pad_adapter") && (obj instanceof Boolean) && (bool5 = (Boolean) obj) != null) {
                    fragmentParamVoNew.LLIIL(bool5.booleanValue());
                    break;
                }
                break;
            case 1110780470:
                if (str.equals("show_close") && (obj instanceof Boolean) && (bool4 = (Boolean) obj) != null) {
                    fragmentParamVoNew.LLJI(bool4.booleanValue());
                    break;
                }
                break;
            case 1360639344:
                if (str.equals("is_real_full_screen") && (obj instanceof Boolean) && (bool3 = (Boolean) obj) != null) {
                    fragmentParamVoNew.LLIZLLLIL(bool3.booleanValue());
                    break;
                }
                break;
            case 1499312656:
                if (str.equals("is_fullScreen") && (obj instanceof Boolean) && (bool2 = (Boolean) obj) != null) {
                    fragmentParamVoNew.LJIJJLI(bool2.booleanValue());
                    break;
                }
                break;
            case 1698019933:
                if (str.equals("android_soft_input_mode") && (obj instanceof Integer) && (num2 = (Integer) obj) != null) {
                    fragmentParamVoNew.LLII(num2.intValue());
                    break;
                }
                break;
            case 1715384783:
                if (str.equals("enable_card_cache") && (obj instanceof Boolean) && (bool = (Boolean) obj) != null) {
                    fragmentParamVoNew.LLIIJLIL(bool.booleanValue());
                    break;
                }
                break;
            case 1870141457:
                if (str.equals("bundle_web_bg_color") && (obj instanceof Integer) && (num = (Integer) obj) != null) {
                    fragmentParamVoNew.LLIIIILZ(num.intValue());
                    break;
                }
                break;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @JvmStatic
    public static final void LIZLLL(Object obj, Object obj2, String key) {
        Integer num;
        Boolean bool;
        Integer num2;
        Integer num3;
        Integer num4;
        Integer num5;
        Boolean bool2;
        Integer num6;
        Boolean bool3;
        Integer num7;
        Integer num8;
        Integer num9;
        String str;
        Integer num10;
        Integer num11;
        Boolean bool4;
        Integer num12;
        Boolean bool5;
        Boolean bool6;
        Boolean bool7;
        Boolean bool8;
        Integer num13;
        Boolean bool9;
        Integer num14;
        Boolean bool10;
        Integer num15;
        Boolean bool11;
        Integer num16;
        Integer num17;
        Integer num18;
        Integer num19;
        Integer num20;
        Integer num21;
        Boolean bool12;
        Boolean bool13;
        Integer num22;
        Boolean bool14;
        Integer num23;
        Integer num24;
        Float f;
        Integer num25;
        String str2;
        Integer num26;
        Integer num27;
        Boolean bool15;
        Integer num28;
        Intrinsics.checkNotNullParameter(key, "key");
        if (obj != null) {
            if (obj instanceof PopupHybridParamVoNew) {
                PopupHybridParamVoNew popupHybridParamVoNew = (PopupHybridParamVoNew) obj;
                LIZJ(key, obj2, popupHybridParamVoNew);
                switch (key.hashCode()) {
                    case -2128941634:
                        if (key.equals("radius_top_left") && (obj2 instanceof Integer) && (num28 = (Integer) obj2) != null) {
                            popupHybridParamVoNew.LLLZI(num28.intValue());
                            break;
                        }
                        break;
                    case -2127967371:
                        if (key.equals("window_floating") && (obj2 instanceof Boolean) && (bool15 = (Boolean) obj2) != null) {
                            popupHybridParamVoNew.LLZLLLL(bool15.booleanValue());
                            break;
                        }
                        break;
                    case -2126242710:
                        if (key.equals("pull_down_height") && (obj2 instanceof Integer) && (num27 = (Integer) obj2) != null) {
                            popupHybridParamVoNew.LLLLZLL(num27.intValue());
                            break;
                        }
                        break;
                    case -2126048564:
                        if (key.equals("width_percent") && (obj2 instanceof Integer) && (num26 = (Integer) obj2) != null) {
                            popupHybridParamVoNew.LLZLLIL(num26.intValue());
                            break;
                        }
                        break;
                    case -1910873363:
                        if (key.equals("popup_type") && (obj2 instanceof String) && (str2 = (String) obj2) != null) {
                            popupHybridParamVoNew.LLLLZIL(str2);
                            break;
                        }
                        break;
                    case -1885576152:
                        if (key.equals("close_icon_position") && (obj2 instanceof Integer) && (num25 = (Integer) obj2) != null) {
                            popupHybridParamVoNew.LLLZLZ(num25.intValue());
                            break;
                        }
                        break;
                    case -1623508405:
                        if (key.equals("mask_alpha") && (obj2 instanceof Float) && (f = (Float) obj2) != null) {
                            popupHybridParamVoNew.LLLLLZL(f.floatValue());
                            break;
                        }
                        break;
                    case -1568900271:
                        if (key.equals("up_height_percent") && (obj2 instanceof Integer) && (num24 = (Integer) obj2) != null) {
                            popupHybridParamVoNew.LLLZZ(num24.intValue());
                            break;
                        }
                        break;
                    case -1567020219:
                        if (key.equals("radius_top_right") && (obj2 instanceof Integer) && (num23 = (Integer) obj2) != null) {
                            popupHybridParamVoNew.LLLZIIL(num23.intValue());
                            break;
                        }
                        break;
                    case -1371838820:
                        if (key.equals("use_bottom_close") && (obj2 instanceof Boolean) && (bool14 = (Boolean) obj2) != null) {
                            popupHybridParamVoNew.LLZILL(bool14.booleanValue());
                            break;
                        }
                        break;
                    case -1369693265:
                        if (key.equals("up_offset_height") && (obj2 instanceof Integer) && (num22 = (Integer) obj2) != null) {
                            popupHybridParamVoNew.LLLZZIL(num22.intValue());
                            break;
                        }
                        break;
                    case -1362024143:
                        if (key.equals("use_real_screen_height") && (obj2 instanceof Boolean) && (bool13 = (Boolean) obj2) != null) {
                            popupHybridParamVoNew.LLZLI(bool13.booleanValue());
                            break;
                        }
                        break;
                    case -1319382654:
                        if (key.equals("abandon_coordinate") && (obj2 instanceof Boolean) && (bool12 = (Boolean) obj2) != null) {
                            popupHybridParamVoNew.LLLLIL(bool12.booleanValue());
                            break;
                        }
                        break;
                    case -1221029593:
                        if (key.equals("height") && (obj2 instanceof Integer) && (num21 = (Integer) obj2) != null) {
                            popupHybridParamVoNew.LLLLLJIL(num21.intValue());
                            break;
                        }
                        break;
                    case -1198034453:
                        if (key.equals("horizontal_width") && (obj2 instanceof Integer) && (num20 = (Integer) obj2) != null) {
                            popupHybridParamVoNew.LLLLLLL(num20.intValue());
                            break;
                        }
                        break;
                    case -1130592979:
                        if (key.equals("height_percent") && (obj2 instanceof Integer) && (num19 = (Integer) obj2) != null) {
                            popupHybridParamVoNew.LLLLLJLJLL(num19.intValue());
                            break;
                        }
                        break;
                    case -1114657387:
                        if (key.equals("radius_bottom_right") && (obj2 instanceof Integer) && (num18 = (Integer) obj2) != null) {
                            popupHybridParamVoNew.LLLZ(num18.intValue());
                            break;
                        }
                        break;
                    case -1081309778:
                        if (key.equals("margin") && (obj2 instanceof Integer) && (num17 = (Integer) obj2) != null) {
                            popupHybridParamVoNew.LLLLLLZZ(num17.intValue());
                            break;
                        }
                        break;
                    case -938578798:
                        if (key.equals("radius") && (obj2 instanceof Integer) && (num16 = (Integer) obj2) != null) {
                            popupHybridParamVoNew.LLLLZLLIL(num16.intValue());
                            break;
                        }
                        break;
                    case -886443644:
                        if (key.equals("landscape_custom_gravity") && (obj2 instanceof Boolean) && (bool11 = (Boolean) obj2) != null) {
                            popupHybridParamVoNew.LLLLLLLLLL(bool11.booleanValue());
                            break;
                        }
                        break;
                    case -783420964:
                        if (key.equals("margin_bottom") && (obj2 instanceof Integer) && (num15 = (Integer) obj2) != null) {
                            popupHybridParamVoNew.LLLLLZ(num15.intValue());
                            break;
                        }
                        break;
                    case -573966911:
                        if (key.equals("disable_nested_child_scroll") && (obj2 instanceof Boolean) && (bool10 = (Boolean) obj2) != null) {
                            popupHybridParamVoNew.LLLLL(bool10.booleanValue());
                            break;
                        }
                        break;
                    case -544400728:
                        if (key.equals("horizontal_height_percent") && (obj2 instanceof Integer) && (num14 = (Integer) obj2) != null) {
                            popupHybridParamVoNew.LLLLLLIL(num14.intValue());
                            break;
                        }
                        break;
                    case -502662633:
                        if (key.equals("allowing_state_loss") && (obj2 instanceof Boolean) && (bool9 = (Boolean) obj2) != null) {
                            popupHybridParamVoNew.LLLLILI(bool9.booleanValue());
                            break;
                        }
                        break;
                    case -444571151:
                        if (key.equals("horizontal_width_percent") && (obj2 instanceof Integer) && (num13 = (Integer) obj2) != null) {
                            popupHybridParamVoNew.LLLLLLLLL(num13.intValue());
                            break;
                        }
                        break;
                    case -442641634:
                        if (key.equals("mask_click_disable") && (obj2 instanceof Boolean) && (bool8 = (Boolean) obj2) != null) {
                            popupHybridParamVoNew.LLLLJI(!bool8.booleanValue());
                            break;
                        }
                        break;
                    case -370010644:
                        if (key.equals("open_animate") && (obj2 instanceof Boolean) && (bool7 = (Boolean) obj2) != null) {
                            popupHybridParamVoNew.LLLLZ(bool7.booleanValue());
                            break;
                        }
                        break;
                    case -338507706:
                        if (key.equals("show_dim") && (obj2 instanceof Boolean) && (bool6 = (Boolean) obj2) != null) {
                            boolean zBooleanValue = bool6.booleanValue();
                            popupHybridParamVoNew.LLLZL(zBooleanValue);
                            popupHybridParamVoNew.LLLZLL(zBooleanValue);
                            break;
                        }
                        break;
                    case -44574367:
                        if (key.equals("up_trans_status_bar") && (obj2 instanceof Boolean) && (bool5 = (Boolean) obj2) != null) {
                            popupHybridParamVoNew.LLZIL(bool5.booleanValue());
                            break;
                        }
                        break;
                    case 113126854:
                        if (key.equals("width") && (obj2 instanceof Integer) && (num12 = (Integer) obj2) != null) {
                            popupHybridParamVoNew.LLZLL(num12.intValue());
                            break;
                        }
                        break;
                    case 261938237:
                        if (key.equals("trans_status_bar") && (obj2 instanceof Boolean) && (bool4 = (Boolean) obj2) != null) {
                            popupHybridParamVoNew.LJJIIZ(bool4.booleanValue());
                            break;
                        }
                        break;
                    case 280523342:
                        if (key.equals("gravity") && (obj2 instanceof Integer) && (num11 = (Integer) obj2) != null) {
                            popupHybridParamVoNew.LLLLLILLIL(num11.intValue());
                            break;
                        }
                        break;
                    case 372533818:
                        if (key.equals("x_offset") && (obj2 instanceof Integer) && (num10 = (Integer) obj2) != null) {
                            popupHybridParamVoNew.LLZZ(num10.intValue());
                            break;
                        }
                        break;
                    case 420873502:
                        if (key.equals("up_status_bar_bg_color") && (obj2 instanceof String) && (str = (String) obj2) != null) {
                            popupHybridParamVoNew.LLZ(str);
                            break;
                        }
                        break;
                    case 512141380:
                        if (key.equals("is_already_adaptation_ui") && (obj2 instanceof Integer) && (num9 = (Integer) obj2) != null) {
                            popupHybridParamVoNew.LLLLJ(num9.intValue());
                            break;
                        }
                        break;
                    case 543502411:
                        if (key.equals("margin_right") && (obj2 instanceof Integer) && (num8 = (Integer) obj2) != null) {
                            popupHybridParamVoNew.LLLLLZIL(num8.intValue());
                            break;
                        }
                        break;
                    case 656597358:
                        if (key.equals("radius_bottom_left") && (obj2 instanceof Integer) && (num7 = (Integer) obj2) != null) {
                            popupHybridParamVoNew.LLLLZLLLI(num7.intValue());
                            break;
                        }
                        break;
                    case 847235192:
                        if (key.equals("up_full_screen") && (obj2 instanceof Boolean) && (bool3 = (Boolean) obj2) != null) {
                            popupHybridParamVoNew.LLLLLIL(bool3.booleanValue());
                            break;
                        }
                        break;
                    case 1082642850:
                        if (key.equals("horizontal_height") && (obj2 instanceof Integer) && (num6 = (Integer) obj2) != null) {
                            popupHybridParamVoNew.LLLLLL(num6.intValue());
                            break;
                        }
                        break;
                    case 1235178289:
                        if (key.equals("landscape_custom_height") && (obj2 instanceof Boolean) && (bool2 = (Boolean) obj2) != null) {
                            popupHybridParamVoNew.LLLLLLLZIL(bool2.booleanValue());
                            break;
                        }
                        break;
                    case 1318783681:
                        if (key.equals("pad_use_player_bottom_height") && (obj2 instanceof Integer) && (num5 = (Integer) obj2) != null) {
                            popupHybridParamVoNew.LLLLZI(num5.intValue());
                            break;
                        }
                        break;
                    case 1365093645:
                        if (key.equals("horizontal_radius") && (obj2 instanceof Integer) && (num4 = (Integer) obj2) != null) {
                            popupHybridParamVoNew.LLLLLLJ(num4.intValue());
                            break;
                        }
                        break;
                    case 1630340454:
                        if (key.equals("rate_height") && (obj2 instanceof Integer) && (num3 = (Integer) obj2) != null) {
                            popupHybridParamVoNew.LLLZIL(num3.intValue());
                            break;
                        }
                        break;
                    case 1956605077:
                        if (key.equals("use_player_bottom_height") && (obj2 instanceof Integer) && (num2 = (Integer) obj2) != null) {
                            popupHybridParamVoNew.LLZL(num2.intValue());
                            break;
                        }
                        break;
                    case 1993474684:
                        if (key.equals("landscape_custom_width") && (obj2 instanceof Boolean) && (bool = (Boolean) obj2) != null) {
                            popupHybridParamVoNew.LLLLLLZ(bool.booleanValue());
                            break;
                        }
                        break;
                    case 2115344153:
                        if (key.equals("y_offset") && (obj2 instanceof Integer) && (num = (Integer) obj2) != null) {
                            popupHybridParamVoNew.LLZZJLIL(num.intValue());
                            break;
                        }
                        break;
                }
                return;
            }
            if (obj instanceof FragmentParamVoNew) {
                LIZJ(key, obj2, (FragmentParamVoNew) obj);
            } else if (obj instanceof CardParamVoNew) {
                LIZ(key, obj2, (CardParamVoNew) obj);
            } else {
                if (!(obj instanceof BaseHybridParamVoNew)) {
                    return;
                }
                LIZIZ(key, obj2, (BaseHybridParamVoNew) obj);
            }
        }
    }
}
