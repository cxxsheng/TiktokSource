package X;

import com.bytedance.android.btm.impl.page.lifecycle.ResumeFilterReason;

/* renamed from: X.1F0c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final /* synthetic */ class C2303951F0c {
    public static final /* synthetic */ int[] LIZ;

    static {
        ResumeFilterReason.values();
        ResumeFilterReason.values();
        ResumeFilterReason.values();
        ResumeFilterReason.values();
        int[] iArr = new int[ResumeFilterReason.values().length];
        LIZ = iArr;
        iArr[ResumeFilterReason.AppBackground.ordinal()] = 1;
        iArr[ResumeFilterReason.NotTopActivity.ordinal()] = 2;
        iArr[ResumeFilterReason.FragmentNotAttach.ordinal()] = 3;
        iArr[ResumeFilterReason.Invisible.ordinal()] = 4;
        iArr[ResumeFilterReason.NativeStateError.ordinal()] = 5;
    }
}
