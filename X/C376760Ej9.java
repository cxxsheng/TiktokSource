package X;

import com.ss.android.ugc.aweme.localize.service.tabledefine.SyncMode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ej9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C376760Ej9 {
    public final String LIZ;
    public final Class<? extends InterfaceC377530EkO> LIZIZ;
    public final SyncMode LIZJ;
    public final boolean LIZLLL;
    public final C374530EfY LJ;
    public final InterfaceC377570EkS LJFF;
    public C378520Elz LJI;

    public /* synthetic */ C376760Ej9(String str, Class cls, SyncMode syncMode, boolean z) {
        this(str, cls, syncMode, z, null, null);
    }

    public C376760Ej9(String tableName, Class<? extends InterfaceC377530EkO> entityClass, SyncMode syncMode, boolean z, C374530EfY c374530EfY, InterfaceC377570EkS interfaceC377570EkS) {
        Intrinsics.checkNotNullParameter(tableName, "tableName");
        Intrinsics.checkNotNullParameter(entityClass, "entityClass");
        Intrinsics.checkNotNullParameter(syncMode, "syncMode");
        this.LIZ = tableName;
        this.LIZIZ = entityClass;
        this.LIZJ = syncMode;
        this.LIZLLL = z;
        this.LJ = c374530EfY;
        this.LJFF = interfaceC377570EkS;
    }
}
