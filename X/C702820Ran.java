package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.album.performance.MaterialProcessPipeline;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.shortvideo.cut.model.VideoSegment;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ran, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C702820Ran {
    public final C0L7O LIZ;

    public C702820Ran(C0L7O modelWrapper) {
        Intrinsics.checkNotNullParameter(modelWrapper, "modelWrapper");
        this.LIZ = modelWrapper;
    }

    public static ArrayList LIZ(MaterialProcessPipeline materialProcessPipeline, ArrayList arrayList) {
        VideoSegment videoSegment;
        C702900Rav c702900RavLJI = materialProcessPipeline.LJI();
        int i = 0;
        if (c702900RavLJI != null) {
            Set<Map.Entry<String, C702900Rav>> setEntrySet = materialProcessPipeline.LIZLLL.entrySet();
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : setEntrySet) {
                if (((C702900Rav) ((Map.Entry) obj).getValue()).LJ != null) {
                    arrayList2.add(obj);
                }
            }
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                materialProcessPipeline.LIZLLL.remove(((Map.Entry) it.next()).getKey());
            }
            C530450KkS c530450KkS = C530450KkS.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("pipeline process error: ");
            sb.append(c702900RavLJI.LJ);
            C1G59.LJI(c530450KkS, StringBuilderCache.release(sb));
            Throwable th = c702900RavLJI.LJ;
            if (th == null) {
                th = new Throwable();
            }
            StringBuilder sb2 = new StringBuilder("ModelImportParser pipeline process error: with ");
            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                arrayList3.add(((MediaModel) it2.next()).getFileLocalUriPath());
            }
            sb2.append(arrayList3);
            String string = sb2.toString();
            CreativeMonitorExperiment creativeMonitorExperiment = CreativeMonitorExperiment.LIZ;
            EnsureManager.ensureNotReachHere(th, string);
            ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                Object next = it3.next();
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                VideoSegment videoSegment2 = new VideoSegment((MediaModel) next);
                videoSegment2.a = i;
                arrayList4.add(videoSegment2);
                i = i2;
            }
            ArrayList arrayListLIZ = C567970M9g.LIZ(arrayList4);
            if (arrayListLIZ == null) {
                return new ArrayList();
            }
            return arrayListLIZ;
        }
        ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it4 = arrayList.iterator();
        while (it4.hasNext()) {
            Object next2 = it4.next();
            int i3 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            MediaModel mediaModel = (MediaModel) next2;
            C702850Raq c702850RaqLJII = materialProcessPipeline.LJII(mediaModel);
            if (c702850RaqLJII == null) {
                videoSegment = new VideoSegment(mediaModel);
                videoSegment.a = i;
            } else {
                MediaModel mediaModel2 = c702850RaqLJII.LIZ;
                VideoSegment videoSegment3 = c702850RaqLJII.LIZLLL;
                videoSegment = new VideoSegment(mediaModel2);
                videoSegment.g = videoSegment3.g;
                videoSegment.h = videoSegment3.h;
                videoSegment.LJIIL(videoSegment3.LJIIIIZZ());
                videoSegment.LJIIJ(videoSegment3.LJ());
                videoSegment.c = videoSegment3.c;
                videoSegment.LJIIJJI(videoSegment3.LJII());
                videoSegment.f12382t = videoSegment3.LJFF();
                videoSegment.u = videoSegment3.LIZIZ();
                if (videoSegment3.v == 0) {
                    videoSegment3.LIZ();
                }
                videoSegment.v = videoSegment3.v;
                videoSegment.w = videoSegment3.LIZJ();
                videoSegment.E = videoSegment3.E;
                videoSegment.a = i;
            }
            arrayList5.add(videoSegment);
            i = i3;
        }
        ArrayList arrayListLIZ2 = C567970M9g.LIZ(arrayList5);
        if (arrayListLIZ2 == null) {
            return new ArrayList();
        }
        return arrayListLIZ2;
    }
}
