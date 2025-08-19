package X;

import com.ss.android.ugc.aweme.im.newshareconfig.BaseShareConfigRepo;
import com.ss.android.ugc.aweme.im.selectpanel.filters.RelationFilterParams;
import com.ss.android.ugc.aweme.im.service.model.relationpanel.IMContactSelectDataConfig;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xsE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1840030xsE {
    public static final /* synthetic */ int LIZ = 0;

    public static IMContactSelectDataConfig LIZ(RelationFilterParams parameters) {
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        List listLIZIZ = BaseShareConfigRepo.LIZIZ(parameters);
        C1839780xrp c1839780xrp = new C1839780xrp();
        c1839780xrp.LIZ.add(new C1841200xu7("conversation_page", LivePhotoEditExperiments.DEFAULT, 0, null, listLIZIZ, null, 0, 236));
        C1839780xrp c1839780xrp2 = new C1839780xrp();
        c1839780xrp2.LIZ.add(new C1841200xu7("user_had_follow", 30000, 0, CollectionsKt__CollectionsJVMKt.listOf("user_db_sort_weight"), listLIZIZ, null, 0, 228));
        c1839780xrp2.LJII = true;
        c1839780xrp2.LIZ(CollectionsKt__CollectionsJVMKt.listOf("placed_rear_sort"));
        IMContactSelectDataConfig iMContactSelectDataConfig = new IMContactSelectDataConfig();
        iMContactSelectDataConfig.LIZ.add(c1839780xrp);
        iMContactSelectDataConfig.LIZ.add(c1839780xrp2);
        iMContactSelectDataConfig.LIZIZ = "getContactConfig";
        return iMContactSelectDataConfig;
    }

    public static IMContactSelectDataConfig LIZIZ(C575850MbU c575850MbU, boolean z, boolean z2, int i) {
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            z2 = false;
        }
        RelationFilterParams relationFilterParams = new RelationFilterParams(8, false);
        relationFilterParams.LJFF = false;
        relationFilterParams.LJI = true;
        relationFilterParams.LJJI = true;
        relationFilterParams.LJIJJLI = true;
        relationFilterParams.LJIL = z;
        relationFilterParams.LJJ = z2;
        relationFilterParams.LJJII = c575850MbU.LJIJJLI;
        relationFilterParams.LJJIII = c575850MbU.LJIL;
        return LIZ(relationFilterParams);
    }
}
