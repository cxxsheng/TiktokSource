package X;

import com.bytedance.ott.sourceui.api.CastSourceUIManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.teen.TeenAlbumInfo;
import com.ss.android.ugc.aweme.teen.commonfeed.api.mob.MobParams;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0k9q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1312790k9q {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(JSONObject jSONObject, Aweme aweme, String str, MobParams mobParams) throws JSONException {
        String requestId;
        String albumId;
        String uid;
        Integer numValueOf;
        Integer numValueOf2;
        Integer numValueOf3;
        Video video;
        Video video2;
        HashMap<String, String> extraMob;
        User author;
        TeenAlbumInfo teenAlbumInfo;
        if (aweme == null || (requestId = aweme.getRequestId()) == null) {
            requestId = "";
        }
        jSONObject.put("position_name", "teen");
        jSONObject.put("impr_id", requestId);
        jSONObject.put("log_pb", C1972707hK.LIZ.LIZIZ(requestId));
        jSONObject.put("aweme_enter_from", str);
        jSONObject.put("group_id", C1311660k81.LIZIZ(aweme));
        Integer numValueOf4 = null;
        if (aweme != null && (teenAlbumInfo = aweme.teenAlbumInfo) != null) {
            albumId = teenAlbumInfo.getAlbumId();
        } else {
            albumId = null;
        }
        jSONObject.put("album_id", albumId);
        if (aweme != null && (author = aweme.getAuthor()) != null) {
            uid = author.getUid();
        } else {
            uid = null;
        }
        jSONObject.put("author_id", uid);
        jSONObject.put("is_screen_cast", CastSourceUIManager.INSTANCE.isCasting() ? 1 : 0);
        jSONObject.put("scene_id", 103);
        if (mobParams != null && (extraMob = mobParams.getExtraMob()) != null) {
            for (Map.Entry<String, String> entry : extraMob.entrySet()) {
                jSONObject.put(entry.getKey(), entry.getValue());
            }
        }
        if (aweme != null && (video2 = aweme.getVideo()) != null) {
            numValueOf = Integer.valueOf(video2.getHeight());
        } else {
            numValueOf = null;
        }
        jSONObject.put("item_height", numValueOf);
        if (aweme != null && (video = aweme.getVideo()) != null) {
            numValueOf2 = Integer.valueOf(video.getWidth());
        } else {
            numValueOf2 = null;
        }
        jSONObject.put("item_width", numValueOf2);
        if (aweme != null) {
            Video video3 = aweme.getVideo();
            if (video3 != null) {
                numValueOf3 = Integer.valueOf(video3.getHeight());
            } else {
                numValueOf3 = null;
                if (aweme != null) {
                }
                if (numValueOf3 == null && numValueOf4 != null && numValueOf4.intValue() > 0) {
                    if (numValueOf3.intValue() / numValueOf4.intValue() < 1) {
                        jSONObject.put("group_type", "landscape");
                        return;
                    } else {
                        jSONObject.put("group_type", "no_landscape");
                        return;
                    }
                }
                return;
            }
            Video video4 = aweme.getVideo();
            if (video4 != null) {
                numValueOf4 = Integer.valueOf(video4.getWidth());
            }
            if (numValueOf3 == null) {
            }
        }
    }

    public static void LIZIZ(String str, JSONObject jSONObject, Aweme aweme, String str2, MobParams mobParams) {
        if (aweme == null) {
            C1312800k9r.a.getClass();
            LIZ(jSONObject, C1312800k9r.f, C1312800k9r.h, C1312800k9r.i);
        } else {
            LIZ(jSONObject, aweme, str2, mobParams);
        }
        CastSourceUIManager.INSTANCE.sendCastSDKLog(str, jSONObject);
    }
}
