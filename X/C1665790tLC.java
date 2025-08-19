package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.player.sdk.api.IPlayer;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0tLC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1665790tLC {
    public static String LIZ(InterfaceC1653220t0v interfaceC1653220t0v, String str) {
        IPlayer.VideoMediaMeta videoMediaMetaLJFF;
        IPlayer.VideoMediaMeta videoMediaMeta = null;
        if (interfaceC1653220t0v != null && (videoMediaMetaLJFF = interfaceC1653220t0v.LJFF()) != null) {
            videoMediaMeta = videoMediaMetaLJFF;
        }
        return LIZIZ(videoMediaMeta, str);
    }

    public static String LIZIZ(IPlayer.VideoMediaMeta videoMediaMeta, String str) {
        if (videoMediaMeta != null && !TextUtils.isEmpty(videoMediaMeta.LIZ)) {
            try {
                return JSONObjectProtectorUtils.getString(new JSONObject(videoMediaMeta.LIZ), str);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vi.vid55", "gvimedstrmet1vaimp", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        return null;
    }
}
