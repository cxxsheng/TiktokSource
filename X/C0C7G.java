package X;

import com.bytedance.android.live.core.utils.LiveGameNewTagAbUtil;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0C7G, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0C7G {
    public static final /* synthetic */ int LIZ = 0;

    public static HashMap LIZIZ(IRoom iRoom) {
        Map<String, Long> linkMap;
        Long l;
        HashMap map = new HashMap();
        if (iRoom != null && iRoom.isWithLinkMic() && (iRoom.isLiveTypeAudio() || ((linkMap = iRoom.getLinkMap()) != null && (l = linkMap.get("8")) != null && l.longValue() > 0))) {
            map.put("interact_function", "chat_room");
        }
        return map;
    }

    @JvmStatic
    public static final String LIZJ(IRoom iRoom) {
        if (iRoom != null) {
            if (iRoom.isMergeVSRoom()) {
                return "is_vs";
            }
            if (iRoom.isMediaRoom()) {
                return "is_media";
            }
        }
        if (LiveGameNewTagAbUtil.isGameRoom(iRoom)) {
            return "is_game";
        }
        return "other";
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    @JvmStatic
    public static final String LIZ(C17NH c17nh) {
        if (c17nh != null) {
            String sceneName = c17nh.getSceneName();
            Intrinsics.checkNotNullExpressionValue(sceneName, "getSceneName(...)");
            switch (sceneName.hashCode()) {
                case 3165170:
                    if (sceneName.equals("game")) {
                        return "game";
                    }
                    break;
                case 93166550:
                    if (sceneName.equals("audio")) {
                        return "voice_live";
                    }
                    break;
                case 103772132:
                    if (sceneName.equals("media")) {
                        return "media";
                    }
                    break;
                case 112202875:
                    if (sceneName.equals(UGCMonitor.TYPE_VIDEO)) {
                        return "video_live";
                    }
                    break;
                case 439491086:
                    if (sceneName.equals("third_party")) {
                        return "third_party";
                    }
                    break;
            }
        }
        return "";
    }
}
