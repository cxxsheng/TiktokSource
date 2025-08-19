package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.homepage.tab.data.defaultdata.IDefaultHomeDataFactory;
import com.ss.android.ugc.aweme.homepage.tab.data.defaultdata.impl.defaultimpl.DefaultHomeDataFactoryDefaultImpl;

/* renamed from: X.1BOE, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BOE implements IDefaultHomeDataFactory {
    public static final C1BOE LIZIZ = new C1BOE();
    public final /* synthetic */ IDefaultHomeDataFactory LIZ;

    @Override // com.ss.android.ugc.aweme.homepage.tab.data.defaultdata.IDefaultHomeDataFactory
    public final C1BOV getDataSource() {
        return this.LIZ.getDataSource();
    }

    @Override // com.ss.android.ugc.aweme.homepage.tab.data.defaultdata.IDefaultHomeDataFactory
    public final C1BOF getDefaultConfig() {
        return this.LIZ.getDefaultConfig();
    }

    public C1BOE() {
        IDefaultHomeDataFactory iDefaultHomeDataFactoryLIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IDefaultHomeDataFactory.class, false);
        if (serviceFromMap != null) {
            iDefaultHomeDataFactoryLIZ = (IDefaultHomeDataFactory) serviceFromMap;
        } else {
            iDefaultHomeDataFactoryLIZ = DefaultHomeDataFactoryDefaultImpl.LIZ();
        }
        this.LIZ = iDefaultHomeDataFactoryLIZ;
    }
}
