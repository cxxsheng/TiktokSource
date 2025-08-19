package X;

import com.ss.android.ugc.aweme.shortvideo.cut.model.VideoSegment;
import com.ss.android.ugc.aweme.shortvideo.widget.VideoCoverDataSource;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AMt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2182441AMt {
    public final int[] LIZ;
    public final List<VideoSegment> LIZIZ;
    public final HashMap<String, Float> LIZJ;
    public final int LIZLLL;
    public final VideoCoverDataSource LJ;
    public final boolean LJFF;

    /* JADX WARN: Multi-variable type inference failed */
    public C2182441AMt(int[] framesSize, List<? extends VideoSegment> list, HashMap<String, Float> map, int i, VideoCoverDataSource videoCoverDataSource, boolean z) {
        Intrinsics.checkNotNullParameter(framesSize, "framesSize");
        this.LIZ = framesSize;
        this.LIZIZ = list;
        this.LIZJ = map;
        this.LIZLLL = i;
        this.LJ = videoCoverDataSource;
        this.LJFF = z;
    }
}
