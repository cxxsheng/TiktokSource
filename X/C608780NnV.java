package X;

import com.bytedance.android.ec.window.base.repository.dto.WindowV2ProductItemDTO;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NnV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C608780NnV {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.List<? extends com.bytedance.android.ec.window.base.repository.vo.WindowV2ProductItemVO>] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.ArrayList] */
    public static C608820NnZ LIZ(int i, C608790NnW dto) {
        ?? EmptyList;
        Intrinsics.checkNotNullParameter(dto, "dto");
        C608820NnZ c608820NnZ = new C608820NnZ(i);
        c608820NnZ.k = dto.LIZ();
        c608820NnZ.f1888m = dto.LIZJ();
        c608820NnZ.n = dto.LIZLLL();
        c608820NnZ.l = dto.LJII();
        List<WindowV2ProductItemDTO> listLJFF = dto.LJFF();
        if (listLJFF != null) {
            EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJFF, 10));
            Iterator it = listLJFF.iterator();
            while (it.hasNext()) {
                EmptyList.add(C609020Nnt.LIZIZ((WindowV2ProductItemDTO) it.next()));
            }
        } else {
            EmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        c608820NnZ.q = EmptyList;
        c608820NnZ.r = dto.LIZIZ();
        c608820NnZ.f1889t = dto.LJI();
        c608820NnZ.p = dto.LJ();
        return c608820NnZ;
    }
}
