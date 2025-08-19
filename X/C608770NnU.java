package X;

import com.bytedance.android.ec.window.base.repository.dto.WindowV2ProductItemDTO;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NnU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C608770NnU {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.List<? extends com.bytedance.android.ec.window.base.repository.vo.WindowV2ProductItemVO>] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.ArrayList] */
    public static C608760NnT LIZ(int i, C608790NnW dto) {
        ?? EmptyList;
        Intrinsics.checkNotNullParameter(dto, "dto");
        C608760NnT c608760NnT = new C608760NnT(i);
        c608760NnT.k = dto.LIZ();
        c608760NnT.f1888m = dto.LIZJ();
        c608760NnT.n = dto.LIZLLL();
        c608760NnT.l = dto.LJII();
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
        c608760NnT.q = EmptyList;
        c608760NnT.r = dto.LIZIZ();
        c608760NnT.p = dto.LJ();
        return c608760NnT;
    }
}
