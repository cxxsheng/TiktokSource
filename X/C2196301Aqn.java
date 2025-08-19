package X;

import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.dsp.DspBaseHelper;
import com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaUtils;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetMediaType;
import com.ss.android.ugc.aweme.settings.GuideUseLunaDialogScene;
import com.ss.android.ugc.aweme.utils.FragmentBundleDataDelegateKt;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Aqn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2196301Aqn {
    public static final Bundle LIZ(C2196311Aqo c2196311Aqo) {
        Intrinsics.checkNotNullParameter(c2196311Aqo, "<this>");
        Bundle bundle = new Bundle();
        for (Map.Entry<String, String> entry : LIZIZ(c2196311Aqo).entrySet()) {
            FragmentBundleDataDelegateKt.put(bundle, entry.getKey(), entry.getValue());
        }
        return bundle;
    }

    public static final HashMap<String, String> LIZIZ(C2196311Aqo c2196311Aqo) {
        Object obj;
        Intrinsics.checkNotNullParameter(c2196311Aqo, "<this>");
        HashMap<String, String> map = new HashMap<>();
        C2196321Aqp c2196321Aqp = c2196311Aqo.LIZ;
        if (c2196321Aqp != null) {
            HashMap map2 = new HashMap();
            String str = c2196321Aqp.LIZ;
            String str2 = "";
            if (str == null) {
                str = "";
            }
            map2.put("enter_from", str);
            String str3 = c2196321Aqp.LIZIZ;
            if (str3 == null) {
                str3 = "";
            }
            map2.put("enter_method", str3);
            String str4 = c2196321Aqp.LIZJ;
            if (str4 != null) {
                str2 = str4;
            }
            map2.put("page", str2);
            String str5 = c2196321Aqp.LIZLLL;
            if (str5 != null) {
                map2.put("music_id", str5);
            }
            String str6 = c2196321Aqp.LJ;
            if (str6 != null) {
                map2.put("playlist_id", str6);
            }
            String str7 = c2196321Aqp.LJFF;
            if (str7 != null) {
                map2.put("meta_song_id", str7);
            }
            String str8 = c2196321Aqp.LJI;
            if (str8 != null) {
                map2.put("group_id", str8);
            }
            String str9 = c2196321Aqp.LJII;
            if (str9 != null) {
                map2.put("author_id", str9);
            }
            String str10 = c2196321Aqp.LJIIIIZZ;
            if (str10 != null) {
                map2.put("direct_type", str10);
            }
            String str11 = c2196321Aqp.LJIIIZ;
            if (str11 != null) {
                map2.put("guide_version", str11);
            }
            String str12 = c2196321Aqp.LJIIJ;
            if (str12 != null) {
                map2.put("from_action", str12);
            }
            map2.put("is_from_shoot_guide", c2196321Aqp.LJIIJJI);
            map2.put("is_social_info_show", c2196321Aqp.LJIIL);
            map.putAll(map2);
        }
        C2196421Aqz c2196421Aqz = c2196311Aqo.LIZIZ;
        if (c2196421Aqz != null) {
            HashMap map3 = new HashMap();
            String str13 = c2196421Aqz.LIZ;
            if (str13 != null) {
                map3.put("to_user_id", str13);
            }
            String str14 = c2196421Aqz.LIZIZ;
            if (str14 != null) {
                map3.put("is_musician", str14);
            }
            String str15 = c2196421Aqz.LIZJ;
            if (str15 != null) {
                map3.put("relation_tag", str15);
            }
            Integer num = c2196421Aqz.LIZLLL;
            if (num != null) {
                map3.put("luna_song_amount", String.valueOf(num.intValue()));
            }
            String str16 = c2196421Aqz.LJ;
            if (str16 != null) {
                map3.put("user_type", str16);
            }
            map.putAll(map3);
        }
        C1348570l5Y c1348570l5Y = c2196311Aqo.LIZJ;
        if (c1348570l5Y != null) {
            HashMap map4 = new HashMap();
            String str17 = c1348570l5Y.LIZ;
            if (str17 != null) {
                map4.put("media_type", str17);
            }
            String str18 = c1348570l5Y.LIZIZ;
            if (str18 != null && StringExtKt.isNotNullOrEmpty(str18) && Intrinsics.areEqual(c1348570l5Y.LIZ, NetMediaType.MV.getServerValue())) {
                map4.put("meta_song_id", str18);
            }
            String str19 = c1348570l5Y.LIZJ;
            if (str19 != null && StringExtKt.isNotNullOrEmpty(str19) && Intrinsics.areEqual(c1348570l5Y.LIZ, NetMediaType.MV.getServerValue())) {
                map4.put("mv_id", str19);
            }
            map.putAll(map4);
        }
        C2196341Aqr c2196341Aqr = c2196311Aqo.LIZLLL;
        if (c2196341Aqr != null) {
            HashMap map5 = new HashMap();
            String str20 = c2196341Aqr.LIZ;
            if (str20 != null) {
                map5.put("audio_type", str20);
            }
            String str21 = c2196341Aqr.LIZIZ;
            if (str21 != null) {
                map5.put("group_type", str21);
            }
            String str22 = c2196341Aqr.LJ;
            if (str22 != null) {
                map5.put("video_type", str22);
            }
            String str23 = c2196341Aqr.LJFF;
            if (str23 != null) {
                map5.put("ticker_icon_type", str23);
            }
            Boolean bool = c2196341Aqr.LJI;
            String str24 = ProfileManager.VERSION;
            if (bool != null) {
                if (!bool.booleanValue()) {
                    obj = "0";
                } else {
                    obj = ProfileManager.VERSION;
                }
                map5.put("is_merge", obj);
            }
            Boolean bool2 = c2196341Aqr.LJII;
            if (bool2 != null) {
                if (!bool2.booleanValue()) {
                    str24 = "0";
                }
                map5.put("is_pgc_music_detail", str24);
            }
            Integer num2 = c2196341Aqr.LJIIIIZZ;
            if (num2 != null) {
                map5.put("added_song_cnt", String.valueOf(num2.intValue()));
            }
            DspBaseHelper.LJIIJ().LJII();
            GuideUseLunaUtils guideUseLunaUtils = GuideUseLunaUtils.LIZ;
            Map<String, String> mapLJIJ = guideUseLunaUtils.LJIJ(c2196341Aqr.LIZJ);
            if (mapLJIJ != null) {
                map5.putAll(mapLJIJ);
            }
            DspBaseHelper.LJIIJ().LJII();
            Map<String, String> mapLJIJI = guideUseLunaUtils.LJIJI(c2196341Aqr.LIZLLL);
            if (mapLJIJI != null) {
                map5.putAll(mapLJIJI);
            }
            map.putAll(map5);
        }
        C1919020zvd c1919020zvd = c2196311Aqo.LJ;
        if (c1919020zvd != null) {
            HashMap map6 = new HashMap();
            Long l = c1919020zvd.LIZ;
            if (l != null) {
                map6.put("collect_music_num", String.valueOf(l.longValue()));
            }
            Long l2 = c1919020zvd.LIZIZ;
            if (l2 != null) {
                map6.put("luna_music_num", String.valueOf(l2.longValue()));
            }
            map.putAll(map6);
        }
        C11H8 c11h8 = c2196311Aqo.LJFF;
        if (c11h8 != null) {
            HashMap map7 = new HashMap();
            String str25 = c11h8.LIZ;
            if (str25 != null) {
                map7.put("dsp_type", str25);
            }
            map.putAll(map7);
        }
        map.put("pop_style", String.valueOf(c2196311Aqo.LJI));
        GuideUseLunaDialogScene guideUseLunaDialogScene = c2196311Aqo.LJII;
        if (guideUseLunaDialogScene != null) {
            map.put("pop_scene", guideUseLunaDialogScene.getValue());
        }
        HashMap<String, String> map8 = c2196311Aqo.LJIIIZ;
        if (map8 != null) {
            map.putAll(map8);
        }
        return map;
    }
}
