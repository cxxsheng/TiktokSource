package X;

import android.os.Bundle;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrlExtra;
import com.bytedance.android.livesdkapi.feed.ArgumentsBuilder;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0a90, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C927870a90 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Bundle bundle, Room room) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(room, "room");
        bundle.putString("live.intent.extra.PULL_STREAM_URL", room.buildPullUrl());
        bundle.putSerializable("live.intent.extra.PULL_ORIGIN_STREAM_URL", room.getStreamUrl());
        bundle.putString("live.intent.extra.PULL_SDK_PARAMS", room.getSdkParams());
        bundle.putString("live.intent.extra.PULL_STREAM_DATA", room.getMultiStreamData());
        bundle.putString("live.intent.extra.PULL_DEFAULT_RESOLUTION", room.getMultiStreamDefaultQualitySdkKey());
        ArgumentsBuilder.LIZLLL(bundle, room);
        StreamUrlExtra.SrConfig srConfig = room.getStreamUrlExtraSafely().getSrConfig();
        if (srConfig != null) {
            bundle.putBoolean("live.intent.extra.EXTRA_STREAM_SR_ENABLED", srConfig.isEnabled());
            bundle.putBoolean("live.intent.extra.EXTRA_STREAM_SR_ANTI_ALIAS", srConfig.isAntiAlias());
            bundle.putInt("live.intent.extra.EXTRA_STREAM_SR_STRENGTH", srConfig.strength);
        }
        bundle.putInt("live.intent.extra.STREAM_TYPE", room.getStreamType().ordinal());
        bundle.putString("live.intent.extra.PRIVATE_INFO", room.getPrivateInfo());
    }

    /* JADX WARN: Removed duplicated region for block: B:268:0x0551  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x06be  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(android.content.Context r27, X.C939740aS9 r28, X.C142A r29, android.graphics.Rect r30, int r31, long r32, X.C1281390jLC r34, boolean r35) {
        /*
            Method dump skipped, instructions count: 1730
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C927870a90.LIZIZ(android.content.Context, X.0aS9, X.142A, android.graphics.Rect, int, long, X.0jLC, boolean):void");
    }
}
