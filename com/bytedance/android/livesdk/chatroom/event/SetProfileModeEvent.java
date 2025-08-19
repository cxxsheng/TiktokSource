package com.bytedance.android.livesdk.chatroom.event;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class SetProfileModeEvent {
    public final String LIZ;
    public final long LIZIZ;
    public final long LIZJ;
    public final long LIZLLL;

    public final String getUserId() {
        return this.LIZ;
    }

    public SetProfileModeEvent(String userId, long j, long j2, long j3) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        this.LIZ = userId;
        this.LIZIZ = j;
        this.LIZJ = j2;
        this.LIZLLL = j3;
    }
}
