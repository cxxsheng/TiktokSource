package X;

import com.ixigua.videomanage.entity.CreateVideoItem;
import kotlin.jvm.JvmStatic;

/* renamed from: X.1G3f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2330241G3f {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final String LIZ(CreateVideoItem createVideoItem) {
        if (createVideoItem == null) {
            return "";
        }
        switch (createVideoItem.mStatus) {
            case 2:
                return "published";
            case 3:
                return "unPassed";
            case 4:
                return "draft";
            case 5:
                return "hide";
            case 6:
                return "verifying";
            case 7:
                return "UndateVerifying";
            case 8:
                return "TimerPublish";
            case 9:
                return "delete";
            case 10:
                return "transcoding";
            case 11:
            case 13:
            default:
                return "unkonwn";
            case 12:
                return "mixing";
            case 14:
                return "ImproperPublic";
        }
    }
}
