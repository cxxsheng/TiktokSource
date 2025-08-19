package X;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.bytedance.classroom.hostapi.platform.IHostSettings;
import com.bytedance.classroom.hostapi.platform.base.IBaseHostSettings;
import com.bytedance.ies.ugc.aweme.classroom.course.video.note.NotePageType;
import com.bytedance.ies.ugc.aweme.classroom.course.video.note.OpenNotePage;
import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.OrientationType;
import com.bytedance.ies.ugc.aweme.classroom.note.list.LynxContainerFragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0WxA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C844090WxA {
    public static String LIZIZ(NotePageType notePageType) {
        if (notePageType != null) {
            int i = C843730Wwa.LIZ[notePageType.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            return "bs_ot_note";
                        }
                        return "bs_default";
                    }
                    return "bs_my_note";
                }
                return "bs_all_note";
            }
            return "bs_note_edit";
        }
        return "bs_default";
    }

    public static Fragment LIZJ(FragmentManager fragmentManager) {
        List<Fragment> fragments = fragmentManager.getFragments();
        Intrinsics.checkNotNullExpressionValue(fragments, "getFragments(...)");
        for (Fragment fragment : fragments) {
            if (fragment.isResumed()) {
                return fragment;
            }
        }
        List<Fragment> fragments2 = fragmentManager.getFragments();
        Intrinsics.checkNotNullExpressionValue(fragments2, "getFragments(...)");
        for (Fragment fragment2 : fragments2) {
            if (fragment2.isAdded()) {
                return fragment2;
            }
        }
        return null;
    }

    public static boolean LIZLLL(FragmentManager fragmentManager, NotePageType... notePageTypeArr) {
        int backStackEntryCount = fragmentManager.getBackStackEntryCount();
        ArrayList arrayList = new ArrayList(notePageTypeArr.length);
        boolean z = false;
        for (NotePageType notePageType : notePageTypeArr) {
            arrayList.add(LIZIZ(notePageType));
        }
        int i = backStackEntryCount - 1;
        while (true) {
            if (i < 0) {
                break;
            }
            FragmentManager.BackStackEntry backStackEntryAt = fragmentManager.getBackStackEntryAt(i);
            Intrinsics.checkNotNullExpressionValue(backStackEntryAt, "getBackStackEntryAt(...)");
            if (CollectionsKt___CollectionsKt.contains(arrayList, backStackEntryAt.getName())) {
                i--;
            } else if (i > 0) {
                fragmentManager.popBackStack(fragmentManager.getBackStackEntryAt(i).getId(), 1);
                z = true;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("popBackStackOrClose, backStackIndex=");
        sb.append(i);
        C844080Wx9.LIZ("classroom_note", StringBuilderCache.release(sb));
        return z;
    }

    public static void LIZ(FragmentManager fragmentManager, OpenNotePage openNotePage) {
        boolean z;
        Fragment lynxContainerFragment;
        OpenNotePage.OpenNoteListPage openNoteListPage;
        boolean z2;
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Intrinsics.checkNotNullParameter(openNotePage, "openNotePage");
        if (fragmentManager.getFragments().size() <= 0) {
            z = true;
        } else {
            z = false;
        }
        boolean z3 = openNotePage instanceof OpenNotePage.OpenNoteListPage;
        NotePageType notePageTypeVV = null;
        if (z3 && (openNoteListPage = (OpenNotePage.OpenNoteListPage) openNotePage) != null) {
            if (z && openNotePage.getVideoOrientation() == OrientationType.LANDSCAPE_FULL_SCREEN) {
                z2 = true;
            } else {
                z2 = false;
            }
            openNoteListPage.setFirstCard(z2);
        }
        if (openNotePage instanceof OpenNotePage.OpenNoteEditPage) {
            lynxContainerFragment = new C844140WxF();
        } else if (z3) {
            Bundle bundle = new Bundle();
            bundle.putSerializable("open_note_list", openNotePage);
            lynxContainerFragment = new LynxContainerFragment();
            lynxContainerFragment.setArguments(bundle);
        } else {
            throw new NoWhenBranchMatchedException();
        }
        if (z) {
            FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
            fragmentTransactionBeginTransaction.replace(R.id.hkp, lynxContainerFragment);
            fragmentTransactionBeginTransaction.setReorderingAllowed(true);
            fragmentTransactionBeginTransaction.addToBackStack("first");
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            return;
        }
        if (openNotePage.getAllowClearBackStack()) {
            int backStackEntryCount = fragmentManager.getBackStackEntryCount();
            IBaseHostSettings iBaseHostSettings = (IBaseHostSettings) C0X0O.LIZIZ(Reflection.getOrCreateKotlinClass(IHostSettings.class));
            int intValue = 40;
            if (iBaseHostSettings != null) {
                intValue = iBaseHostSettings.getIntValue("classroom_max_note_page_number", false, 40);
            }
            if (backStackEntryCount >= intValue) {
                if (fragmentManager.getBackStackEntryCount() > 0) {
                    fragmentManager.popBackStack(fragmentManager.getBackStackEntryAt(0).getId(), 1);
                }
                FragmentTransaction fragmentTransactionBeginTransaction2 = fragmentManager.beginTransaction();
                fragmentTransactionBeginTransaction2.setCustomAnimations(R.anim.slide_in_right, R.anim.slide_out_left, R.anim.slide_in_left, R.anim.slide_out_right);
                fragmentTransactionBeginTransaction2.add(R.id.hkp, lynxContainerFragment);
                fragmentTransactionBeginTransaction2.setReorderingAllowed(true);
                fragmentTransactionBeginTransaction2.addToBackStack("first");
                fragmentTransactionBeginTransaction2.commitAllowingStateLoss();
                return;
            }
        }
        FragmentTransaction fragmentTransactionBeginTransaction3 = fragmentManager.beginTransaction();
        fragmentTransactionBeginTransaction3.setCustomAnimations(R.anim.slide_in_right, R.anim.slide_out_left, R.anim.slide_in_left, R.anim.slide_out_right);
        fragmentTransactionBeginTransaction3.replace(R.id.hkp, lynxContainerFragment);
        fragmentTransactionBeginTransaction3.setReorderingAllowed(true);
        Fragment fragmentLIZJ = LIZJ(fragmentManager);
        if (fragmentLIZJ instanceof C844140WxF) {
            notePageTypeVV = NotePageType.NoteEditPage;
        } else if (fragmentLIZJ instanceof LynxContainerFragment) {
            notePageTypeVV = ((LynxContainerFragment) fragmentLIZJ).vV();
        }
        fragmentTransactionBeginTransaction3.addToBackStack(LIZIZ(notePageTypeVV));
        fragmentTransactionBeginTransaction3.commitAllowingStateLoss();
    }
}
