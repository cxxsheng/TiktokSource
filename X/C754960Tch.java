package X;

import com.bytedance.ies.nle.editor_jni.NLETimeEffect;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasVideoData;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoSegmentRecordData;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tch, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C754960Tch {
    public final List<MultiEditVideoSegmentRecordData> LIZ;
    public final int LIZIZ;
    public final NLETimeEffect LIZJ;
    public final CanvasVideoData LIZLLL;
    public int LJ;
    public long LJFF;

    /* JADX WARN: Multi-variable type inference failed */
    public C754960Tch(List<? extends MultiEditVideoSegmentRecordData> videoList, int i, NLETimeEffect nLETimeEffect, CanvasVideoData canvasVideoData) {
        Intrinsics.checkNotNullParameter(videoList, "videoList");
        this.LIZ = videoList;
        this.LIZIZ = i;
        this.LIZJ = nLETimeEffect;
        this.LIZLLL = canvasVideoData;
        if (!videoList.isEmpty()) {
            return;
        }
        "Failed requirement.".toString();
        throw new IllegalArgumentException("Failed requirement.");
    }
}
