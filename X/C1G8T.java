package X;

import com.bytedance.multi.rpc.annotation.HttpMethod;

/* renamed from: X.1G8T, reason: invalid class name */
/* loaded from: classes47.dex */
public final /* synthetic */ class C1G8T {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[HttpMethod.values().length];
        iArr[HttpMethod.GET.ordinal()] = 1;
        iArr[HttpMethod.POST.ordinal()] = 2;
        iArr[HttpMethod.FORM.ordinal()] = 3;
        iArr[HttpMethod.UNKNOWN.ordinal()] = 4;
        LIZ = iArr;
    }
}
