package X;

import com.ss.android.ugc.aweme.localize.service.tabledefine.ILocalizeTableDefineService;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Elx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C378500Elx {
    public static final /* synthetic */ int LIZ = 0;

    public static InterfaceC378530Em0 LIZ(Class entityClass) {
        Object next;
        Intrinsics.checkNotNullParameter(entityClass, "entityClass");
        Iterator<T> it = C378490Elw.LIZIZ.LIZ().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((ILocalizeTableDefineService) next).getConfig().LIZIZ, entityClass)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        ILocalizeTableDefineService iLocalizeTableDefineService = (ILocalizeTableDefineService) next;
        if (iLocalizeTableDefineService == null) {
            return null;
        }
        return C377480EkJ.LIZ(iLocalizeTableDefineService);
    }
}
