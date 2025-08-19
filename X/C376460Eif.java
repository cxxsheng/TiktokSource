package X;

import com.ss.android.ugc.aweme.usercenter.internal.model.UCTable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Eif, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C376460Eif {
    public static List LIZ() {
        UCTable[] uCTableArrValues = UCTable.values();
        ArrayList arrayList = new ArrayList();
        for (UCTable uCTable : uCTableArrValues) {
            if (uCTable.isNotDowngrade() && !uCTable.isMigrateNewArch()) {
                arrayList.add(uCTable);
            }
        }
        return arrayList;
    }

    public static UCTable LIZIZ(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        for (UCTable uCTable : UCTable.values()) {
            if (Intrinsics.areEqual(uCTable.getIdlTableName(), name)) {
                return uCTable;
            }
        }
        return null;
    }
}
