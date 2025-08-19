package X;

import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0Epo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C380890Epo {
    public final List<String> LIZ;
    public final boolean LIZIZ;
    public final String LIZJ;
    public Map<String, ? extends InterfaceC375520Eh9> LIZLLL;

    public C380890Epo() {
        this(null, false, null);
    }

    public final C380910Epq LIZ() {
        List<String> listEmptyList = this.LIZ;
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        boolean z = this.LIZIZ;
        String str = this.LIZJ;
        if (str == null) {
            str = "";
        }
        return new C380910Epq(str, listEmptyList, this.LIZLLL, z);
    }

    public C380890Epo(List<String> list, boolean z, String str) {
        this.LIZ = list;
        this.LIZIZ = z;
        this.LIZJ = str;
    }
}
