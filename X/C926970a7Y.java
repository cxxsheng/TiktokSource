package X;

import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.livesdk.experiment.LivePreviewMixExcludeAudio;
import com.bytedance.livesdk.experiment.LivePreviewMixLiveRoomOpt;
import com.bytedance.livesdk.experiment.livePreviewMixLiveRoomEnable;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0a7Y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C926970a7Y {
    public static final boolean LIZ = ((Boolean) livePreviewMixLiveRoomEnable.LIZ.getValue()).booleanValue();
    public static final boolean LIZIZ = ((Boolean) LivePreviewMixLiveRoomOpt.LIZ.getValue()).booleanValue();
    public static final List<String> LIZJ;

    static {
        List<String> listLIZ;
        C360201Lh c360201LhLIZ = C019Z.LIZ();
        if (c360201LhLIZ != null) {
            listLIZ = c360201LhLIZ.LIZ();
        } else {
            listLIZ = null;
        }
        LIZJ = listLIZ;
    }

    public static boolean LIZ(C920120ZwV c920120ZwV) {
        String str;
        Aweme aweme;
        AwemeRawAd awemeRawAdLIZIZ;
        if (!C920130ZwW.LIZ && LIZ) {
            List<String> list = LIZJ;
            IRoom liveRoom = null;
            if (list != null) {
                if (c920120ZwV != null) {
                    str = c920120ZwV.j;
                } else {
                    str = null;
                }
                if (CollectionsKt___CollectionsKt.contains(list, str)) {
                    if (c920120ZwV == null) {
                        aweme = null;
                    } else {
                        aweme = c920120ZwV.x2;
                        if (aweme != null) {
                            liveRoom = aweme.getLiveRoom();
                            if (liveRoom != null && (liveRoom.isMergeVSRoom() || liveRoom.isMediaRoom() || liveRoom.isPaidRoom())) {
                                return false;
                            }
                            if (aweme != null && aweme.isPaidLiveVideo()) {
                                return false;
                            }
                            if (liveRoom != null && liveRoom.isVsLive()) {
                                return false;
                            }
                        }
                    }
                    if (!C1740690vI0.LIZ() && !C0ZUU.LIZ() && (!((Boolean) LivePreviewMixExcludeAudio.LIZ.getValue()).booleanValue() || liveRoom == null || !liveRoom.isLiveTypeAudio())) {
                        C360201Lh c360201LhLIZ = C019Z.LIZ();
                        if (c360201LhLIZ != null && Intrinsics.areEqual(c360201LhLIZ.LIZIZ(), Boolean.TRUE) && aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ.isHardAd()) {
                            return false;
                        }
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
