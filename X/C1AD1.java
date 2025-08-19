package X;

import com.bytedance.ies.fluent2.net.RequestType;

/* renamed from: X.1AD1, reason: invalid class name */
/* loaded from: classes42.dex */
public final /* synthetic */ class C1AD1 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[RequestType.values().length];
        iArr[RequestType.REFRESH.ordinal()] = 1;
        iArr[RequestType.APPEND.ordinal()] = 2;
        iArr[RequestType.PREPEND.ordinal()] = 3;
        LIZ = iArr;
    }
}
