package X;

import com.ss.android.ugc.aweme.property.EnableRecordChangeRatioRemember;
import com.ss.android.ugc.aweme.shortvideo.record.Ratio;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0R9S, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0R9S {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZJ(String tag, boolean z, Ratio ratio) {
        Ratio defaultRatio = Ratio.RATIO_9_TO_16;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(defaultRatio, "defaultRatio");
        if (ratio != null) {
            if (ratio == Ratio.RATIO_1_TO_1) {
                return true;
            }
            return false;
        }
        if (!((Boolean) EnableRecordChangeRatioRemember.LIZ.getValue()).booleanValue() && !z) {
            if (defaultRatio == Ratio.RATIO_1_TO_1) {
                return true;
            }
            return false;
        }
        if (LIZ(defaultRatio, tag, z) == Ratio.RATIO_1_TO_1) {
            return true;
        }
        return false;
    }

    public static boolean LJFF(String tag, boolean z, Ratio ratio) {
        Ratio defaultRatio = Ratio.RATIO_9_TO_16;
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(defaultRatio, "defaultRatio");
        if (ratio != null) {
            if (ratio == defaultRatio) {
                return true;
            }
            return false;
        }
        if ((!((Boolean) EnableRecordChangeRatioRemember.LIZ.getValue()).booleanValue() && !z) || LIZ(defaultRatio, tag, z) == defaultRatio) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.ugc.aweme.shortvideo.record.Ratio LIZ(com.ss.android.ugc.aweme.shortvideo.record.Ratio r3, java.lang.String r4, boolean r5) {
        /*
            java.lang.String r0 = "tag"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = "defaultRatio"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.property.EnableRecordChangeRatioRemember.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L1b
            if (r5 != 0) goto L1b
            return r3
        L1b:
            X.1FUh r1 = X.C2311791FUg.LIZIZ()
            if (r1 == 0) goto L44
            com.ss.ugc.aweme.creation.settings.CameraSettingsKey r0 = com.ss.ugc.aweme.creation.settings.CameraSettingsKey.RecordRatio
            com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsItem r2 = r1.getSettingItem(r0)
            if (r2 == 0) goto L44
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r4)
            r0 = 44
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.Object r0 = r2.getValue(r0)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 != 0) goto L48
        L44:
            java.lang.String r0 = r3.toString()
        L48:
            com.ss.android.ugc.aweme.shortvideo.record.Ratio r0 = com.ss.android.ugc.aweme.shortvideo.record.Ratio.valueOf(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0R9S.LIZ(com.ss.android.ugc.aweme.shortvideo.record.Ratio, java.lang.String, boolean):com.ss.android.ugc.aweme.shortvideo.record.Ratio");
    }

    public static boolean LIZLLL(String tag, Ratio defaultRatio, boolean z, Ratio ratio) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(defaultRatio, "defaultRatio");
        if (ratio != null) {
            if (ratio == Ratio.RATIO_3_TO_4) {
                return true;
            }
            return false;
        }
        if (!((Boolean) EnableRecordChangeRatioRemember.LIZ.getValue()).booleanValue() && !z) {
            if (defaultRatio == Ratio.RATIO_3_TO_4) {
                return true;
            }
            return false;
        }
        if (LIZ(defaultRatio, tag, z) == Ratio.RATIO_3_TO_4) {
            return true;
        }
        return false;
    }
}
