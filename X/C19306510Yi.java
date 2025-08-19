package X;

import android.os.Bundle;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.friends.experiment.HomepageMateCountShowAtLastSetting;
import com.ss.android.ugc.aweme.friends.friendlist.FriendsListUtils;
import com.ss.android.ugc.aweme.friends.friendlist.OldFriendListMode;
import com.ss.android.ugc.aweme.friends.mate.MateSimpleListConfig;
import com.ss.android.ugc.aweme.friends.service.MateRelationBtn;
import com.ss.android.ugc.aweme.mate.matelist.MateListUtils;
import com.ss.android.ugc.aweme.mate.matelist.experiment.HideHomepageFriendCountSettings;
import com.ss.android.ugc.aweme.mate.matesimplelist.MateSimpleListDialogFragment;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.RelationLog;
import io.reactivex.subjects.PublishSubject;
import java.util.List;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10Yi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19306510Yi implements C10YY {
    public static final C19306510Yi LIZ = new C19306510Yi();
    public static final PublishSubject<C19306610Yj> LIZIZ;

    @Override // X.C10YY
    public final boolean LJ() {
        return C083900Da.LIZ;
    }

    @Override // X.C10YY
    public final C19306410Yh LJFF() {
        return MateListUtils.LIZ();
    }

    @Override // X.C10YY
    public final boolean LJI() {
        return MateListUtils.LIZLLL();
    }

    @Override // X.C10YY
    public final boolean LIZIZ() {
        if (FriendsListUtils.LIZ() == OldFriendListMode.MutualPageMutualData) {
            return true;
        }
        return false;
    }

    static {
        PublishSubject<C19306610Yj> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        LIZIZ = publishSubjectCreate;
    }

    @Override // X.C10YY
    public final boolean LIZJ() {
        if (C19362310iI.LIZIZ.LJIIIIZZ()) {
            Lazy lazy = HomepageMateCountShowAtLastSetting.LIZ;
            if (((Boolean) HomepageMateCountShowAtLastSetting.LIZ.getValue()).booleanValue()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static void LJII(long j) {
        Object objCreateFailure;
        if (C083900Da.LIZ && j >= 0) {
            try {
                objCreateFailure = Integer.valueOf((int) j);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fri.se.fri16", "oref", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1873isSuccessimpl(objCreateFailure)) {
                int iIntValue = ((Number) objCreateFailure).intValue();
                RelationLog.i("familiar_list_log", "onRefresh, total=" + j);
                AccountProxyService.userService().getCurUser().setNewFriendCount(iIntValue);
                LIZIZ.onNext(new Object() { // from class: X.10Yj
                });
            }
        }
    }

    @Override // X.C10YY
    public final boolean LIZLLL(User user) {
        if (C10YW.LIZIZ(user) != null) {
            List listLIZIZ = C10YW.LIZIZ(user);
            if (listLIZIZ != null) {
                int i = 0;
                for (Object obj : listLIZIZ) {
                    if (obj != MateRelationBtn.MUTUAL && obj != MateRelationBtn.FRIENDS) {
                        i++;
                    } else {
                        if (i >= 0) {
                            return true;
                        }
                        return false;
                    }
                }
                return false;
            }
            return false;
        }
        if (!((Boolean) HideHomepageFriendCountSettings.LIZ.getValue()).booleanValue() && MateListUtils.LIZLLL()) {
            return true;
        }
        return false;
    }

    @Override // X.C10YY
    public final void LIZ(FragmentManager fragmentManager, MateSimpleListConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        MateSimpleListDialogFragment.Companion.getClass();
        MateSimpleListDialogFragment mateSimpleListDialogFragment = new MateSimpleListDialogFragment();
        Bundle bundle = new Bundle();
        bundle.putSerializable("mate_simple_list_config", config);
        mateSimpleListDialogFragment.setArguments(bundle);
        FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
        fragmentTransactionBeginTransaction.add(mateSimpleListDialogFragment, "mate_simple_list");
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }
}
