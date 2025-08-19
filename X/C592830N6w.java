package X;

import Y.AConsumerS101S0100000_14;
import Y.AObserverS244S0100000_14;
import android.app.Activity;
import android.content.Context;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageShowParams;
import com.bytedance.android.ec.hybrid.ECHybridExtensionsKt;
import com.bytedance.android.shopping.api.mall.multitab.EzMallMultiTab;
import com.bytedance.android.shopping.api.mall.multitab.IECMultiTabPage;
import com.bytedance.android.shopping.api.mall.multitab.SourceType;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.commerce.sdk.mall.SuperMallFragment;
import com.ss.android.ugc.aweme.commerce.sdk.mall.multitab.coinfeed.ECMallMultiTabCoinFeedFragment;
import com.ss.android.ugc.aweme.commerce.sdk.mall.multitab.view.ECMallMultiTabFragment;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0N6w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C592830N6w implements InterfaceC589480MxT, ByteXGenericLifecycleObserver {
    public final C592500N5p a;
    public final Fragment b;
    public final HashMap<String, Fragment> c;
    public AbstractC21647719h2 d;
    public Disposable e;
    public final HashMap<String, Boolean> f;
    public final HashMap<String, Long> g;
    public boolean h;
    public Fragment i;
    public boolean j;
    public final RunnableC592590N5y k;

    @Override // X.InterfaceC589480MxT
    public final void LIZIZ(int i, int i2) {
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume(lifecycleOwner);
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy(lifecycleOwner);
        }
    }

    public final void LJFF() {
        String str;
        C592580N5x value = this.a.n.getValue();
        if (value == null || (str = value.LIZ) == null) {
            str = "";
        }
        this.g.put(str, Long.valueOf(System.currentTimeMillis()));
    }

    public final void LJIIIIZZ() {
        Context context;
        Activity activityFindActivity;
        boolean z;
        C1BTA.LIZIZ.LJIILL(Boolean.FALSE, "homepage_mall");
        Fragment fragment = this.i;
        if (fragment != null && (context = fragment.getContext()) != null && (activityFindActivity = ECHybridExtensionsKt.findActivity(context)) != null) {
            if (!(this.i instanceof ECMallMultiTabCoinFeedFragment) && !C1027220cjF.LIZIZ().getTabMallTheme()) {
                z = true;
            } else {
                z = false;
            }
            C853490XTk.LIZIZ(activityFindActivity, activityFindActivity.getWindow(), z);
        }
    }

    public final Fragment LIZJ(String str) {
        Fragment fragment = this.b;
        if (str != null && str.length() != 0) {
            Fragment fragment2 = this.c.get(str);
            if (fragment2 == null) {
                return this.b;
            }
            return fragment2;
        }
        return fragment;
    }

    public final String LIZ(Fragment fragment) {
        Object next;
        String str;
        Set<Map.Entry<String, Fragment>> setEntrySet = this.c.entrySet();
        Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
        Iterator<T> it = setEntrySet.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((Map.Entry) next).getValue(), fragment)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        Map.Entry entry = (Map.Entry) next;
        if (entry != null && (str = (String) entry.getKey()) != null) {
            return str;
        }
        return "";
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy(LifecycleOwner owner) {
        Fragment fragment;
        Intrinsics.checkNotNullParameter(owner, "owner");
        if ((owner instanceof Fragment) && (fragment = (Fragment) owner) != null) {
            this.c.remove(LIZ(fragment));
        }
        owner.getLifecycle().removeObserver(this);
        if (Intrinsics.areEqual(owner, this.i)) {
            this.i = null;
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume(LifecycleOwner owner) {
        Fragment fragment;
        String strCurrentShowTab;
        Intrinsics.checkNotNullParameter(owner, "owner");
        Fragment fragmentL = null;
        if ((owner instanceof Fragment) && (fragment = (Fragment) owner) != null) {
            IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
            if (bottomTabAbility != null) {
                strCurrentShowTab = bottomTabAbility.currentShowTab();
            } else {
                strCurrentShowTab = null;
            }
            if (Intrinsics.areEqual(strCurrentShowTab, "homepage_mall")) {
                EzMallMultiTab.INSTANCE.getClass();
                InterfaceC592420N5h interfaceC592420N5hLJ = EzMallMultiTab.LJ();
                if (interfaceC592420N5hLJ != null) {
                    fragmentL = interfaceC592420N5hLJ.L();
                }
                if (Intrinsics.areEqual(fragmentL, fragment)) {
                    LJII(fragment);
                }
            }
        }
    }

    public final void LJ(String str) {
        String str2;
        int iIntValue;
        String str3;
        String str4;
        Integer num;
        C592580N5x value = this.a.n.getValue();
        if (value == null || (str2 = value.LIZ) == null) {
            str2 = "";
        }
        Long l = this.g.get(str2);
        if (l != null) {
            long jLongValue = l.longValue();
            C592560N5v c592560N5v = this.a.a;
            if (value != null && (num = value.LIZIZ) != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
                if (value == null) {
                    str3 = null;
                }
                str4 = "";
                c592560N5v.LIZIZ(str2, iIntValue, str3, str4, this.a.Zk1(str2), System.currentTimeMillis() - jLongValue, str, this.a.bl1(str2), LIZJ(str2));
            }
            str3 = value.LIZJ;
            str4 = value.LIZLLL;
            if (str4 == null) {
                str4 = "";
            }
            c592560N5v.LIZIZ(str2, iIntValue, str3, str4, this.a.Zk1(str2), System.currentTimeMillis() - jLongValue, str, this.a.bl1(str2), LIZJ(str2));
        }
    }

    @Override // X.InterfaceC589480MxT
    public final void LJI(boolean z) {
        int iIntValue;
        String str;
        SuperMallFragment superMallFragment;
        if (z) {
            LJFF();
            C592580N5x value = this.a.n.getValue();
            if (value != null) {
                C592560N5v c592560N5v = this.a.a;
                String str2 = value.LIZ;
                String str3 = "";
                if (str2 == null) {
                    str2 = "";
                }
                Integer num = value.LIZIZ;
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = 0;
                }
                Fragment fragment = this.b;
                Fragment fragmentLJLLL = null;
                if ((fragment instanceof ECMallMultiTabFragment) && (superMallFragment = (SuperMallFragment) fragment) != null) {
                    str = superMallFragment.r;
                } else {
                    str = null;
                }
                C592500N5p c592500N5p = this.a;
                String str4 = value.LIZ;
                if (str4 != null) {
                    str3 = str4;
                }
                String strBl1 = c592500N5p.bl1(str3);
                EzMallMultiTab.INSTANCE.getClass();
                InterfaceC592420N5h interfaceC592420N5hLJ = EzMallMultiTab.LJ();
                if (interfaceC592420N5hLJ != null) {
                    fragmentLJLLL = interfaceC592420N5hLJ.LJLLL(value.LIZ);
                }
                c592560N5v.LIZ(str2, iIntValue, str, "backstage", strBl1, fragmentLJLLL, null);
                return;
            }
            return;
        }
        LJ("background");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJII(Fragment fragment) {
        SourceType sourceType;
        IECMultiTabPage iECMultiTabPage;
        IECMultiTabPage iECMultiTabPage2;
        IECMultiTabPage iECMultiTabPage3;
        String strLIZ = LIZ(fragment);
        if (this.h) {
            sourceType = SourceType.SWITCH_TOP_TAB_SLIDE;
        } else {
            sourceType = SourceType.SWITCH_TOP_TAB_TAP;
        }
        if (Intrinsics.areEqual(fragment, this.i) && Intrinsics.areEqual(this.f.get(strLIZ), Boolean.FALSE)) {
            if ((fragment instanceof IECMultiTabPage) && (iECMultiTabPage3 = (IECMultiTabPage) fragment) != null) {
                iECMultiTabPage3.onTabVisibilityChanged(true, sourceType);
            }
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            PageShowParams pageShowParams = new PageShowParams();
            pageShowParams.setReuse(true);
            btmSDK.onPageShow(fragment, (Boolean) null, pageShowParams);
            return;
        }
        if (fragment != 0 && !Intrinsics.areEqual(fragment, this.i)) {
            ActivityResultCaller activityResultCaller = this.i;
            if ((activityResultCaller instanceof IECMultiTabPage) && (iECMultiTabPage2 = (IECMultiTabPage) activityResultCaller) != null) {
                iECMultiTabPage2.onTabVisibilityChanged(false, sourceType);
                this.f.put(LIZ(this.i), Boolean.FALSE);
            }
            if ((fragment instanceof IECMultiTabPage) && (iECMultiTabPage = (IECMultiTabPage) fragment) != null) {
                iECMultiTabPage.onTabVisibilityChanged(true, sourceType);
                BtmSDK btmSDK2 = BtmSDK.INSTANCE;
                PageShowParams pageShowParams2 = new PageShowParams();
                pageShowParams2.setReuse(true);
                btmSDK2.onPageShow(iECMultiTabPage, (Boolean) null, pageShowParams2);
                this.f.put(LIZ(fragment), Boolean.TRUE);
            }
            this.i = fragment;
        }
    }

    public final void LIZLLL(boolean z, SourceType sourceType) {
        IECMultiTabPage iECMultiTabPage;
        Fragment fragment;
        if (z && (fragment = this.i) != null) {
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            PageShowParams pageShowParams = new PageShowParams();
            pageShowParams.setReuse(true);
            btmSDK.onPageShow(fragment, (Boolean) null, pageShowParams);
        }
        ActivityResultCaller activityResultCaller = this.i;
        if ((activityResultCaller instanceof IECMultiTabPage) && (iECMultiTabPage = (IECMultiTabPage) activityResultCaller) != null) {
            iECMultiTabPage.onTabVisibilityChanged(z, sourceType);
        }
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.0N5y] */
    public C592830N6w(C592500N5p viewModel, Fragment multitabFragment) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(multitabFragment, "multitabFragment");
        this.a = viewModel;
        this.b = multitabFragment;
        this.c = new HashMap<>();
        this.f = new HashMap<>();
        this.g = new HashMap<>();
        this.j = true;
        this.k = new Runnable() { // from class: X.0N5y
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C592580N5x value;
                int iIntValue;
                String str;
                SuperMallFragment superMallFragment;
                C592830N6w c592830N6w = this.a;
                if (!c592830N6w.j) {
                    C592500N5p c592500N5p = c592830N6w.a;
                    if (!c592500N5p.A && (value = c592500N5p.n.getValue()) != null) {
                        C592830N6w c592830N6w2 = this.a;
                        C592560N5v c592560N5v = c592830N6w2.a.a;
                        String str2 = value.LIZ;
                        String str3 = "";
                        if (str2 == null) {
                            str2 = "";
                        }
                        Integer num = value.LIZIZ;
                        if (num != null) {
                            iIntValue = num.intValue();
                        } else {
                            iIntValue = 0;
                        }
                        Fragment fragment = c592830N6w2.b;
                        Fragment fragmentLJLLL = null;
                        if ((fragment instanceof ECMallMultiTabFragment) && (superMallFragment = (SuperMallFragment) fragment) != null) {
                            str = superMallFragment.r;
                        } else {
                            str = null;
                        }
                        C592500N5p c592500N5p2 = c592830N6w2.a;
                        String str4 = value.LIZ;
                        if (str4 != null) {
                            str3 = str4;
                        }
                        String strBl1 = c592500N5p2.bl1(str3);
                        EzMallMultiTab.INSTANCE.getClass();
                        InterfaceC592420N5h interfaceC592420N5hLJ = EzMallMultiTab.LJ();
                        if (interfaceC592420N5hLJ != null) {
                            fragmentLJLLL = interfaceC592420N5hLJ.LJLLL(value.LIZ);
                        }
                        c592560N5v.LIZ(str2, iIntValue, str, "click_button_icon", strBl1, fragmentLJLLL, null);
                    }
                }
            }
        };
        viewModel.r.observe(multitabFragment, new AObserverS244S0100000_14(this, 9));
        this.e = viewModel.s.share().subscribe(new AConsumerS101S0100000_14((Function1) new ALambdaS898S0100000_14(this, 562), 119));
        viewModel.n.observe(multitabFragment, new C508870Jqk(new ALambdaS898S0100000_14(this, 563)));
        viewModel.u.observe(multitabFragment, new AObserverS244S0100000_14(this, 10));
        viewModel.y.observe(multitabFragment, new AObserverS244S0100000_14(this, 11));
        viewModel.w.observe(multitabFragment, new C508870Jqk(new ALambdaS898S0100000_14(this, 564)));
        viewModel.c.LIZ(this);
    }
}
