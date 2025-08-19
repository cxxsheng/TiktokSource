package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.experiment.FrameLabelConfig;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.random.Random;

@ABKey("frame_label_report")
/* renamed from: X.03WI, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03WI {

    @Group(isDefault = true, value = "丢帧label上报")
    public static final FrameLabelConfig LIZ = new FrameLabelConfig(false, 100, 5000, Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL, false, false, false, false, CollectionsKt__CollectionsJVMKt.listOf("homepage_hot"), 3);
    public static FrameLabelConfig LIZIZ = new FrameLabelConfig(false, 100, 5000, Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL, false, false, false, false, CollectionsKt__CollectionsJVMKt.listOf("homepage_hot"), 3);
    public static boolean LIZJ;
    public static boolean LIZLLL;

    public static FrameLabelConfig LIZ() {
        if (LIZJ) {
            return LIZIZ;
        }
        LIZJ = true;
        ABManager aBManager = ABManager.getInstance();
        FrameLabelConfig frameLabelConfig = LIZ;
        FrameLabelConfig frameLabelConfig2 = (FrameLabelConfig) aBManager.getValueSafely(true, "frame_label_report", 31744, FrameLabelConfig.class, frameLabelConfig);
        if (frameLabelConfig2 != null) {
            frameLabelConfig = frameLabelConfig2;
        }
        LIZIZ = frameLabelConfig;
        if (!frameLabelConfig.getEnable()) {
            return LIZIZ;
        }
        boolean z = false;
        if (LIZIZ.getEnableUserSample()) {
            int iLIZIZ = C199926134f.LIZIZ("user_sample_code", -1);
            if (iLIZIZ != -1) {
                if (iLIZIZ == 1) {
                    LIZLLL = true;
                }
            } else if (Random.Default.nextInt(0, 100) < LIZIZ.getTarget()) {
                C199926134f.LJIIJJI("user_sample_code", 1);
                LIZLLL = true;
            } else {
                C199926134f.LJIIJJI("user_sample_code", 0);
            }
            if (!LIZLLL) {
                return LIZIZ;
            }
        }
        if (LIZIZ.getEnableSessionSample()) {
            if (Random.Default.nextInt(0, 100) < LIZIZ.getTarget()) {
                z = true;
            }
            LIZLLL = z;
            if (!z) {
                return LIZIZ;
            }
        }
        if (LIZIZ.getEnableVideoSample() || LIZIZ.getEnableVideoInnerSample()) {
            LIZLLL = true;
        }
        return LIZIZ;
    }
}
