package X;

import android.os.Bundle;
import com.bytedance.android.livesdk.chatroom.replay_api.model.ReplayVideoPositionInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.072K, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C072K {
    public static ReplayVideoPositionInfo LIZ(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        return new ReplayVideoPositionInfo(bundle.getLong("live.intent.extra.VS_START_PLAY_POSITION", -1L) * 1000, bundle.getLong("live.intent.extra.VS_START_HIGHLIGHT_POSITION", -1L) * 1000, bundle.getBoolean("live.intent.extra.VS_START_HIGHLIGHT_STANDARD", false), bundle.getBoolean("live.intent.extra.VS_START_POSITION_FIRST", true));
    }
}
