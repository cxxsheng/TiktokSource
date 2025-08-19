package X;

import android.view.SurfaceView;
import com.bytedance.apm.trace.fps.FpsTracer;
import com.bytedance.memoryx.StringBuilderCache;
import com.ixigua.create.publish.video.coverpick.cut.OperationService;
import java.text.SimpleDateFormat;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wFD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1777400wFD extends AbstractC972770bJQ {
    public final OperationService LIZ;
    public final SurfaceView LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final boolean LJ;
    public final FpsTracer LJFF;
    public final boolean LJI;
    public final String LJII;

    /* JADX WARN: Removed duplicated region for block: B:16:0x007a  */
    /* JADX WARN: Type inference failed for: r4v3, types: [com.ixigua.create.publish.video.coverpick.cut.NewProject$addNewLayer$1] */
    @Override // X.AbstractC972770bJQ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(X.C1777330wF6 r18, kotlin.coroutines.Continuation r19) {
        /*
            Method dump skipped, instructions count: 229
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1777400wFD.LIZ(X.0wF6, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public C1777400wFD(OperationService operationService, SurfaceView displayView, String imgPath, String projectName, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(operationService, "operationService");
        Intrinsics.checkNotNullParameter(displayView, "displayView");
        Intrinsics.checkNotNullParameter(imgPath, "imgPath");
        Intrinsics.checkNotNullParameter(projectName, "projectName");
        this.LIZ = operationService;
        this.LIZIZ = displayView;
        this.LIZJ = imgPath;
        this.LIZLLL = projectName;
        this.LJ = z;
        this.LJFF = null;
        this.LJI = z2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("new_cover_origin_pic/");
        String str = new SimpleDateFormat("yyyy-MM-dd").format(Long.valueOf(System.currentTimeMillis()));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        sb.append(str);
        this.LJII = StringBuilderCache.release(sb);
    }
}
