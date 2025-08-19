package com.bytedance.android.live.core.utils;

import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import kotlin.jvm.JvmStatic;

/* loaded from: classes34.dex */
public final class LiveGameNewTagAbUtil {
    static {
        new LiveGameNewTagAbUtil();
    }

    @JvmStatic
    public static final boolean isGameRoom(IRoom iRoom) {
        if (iRoom == null || iRoom.isGameRoom() != 1) {
            return false;
        }
        return true;
    }
}
