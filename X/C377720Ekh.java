package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.localize.LocalizeDataServiceImpl;
import com.ss.android.ugc.aweme.localize.spi.ILocalizeDataService;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ekh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C377720Ekh implements ILocalizeDataService {
    public static final C377720Ekh LIZIZ = new C377720Ekh();
    public final /* synthetic */ ILocalizeDataService LIZ;

    @Override // com.ss.android.ugc.aweme.localize.spi.ILocalizeDataService
    public final <V extends InterfaceC377530EkO> InterfaceC378580Em5<V> LIZ(Class<V> tableEntity) {
        Intrinsics.checkNotNullParameter(tableEntity, "tableEntity");
        return this.LIZ.LIZ(tableEntity);
    }

    @Override // com.ss.android.ugc.aweme.localize.spi.ILocalizeDataService
    public final <V extends InterfaceC377530EkO> InterfaceC378160ElP<V> LIZIZ(Class<V> tableEntity) {
        Intrinsics.checkNotNullParameter(tableEntity, "tableEntity");
        return this.LIZ.LIZIZ(tableEntity);
    }

    @Override // com.ss.android.ugc.aweme.localize.spi.ILocalizeDataService
    public final InterfaceC377920El1 LIZJ(String ownerUid) {
        Intrinsics.checkNotNullParameter(ownerUid, "ownerUid");
        return this.LIZ.LIZJ(ownerUid);
    }

    @Override // com.ss.android.ugc.aweme.localize.spi.ILocalizeDataService
    public final <V> Object LIZLLL(C377280Ejz<V> c377280Ejz, C377860Ekv c377860Ekv, Continuation<? super C378090ElI<C377380Ek9<V>>> continuation) {
        return this.LIZ.LIZLLL(c377280Ejz, c377860Ekv, continuation);
    }

    @Override // com.ss.android.ugc.aweme.localize.spi.ILocalizeDataService
    public final InterfaceC377850Eku eventService() {
        return this.LIZ.eventService();
    }

    public C377720Ekh() {
        ILocalizeDataService iLocalizeDataServiceLJ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ILocalizeDataService.class, false);
        if (serviceFromMap != null) {
            iLocalizeDataServiceLJ = (ILocalizeDataService) serviceFromMap;
        } else {
            iLocalizeDataServiceLJ = LocalizeDataServiceImpl.LJ();
        }
        this.LIZ = iLocalizeDataServiceLJ;
    }
}
