package X;

import com.bytedance.android.ec.model.ECUrlModel;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cbf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C321160Cbf {
    public final String LIZ;
    public final String LIZIZ;
    public final List<C320660Car> LIZJ;
    public final boolean LIZLLL;
    public final String LJ;

    /* JADX WARN: Multi-variable type inference failed */
    public C321160Cbf() {
        this(null, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, false, 31);
    }

    public final String LIZ() {
        String uri;
        String uri2;
        String strLJII;
        String str = this.LIZ;
        if (str == null) {
            str = "";
        }
        StringBuilder sb = new StringBuilder(str);
        for (C320660Car c320660Car : this.LIZJ) {
            ECUrlModel eCUrlModel = c320660Car.LIZIZ;
            String uri3 = null;
            if (eCUrlModel != null) {
                uri = eCUrlModel.getUri();
            } else {
                uri = null;
            }
            sb.append(uri);
            ECUrlModel eCUrlModel2 = c320660Car.LIZJ;
            if (eCUrlModel2 != null) {
                uri2 = eCUrlModel2.getUri();
            } else {
                uri2 = null;
            }
            sb.append(uri2);
            C329630CpK c329630CpK = c320660Car.LJIIIIZZ;
            if (c329630CpK != null) {
                strLJII = c329630CpK.LJII();
            } else {
                strLJII = null;
            }
            sb.append(strLJII);
            ECUrlModel eCUrlModel3 = c320660Car.LJII;
            if (eCUrlModel3 != null) {
                uri3 = eCUrlModel3.getUri();
            }
            sb.append(uri3);
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public C321160Cbf(String str, String str2, String str3, List nodeList, boolean z) {
        Intrinsics.checkNotNullParameter(nodeList, "nodeList");
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = nodeList;
        this.LIZLLL = z;
        this.LJ = str3;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C321160Cbf(String str, String str2, String str3, List list, boolean z, int i) {
        boolean z2 = z;
        List list2 = list;
        String str4 = str2;
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str4, (i & 16) == 0 ? str3 : null, (i & 4) != 0 ? CollectionsKt__CollectionsKt.emptyList() : list2, (i & 8) != 0 ? false : z2);
    }
}
