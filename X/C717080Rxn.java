package X;

import android.util.Log;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.vesdk.ROTATE_DEGREE;
import com.ss.android.vesdk.VEEditor;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rxn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C717080Rxn extends AbstractC717190Rxy {
    public String[] LIZ;
    public int[] LIZIZ;
    public int[] LIZJ;
    public String[] LIZLLL;
    public String[] LJ;
    public float[] LJFF;
    public ROTATE_DEGREE[] LJI;
    public VEEditor.VIDEO_RATIO LJII = VEEditor.VIDEO_RATIO.VIDEO_OUT_RATIO_ORIGINAL;

    public final void LIZIZ(VEEditor.VIDEO_RATIO video_ratio) {
        Intrinsics.checkNotNullParameter(video_ratio, "<set-?>");
        this.LJII = video_ratio;
    }

    public C717080Rxn(String[] strArr) {
        this.LIZ = strArr;
    }

    @Override // X.AbstractC717190Rxy
    public final int LIZ(VEEditor editor, boolean z) {
        int[] iArr;
        int length;
        Intrinsics.checkNotNullParameter(editor, "editor");
        if (this.LIZ == null) {
            this.LIZ = new String[0];
            C705580RfF c705580RfF = C705580RfF.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("vesdk init2 abnormal, videoFilePaths is null");
            sb.append(Log.getStackTraceString(new Throwable()));
            c705580RfF.logE(StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("vesdk init2 abnormal, videoFilePaths is null, trace:");
            sb2.append(Log.getStackTraceString(new Throwable()));
            EnsureManager.ensureNotReachHere(StringBuilderCache.release(sb2));
        }
        int[] iArr2 = this.LIZIZ;
        if (iArr2 != null && (iArr = this.LIZJ) != null) {
            String[] strArr = this.LJ;
            if (strArr != null && (length = strArr.length) != 0) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("vesdk init2 crash , size:");
                sb3.append(length);
                sb3.append(", ");
                sb3.append(0);
                sb3.append(',');
                sb3.append(0);
                sb3.append(", trace:");
                sb3.append(Log.getStackTraceString(new Throwable()));
                EnsureManager.ensureNotReachHere(StringBuilderCache.release(sb3));
                C705580RfF c705580RfF2 = C705580RfF.LIZ;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("vesdk init2 crash:");
                sb4.append(Log.getStackTraceString(new Throwable()));
                sb4.append(", size:");
                sb4.append(length);
                sb4.append(", ");
                sb4.append(0);
                sb4.append(',');
                sb4.append(0);
                c705580RfF2.logE(StringBuilderCache.release(sb4));
                String[] strArr2 = this.LIZ;
                int[] iArr3 = this.LIZIZ;
                int[] iArr4 = this.LIZJ;
                String[] strArr3 = this.LIZLLL;
                float[] fArr = this.LJFF;
                return editor.init2(strArr2, iArr3, iArr4, strArr3, null, null, null, fArr, fArr, this.LJI, this.LJII);
            }
            String[] strArr4 = this.LIZ;
            String[] strArr5 = this.LIZLLL;
            float[] fArr2 = this.LJFF;
            return editor.init2(strArr4, iArr2, iArr, strArr5, strArr, null, null, fArr2, fArr2, this.LJI, this.LJII);
        }
        return editor.init(this.LIZ, this.LIZLLL, this.LJ, this.LJII);
    }
}
