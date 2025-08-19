package com.bytedance.android.livesdk.interactivity.api.utils;

import X.C1589980rMv;

/* loaded from: classes27.dex */
public final class PSTopMessagePayload {
    public static final C1589980rMv Companion = new Object() { // from class: X.0rMv
    };
    public long actualRoomId;
    public byte[] payload;

    public final long getActualRoomId() {
        return this.actualRoomId;
    }

    public final byte[] getPayload() {
        return this.payload;
    }

    public final void setActualRoomId(long j) {
        this.actualRoomId = j;
    }

    public final void setPayload(byte[] bArr) {
        this.payload = bArr;
    }

    public PSTopMessagePayload(byte[] bArr) {
        this.payload = bArr;
    }
}
