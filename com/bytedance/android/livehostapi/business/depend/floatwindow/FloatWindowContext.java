package com.bytedance.android.livehostapi.business.depend.floatwindow;

import android.os.Bundle;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class FloatWindowContext {
    public final Bundle arguments;
    public final Map<String, String> param;
    public final Room room;
    public final Pair<Integer, Integer> videoSize;

    public final Bundle getArguments() {
        return this.arguments;
    }

    public final Map<String, String> getParam() {
        return this.param;
    }

    public final Room getRoom() {
        return this.room;
    }

    public final Pair<Integer, Integer> getVideoSize() {
        return this.videoSize;
    }

    public FloatWindowContext(Room room, Pair<Integer, Integer> videoSize, Bundle arguments, Map<String, String> param) {
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(videoSize, "videoSize");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        Intrinsics.checkNotNullParameter(param, "param");
        this.room = room;
        this.videoSize = videoSize;
        this.arguments = arguments;
        this.param = param;
    }
}
