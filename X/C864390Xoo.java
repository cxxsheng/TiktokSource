package X;

import com.ss.android.ugc.aweme.search.utils.SearchTouchDelegate;
import java.util.Map;

/* renamed from: X.0Xoo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C864390Xoo extends AbstractC863090Xmi {
    public final String a;
    public final boolean b;
    public final boolean c;
    public final Map<String, String> d;
    public final Map<String, String> e;
    public final SearchTouchDelegate f;

    public C864390Xoo() {
        this(null, false, null, null, 63);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.model.QModel
    public final int modelType() {
        return 0;
    }

    public C864390Xoo(String str, boolean z, Map map, SearchTouchDelegate searchTouchDelegate, int i) {
        boolean z2;
        str = (i & 1) != 0 ? null : str;
        if ((i & 2) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        z = (i & 4) != 0 ? false : z;
        map = (i & 8) != 0 ? null : map;
        searchTouchDelegate = (i & 32) != 0 ? null : searchTouchDelegate;
        this.a = str;
        this.b = z2;
        this.c = z;
        this.d = map;
        this.e = null;
        this.f = searchTouchDelegate;
    }
}
