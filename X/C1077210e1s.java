package X;

import com.GlobalProxyLancet;
import com.bytedance.android.ad.sdk.utils.ExtensionsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.dsp.DspBaseHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.ugc.aweme.CommonAnchorBasicInfoStruct;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0e1s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1077210e1s {
    public static HashMap LIZ(Aweme aweme, CommonAnchorBasicInfoStruct commonAnchorBasicInfoStruct, QUIModuleBusinessScene qUIModuleBusinessScene, HashMap map) {
        int i;
        Music music;
        String str;
        String str2;
        String str3;
        String mid;
        Music music2;
        String mid2 = null;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
        if (qUIModuleBusinessScene == null) {
            i = -1;
        } else {
            try {
                i = C1077200e1r.LIZ[qUIModuleBusinessScene.ordinal()];
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.an.fra1.im.mu.fee310", "apancurp", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        if (i != 1) {
            str = "";
        } else {
            str = "feed_related_detail";
        }
        if (commonAnchorBasicInfoStruct == null || (str2 = commonAnchorBasicInfoStruct.tracerInfo) == null) {
            str2 = "";
        }
        JSONObject jSONObject = new JSONObject(str2);
        if (DspBaseHelper.LJIIJ().LJFF(false)) {
            str3 = ProfileManager.VERSION;
        } else {
            str3 = "0";
        }
        jSONObject.put("is_install_luna", str3);
        if (aweme == null || (music2 = aweme.getMusic()) == null) {
            mid = null;
        } else {
            mid = music2.getMid();
        }
        jSONObject.put("music_id", String.valueOf(mid));
        jSONObject.put("is_from_common_anchor_info", ProfileManager.VERSION);
        jSONObject.put("show_source", str);
        if (map != null) {
            ExtensionsKt.putAll(jSONObject, map);
        }
        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNull(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        Pair[] pairArr = new Pair[3];
        if (aweme != null && (music = aweme.getMusic()) != null) {
            mid2 = music.getMid();
        }
        pairArr[0] = TuplesKt.to("music_id", String.valueOf(mid2));
        pairArr[1] = TuplesKt.to("position_cert_id", "54237442");
        pairArr[2] = TuplesKt.to("log_extra", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        return MapsKt__MapsKt.hashMapOf(pairArr);
    }
}
