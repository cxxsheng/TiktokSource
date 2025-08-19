package X;

import com.bytedance.android.xr.statemachine.RoomState;

/* renamed from: X.0xBe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public /* synthetic */ class C1813630xBe {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[RoomState.values().length];
        try {
            iArr[RoomState.ACCEPTED.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[RoomState.ONTHECALL.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[RoomState.CALLING.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[RoomState.RINGING.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[RoomState.WAITCLOSE.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        LIZ = iArr;
    }
}
