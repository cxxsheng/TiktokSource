package X;

import com.ss.ugc.live.sdk.platform.network.ws.base.LiveWsConnectState;

/* renamed from: X.11KC, reason: invalid class name */
/* loaded from: classes35.dex */
public final /* synthetic */ class C11KC {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[LiveWsConnectState.values().length];
        LIZ = iArr;
        iArr[LiveWsConnectState.CONNECTING.ordinal()] = 1;
        iArr[LiveWsConnectState.CONNECT_FAILED.ordinal()] = 2;
        iArr[LiveWsConnectState.CONNECT_CLOSED.ordinal()] = 3;
        iArr[LiveWsConnectState.CONNECTED.ordinal()] = 4;
    }
}
