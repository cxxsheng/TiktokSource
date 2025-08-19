package X;

import com.bytedance.ies.nle.editor_jni.NLEVideoEncodeSettings;
import com.ss.android.ugc.aweme.property.VideoQualityScoreVideoEnable;
import com.ss.android.vesdk.VEQualityScoreType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TfK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C756590TfK implements InterfaceC756350Tew {
    public final String LIZ;

    @Override // X.InterfaceC756350Tew
    public final String LIZ() {
        return "VideoVqscoreModifier";
    }

    public C756590TfK(String sequenceId) {
        Intrinsics.checkNotNullParameter(sequenceId, "sequenceId");
        this.LIZ = sequenceId;
    }

    @Override // X.InterfaceC756350Tew
    public final void LIZIZ(NLEVideoEncodeSettings settings) {
        Intrinsics.checkNotNullParameter(settings, "settings");
        if (VideoQualityScoreVideoEnable.LIZ()) {
            settings.LJLL(VEQualityScoreType.VQScoreOmni.ordinal());
            settings.LJLJLLL(this.LIZ);
        }
    }
}
