package X;

import com.ss.android.ugc.aweme.localize.storage.model.LocalizeDataNetScene;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Els, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C378450Els<V> {
    public final String LIZ;
    public final LocalizeDataNetScene LIZIZ;
    public final String LIZJ;
    public final List<V> LIZLLL;
    public final List<String> LJ;

    /* JADX WARN: Multi-variable type inference failed */
    public C378450Els(String ownerId, LocalizeDataNetScene netScene, String bizEnterFrom, List<? extends V> updateRows, List<String> deleteRowIds) {
        Intrinsics.checkNotNullParameter(ownerId, "ownerId");
        Intrinsics.checkNotNullParameter(netScene, "netScene");
        Intrinsics.checkNotNullParameter(bizEnterFrom, "bizEnterFrom");
        Intrinsics.checkNotNullParameter(updateRows, "updateRows");
        Intrinsics.checkNotNullParameter(deleteRowIds, "deleteRowIds");
        this.LIZ = ownerId;
        this.LIZIZ = netScene;
        this.LIZJ = bizEnterFrom;
        this.LIZLLL = updateRows;
        this.LJ = deleteRowIds;
    }
}
