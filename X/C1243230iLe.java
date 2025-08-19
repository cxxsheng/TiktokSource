package X;

import com.bytedance.timon.network.api.model.PathMatchType;

/* renamed from: X.0iLe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final /* synthetic */ class C1243230iLe {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PathMatchType.values().length];
        LIZ = iArr;
        iArr[PathMatchType.PathMatchTypeAllEqual.ordinal()] = 1;
        iArr[PathMatchType.PathMatchTypePathReg.ordinal()] = 2;
        iArr[PathMatchType.PathMatchTypeHostReg.ordinal()] = 3;
        iArr[PathMatchType.PathMatchTypeHostPathReg.ordinal()] = 4;
    }
}
