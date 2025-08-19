package X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdk.schema.interfaces.ILiveActionHandler;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nff, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public abstract class AbstractC1447840nff {
    public abstract C1447890nfk LIZ(Activity activity, String str);

    public abstract Intent LIZIZ(Context context, Room room, C1447890nfk c1447890nfk);

    public static void LIZJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Uri uri = Uri.parse("sslocal://video_record?record_type=live&record_tab_only=true");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startLive ");
        sb.append(uri);
        ALogger.d("LiveBroadcastMultiProcessRestartHelper", StringBuilderCache.release(sb));
        ((IBaseLiveActionHandler) ServiceManager.LJIIJ(ILiveActionHandler.class)).handle(context, uri);
    }

    public static void LIZLLL(Activity activity, Room room, C1447890nfk c1447890nfk) {
        String str;
        Bundle extras;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Intent intent = activity.getIntent();
        if (intent != null && (extras = intent.getExtras()) != null) {
            linkedHashMap.put("multi_start_time", String.valueOf(c1447890nfk.LIZJ()));
            linkedHashMap.put("middle_create_time", String.valueOf(extras.getLong("extra_multi_process_middle_activity_on_create_timestamp", 0L)));
            linkedHashMap.put("middle_jump_time", String.valueOf(extras.getLong("extra_multi_process_middle_activity_on_end_timestamp", 0L)));
            linkedHashMap.put("multi_end_time", String.valueOf(System.currentTimeMillis()));
        }
        linkedHashMap.put("room_id", String.valueOf(room.getId()));
        linkedHashMap.put("anchor_id", room.getAnchorId());
        linkedHashMap.put("restart_type", "0");
        linkedHashMap.put("restart_duration", String.valueOf(System.currentTimeMillis() - c1447890nfk.LIZJ()));
        LiveMode streamType = room.getStreamType();
        if (streamType != null) {
            str = streamType.sceneName;
        } else {
            str = null;
        }
        linkedHashMap.put("live_type", String.valueOf(str));
        C2359291HGy.LIZLLL().sendLog("livesdk_live_multiprocess_restart_end", linkedHashMap, new Object[0]);
    }
}
