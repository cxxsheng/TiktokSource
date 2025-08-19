package X;

import com.ss.android.ugc.aweme.cache.store.FileDataDepository;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GEE, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1GEE implements C1GEO {
    public final String LIZ;
    public final C1GEM LIZIZ;

    @Override // X.C1GEO
    public final String LIZIZ() {
        return this.LIZ;
    }

    @Override // X.C1GEO
    public final List<Aweme> LIZ(int i) {
        Aweme awemeLoadData;
        List<String> listLIZLLL = this.LIZIZ.LIZLLL();
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        for (String str : listLIZLLL) {
            if (i2 < i && (awemeLoadData = this.LIZIZ.loadData(str)) != null) {
                i2++;
                arrayList.add(awemeLoadData);
            }
        }
        return arrayList;
    }

    @Override // X.C1GEO
    public final List<Aweme> LIZJ(List<String> ids) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = ids.iterator();
        while (it.hasNext()) {
            Aweme awemeLoadData = this.LIZIZ.loadData((String) it.next());
            if (awemeLoadData != null) {
                arrayList.add(awemeLoadData);
            }
        }
        return arrayList;
    }

    public C1GEE(String name, FileDataDepository dataDepository) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(dataDepository, "dataDepository");
        this.LIZ = name;
        this.LIZIZ = dataDepository;
    }
}
