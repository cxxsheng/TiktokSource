package X;

import android.content.res.Resources;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ecommerce.util.ECommerceTrackData;
import com.ss.android.ugc.tools.CukaieManifest;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MB3, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MB3 {
    public int LIZ;
    public int LIZIZ;
    public int LIZJ;
    public List<? extends C0M99> LIZLLL;
    public int LJ;
    public String LJFF;
    public boolean LJI;
    public ECommerceTrackData LJII;
    public String LJIIIIZZ;

    public C0MB3() {
        this(null);
    }

    public C0MB3(Object obj) throws Resources.NotFoundException {
        List<? extends C0M99> categories = CollectionsKt__CollectionsKt.listOf((Object[]) new C0M99[]{C0M93.LIZ(), C0M93.LIZJ(), C0M93.LIZIZ()});
        String hintText = CukaieManifest.LIZ().getResources().getString(R.string.__res_0x7f118215);
        ECommerceTrackData eCommerceTrackData = new ECommerceTrackData(0);
        Intrinsics.checkNotNullParameter(categories, "categories");
        Intrinsics.checkNotNullParameter(hintText, "hintText");
        this.LIZ = 9;
        this.LIZIZ = 1;
        this.LIZJ = 9;
        this.LIZLLL = categories;
        this.LJ = 0;
        this.LJFF = hintText;
        this.LJI = false;
        this.LJII = eCommerceTrackData;
        this.LJIIIIZZ = "";
    }
}
