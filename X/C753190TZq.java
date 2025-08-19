package X;

import android.app.Activity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.ugc.aweme.creative.VideoQualityParams;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TZq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C753190TZq {
    public final Activity LIZ;
    public final CreationData LIZIZ;
    public final InfiniComposer LIZJ;
    public final String LIZLLL;
    public final VideoQualityParams LJ;
    public final String LJFF;
    public final boolean LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C753190TZq)) {
            return false;
        }
        C753190TZq c753190TZq = (C753190TZq) obj;
        return Intrinsics.areEqual(this.LIZ, c753190TZq.LIZ) && Intrinsics.areEqual(this.LIZIZ, c753190TZq.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c753190TZq.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c753190TZq.LIZLLL) && Intrinsics.areEqual(this.LJ, c753190TZq.LJ) && Intrinsics.areEqual(this.LJFF, c753190TZq.LJFF) && this.LJI == c753190TZq.LJI;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        CreationData creationData = this.LIZIZ;
        int iHashCode2 = (iHashCode + (creationData == null ? 0 : creationData.hashCode())) * 31;
        InfiniComposer infiniComposer = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (infiniComposer == null ? 0 : infiniComposer.hashCode())) * 31;
        String str = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        VideoQualityParams videoQualityParams = this.LJ;
        int iHashCode5 = (iHashCode4 + (videoQualityParams == null ? 0 : videoQualityParams.hashCode())) * 31;
        String str2 = this.LJFF;
        return ((iHashCode5 + (str2 != null ? str2.hashCode() : 0)) * 31) + (this.LJI ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EditPageLauncherParams(activity=");
        sb.append(this.LIZ);
        sb.append(", creationData=");
        sb.append(this.LIZIZ);
        sb.append(", composer=");
        sb.append(this.LIZJ);
        sb.append(", creationId=");
        sb.append(this.LIZLLL);
        sb.append(", videoQualityParams=");
        sb.append(this.LJ);
        sb.append(", enterEditType=");
        sb.append(this.LJFF);
        sb.append(", isFromDraft=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C753190TZq(Activity activity, CreationData creationData, InfiniComposer infiniComposer, VideoQualityParams videoQualityParams, String str, boolean z, int i) {
        String creationId;
        EditContextModel editContextModel;
        creationData = (i & 2) != 0 ? null : creationData;
        infiniComposer = (i & 4) != 0 ? null : infiniComposer;
        if ((i & 8) != 0 && creationData != null && (editContextModel = creationData.getEditContextModel()) != null) {
            creationId = editContextModel.getCreationId();
        } else {
            creationId = null;
        }
        videoQualityParams = (i & 16) != 0 ? null : videoQualityParams;
        str = (i & 32) != 0 ? null : str;
        z = (i & 64) != 0 ? false : z;
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = activity;
        this.LIZIZ = creationData;
        this.LIZJ = infiniComposer;
        this.LIZLLL = creationId;
        this.LJ = videoQualityParams;
        this.LJFF = str;
        this.LJI = z;
    }
}
