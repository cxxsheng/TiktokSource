package X;

import com.bytedance.android.live.liveinteract.digitavatar.DigitAvatarAuditStatus;
import com.bytedance.android.live.liveinteract.digitavatar.videoavatar.VideoShowMode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0C1d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C311060C1d {
    public final VideoShowMode[] LIZ;
    public VideoShowMode LIZIZ;
    public final DigitAvatarAuditStatus LIZJ;

    public C311060C1d(VideoShowMode[] supportModes, VideoShowMode selectMode, DigitAvatarAuditStatus auditStatus) {
        Intrinsics.checkNotNullParameter(supportModes, "supportModes");
        Intrinsics.checkNotNullParameter(selectMode, "selectMode");
        Intrinsics.checkNotNullParameter(auditStatus, "auditStatus");
        this.LIZ = supportModes;
        this.LIZIZ = selectMode;
        this.LIZJ = auditStatus;
    }
}
