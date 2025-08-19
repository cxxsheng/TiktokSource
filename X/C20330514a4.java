package X;

import com.bytedance.sync.v4.protocal.Flag;

/* renamed from: X.14a4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public /* synthetic */ class C20330514a4 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[Flag.values().length];
        iArr[Flag.Sync.ordinal()] = 1;
        iArr[Flag.Poll.ordinal()] = 2;
        iArr[Flag.Data.ordinal()] = 3;
        iArr[Flag.FIN.ordinal()] = 4;
        LIZ = iArr;
    }
}
