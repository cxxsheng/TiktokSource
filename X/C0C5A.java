package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor;
import com.bytedance.android.livesdk.message.model.ILinkSettingNotifyMessage;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0C5A, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0C5A {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(ILinkSettingNotifyMessage message) throws JSONException {
        Intrinsics.checkNotNullParameter(message, "message");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("call updateLinkSettingByMsg, message = ");
        sb.append(message);
        String strRelease = StringBuilderCache.release(sb);
        ALogger.e("ttlive_link", strRelease);
        if (((Boolean) C0Q6W.G0.getValue(null, C0Q6W.LIZ[316])).booleanValue() && C309430Bxq.LJJI()) {
            TalkRoomBusinessFullLinkMonitor.LIZ.getClass();
            TalkRoomBusinessFullLinkMonitor.LJJJJLL(strRelease, "from LinkSettingNotifyMessage");
        }
    }

    public static void LIZ(C12M5 response, String source) {
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(source, "source");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("call updateLinkSettingByApi, source = ");
        sb.append(source);
        sb.append(", logId = ");
        sb.append(response.logId);
        sb.append(", responseData = ");
        sb.append(response.LIZJ);
        String strRelease = StringBuilderCache.release(sb);
        ALogger.e("ttlive_link", strRelease);
        if (((Boolean) C0Q6W.G0.getValue(null, C0Q6W.LIZ[316])).booleanValue() && C309430Bxq.LJJI()) {
            TalkRoomBusinessFullLinkMonitor.LIZ.getClass();
            TalkRoomBusinessFullLinkMonitor.LJJJJLL(strRelease, source);
        }
    }
}
