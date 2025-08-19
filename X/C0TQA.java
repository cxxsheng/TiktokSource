package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.AVUploadMiscInfoStruct;
import com.ss.android.ugc.aweme.shortvideo.WorkSpace.Workspace;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditPreviewInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TQA, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TQA {
    public final Workspace LIZ;
    public final int LIZIZ;
    public final AVUploadMiscInfoStruct LIZJ;
    public final EditPreviewInfo LIZLLL;
    public final int LJ;
    public final int LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0TQA)) {
            return false;
        }
        C0TQA c0tqa = (C0TQA) obj;
        return Intrinsics.areEqual(this.LIZ, c0tqa.LIZ) && this.LIZIZ == c0tqa.LIZIZ && Intrinsics.areEqual(this.LIZJ, c0tqa.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0tqa.LIZLLL) && this.LJ == c0tqa.LJ && this.LJFF == c0tqa.LJFF;
    }

    public final int hashCode() {
        Workspace workspace = this.LIZ;
        int iHashCode = (((workspace == null ? 0 : workspace.hashCode()) * 31) + this.LIZIZ) * 31;
        AVUploadMiscInfoStruct aVUploadMiscInfoStruct = this.LIZJ;
        int iHashCode2 = (iHashCode + (aVUploadMiscInfoStruct == null ? 0 : aVUploadMiscInfoStruct.hashCode())) * 31;
        EditPreviewInfo editPreviewInfo = this.LIZLLL;
        return ((((iHashCode2 + (editPreviewInfo != null ? editPreviewInfo.hashCode() : 0)) * 31) + this.LJ) * 31) + this.LJFF;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NoneTemplateSaveDataStruct(mWorkspace=");
        sb.append(this.LIZ);
        sb.append(", videoEditorType=");
        sb.append(this.LIZIZ);
        sb.append(", uploadMiscInfoStruct=");
        sb.append(this.LIZJ);
        sb.append(", previewInfo=");
        sb.append(this.LIZLLL);
        sb.append(", videoCount=");
        sb.append(this.LJ);
        sb.append(", photoCount=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0TQA(Workspace workspace, int i, AVUploadMiscInfoStruct aVUploadMiscInfoStruct, EditPreviewInfo editPreviewInfo, int i2, int i3) {
        this.LIZ = workspace;
        this.LIZIZ = i;
        this.LIZJ = aVUploadMiscInfoStruct;
        this.LIZLLL = editPreviewInfo;
        this.LJ = i2;
        this.LJFF = i3;
    }
}
