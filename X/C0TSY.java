package X;

import com.ss.android.ugc.aweme.tools.draft.database.core.DraftDBService;
import com.ss.android.ugc.aweme.tools.draft.database.tables.base.BaseTableEntity;
import java.util.LinkedHashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TSY, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TSY {
    @JvmStatic
    public static BaseTableEntity LIZ(Class tableClazz) {
        Intrinsics.checkNotNullParameter(tableClazz, "tableClazz");
        C751260TSf c751260TSf = DraftDBService.LIZIZ;
        c751260TSf.getClass();
        Object obj = ((LinkedHashMap) c751260TSf.LIZ).get(tableClazz);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.tools.draft.database.utils.TablesProvider.get");
        return (BaseTableEntity) obj;
    }
}
