package X;

import com.bytedance.ies.fluent2.net.RequestType;

/* renamed from: X.1AD2, reason: invalid class name */
/* loaded from: classes42.dex */
public /* synthetic */ class C1AD2 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[RequestType.values().length];
        iArr[RequestType.REFRESH.ordinal()] = 1;
        iArr[RequestType.PREPEND.ordinal()] = 2;
        iArr[RequestType.APPEND.ordinal()] = 3;
        LIZ = iArr;
    }
}
