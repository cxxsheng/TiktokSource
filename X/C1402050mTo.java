package X;

import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.moment.dialog.MomentBrowseRecordDialogFragment;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.interaction.api.browserecord.model.BrowseItem;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mTo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1402050mTo {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(C1402040mTn clickParams) {
        Intrinsics.checkNotNullParameter(clickParams, "clickParams");
        FragmentActivity fragmentActivity = clickParams.LIZ;
        if (fragmentActivity == null) {
            return;
        }
        C1402430mUQ c1402430mUQ = new C1402430mUQ();
        c1402430mUQ.LIZ = clickParams.LIZIZ;
        List<BrowseItem> listEmptyList = clickParams.LIZJ;
        if (listEmptyList == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        long jLongValue = 0;
        if (clickParams.LIZLLL <= 0) {
            C1402410mUO.LJFF(c1402430mUQ, "no_viewer");
            return;
        }
        Long l = clickParams.LJ;
        if (l != null) {
            jLongValue = l.longValue();
        }
        if (jLongValue > TimeUnit.DAYS.toSeconds(30L)) {
            BrandService brandService = BrandService.INSTANCE;
            brandService.getClass();
            DmtToast.makeNeutralToast(fragmentActivity, brandService.getString(R.string.__res_0x7f112d45, BrandService.LIZIZ)).show();
            C1402410mUO.LJFF(c1402430mUQ, "expire");
            return;
        }
        if (listEmptyList.isEmpty()) {
            C1402410mUO.LJFF(c1402430mUQ, "no_visible_viewer");
        } else {
            LIZIZ(clickParams);
            C1402410mUO.LJFF(c1402430mUQ, "with_viewer");
        }
    }

    public static void LIZIZ(final C1402040mTn clickParams) {
        FragmentManager supportFragmentManager;
        long playCount;
        AwemeStatistics statistics;
        Intrinsics.checkNotNullParameter(clickParams, "clickParams");
        FragmentActivity fragmentActivity = clickParams.LIZ;
        if (fragmentActivity != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null) {
            C1402080mTr c1402080mTr = MomentBrowseRecordDialogFragment.Companion;
            Aweme aweme = clickParams.LIZIZ;
            long j = clickParams.LIZLLL;
            String str = clickParams.LJFF;
            String str2 = clickParams.LJI;
            String str3 = clickParams.LJII;
            c1402080mTr.getClass();
            Bundle bundle = new Bundle();
            bundle.putLong("play_uv_count", j);
            if (aweme != null && (statistics = aweme.getStatistics()) != null) {
                playCount = statistics.getPlayCount();
            } else {
                playCount = 0;
            }
            bundle.putLong("play_count", playCount);
            bundle.putString("browse_status", "with_viewer");
            bundle.putSerializable("aweme", aweme);
            bundle.putSerializable("enter_method", str);
            bundle.putSerializable("enter_from", str2);
            bundle.putString("insert_uid_with_digg_notice", str3);
            MomentBrowseRecordDialogFragment momentBrowseRecordDialogFragment = new MomentBrowseRecordDialogFragment();
            momentBrowseRecordDialogFragment.setArguments(bundle);
            momentBrowseRecordDialogFragment.setBrowseRecordListener(new InterfaceC1402070mTq() { // from class: X.0mTp
                @Override // X.InterfaceC1402070mTq
                public final void LIZ(List list, long j2, String str4) {
                    Function3<List<BrowseItem>, Long, Boolean, Unit> function3;
                    C1402040mTn c1402040mTn = clickParams;
                    if (c1402040mTn != null && (function3 = c1402040mTn.LJIIIIZZ) != null) {
                        function3.invoke(list, Long.valueOf(j2), Boolean.valueOf(Intrinsics.areEqual(str4, "expire")));
                    }
                }
            });
            momentBrowseRecordDialogFragment.show(supportFragmentManager, "MomentBrowseRecordDialogFragment");
        }
    }
}
