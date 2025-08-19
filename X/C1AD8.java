package X;

import com.bytedance.ies.fluent.net.RequestType;

/* renamed from: X.1AD8, reason: invalid class name */
/* loaded from: classes42.dex */
public /* synthetic */ class C1AD8 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[RequestType.values().length];
        iArr[RequestType.REFRESH.ordinal()] = 1;
        iArr[RequestType.INIT.ordinal()] = 2;
        iArr[RequestType.LOAD_BEFORE.ordinal()] = 3;
        iArr[RequestType.LOAD_MORE.ordinal()] = 4;
        LIZ = iArr;
    }
}
