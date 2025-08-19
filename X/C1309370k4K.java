package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoControl;
import com.ss.android.ugc.aweme.teen.TeenAlbumInfo;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0k4K, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1309370k4K {
    public static final boolean LIZIZ(Aweme aweme) {
        if (aweme == null || aweme.teenHotSpot == null) {
            return false;
        }
        return true;
    }

    public static final String LJII(Aweme aweme) {
        if (LJ(aweme)) {
            return "xigua";
        }
        return "aweme";
    }

    public static final boolean LIZLLL(Aweme aweme) {
        String albumId;
        TeenAlbumInfo teenAlbumInfo;
        if (aweme != null && (teenAlbumInfo = aweme.teenAlbumInfo) != null) {
            albumId = teenAlbumInfo.getAlbumId();
        } else {
            albumId = null;
        }
        return !TextUtils.isEmpty(albumId);
    }

    public static final boolean LJ(Aweme aweme) {
        TeenAlbumInfo teenAlbumInfo;
        Integer source;
        if (aweme == null || (teenAlbumInfo = aweme.teenAlbumInfo) == null || (source = teenAlbumInfo.getSource()) == null || source.intValue() != 2) {
            return false;
        }
        return true;
    }

    public static final String LJIIIIZZ(TeenAlbumInfo teenAlbumInfo) {
        Integer source;
        if (teenAlbumInfo != null && (source = teenAlbumInfo.getSource()) != null && source.intValue() == 2) {
            return "xigua";
        }
        return "aweme";
    }

    public static final String LIZ(Aweme aweme, String key) {
        String strOptString;
        boolean z;
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            String extra = aweme.getExtra();
            if (extra != null) {
                strOptString = new JSONObject(extra).optString(key);
            } else {
                strOptString = null;
            }
            boolean z2 = false;
            if (strOptString != null) {
                if (strOptString.length() != 0) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    z2 = true;
                }
            }
            if (z2) {
                return null;
            }
            return strOptString;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.com12.ext5.AwemeExtKt", "gexp", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static final boolean LIZJ(Aweme aweme, String str) {
        String videoId;
        if (aweme == null) {
            return false;
        }
        if (TextUtils.equals(aweme.getAid(), str)) {
            return true;
        }
        Video video = aweme.getVideo();
        if (video != null) {
            videoId = video.getVideoId();
        } else {
            videoId = null;
        }
        if (!TextUtils.equals(videoId, str)) {
            return false;
        }
        return true;
    }

    public static final boolean LJI(Aweme aweme, boolean z) {
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        if (C21629519e6.LJJJIL(aweme)) {
            return false;
        }
        if (z) {
            Video video = aweme.getVideo();
            if (video == null || video.getDuration() <= 30000) {
                return false;
            }
        } else {
            VideoControl videoControl = aweme.getVideoControl();
            if (videoControl == null || videoControl.showProgressBar == 0) {
                return false;
            }
        }
        return true;
    }

    public static final void LJFF(Aweme aweme, String str, String str2) throws JSONException {
        JSONObject jSONObject;
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        try {
            String extra = aweme.getExtra();
            if (extra != null) {
                jSONObject = new JSONObject(extra);
            } else {
                jSONObject = new JSONObject();
            }
            jSONObject.put(str, str2);
            aweme.setExtra(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.com12.ext5.AwemeExtKt", "putExtraParams", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
