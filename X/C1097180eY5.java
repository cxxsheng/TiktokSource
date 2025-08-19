package X;

import com.bytedance.ies.nle.editor_jni.NLETemplateModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ttve.vealgorithm.params.VEAlgorithmParam;
import com.ss.android.ugc.cut_ui.MediaItem;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eY5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1097180eY5 extends VEAlgorithmParam {
    public final C1097210eY8 LIZ;
    public final NLETemplateModel LIZIZ;
    public final MediaItem LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1097180eY5)) {
            return false;
        }
        C1097180eY5 c1097180eY5 = (C1097180eY5) obj;
        return Intrinsics.areEqual(this.LIZ, c1097180eY5.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1097180eY5.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1097180eY5.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        NLETemplateModel nLETemplateModel = this.LIZIZ;
        return ((iHashCode + (nLETemplateModel == null ? 0 : nLETemplateModel.hashCode())) * 31) + this.LIZJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OpticalFlowAlgorithmParam(videoMetaDataInfo=");
        sb.append(this.LIZ);
        sb.append(", nleModel=");
        sb.append(this.LIZIZ);
        sb.append(", mediaItem=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1097180eY5(C1097210eY8 videoMetaDataInfo, NLETemplateModel nLETemplateModel, MediaItem mediaItem) {
        Intrinsics.checkNotNullParameter(videoMetaDataInfo, "videoMetaDataInfo");
        Intrinsics.checkNotNullParameter(mediaItem, "mediaItem");
        this.LIZ = videoMetaDataInfo;
        this.LIZIZ = nLETemplateModel;
        this.LIZJ = mediaItem;
    }
}
