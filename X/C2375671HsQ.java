package X;

import bytedance.jvm.time.zone.ZoneOffsetTransitionRule;

/* renamed from: X.1HsQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public /* synthetic */ class C2375671HsQ {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ZoneOffsetTransitionRule.TimeDefinition.values().length];
        LIZ = iArr;
        try {
            iArr[ZoneOffsetTransitionRule.TimeDefinition.UTC.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            LIZ[ZoneOffsetTransitionRule.TimeDefinition.STANDARD.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
    }
}
