package X;

import com.bytedance.common.wschannel.event.ConnectionState;

/* renamed from: X.11K7, reason: invalid class name */
/* loaded from: classes35.dex */
public final /* synthetic */ class C11K7 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ConnectionState.values().length];
        LIZ = iArr;
        iArr[ConnectionState.CONNECTION_UNKNOWN.ordinal()] = 1;
        iArr[ConnectionState.CONNECTING.ordinal()] = 2;
        iArr[ConnectionState.CONNECT_FAILED.ordinal()] = 3;
        iArr[ConnectionState.CONNECT_CLOSED.ordinal()] = 4;
        iArr[ConnectionState.CONNECTED.ordinal()] = 5;
    }
}
