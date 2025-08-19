package com.bytedance.android.gamecp.base.core.service.depend;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes35.dex */
public enum GameCPConnectionState {
    CONNECTION_UNKNOWN(1),
    CONNECTING(2),
    CONNECT_FAILED(4),
    CONNECT_CLOSED(8),
    CONNECTED(16);

    public final int mTypeValue;

    public int getTypeValue() {
        return this.mTypeValue;
    }

    @Override // java.lang.Enum
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ConnectionState{State=");
        sb.append(this.mTypeValue);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    GameCPConnectionState(int i) {
        this.mTypeValue = i;
    }
}
