package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.ugc.aweme.MusicCardInfo;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.03BK, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03BK {
    public static final C03BK LIZ = new C03BK();

    @JvmStatic
    public static final HashMap<String, String> LIZ(Aweme aweme) {
        String str;
        String mid;
        HashMap<String, String> map = new HashMap<>();
        if (aweme != null) {
            MusicCardInfo musicCardInfo = aweme.musicCardInfo;
            String str2 = "";
            if (musicCardInfo == null || (str = musicCardInfo.songId) == null) {
                str = "";
            }
            map.put("meta_song_id", str);
            Music music = aweme.getMusic();
            if (music != null && (mid = music.getMid()) != null) {
                str2 = mid;
            }
            map.put("music_id", str2);
        }
        return map;
    }

    @JvmStatic
    public static final HashMap<String, String> LIZIZ(Aweme aweme) {
        HashMap map;
        HashMap<String, String> map2 = new HashMap<>();
        if (aweme != null) {
            map2.putAll(LIZ(aweme));
            String groupIdForMob = aweme.getGroupIdForMob();
            if (groupIdForMob == null) {
                groupIdForMob = "";
            }
            map2.put("group_id", groupIdForMob);
            map2.put("author_id", aweme.getAuthorUid());
            map2.put("aweme_type", String.valueOf(aweme.getAwemeType()));
            Music music = aweme.getMusic();
            if (music != null) {
                LIZ.getClass();
                try {
                    map = new HashMap();
                    String extra = music.getExtra();
                    if (extra != null) {
                        JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(new JSONObject(extra), "track_params");
                        Iterator<String> itKeys = jSONObject.keys();
                        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            try {
                                Result.m1866constructorimpl((String) map.put(next, jSONObject.get(next).toString()));
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.ut.mus55", "gmumexd", "java/lang/Throwable", ProfileManager.VERSION);
                                Result.m1866constructorimpl(ResultKt.createFailure(th));
                            }
                        }
                    }
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.f.ut.mus55", "gmumexd", "java/lang/Throwable", ProfileManager.VERSION);
                    Object objCreateFailure = ResultKt.createFailure(th2);
                    Result.m1866constructorimpl(objCreateFailure);
                    HashMap map3 = new HashMap();
                    if (Result.m1872isFailureimpl(objCreateFailure)) {
                        objCreateFailure = map3;
                    }
                    map = (HashMap) objCreateFailure;
                }
                map2.putAll(map);
            }
        }
        return map2;
    }
}
