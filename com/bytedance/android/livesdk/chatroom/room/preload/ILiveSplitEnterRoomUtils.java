package com.bytedance.android.livesdk.chatroom.room.preload;

import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public interface ILiveSplitEnterRoomUtils {
    void LIZ(Long l);

    boolean enableInnerPreload();

    boolean enableSplitEnterRoom();

    boolean enableSplitForInner();

    boolean enableSplitReplaceForInner();

    boolean needInvokeInnerPreload(int i, int i2);

    void onPageScrolled(int i, int i2, int i3, int i4, Object obj);

    void preloadBeforehand(IRoom iRoom, Object obj);

    /* loaded from: classes16.dex */
    public static final class Utils {
        public static final Utils INSTANCE = new Utils();

        public final boolean isNotNullOrEmpty(String str) {
            if (str != null && str.length() > 0) {
                return true;
            }
            return false;
        }

        public final JSONObject toJSONObjectOrNull(String str) {
            try {
                if (isNotNullOrEmpty(str)) {
                    return new JSONObject(str);
                }
                return null;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.r.pre1.ili2", "tjsonobornu", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        }
    }
}
