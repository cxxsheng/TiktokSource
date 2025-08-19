package Y;

import X.C1785420wS9;
import X.C602410NdE;
import X.C610860Nqr;
import X.C615560NyR;
import X.C619770OCm;
import X.C619780OCn;
import com.bytedance.android.ec.store.db.StoreDatabase;
import com.bytedance.android.ec.window.base.db.WindowDatabase;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public class AOSubscribeS3S3100000_14 implements ObservableOnSubscribe {
    public final int $t;
    public Object l3;
    public String s0;
    public String s1;
    public String s2;

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter<List<C619770OCm>> observableEmitter) {
        switch (this.$t) {
            case 0:
                subscribe$0(this, observableEmitter);
                break;
            case 1:
                subscribe$1(this, observableEmitter);
                break;
            case 2:
                subscribe$2(this, observableEmitter);
                break;
        }
    }

    public static final void subscribe$0(AOSubscribeS3S3100000_14 aOSubscribeS3S3100000_14, ObservableEmitter it) {
        List<C619770OCm> listLIZ;
        Intrinsics.checkNotNullParameter(it, "it");
        CollectionsKt__CollectionsKt.emptyList();
        C610860Nqr c610860Nqr = C610860Nqr.LIZ;
        WindowDatabase windowDatabase = (WindowDatabase) aOSubscribeS3S3100000_14.l3;
        String str = aOSubscribeS3S3100000_14.s0;
        String str2 = aOSubscribeS3S3100000_14.s1;
        String str3 = aOSubscribeS3S3100000_14.s2;
        synchronized (c610860Nqr) {
            listLIZ = windowDatabase.LIZJ().LIZ(str, str2, str3);
        }
        it.onNext(listLIZ);
    }

    public static final void subscribe$1(AOSubscribeS3S3100000_14 aOSubscribeS3S3100000_14, ObservableEmitter it) {
        List<C1785420wS9> listLIZJ;
        Intrinsics.checkNotNullParameter(it, "it");
        CollectionsKt__CollectionsKt.emptyList();
        C602410NdE c602410NdE = C602410NdE.LIZ;
        StoreDatabase storeDatabase = (StoreDatabase) aOSubscribeS3S3100000_14.l3;
        String str = aOSubscribeS3S3100000_14.s0;
        String str2 = aOSubscribeS3S3100000_14.s1;
        String str3 = aOSubscribeS3S3100000_14.s2;
        synchronized (c602410NdE) {
            listLIZJ = storeDatabase.LIZJ().LIZJ(str, str2, str3);
        }
        it.onNext(listLIZJ);
    }

    public static final void subscribe$2(AOSubscribeS3S3100000_14 aOSubscribeS3S3100000_14, ObservableEmitter it) {
        List<C619780OCn> listLIZ;
        Intrinsics.checkNotNullParameter(it, "it");
        CollectionsKt__CollectionsKt.emptyList();
        C615560NyR c615560NyR = C615560NyR.LIZ;
        StoreDatabase storeDatabase = (StoreDatabase) aOSubscribeS3S3100000_14.l3;
        String str = aOSubscribeS3S3100000_14.s0;
        String str2 = aOSubscribeS3S3100000_14.s1;
        String str3 = aOSubscribeS3S3100000_14.s2;
        synchronized (c615560NyR) {
            listLIZ = storeDatabase.LIZLLL().LIZ(str, str2, str3);
        }
        it.onNext(listLIZ);
    }

    public AOSubscribeS3S3100000_14(Object obj, String str, String str2, String str3, int i) {
        this.$t = i;
        this.l3 = obj;
        this.s0 = str;
        this.s1 = str2;
        this.s2 = str3;
    }
}
