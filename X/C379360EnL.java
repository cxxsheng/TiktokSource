package X;

import com.ss.android.ugc.aweme.usercenter.internal.model.UCTable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EnL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C379360EnL {
    public final Map<UCTable, AbstractC380560EpH> LIZ = new LinkedHashMap();

    public final AbstractC380560EpH LIZ(UCTable table) {
        Intrinsics.checkNotNullParameter(table, "table");
        return (AbstractC380560EpH) ((LinkedHashMap) this.LIZ).get(table);
    }
}
