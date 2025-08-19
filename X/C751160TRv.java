package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPerformanceMonitorModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TRv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C751160TRv implements InterfaceC761720Tnb {
    public static boolean LIZIZ = true;
    public final CreationData LIZ;

    @Override // X.InterfaceC761720Tnb
    public final String LIZ() {
        return "music_id";
    }

    @Override // X.InterfaceC761720Tnb
    public final String ne() {
        return "sticker_id";
    }

    @Override // X.InterfaceC761720Tnb
    public final String LIZIZ() {
        return CreationReviewerExtKt.LJJIJLIJ(this.LIZ);
    }

    @Override // X.InterfaceC761720Tnb
    public final String contentType() {
        return CreationReviewerExtKt.LJJIL(this.LIZ);
    }

    @Override // X.InterfaceC761720Tnb
    public final String LIZJ() {
        InfiniPerformanceMonitorModel infiniPerformanceMonitorModel = this.LIZ.getInfiniPerformanceMonitorModel();
        if (infiniPerformanceMonitorModel != null) {
            return infiniPerformanceMonitorModel.getPreNetCode();
        }
        return null;
    }

    @Override // X.InterfaceC761720Tnb
    public final String LJ() {
        InfiniPerformanceMonitorModel infiniPerformanceMonitorModel = this.LIZ.getInfiniPerformanceMonitorModel();
        if (infiniPerformanceMonitorModel != null) {
            return infiniPerformanceMonitorModel.getPreNetName();
        }
        return null;
    }

    @Override // X.InterfaceC761720Tnb
    public final String LJI() {
        CreationData creationData = this.LIZ;
        if (creationData != null) {
            return VideoPublishEditModelExtKt.LJJIJ(creationData);
        }
        return null;
    }

    @Override // X.InterfaceC761720Tnb
    public final String isColdBoot() {
        if (LIZIZ) {
            LIZIZ = false;
            return ProfileManager.VERSION;
        }
        return "0";
    }

    @Override // X.InterfaceC761720Tnb
    public final String isDraft() {
        if (this.LIZ.fromDraft()) {
            return ProfileManager.VERSION;
        }
        return "0";
    }

    @Override // X.InterfaceC761720Tnb
    public final String LIZLLL() {
        CreationData creationData = this.LIZ;
        if (creationData != null) {
            String creationId = creationData.getEditContextModel().getCreationId();
            if (creationId == null) {
                return C500380Jd3.LIZ();
            }
            return creationId;
        }
        return null;
    }

    @Override // X.InterfaceC761720Tnb
    public final String LJFF() {
        InfiniPerformanceMonitorModel infiniPerformanceMonitorModel;
        CreationData creationData = this.LIZ;
        if (creationData != null && (infiniPerformanceMonitorModel = creationData.getInfiniPerformanceMonitorModel()) != null) {
            return infiniPerformanceMonitorModel.getJumpId();
        }
        return null;
    }

    public C751160TRv(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        this.LIZ = creationData;
    }
}
