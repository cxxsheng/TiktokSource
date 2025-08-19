package X;

import com.bytedance.ug.sdk.luckydog.link.ws.LiveWsConnectState;

/* renamed from: X.11KB, reason: invalid class name */
/* loaded from: classes35.dex */
public final /* synthetic */ class C11KB {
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
