package X;

import com.ss.android.ugc.aweme.usercenter.internal.model.UCTable;
import com.ss.android.ugc.aweme.usercenter.model.UserCenterResponse;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Enl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C379620Enl {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Multi-variable type inference failed */
    public static UserCenterResponse LIZ(C379460EnV param, UCTable table) {
        AbstractC377830Eks c376310EiQ;
        InterfaceC378660EmD interfaceC378660EmDLIZIZ;
        Intrinsics.checkNotNullParameter(table, "table");
        Intrinsics.checkNotNullParameter(param, "param");
        C376760Ej9 c376760Ej9LIZJ = C378490Elw.LIZIZ.LIZIZ().LIZJ(table.getIdlTableName());
        if (c376760Ej9LIZJ == null) {
            C379670Enq c379670Enq = UserCenterResponse.Companion;
            RuntimeException runtimeException = new RuntimeException("failed");
            c379670Enq.getClass();
            return C379670Enq.LIZ(runtimeException);
        }
        if (param.LIZ) {
            c376310EiQ = C376300EiP.LIZIZ;
        } else {
            List listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(param.LIZIZ);
            if (listFilterNotNull == null) {
                listFilterNotNull = CollectionsKt__CollectionsKt.emptyList();
            }
            c376310EiQ = new C376310EiQ(listFilterNotNull);
        }
        Class<? extends InterfaceC377530EkO> cls = c376760Ej9LIZJ.LIZIZ;
        Intrinsics.checkNotNullParameter(cls, "<this>");
        C378090ElI c378090ElI = (C378090ElI) C377720Ekh.LIZIZ.LIZIZ(cls).LJI(c376310EiQ, new C377860Ekv("uc_compat")).commit();
        if (c378090ElI.LIZIZ()) {
            List<InterfaceC377530EkO> list = (List) c378090ElI.LIZ;
            ArrayList arrayList = null;
            if (list != null) {
                arrayList = new ArrayList();
                for (InterfaceC377530EkO interfaceC377530EkO : list) {
                    C379630Enm c379630Enm = new C379630Enm();
                    InterfaceC378530Em0 interfaceC378530Em0LIZ = C378500Elx.LIZ(c376760Ej9LIZJ.LIZIZ);
                    if (interfaceC378530Em0LIZ != null && (interfaceC378660EmDLIZIZ = interfaceC378530Em0LIZ.LIZIZ()) != null && interfaceC378660EmDLIZIZ.LIZIZ(interfaceC377530EkO, c379630Enm) && (c379630Enm.LIZ != null || c379630Enm.LIZIZ != null || c379630Enm.LIZJ != null || c379630Enm.LJI != null || c379630Enm.LJII != null || c379630Enm.LJIIIIZZ != null || c379630Enm.LJIIIZ != null || c379630Enm.LJIIJ != null || c379630Enm.LJIIJJI != null || c379630Enm.LJIIL != null || c379630Enm.LIZLLL != null || c379630Enm.LJ != null || c379630Enm.LJFF != null || c379630Enm.LJIILIIL != null)) {
                        arrayList.add(c379630Enm);
                    }
                }
            }
            C379670Enq c379670Enq2 = UserCenterResponse.Companion;
            Collection collectionEmptyList = arrayList;
            if (arrayList == null) {
                collectionEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            c379670Enq2.getClass();
            return C379670Enq.LIZIZ(collectionEmptyList);
        }
        C379670Enq c379670Enq3 = UserCenterResponse.Companion;
        RuntimeException runtimeException2 = new RuntimeException("failed");
        c379670Enq3.getClass();
        return C379670Enq.LIZ(runtimeException2);
    }
}
