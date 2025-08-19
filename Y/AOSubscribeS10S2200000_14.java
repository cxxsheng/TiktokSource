package Y;

import X.C0OBI;
import X.C0OBM;
import X.C614230NwI;
import X.C614240NwJ;
import X.C614440Nwd;
import X.C614550Nwo;
import X.C614600Nwt;
import X.C614630Nww;
import com.bytedance.android.ec.window.base.db.WindowDatabase;
import com.bytedance.android.ec.window.base.repository.searchhistorydb.WindowSearchHistoryDatabase;
import com.bytedance.android.shopping.store.repository.searchhistorydb.StoreSearchHistoryDatabase;
import com.ss.android.ugc.aweme.search.common.db.ECSearchHistoryDatabase;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes7.dex */
public class AOSubscribeS10S2200000_14 implements ObservableOnSubscribe {
    public final int $t;
    public Object l2;
    public Object l3;
    public String s0;
    public String s1;

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter<List<C614440Nwd>> observableEmitter) {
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
            case 3:
                subscribe$3(this, observableEmitter);
                break;
            case 4:
                subscribe$4(this, observableEmitter);
                break;
        }
    }

    public static final void subscribe$0(AOSubscribeS10S2200000_14 aOSubscribeS10S2200000_14, ObservableEmitter it) {
        List<C614440Nwd> listLIZ;
        Intrinsics.checkNotNullParameter(it, "it");
        C614550Nwo c614550Nwo = (C614550Nwo) aOSubscribeS10S2200000_14.l2;
        StoreSearchHistoryDatabase storeSearchHistoryDatabase = (StoreSearchHistoryDatabase) aOSubscribeS10S2200000_14.l3;
        String str = aOSubscribeS10S2200000_14.s0;
        String str2 = aOSubscribeS10S2200000_14.s1;
        synchronized (c614550Nwo) {
            listLIZ = storeSearchHistoryDatabase.LIZJ().LIZ(str, str2);
        }
        Intrinsics.checkNotNull(listLIZ);
        it.onNext(listLIZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void subscribe$1(AOSubscribeS10S2200000_14 aOSubscribeS10S2200000_14, ObservableEmitter it) {
        List<C614240NwJ> listLIZ;
        Intrinsics.checkNotNullParameter(it, "it");
        C614230NwI c614230NwI = C614230NwI.LIZ;
        WindowDatabase windowDatabase = (WindowDatabase) aOSubscribeS10S2200000_14.l2;
        String str = aOSubscribeS10S2200000_14.s0;
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aOSubscribeS10S2200000_14.l3;
        String str2 = aOSubscribeS10S2200000_14.s1;
        synchronized (c614230NwI) {
            listLIZ = windowDatabase.LJ().LIZ(str, (String) objectRef.element, str2);
        }
        it.onNext(listLIZ);
    }

    public static final void subscribe$2(AOSubscribeS10S2200000_14 aOSubscribeS10S2200000_14, ObservableEmitter it) {
        List<C0OBI> listLIZ;
        Intrinsics.checkNotNullParameter(it, "it");
        C0OBM c0obm = (C0OBM) aOSubscribeS10S2200000_14.l2;
        ECSearchHistoryDatabase eCSearchHistoryDatabase = (ECSearchHistoryDatabase) aOSubscribeS10S2200000_14.l3;
        String str = aOSubscribeS10S2200000_14.s0;
        String str2 = aOSubscribeS10S2200000_14.s1;
        synchronized (c0obm) {
            listLIZ = eCSearchHistoryDatabase.LIZJ().LIZ(str, str2);
        }
        Intrinsics.checkNotNull(listLIZ);
        it.onNext(listLIZ);
    }

    public static final void subscribe$3(AOSubscribeS10S2200000_14 aOSubscribeS10S2200000_14, ObservableEmitter it) {
        int iLIZIZ;
        Intrinsics.checkNotNullParameter(it, "it");
        C0OBM c0obm = (C0OBM) aOSubscribeS10S2200000_14.l2;
        ECSearchHistoryDatabase eCSearchHistoryDatabase = (ECSearchHistoryDatabase) aOSubscribeS10S2200000_14.l3;
        String str = aOSubscribeS10S2200000_14.s0;
        String str2 = aOSubscribeS10S2200000_14.s1;
        synchronized (c0obm) {
            iLIZIZ = eCSearchHistoryDatabase.LIZJ().LIZIZ(str, str2);
        }
        it.onNext(Integer.valueOf(iLIZIZ));
    }

    public static final void subscribe$4(AOSubscribeS10S2200000_14 aOSubscribeS10S2200000_14, ObservableEmitter it) {
        List<C614630Nww> listLIZ;
        Intrinsics.checkNotNullParameter(it, "it");
        C614600Nwt c614600Nwt = (C614600Nwt) aOSubscribeS10S2200000_14.l2;
        WindowSearchHistoryDatabase windowSearchHistoryDatabase = (WindowSearchHistoryDatabase) aOSubscribeS10S2200000_14.l3;
        String str = aOSubscribeS10S2200000_14.s0;
        String str2 = aOSubscribeS10S2200000_14.s1;
        synchronized (c614600Nwt) {
            listLIZ = windowSearchHistoryDatabase.LIZJ().LIZ(str, str2);
        }
        Intrinsics.checkNotNull(listLIZ);
        it.onNext(listLIZ);
    }

    public AOSubscribeS10S2200000_14(Object obj, Object obj2, String str, String str2, int i) {
        this.$t = i;
        this.l2 = obj;
        this.l3 = obj2;
        this.s0 = str;
        this.s1 = str2;
    }
}
