package X;

import com.ss.android.ugc.aweme.account.service.AvoidRestartData;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.0VQb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C801660VQb {
    public static AvoidRestartData LIZJ(AvoidRestartData avoidRestartData) {
        List<String> listEmptyList;
        List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf("com.ss.android.ugc.aweme.main.MainActivity");
        if (avoidRestartData == null || (listEmptyList = avoidRestartData.getKeepActivities()) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        listMutableListOf.addAll(listEmptyList);
        return new AvoidRestartData(true, listMutableListOf, true, true);
    }

    public static AvoidRestartData LIZ(AvoidRestartData avoidRestartData) {
        List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf("com.ss.android.ugc.aweme.account.business.logout.LogoutDialogActivity", "com.ss.android.ugc.aweme.main.MainActivity");
        List<String> keepActivities = avoidRestartData.getKeepActivities();
        if (keepActivities == null) {
            keepActivities = CollectionsKt__CollectionsKt.emptyList();
        }
        listMutableListOf.addAll(keepActivities);
        return new AvoidRestartData(true, listMutableListOf, true, false);
    }

    public static AvoidRestartData LIZIZ(AvoidRestartData avoidRestartData) {
        List<String> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) avoidRestartData.getKeepActivities());
        mutableList.add("com.ss.android.ugc.aweme.account.business.login.DYLoginActivity");
        mutableList.add("com.ss.android.ugc.aweme.main.MainActivity");
        AvoidRestartData avoidRestartDataCopy = avoidRestartData.copy(true, mutableList, true, avoidRestartData.keepTopActivity);
        if (avoidRestartDataCopy == null) {
            return new AvoidRestartData(true, CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"com.ss.android.ugc.aweme.account.business.login.DYLoginActivity", "com.ss.android.ugc.aweme.main.MainActivity"}), true, false);
        }
        return avoidRestartDataCopy;
    }
}
