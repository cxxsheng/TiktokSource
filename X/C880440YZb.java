package X;

import Y.AObjectS159S0100000_21;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.ies.xbridge.base.utils.NativeProviderFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchEasterEggConfig;
import com.ss.android.ugc.aweme.discover.model.EasterEggConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.PageConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.utils.SearchTools;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;

/* renamed from: X.0YZb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C880440YZb extends BaseModule {
    public C880470YZe f;
    public C0Z14 g;
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 719));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 718));
    public boolean h = true;

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void onDetach() {
        super.onDetach();
        EventBusWrapper.unregister(this);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onPause() {
        Fragment fragment;
        boolean zPush = SceneContextTracker.push(this, "onPause", "business");
        super.onPause();
        SceneContextTracker.pop(zPush);
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null && (fragment = c0zhlB0.LIZIZ) != null) {
            EventBus.getDefault().unregister(fragment);
        }
        C880470YZe c880470YZe = this.f;
        if (c880470YZe != null) {
            c880470YZe.c = false;
            Integer value = c880470YZe.a.getValue();
            if (value != null && value.intValue() == 0) {
                c880470YZe.Yk1(2);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onResume() {
        MutableLiveData<Integer> mutableLiveData;
        Integer value;
        C880470YZe c880470YZe;
        Fragment fragment;
        boolean zPush = SceneContextTracker.push(this, "onResume", "business");
        super.onResume();
        SceneContextTracker.pop(zPush);
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null && (fragment = c0zhlB0.LIZIZ) != null) {
            EventBus.getDefault().register(fragment);
        }
        C880470YZe c880470YZe2 = this.f;
        if (c880470YZe2 != null && (mutableLiveData = c880470YZe2.a) != null && (value = mutableLiveData.getValue()) != null && value.intValue() == 2 && (c880470YZe = this.f) != null) {
            c880470YZe.Yk1(0);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void u(C0ZHL moduleContext) {
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.u(moduleContext);
        EventBusWrapper.register(this);
    }

    @Subscribe
    public final void onOpenSearchEasterEgg(C880450YZc event) {
        Intrinsics.checkNotNullParameter(event, "event");
        C880470YZe c880470YZe = this.f;
        if (c880470YZe != null) {
            c880470YZe.c = true;
        }
        this.h = false;
        I0(event.LIZ, false);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        this.f = (C880470YZe) ViewModelProviders.of(moduleContext.LIZJ).get(C880470YZe.class);
        this.g = C0YSH.LIZ(moduleContext.LIZIZ);
        C0Z4H c0z4h = (C0Z4H) this.d.getValue();
        if (c0z4h != null) {
            c0z4h.LJJJJJ(moduleContext.LIZIZ, new AObjectS159S0100000_21(this, 301));
        }
    }

    public final void I0(SearchEasterEggConfig searchEasterEggConfig, boolean z) {
        C0ZHL c0zhlB0;
        FragmentActivity fragmentActivity;
        Integer type;
        Integer type2;
        String strValueOf;
        String str;
        PageConfig pageConfig;
        C0Z2H c0z2h;
        String str2;
        String token;
        if (searchEasterEggConfig != null && (c0zhlB0 = B0()) != null && (fragmentActivity = c0zhlB0.LIZJ) != null) {
            C880470YZe c880470YZe = this.f;
            int iLIZIZ = 0;
            if (c880470YZe != null && !c880470YZe.c) {
                return;
            }
            try {
                EasterEggConfig easterEggConfig = searchEasterEggConfig.getEasterEggConfig();
                SearchResultParam searchResultParam = null;
                if (easterEggConfig != null) {
                    type = easterEggConfig.getType();
                } else {
                    type = null;
                }
                String str3 = "";
                if (type == null) {
                    strValueOf = "";
                } else {
                    EasterEggConfig easterEggConfig2 = searchEasterEggConfig.getEasterEggConfig();
                    if (easterEggConfig2 != null) {
                        type2 = easterEggConfig2.getType();
                    } else {
                        type2 = null;
                    }
                    strValueOf = String.valueOf(type2);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("search_easter_egg_token");
                sb.append(strValueOf);
                Object storageItem = NativeProviderFactory.providerNativeStorage(fragmentActivity).getStorageItem(StringBuilderCache.release(sb));
                if (storageItem instanceof String) {
                    str = (String) storageItem;
                } else {
                    str = null;
                }
                if (this.h) {
                    EasterEggConfig easterEggConfig3 = searchEasterEggConfig.getEasterEggConfig();
                    if (easterEggConfig3 != null) {
                        token = easterEggConfig3.getToken();
                    } else {
                        token = null;
                    }
                    if (Intrinsics.areEqual(str, token) && !StringUtils.isEmpty(str)) {
                        return;
                    }
                }
                C880470YZe c880470YZe2 = this.f;
                if (c880470YZe2 != null) {
                    c880470YZe2.Yk1(-1);
                }
                EasterEggConfig easterEggConfig4 = searchEasterEggConfig.getEasterEggConfig();
                if (easterEggConfig4 != null) {
                    C0ZHL c0zhlB02 = B0();
                    if (c0zhlB02 != null && c0zhlB02.LJ != null) {
                        C0ZHL c0zhlB03 = B0();
                        if (c0zhlB03 != null) {
                            pageConfig = c0zhlB03.LJ;
                        } else {
                            pageConfig = null;
                        }
                        if ((pageConfig instanceof C0Z2H) && (c0z2h = (C0Z2H) pageConfig) != null && (str2 = c0z2h.LIZLLL) != null) {
                            str3 = str2;
                        }
                        iLIZIZ = C1165780gKj.LIZIZ(str3);
                    }
                    easterEggConfig4.setTabIndex(iLIZIZ);
                }
                C0Z14 c0z14 = this.g;
                if (c0z14 != null) {
                    searchResultParam = c0z14.a;
                }
                new C880490YZg(fragmentActivity, searchEasterEggConfig, searchResultParam, (InterfaceC880530YZk) this.e.getValue(), z);
                this.h = true;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.fee1.mod1.pag.mod.top2.sea247", "sseaeaseg", "java/lang/Exception", ProfileManager.VERSION);
                Lazy lazy = SearchTools.LIZ;
                if (((Boolean) SearchTools.LJI.getValue()).booleanValue()) {
                    SearchTools.LJIIJJI().post(new Runnable() { // from class: X.0YZd
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() throws Exception {
                            throw e;
                        }
                    });
                }
            }
        }
    }
}
