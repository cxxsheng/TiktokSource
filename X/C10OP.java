package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.profile.panda.titlebar.moles.MoleQuickTop;
import com.ss.android.ugc.aweme.profile.subtab.SubTabItemDataWrapper;
import com.ss.android.ugc.aweme.profile.ui.subtab.IProfileSubTabCreator;
import com.ss.android.ugc.aweme.profile.ui.tab.IProfileSubTabVisibleListener;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10OP, reason: invalid class name */
/* loaded from: classes33.dex */
public abstract class C10OP<T> {
    public final List<T> LIZIZ;
    public Fragment LJ;
    public Bundle LJFF;
    public View LJI;
    public FragmentManager LJII;
    public boolean LJIIIZ;
    public C10P5 LJIIJ;
    public boolean LJIIJJI;
    public final int LIZ = R.id.i7z;
    public final MutableLiveData<List<SubTabItemDataWrapper>> LIZJ = new MutableLiveData<>();
    public final Map<Integer, SubTabItemDataWrapper> LIZLLL = new LinkedHashMap();
    public final Set<Integer> LJIIIIZZ = new LinkedHashSet();

    public abstract Set<IProfileSubTabCreator> LIZIZ();

    public abstract void LIZLLL(int i);

    public final void LIZJ() {
        FragmentManager fragmentManager = this.LJII;
        if (fragmentManager != null) {
            Intrinsics.checkNotNull(fragmentManager);
            if (!fragmentManager.isDestroyed() && this.LJ != null) {
                FragmentManager fragmentManager2 = this.LJII;
                Intrinsics.checkNotNull(fragmentManager2);
                fragmentManager2.executePendingTransactions();
                FragmentManager fragmentManager3 = this.LJII;
                Intrinsics.checkNotNull(fragmentManager3);
                FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager3.beginTransaction();
                Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
                Fragment fragment = this.LJ;
                Intrinsics.checkNotNull(fragment);
                fragmentTransactionBeginTransaction.hide(fragment);
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            }
        }
    }

    public final SubTabItemDataWrapper LIZ(int i) {
        return (SubTabItemDataWrapper) ((LinkedHashMap) this.LIZLLL).get(Integer.valueOf(i));
    }

    public final void LJFF(boolean z) {
        FragmentManager fragmentManager = this.LJII;
        if (fragmentManager != null) {
            Intrinsics.checkNotNull(fragmentManager);
            if (!fragmentManager.isDestroyed() && this.LJ != null) {
                FragmentManager fragmentManager2 = this.LJII;
                Intrinsics.checkNotNull(fragmentManager2);
                fragmentManager2.executePendingTransactions();
                FragmentManager fragmentManager3 = this.LJII;
                Intrinsics.checkNotNull(fragmentManager3);
                FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager3.beginTransaction();
                Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
                Fragment fragment = this.LJ;
                Intrinsics.checkNotNull(fragment);
                fragmentTransactionBeginTransaction.show(fragment);
                if (z) {
                    fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
                } else {
                    fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void LJ(int i) {
        String tag;
        Bundle bundle;
        AbstractC19287710Rc abstractC19287710Rc;
        C10TZ c10tz;
        MoleQuickTop moleQuickTopLJIIIZ;
        IProfileSubTabVisibleListener iProfileSubTabVisibleListener;
        IProfileSubTabVisibleListener iProfileSubTabVisibleListener2;
        Context context;
        C10OS c10os;
        Drawable backgroundDrawable;
        Fragment fragment;
        C10P5 c10p5;
        C19269310Ka c19269310KaLIZ;
        Bundle bundle2;
        Fragment fragment2;
        String tag2;
        FragmentManager fragmentManager = this.LJII;
        if (fragmentManager != null) {
            Intrinsics.checkNotNull(fragmentManager);
            if (!fragmentManager.isDestroyed()) {
                Fragment fragment3 = this.LJ;
                if (fragment3 != null) {
                    tag = fragment3.getTag();
                } else {
                    tag = null;
                }
                boolean z = true;
                if (tag != null && (fragment2 = this.LJ) != null && (tag2 = fragment2.getTag()) != null && Integer.parseInt(tag2) == i) {
                    LJFF(false);
                    return;
                }
                FragmentManager fragmentManager2 = this.LJII;
                Intrinsics.checkNotNull(fragmentManager2);
                fragmentManager2.executePendingTransactions();
                FragmentManager fragmentManager3 = this.LJII;
                Intrinsics.checkNotNull(fragmentManager3);
                Object objFindFragmentByTag = fragmentManager3.findFragmentByTag(String.valueOf(i));
                FragmentManager fragmentManager4 = this.LJII;
                Intrinsics.checkNotNull(fragmentManager4);
                FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager4.beginTransaction();
                Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
                if (this.LJFF == null) {
                    bundle = new Bundle();
                } else {
                    bundle = new Bundle(this.LJFF);
                }
                bundle.putBoolean("is_use_pager_style", this.LJIIJJI);
                SubTabItemDataWrapper subTabItemDataWrapper = (SubTabItemDataWrapper) ((LinkedHashMap) this.LIZLLL).get(Integer.valueOf(i));
                if (subTabItemDataWrapper != null && (c19269310KaLIZ = subTabItemDataWrapper.LIZ()) != null && (bundle2 = c19269310KaLIZ.LIZLLL) != null) {
                    bundle.putAll(bundle2);
                }
                if (objFindFragmentByTag == null) {
                    SubTabItemDataWrapper subTabItemDataWrapper2 = (SubTabItemDataWrapper) ((LinkedHashMap) this.LIZLLL).get(Integer.valueOf(i));
                    if (subTabItemDataWrapper2 != null) {
                        objFindFragmentByTag = subTabItemDataWrapper2.LIZIZ;
                    } else {
                        objFindFragmentByTag = null;
                    }
                    if (!(objFindFragmentByTag instanceof Fragment)) {
                        return;
                    }
                    if ((objFindFragmentByTag instanceof AbstractC19287710Rc) && C018S.LIZ && (c10p5 = this.LJIIJ) != null) {
                        ((AbstractC19287710Rc) objFindFragmentByTag).vV(c10p5, true, i);
                    }
                    Fragment fragment4 = (Fragment) objFindFragmentByTag;
                    if (fragment4 != null) {
                        if (fragment4.getArguments() == null) {
                            if (fragment4 != null) {
                                fragment4.setArguments(bundle);
                            }
                        } else {
                            Bundle arguments = fragment4.getArguments();
                            if (arguments != null) {
                                arguments.putAll(bundle);
                            }
                        }
                    }
                    fragmentTransactionBeginTransaction.add(this.LIZ, fragment4, String.valueOf(i));
                } else {
                    C10P5 c10p52 = this.LJIIJ;
                    if (c10p52 != null && (objFindFragmentByTag instanceof AbstractC19287710Rc) && (abstractC19287710Rc = (AbstractC19287710Rc) objFindFragmentByTag) != null) {
                        abstractC19287710Rc.vV(c10p52, false, i);
                    }
                    z = false;
                }
                Fragment fragment5 = this.LJ;
                if (fragment5 != null) {
                    Intrinsics.checkNotNull(fragment5);
                    fragmentTransactionBeginTransaction.hide(fragment5);
                }
                if (!z && (fragment = (Fragment) objFindFragmentByTag) != null) {
                    if (fragment.getArguments() == null) {
                        if (fragment != null) {
                            fragment.setArguments(bundle);
                        }
                    } else {
                        Bundle arguments2 = fragment.getArguments();
                        if (arguments2 != null) {
                            arguments2.putAll(bundle);
                        }
                    }
                }
                View view = this.LJI;
                if (view != null && (context = view.getContext()) != null && (objFindFragmentByTag instanceof C10OS) && (c10os = (C10OS) objFindFragmentByTag) != null && (backgroundDrawable = c10os.getBackgroundDrawable(context)) != null) {
                    View view2 = this.LJI;
                    if (view2 != null) {
                        view2.setBackground(backgroundDrawable);
                    }
                } else {
                    View view3 = this.LJI;
                    if (view3 != null) {
                        view3.setBackgroundColor(0);
                    }
                }
                Fragment fragment6 = (Fragment) objFindFragmentByTag;
                fragmentTransactionBeginTransaction.show(fragment6);
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                ActivityResultCaller activityResultCaller = this.LJ;
                if ((activityResultCaller instanceof IProfileSubTabVisibleListener) && (iProfileSubTabVisibleListener2 = (IProfileSubTabVisibleListener) activityResultCaller) != null) {
                    iProfileSubTabVisibleListener2.Bf(false, IProfileSubTabVisibleListener.VisibleChangeType.TAB_SWITCH_CHANGE);
                }
                this.LJ = fragment6;
                if ((fragment6 instanceof IProfileSubTabVisibleListener) && (iProfileSubTabVisibleListener = (IProfileSubTabVisibleListener) fragment6) != null) {
                    iProfileSubTabVisibleListener.Bf(this.LJIIIZ, IProfileSubTabVisibleListener.VisibleChangeType.TAB_SWITCH_CHANGE);
                }
                C19291410Sn c19291410SnLIZLLL = C19288310Ri.LIZLLL(fragment6);
                if (c19291410SnLIZLLL != null && (c10tz = c19291410SnLIZLLL.a) != null && (moleQuickTopLJIIIZ = c10tz.LJIIIZ()) != null) {
                    moleQuickTopLJIIIZ.LJJ(fragment6);
                }
            }
        }
    }

    public C10OP(boolean z, List list) {
        this.LIZIZ = list;
        for (IProfileSubTabCreator iProfileSubTabCreator : LIZIZ()) {
            this.LIZLLL.put(Integer.valueOf(iProfileSubTabCreator.getSubTabItemData().LIZ), new SubTabItemDataWrapper(iProfileSubTabCreator, ((C10OQ) this).LJIIL));
        }
    }
}
