package X;

import rx.Notification;

/* renamed from: X.1H74, reason: invalid class name */
/* loaded from: classes48.dex */
public /* synthetic */ class C1H74 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[Notification.Kind.values().length];
        LIZ = iArr;
        try {
            iArr[Notification.Kind.OnNext.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            LIZ[Notification.Kind.OnError.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            LIZ[Notification.Kind.OnCompleted.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
    }
}
