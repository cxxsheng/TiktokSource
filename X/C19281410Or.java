package X;

import android.content.res.Configuration;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.view.OneShotPreDrawListener;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.interf.IAbility;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.experiment.ProfileFixFirefoxInOutSync;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.titlebar.moles.MoleQuickTop;
import com.ss.android.ugc.aweme.profile.subtab.ProfileSubTabScrollView;
import com.ss.android.ugc.aweme.profile.tab.lynx.LynxTabBulletView;
import com.ss.android.ugc.aweme.profile.tab3.core.FireFoxAwemeListFragment;
import com.ss.android.ugc.aweme.profile.tab3.core.FireFoxFragment$initData$2;
import com.ss.android.ugc.aweme.profile.tab3.core.FireFoxSubTabLayout;
import com.ss.android.ugc.aweme.profile.ui.core.UserPandaFragment;
import com.ss.android.ugc.aweme.profile.ui.tab.IProfileSubTabVisibleListener;
import com.ss.android.ugc.aweme.profile.ui.tab.IProfileTabVisibleListener;
import com.ss.android.ugc.aweme.setting.CommonThemeServiceImpl;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS563S0200000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;

/* renamed from: X.10Or, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19281410Or extends AbstractC19287710Rc implements C10OU, IProfileTabVisibleListener {

    /* renamed from: m, reason: collision with root package name */
    public C0CZI f3911m;
    public C0EZV n;
    public C19281510Os o;
    public FireFoxSubTabLayout p;
    public ProfileSubTabScrollView q;
    public C10P5 r;
    public C10UV s;
    public Map<Integer, View> l = new LinkedHashMap();

    /* renamed from: t, reason: collision with root package name */
    public final Bundle f3912t = new Bundle();

    @Override // X.AbstractC19287710Rc
    public final void LLLLZLL() {
    }

    @Override // X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/profile/tab3/core/FireFoxFragment";
    }

    @Override // X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "FireFoxFragment";
    }

    @Override // X.AbstractC19287710Rc
    public final boolean isEmpty() {
        return false;
    }

    @Override // X.InterfaceC1324000kRv
    public final View LJJI() {
        return this.q;
    }

    @Override // X.C10OU
    public final void C9() {
        C19281510Os c19281510Os = this.o;
        if (c19281510Os != null) {
            c19281510Os.LIZJ();
        }
    }

    @Override // X.InterfaceC19282210Oz
    public final void LJIILLIIL() {
        InterfaceC19282210Oz interfaceC19282210Oz;
        C19281510Os c19281510Os = this.o;
        C10OS c10osLIZ = null;
        if (c19281510Os != null) {
            c10osLIZ = c19281510Os.LIZ();
        }
        if ((c10osLIZ instanceof InterfaceC19282210Oz) && (interfaceC19282210Oz = (InterfaceC19282210Oz) c10osLIZ) != null) {
            interfaceC19282210Oz.LJIILLIIL();
        }
    }

    @Override // X.InterfaceC19282210Oz
    public final boolean LJJJZ() {
        InterfaceC19282210Oz interfaceC19282210Oz;
        C19281510Os c19281510Os = this.o;
        C10OS c10osLIZ = null;
        if (c19281510Os != null) {
            c10osLIZ = c19281510Os.LIZ();
        }
        if ((c10osLIZ instanceof InterfaceC19282210Oz) && (interfaceC19282210Oz = (InterfaceC19282210Oz) c10osLIZ) != null) {
            return interfaceC19282210Oz.LJJJZ();
        }
        return false;
    }

    @Override // X.AbstractC19287710Rc, X.InterfaceC19280110Oe
    public final void cN() {
        InterfaceC19280110Oe interfaceC19280110Oe;
        C19281510Os c19281510Os = this.o;
        C10OS c10osLIZ = null;
        if (c19281510Os != null) {
            c10osLIZ = c19281510Os.LIZ();
        }
        if ((c10osLIZ instanceof InterfaceC19280110Oe) && (interfaceC19280110Oe = (InterfaceC19280110Oe) c10osLIZ) != null) {
            interfaceC19280110Oe.cN();
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        C10OS c10osLIZ;
        Map<Integer, C19281610Ot> map;
        InterfaceC19280110Oe interfaceC19280110Oe;
        super.onDestroyView();
        C19281510Os c19281510Os = this.o;
        if (c19281510Os != null) {
            c10osLIZ = c19281510Os.LIZ();
        } else {
            c10osLIZ = null;
        }
        if ((c10osLIZ instanceof InterfaceC19280110Oe) && (interfaceC19280110Oe = (InterfaceC19280110Oe) c10osLIZ) != null) {
            interfaceC19280110Oe.Mr();
        }
        this.f3911m = null;
        this.n = null;
        C19281510Os c19281510Os2 = this.o;
        if (c19281510Os2 != null && (map = c19281510Os2.LIZLLL) != null) {
            ((LinkedHashMap) map).clear();
        }
        this.o = null;
        this.p = null;
        this.r = null;
        this.s = null;
        ((LinkedHashMap) this.l).clear();
    }

    @Override // X.AbstractC19287710Rc, X.InterfaceC19280110Oe, X.C10OS
    public final void clearData() {
        FragmentManager fragmentManager;
        super.clearData();
        C19281510Os c19281510Os = this.o;
        if (c19281510Os != null && (fragmentManager = c19281510Os.LJI) != null) {
            Intrinsics.checkNotNull(fragmentManager);
            for (ActivityResultCaller activityResultCaller : fragmentManager.getFragments()) {
                if (activityResultCaller instanceof C10OS) {
                    ((C10OS) activityResultCaller).clearData();
                }
            }
            FragmentManager fragmentManager2 = c19281510Os.LJI;
            if (fragmentManager2 != null) {
                Intrinsics.checkNotNull(fragmentManager2);
                if (!fragmentManager2.isDestroyed() && c19281510Os.LJ != null) {
                    FragmentManager fragmentManager3 = c19281510Os.LJI;
                    Intrinsics.checkNotNull(fragmentManager3);
                    fragmentManager3.executePendingTransactions();
                    FragmentManager fragmentManager4 = c19281510Os.LJI;
                    Intrinsics.checkNotNull(fragmentManager4);
                    FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager4.beginTransaction();
                    Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
                    Fragment fragment = c19281510Os.LJ;
                    Intrinsics.checkNotNull(fragment);
                    fragmentTransactionBeginTransaction.hide(fragment);
                    fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                }
            }
            c19281510Os.LJ = null;
            c19281510Os.LIZJ.setValue(null);
            c19281510Os.LJII.clear();
        }
    }

    @Override // X.AbstractC19287710Rc, X.InterfaceC19280110Oe
    public final void i1(boolean z) {
        InterfaceC19280110Oe interfaceC19280110Oe;
        C19281510Os c19281510Os = this.o;
        C10OS c10osLIZ = null;
        if (c19281510Os != null) {
            c10osLIZ = c19281510Os.LIZ();
        }
        if ((c10osLIZ instanceof InterfaceC19280110Oe) && (interfaceC19280110Oe = (InterfaceC19280110Oe) c10osLIZ) != null) {
            interfaceC19280110Oe.i1(z);
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.zcz);
        OneShotPreDrawListener.Companion.add(view_$_findCachedViewById, new ALambdaS563S0200000_38(view_$_findCachedViewById, this, 89));
    }

    public final View _$_findCachedViewById(int i) {
        if (this.l == null) {
            this.l = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.l.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.l.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // X.AbstractC19287710Rc, X.InterfaceC19280110Oe
    public final void W(User user) {
        InterfaceC19280110Oe interfaceC19280110Oe;
        super.W(user);
        C10P5 c10p5 = this.r;
        if (c10p5 != null) {
            c10p5.LIZIZ = user;
        }
        C19281510Os c19281510Os = this.o;
        List<Integer> list = null;
        if (c19281510Os != null) {
            C0CZI c0czi = this.f3911m;
            if (c0czi != null) {
                list = c0czi.LIZJ;
            }
            c19281510Os.LIZIZ(list);
        }
        C19281510Os c19281510Os2 = this.o;
        if (c19281510Os2 != null) {
            Iterator it = CollectionsKt___CollectionsKt.filterNotNull(((LinkedHashMap) c19281510Os2.LIZLLL).values()).iterator();
            while (it.hasNext()) {
                C10OS c10os = ((C19281610Ot) it.next()).LJI;
                if ((c10os instanceof InterfaceC19280110Oe) && (interfaceC19280110Oe = (InterfaceC19280110Oe) c10os) != null) {
                    interfaceC19280110Oe.W(user);
                }
            }
        }
    }

    @Override // X.AbstractC19287710Rc
    public final void zV(Boolean bool) {
        FragmentManager fragmentManager;
        List<Fragment> fragments;
        boolean z;
        C10OS c10os;
        View viewLJJLIIIJJIZ;
        Fragment fragment;
        C19281510Os c19281510Os = this.o;
        if (c19281510Os != null && (fragmentManager = c19281510Os.LJI) != null && (fragments = fragmentManager.getFragments()) != null && !fragments.isEmpty()) {
            int size = fragments.size();
            for (int i = 0; i < size; i++) {
                if (((Boolean) ProfileFixFirefoxInOutSync.LIZ.getValue()).booleanValue()) {
                    z = true;
                } else {
                    z = c19281510Os.LJIIIIZZ;
                }
                if (!Intrinsics.areEqual(fragments.get(i), c19281510Os.LJ) || (((fragment = c19281510Os.LJ) != null && fragment.isHidden()) || !z)) {
                    ActivityResultCaller activityResultCaller = fragments.get(i);
                    if ((activityResultCaller instanceof C10OS) && (c10os = (C10OS) activityResultCaller) != null && (viewLJJLIIIJJIZ = c10os.LJJLIIIJJIZ()) != null) {
                        try {
                            if (viewLJJLIIIJJIZ instanceof RecyclerView) {
                                ((RecyclerView) viewLJJLIIIJJIZ).scrollToPosition(0);
                            } else if (viewLJJLIIIJJIZ instanceof ListView) {
                                ((ListView) viewLJJLIIIJJIZ).smoothScrollToPosition(0);
                            } else if (viewLJJLIIIJJIZ instanceof LynxTabBulletView) {
                                ((LynxTabBulletView) viewLJJLIIIJJIZ).onEvent(new C19280210Of());
                            } else {
                                viewLJJLIIIJJIZ.scrollTo(0, 0);
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.tab5.co.fir8", "doscr1ttop", "java/lang/Exception", ProfileManager.VERSION);
                            CrashlyticsWrapper.catchException(e);
                        }
                    }
                }
            }
        }
    }

    @Override // X.AbstractC19287710Rc
    public final void qF0(String str, String str2) {
        this.f3912t.putString("uid", str);
        this.f3912t.putString("sec_user_id", str2);
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.tab.IProfileTabVisibleListener
    public final void V0(boolean z, IProfileTabVisibleListener.VisibleChangeType changeType) {
        IProfileSubTabVisibleListener.VisibleChangeType visibleChangeType;
        Fragment fragment;
        C19291410Sn c19291410SnLIZLLL;
        C10TZ c10tz;
        MoleQuickTop moleQuickTopLJIIIZ;
        IProfileSubTabVisibleListener iProfileSubTabVisibleListener;
        Intrinsics.checkNotNullParameter(changeType, "changeType");
        C19281510Os c19281510Os = this.o;
        if (c19281510Os != null) {
            c19281510Os.LJIIIIZZ = z;
            int i = C19281210Op.LIZ[changeType.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        visibleChangeType = IProfileSubTabVisibleListener.VisibleChangeType.PARENT_SWITCH_CHANGE;
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    visibleChangeType = IProfileSubTabVisibleListener.VisibleChangeType.PARENT_TAB_SWITCH_CHANGE;
                }
            } else {
                visibleChangeType = IProfileSubTabVisibleListener.VisibleChangeType.PARENT_PAGE_CHANGE;
            }
            ActivityResultCaller activityResultCaller = c19281510Os.LJ;
            if ((activityResultCaller instanceof IProfileSubTabVisibleListener) && (iProfileSubTabVisibleListener = (IProfileSubTabVisibleListener) activityResultCaller) != null) {
                iProfileSubTabVisibleListener.Bf(z, visibleChangeType);
            }
            if (z && (fragment = c19281510Os.LJ) != null && (c19291410SnLIZLLL = C19288310Ri.LIZLLL(fragment)) != null && (c10tz = c19291410SnLIZLLL.a) != null && (moleQuickTopLJIIIZ = c10tz.LJIIIZ()) != null) {
                moleQuickTopLJIIIZ.LJJ(fragment);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Object obj;
        ProfileSubTabScrollView profileSubTabScrollView;
        Boolean boolValueOf;
        Boolean boolValueOf2;
        Set<C19281610Ot> set;
        List<Integer> list;
        FragmentTransaction fragmentTransactionBeginTransaction;
        Fragment fragment;
        C0CZI c0czi;
        Set<C19281610Ot> set2;
        String uid;
        String secUid;
        String string;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        C10P5 c10p5 = this.r;
        if (c10p5 != null) {
            obj = c10p5.LJIJ;
        } else {
            obj = null;
        }
        View view2 = getView();
        if (view2 != null) {
            profileSubTabScrollView = (ProfileSubTabScrollView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.sr_);
        } else {
            profileSubTabScrollView = null;
        }
        this.q = profileSubTabScrollView;
        if (obj instanceof C10UV) {
            this.s = (C10UV) obj;
        }
        this.p = (FireFoxSubTabLayout) _$_findCachedViewById(R.id.zcz);
        C0CZI c0czi2 = this.f3911m;
        if (c0czi2 != null) {
            boolValueOf = Boolean.valueOf(c0czi2.LIZ);
        } else {
            boolValueOf = null;
        }
        if (C098S.LIZIZ(boolValueOf)) {
            FireFoxSubTabLayout fireFoxSubTabLayout = this.p;
            if (fireFoxSubTabLayout != null) {
                fireFoxSubTabLayout.setVisibility(0);
            }
        } else {
            FireFoxSubTabLayout fireFoxSubTabLayout2 = this.p;
            if (fireFoxSubTabLayout2 != null) {
                fireFoxSubTabLayout2.setVisibility(8);
            }
        }
        C19281510Os c19281510Os = new C19281510Os(this.g, this);
        this.o = c19281510Os;
        C10P5 c10p52 = this.r;
        c19281510Os.LJIIIZ = c10p52;
        if (c10p52 != null) {
            this.f3912t.putBoolean("is_my_profile", c10p52.LIZ);
            if (c10p52.LIZ) {
                this.f3912t.putString("uid", AccountProxyService.userService().getCurUserId());
                this.f3912t.putString("sec_user_id", AccountProxyService.userService().getCurSecUserId());
            } else {
                Bundle bundle2 = this.f3912t;
                User user = c10p52.LIZIZ;
                if (user != null) {
                    uid = user.getUid();
                } else {
                    uid = null;
                }
                bundle2.putString("uid", uid);
                Bundle bundle3 = this.f3912t;
                User user2 = c10p52.LIZIZ;
                if (user2 != null) {
                    secUid = user2.getSecUid();
                } else {
                    secUid = null;
                }
                bundle3.putString("sec_user_id", secUid);
            }
            Bundle bundle4 = this.f3912t;
            Bundle bundle5 = c10p52.LJI;
            if (bundle5 != null) {
                string = bundle5.getString("cid");
            } else {
                string = null;
            }
            bundle4.putString("cid", string);
            C19281510Os c19281510Os2 = this.o;
            if (c19281510Os2 != null) {
                Bundle bundle6 = this.f3912t;
                Intrinsics.checkNotNullParameter(bundle6, "bundle");
                bundle6.putBoolean("is_as_profile_sub_tab", true);
                c19281510Os2.LJFF = bundle6;
            }
        }
        C19281510Os c19281510Os3 = this.o;
        if (c19281510Os3 != null && (c0czi = this.f3911m) != null && (set2 = c0czi.LIZIZ) != null) {
            for (C19281610Ot c19281610Ot : set2) {
                c19281510Os3.LIZLLL.put(Integer.valueOf(c19281610Ot.LIZ.getTabType()), c19281610Ot);
            }
        }
        FireFoxSubTabLayout fireFoxSubTabLayout3 = this.p;
        if (fireFoxSubTabLayout3 != null) {
            fireFoxSubTabLayout3.setNeedShowCount(false);
        }
        C19281510Os c19281510Os4 = this.o;
        if (c19281510Os4 != null) {
            FragmentManager childFragmentManager = getChildFragmentManager();
            Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
            FragmentManager fragmentManager = c19281510Os4.LJI;
            if (fragmentManager != null && !Intrinsics.areEqual(fragmentManager, childFragmentManager)) {
                CrashlyticsWrapper.catchException(new RuntimeException("一个subTabManager只允许设置一次FragmentManager"));
                FragmentManager fragmentManager2 = c19281510Os4.LJI;
                Intrinsics.checkNotNull(fragmentManager2);
                if (!fragmentManager2.isDestroyed()) {
                    FragmentManager fragmentManager3 = c19281510Os4.LJI;
                    if (fragmentManager3 != null) {
                        fragmentTransactionBeginTransaction = fragmentManager3.beginTransaction();
                    } else {
                        fragmentTransactionBeginTransaction = null;
                    }
                    Iterator it = ((LinkedHashMap) c19281510Os4.LIZLLL).values().iterator();
                    while (it.hasNext()) {
                        Object obj2 = ((C19281610Ot) it.next()).LJI;
                        if ((obj2 instanceof Fragment) && (fragment = (Fragment) obj2) != null && fragmentTransactionBeginTransaction != null) {
                            fragmentTransactionBeginTransaction.remove(fragment);
                        }
                    }
                    if (fragmentTransactionBeginTransaction != null) {
                        fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
                    }
                }
                c19281510Os4.LJI = childFragmentManager;
            } else {
                c19281510Os4.LJI = childFragmentManager;
            }
        }
        C19281510Os c19281510Os5 = this.o;
        if (c19281510Os5 != null) {
            c19281510Os5.LJIIJJI = this.q;
        }
        ProfileSubTabScrollView profileSubTabScrollView2 = this.q;
        if (profileSubTabScrollView2 != null) {
            profileSubTabScrollView2.setSubTabScrollViewProvider(new C10RV() { // from class: X.10Oy
                @Override // X.C10RV
                public final View LIZ() {
                    C10OS c10osLIZ;
                    C19281510Os c19281510Os6 = this.LIZ.o;
                    if (c19281510Os6 != null && (c10osLIZ = c19281510Os6.LIZ()) != null) {
                        return c10osLIZ.LJJLIIIJJIZ();
                    }
                    return null;
                }
            });
        }
        FireFoxSubTabLayout fireFoxSubTabLayout4 = this.p;
        if (fireFoxSubTabLayout4 != null) {
            fireFoxSubTabLayout4.setUpWithSubTabManager(this.o);
        }
        C19281510Os c19281510Os6 = this.o;
        if (c19281510Os6 != null) {
            C0CZI c0czi3 = this.f3911m;
            if (c0czi3 != null) {
                list = c0czi3.LIZJ;
            } else {
                list = null;
            }
            c19281510Os6.LIZIZ(list);
        }
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.zcz);
        OneShotPreDrawListener.Companion.add(view_$_findCachedViewById, new ALambdaS563S0200000_38(view_$_findCachedViewById, this, 89));
        C0CZI c0czi4 = this.f3911m;
        if (c0czi4 != null && (set = c0czi4.LIZIZ) != null) {
            Iterator<T> it2 = set.iterator();
            while (it2.hasNext()) {
                InterfaceC19282010Ox interfaceC19282010Ox = ((C19281610Ot) it2.next()).LJFF;
                if (interfaceC19282010Ox != null) {
                    Class<? extends IAbility> clsWV0 = interfaceC19282010Ox.WV0();
                    if ((clsWV0 instanceof Class) && clsWV0 != null) {
                        C788130Up6.LIZ.getClass();
                        C788130Up6.LIZ(clsWV0, interfaceC19282010Ox, this);
                    }
                }
            }
        }
        C0CZI c0czi5 = this.f3911m;
        if (c0czi5 != null) {
            boolValueOf2 = Boolean.valueOf(c0czi5.LIZ);
        } else {
            boolValueOf2 = null;
        }
        if (C098S.LIZIZ(boolValueOf2)) {
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), new C430170Gn6(CoroutineExceptionHandler.Key), null, new FireFoxFragment$initData$2(this, null), 2, null);
        }
        getChildFragmentManager().registerFragmentLifecycleCallbacks(new FragmentManager.FragmentLifecycleCallbacks() { // from class: X.10RR
            @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
            public final void onFragmentViewDestroyed(FragmentManager fm, Fragment f) {
                UserPandaFragment userPandaFragmentLIZIZ;
                C10TZ c10tz;
                MoleQuickTop moleQuickTopLJIIIZ;
                Intrinsics.checkNotNullParameter(fm, "fm");
                Intrinsics.checkNotNullParameter(f, "f");
                super.onFragmentViewDestroyed(fm, f);
                if ((f instanceof AbstractC19287710Rc) && (userPandaFragmentLIZIZ = C19288310Ri.LIZIZ(f)) != null && (c10tz = userPandaFragmentLIZIZ.f) != null && (moleQuickTopLJIIIZ = c10tz.LJIIIZ()) != null) {
                    moleQuickTopLJIIIZ.LJIL(f);
                }
            }

            @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
            public final void onFragmentViewCreated(FragmentManager fm, Fragment f, View v, Bundle bundle7) {
                UserPandaFragment userPandaFragmentLIZIZ;
                C10TZ c10tz;
                MoleQuickTop moleQuickTopLJIIIZ;
                Intrinsics.checkNotNullParameter(fm, "fm");
                Intrinsics.checkNotNullParameter(f, "f");
                Intrinsics.checkNotNullParameter(v, "v");
                super.onFragmentViewCreated(fm, f, v, bundle7);
                if ((f instanceof AbstractC19287710Rc) && (userPandaFragmentLIZIZ = C19288310Ri.LIZIZ(f)) != null && (c10tz = userPandaFragmentLIZIZ.f) != null && (moleQuickTopLJIIIZ = c10tz.LJIIIZ()) != null) {
                    moleQuickTopLJIIIZ.LJIJJLI(f);
                }
            }
        }, false);
    }

    @Override // X.AbstractC19287710Rc
    public final void vV(C10P5 data, boolean z, int i) {
        C0CZI fireFoxTabConfig;
        Intrinsics.checkNotNullParameter(data, "data");
        super.vV(data, z, i);
        this.r = data;
        C0EZV c0ezv = data.LJIL;
        this.n = c0ezv;
        if (c0ezv != null) {
            fireFoxTabConfig = c0ezv.getFireFoxTabConfig();
        } else {
            fireFoxTabConfig = null;
        }
        this.f3911m = fireFoxTabConfig;
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        try {
            return C19281310Oq.LIZJ(getActivity(), R.layout.__res_0x7f0d2a96, inflater, viewGroup);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.tab5.co.fir4", "ocv", "java/lang/Exception", ProfileManager.VERSION);
            try {
                FragmentActivity activity = getActivity();
                if (activity != null) {
                    activity.setTheme(CommonThemeServiceImpl.createICommonThemeServicebyMonsterPlugin(false).getMainActivityTheme());
                }
                return C19281310Oq.LIZJ(getActivity(), R.layout.__res_0x7f0d2a96, inflater, viewGroup);
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pr.tab5.co.fir4", "ocv", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        }
    }

    @Override // X.AbstractC19287710Rc
    public final void LLFF(int i, int i2, int i3, int i4) {
        Object objLIZ;
        C19281510Os c19281510Os = this.o;
        if (c19281510Os != null) {
            objLIZ = c19281510Os.LIZ();
        } else {
            objLIZ = null;
        }
        if (objLIZ instanceof FireFoxAwemeListFragment) {
            ((AbstractC19287710Rc) objLIZ).LLFF(i, i2, i3, i4);
        }
    }
}
