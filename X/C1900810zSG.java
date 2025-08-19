package X;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.DigestUtils;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.musicStream.MusicSupportStreamDownload;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.StickPointMusicAlg;
import com.ss.android.ugc.aweme.upload.UploadScene;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import java.io.File;
import java.io.IOException;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0zSG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1900810zSG {
    public static String LIZ;
    public static final String LIZIZ;
    public static boolean LIZJ;
    public static String[] LIZLLL;

    public static String LJII() {
        return LIZ;
    }

    public static boolean LIZ() {
        return ABManager.getInstance().getBooleanValue(true, "enable_music_smart_stick_point", 31744, false);
    }

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C1FEY.LIZ);
        sb.append("aiCutData.txt");
        LIZIZ = StringBuilderCache.release(sb);
    }

    public static int LJI() {
        int i = 20;
        int intValue = ABManager.getInstance().getIntValue(true, "music_smart_stick_point_max_music_duration", 31744, 20);
        if (intValue > 0) {
            i = intValue;
        }
        return i * 1000;
    }

    public static String LIZIZ(Context context) {
        Resources resources;
        if (context != null && (resources = context.getResources()) != null) {
            return resources.getString(R.string.__res_0x7f11080f, 35);
        }
        return null;
    }

    public static String LJ(AVMusic aVMusic) {
        if (aVMusic != null && aVMusic.getStickPointMusicAlg() != null) {
            return aVMusic.getStickPointMusicAlg().getDefaultLocalPath();
        }
        return "";
    }

    public static String LIZLLL(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        String strLJII = C2268221DjV.LIZ().LJLJLLL().LJII();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strLJII);
        sb.append(DigestUtils.md5Hex(Uri.parse(str).getPath()));
        sb.append(".json");
        return StringBuilderCache.release(sb);
    }

    public static String LJFF(AVMusic aVMusic) {
        String strLIZ = null;
        if (aVMusic == null || TextUtils.isEmpty(aVMusic.getMusicId())) {
            return null;
        }
        if (FileUtils.LIZJ(aVMusic.path)) {
            return aVMusic.path;
        }
        if (MusicSupportStreamDownload.LIZ()) {
            UrlModel urlModel = aVMusic.playUrl;
            if (urlModel != null) {
                strLIZ = C414940G8r.LIZ(urlModel);
            }
            aVMusic.path = strLIZ;
            return strLIZ;
        }
        return C2268221DjV.LIZ().LJLJLLL().LJIJJLI(aVMusic);
    }

    public static String LIZJ(AVMusic aVMusic) throws JSONException {
        if (aVMusic == null) {
            return "music == null";
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("music_id", aVMusic.getMusicId());
            if (aVMusic.getStickPointMusicAlg() != null) {
                jSONObject.put("AO_url", aVMusic.getStickPointMusicAlg().getVeBeatsUrl());
                jSONObject.put("C_url", aVMusic.getStickPointMusicAlg().getDownBeatsUrl());
                jSONObject.put("A1_url", aVMusic.getStickPointMusicAlg().getNoStrengthBeatsUrl());
                jSONObject.put("man_mode_url", aVMusic.getStickPointMusicAlg().getManModeBeatsUrl());
            } else {
                jSONObject.put("no_url", aVMusic.getId());
            }
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNull(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.cut2.sti2.sti18", "getMonitorMusicInfo", "java/lang/Exception", ProfileManager.VERSION);
            return BgAudioManagerClient.API_CALLBACK_EXCEPTION;
        }
    }

    public static void LJIIIIZZ(AVMusic aVMusic) {
        UrlModel urlModel;
        List<String> urlList;
        if (aVMusic == null) {
            return;
        }
        StickPointMusicAlg stickPointMusicAlg = new StickPointMusicAlg();
        stickPointMusicAlg.setMusicId(aVMusic.getMusicId());
        aVMusic.setStickPointMusicAlg(stickPointMusicAlg);
        String path = aVMusic.getPath();
        if ((path == null || path.length() == 0) && ((urlModel = aVMusic.playUrl) == null || (urlList = urlModel.getUrlList()) == null || (path = (String) CollectionsKt___CollectionsKt.getOrNull(urlList, 0)) == null)) {
            path = "";
        }
        stickPointMusicAlg.setDefaultLocalUrl(path);
        stickPointMusicAlg.setDefaultLocalPath(LIZLLL(stickPointMusicAlg.getDefaultLocalUrl()));
        String str = aVMusic.extra;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("beats");
            if (jSONObjectOptJSONObject != null) {
                stickPointMusicAlg.setVeBeatsUrl(jSONObjectOptJSONObject.optString("audio_effect_onset"));
                stickPointMusicAlg.setDownBeatsUrl(jSONObjectOptJSONObject.optString("merged_beats"));
                stickPointMusicAlg.setNoStrengthBeatsUrl(jSONObjectOptJSONObject.optString("beats_tracker"));
                stickPointMusicAlg.setDownBeatsPath(LIZLLL(stickPointMusicAlg.getDownBeatsUrl()));
                stickPointMusicAlg.setVeBeatsPath(LIZLLL(stickPointMusicAlg.getVeBeatsUrl()));
                stickPointMusicAlg.setNoStrengthBeatsPath(LIZLLL(stickPointMusicAlg.getNoStrengthBeatsUrl()));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.cut2.sti2.sti18", "pamualgi", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        try {
            JSONObject jSONObjectOptJSONObject2 = new JSONObject(str).optJSONObject("douyin_beats_info");
            if (jSONObjectOptJSONObject2 != null) {
                stickPointMusicAlg.setMinSeg(jSONObjectOptJSONObject2.optInt("min_video_num"));
                stickPointMusicAlg.setMaxSeg(jSONObjectOptJSONObject2.optInt("max_video_num"));
                stickPointMusicAlg.setAlgType(jSONObjectOptJSONObject2.optInt("type"));
                stickPointMusicAlg.setManModeBeatsUrl(jSONObjectOptJSONObject2.optString("man_made_beats"));
                stickPointMusicAlg.setManModeBeatsPath(LIZLLL(stickPointMusicAlg.getManModeBeatsUrl()));
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sho.cut2.sti2.sti18", "pamualgi", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
    }

    public static void LJIIIZ(C0S1H c0s1h, InterfaceC1900860zSL interfaceC1900860zSL) throws IOException {
        if (c0s1h != null) {
            File file = new File(LIZIZ);
            String path = file.getPath();
            Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
            if (!file.exists()) {
                file.createNewFile();
            }
            int iLLI = c0s1h.LLI(path);
            if (iLLI != 0) {
                interfaceC1900860zSL.LIZ(new Throwable(String.valueOf(iLLI)));
                return;
            }
            int iLJLJJLL = c0s1h.LJLJJLL(path);
            if (iLJLJJLL != 0) {
                interfaceC1900860zSL.LIZ(new Throwable(String.valueOf(iLJLJJLL)));
                return;
            } else {
                C1374160lkp.LIZ(interfaceC1900860zSL, UploadScene.SmartStickPoint, path, AFLambdaS362S0000000_9.get$arr$(569));
                return;
            }
        }
        interfaceC1900860zSL.LIZ(null);
    }
}
