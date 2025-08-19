package X;

import com.ss.android.ugc.aweme.im.service.model.IMContact;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xu7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1841200xu7 {
    public final String LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final List<String> LIZLLL;
    public List<C1840940xth> LJ;
    public final List<? extends Object> LJFF;
    public final String LJI;
    public final int LJII;
    public Map<String, String> LJIIIIZZ;
    public List<String> LJIIIZ;
    public List<? extends IMContact> LJIIJ;
    public List<String> LJIIJJI;
    public List<String> LJIIL;
    public Map<String, Float> LJIILIIL;
    public boolean LJIILJJIL;
    public boolean LJIILL;

    public C1841200xu7() {
        this(null, 0, 0, null, null, null, 0, 255);
    }

    public C1841200xu7(String scene, int i, int i2, List sortList, List filterList, List filterDataList, int i3, int i4) {
        scene = (i4 & 1) != 0 ? "" : scene;
        i = (i4 & 2) != 0 ? 30000 : i;
        i2 = (i4 & 4) != 0 ? 0 : i2;
        sortList = (i4 & 8) != 0 ? CollectionsKt__CollectionsKt.emptyList() : sortList;
        filterList = (i4 & 16) != 0 ? CollectionsKt__CollectionsKt.emptyList() : filterList;
        filterDataList = (i4 & 32) != 0 ? CollectionsKt__CollectionsKt.emptyList() : filterDataList;
        String alias = (i4 & 64) == 0 ? null : "";
        i3 = (i4 & 128) != 0 ? 0 : i3;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(sortList, "sortList");
        Intrinsics.checkNotNullParameter(filterList, "filterList");
        Intrinsics.checkNotNullParameter(filterDataList, "filterDataList");
        Intrinsics.checkNotNullParameter(alias, "alias");
        this.LIZ = scene;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = sortList;
        this.LJ = filterList;
        this.LJFF = filterDataList;
        this.LJI = alias;
        this.LJII = i3;
    }
}
