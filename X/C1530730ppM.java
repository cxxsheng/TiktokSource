package X;

import com.bytedance.forest.model.ErrorInfo;

/* renamed from: X.0ppM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final /* synthetic */ class C1530730ppM {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ErrorInfo.Type.values().length];
        LIZ = iArr;
        iArr[ErrorInfo.Type.Memory.ordinal()] = 1;
        iArr[ErrorInfo.Type.Gecko.ordinal()] = 2;
        iArr[ErrorInfo.Type.Builtin.ordinal()] = 3;
        iArr[ErrorInfo.Type.CDN.ordinal()] = 4;
        iArr[ErrorInfo.Type.PostProcess.ordinal()] = 5;
    }
}
