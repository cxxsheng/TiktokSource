package X;

import android.content.Context;
import android.graphics.Bitmap;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import java.io.File;
import java.util.List;
import java.util.UUID;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TmA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C760830TmA {
    public final Context LIZ;
    public final InterfaceC756950Tfu LIZIZ;
    public final CreationData LIZJ;

    public final Bitmap LIZ() {
        C0TKB c0tkbLJIIJJI = C2268221DjV.LIZ().LJIIJJI();
        String creationId = this.LIZJ.getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = C500380Jd3.LIZ();
        }
        return c0tkbLJIIJJI.LJJII((InfiniPackData) CollectionsKt___CollectionsKt.firstOrNull((List) this.LIZJ.getEditorData().getPackData()), creationId);
    }

    public C760830TmA(Context context, InterfaceC756950Tfu infiniProject) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(infiniProject, "infiniProject");
        this.LIZ = context;
        this.LIZIZ = infiniProject;
        this.LIZJ = infiniProject.getCreationData();
    }

    public final void LIZIZ(int i, long j, Bitmap bitmap) {
        if (bitmap != null && !bitmap.isRecycled()) {
            StringBuilder sb = StringBuilderCache.get();
            InterfaceC753170TZo interfaceC753170TZoLJJIIJ = C2268221DjV.LIZ().LJJIIJ();
            String creationId = this.LIZJ.getEditContextModel().getCreationId();
            if (creationId == null) {
                creationId = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(creationId, "toString(...)");
            }
            sb.append(interfaceC753170TZoLJJIIJ.LJIIL(creationId));
            sb.append(UUID.randomUUID());
            String strRelease = StringBuilderCache.release(sb);
            C1120920fAN.LIZLLL(60, Bitmap.CompressFormat.JPEG, bitmap, new File(strRelease));
            InfiniPackData infiniPackData = (InfiniPackData) CollectionsKt___CollectionsKt.first((List) this.LIZJ.getEditorData().getPackData());
            if (infiniPackData == null) {
                return;
            } else {
                infiniPackData.setCoverUrl(strRelease);
            }
        }
        ToolsLogBusiness.InfiniFramework infiniFramework = ToolsLogBusiness.InfiniFramework.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("InfiniProductSingleCoverTask: cost ");
        sb2.append(System.currentTimeMillis() - j);
        sb2.append(", scene: ");
        sb2.append(i);
        C1G59.LJIILIIL(infiniFramework, StringBuilderCache.release(sb2));
    }
}
