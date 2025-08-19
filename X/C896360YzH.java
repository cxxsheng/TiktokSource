package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.ugc.android.cachalot.core.model.FeedModel;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.0YzH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C896360YzH {
    public static C896350YzG LIZ(FeedModel feedModel) {
        JsonObject asJsonObject;
        JsonObject asJsonObject2;
        if (feedModel != null) {
            try {
                JsonObject businessConfigJson = feedModel.getBusinessConfigJson();
                if (businessConfigJson == null || (asJsonObject = businessConfigJson.getAsJsonObject(MiPushMessage.KEY_EXTRA)) == null || (asJsonObject2 = asJsonObject.getAsJsonObject("comment_config")) == null) {
                    return null;
                }
                return (C896350YzG) C898070Z4w.LIZ.fromJson((JsonElement) asJsonObject2, C896350YzG.class);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.dis5.mo.com236", "f", "java/lang/Exception", ProfileManager.VERSION);
                C1181120gjT.LIZJ("CommentConfig", "fail to parse CommentConfig", e);
            }
        }
        return null;
    }
}
