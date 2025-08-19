package X;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.google.android.material.appbar.AppBarLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.appbar.FixAppbarLayoutThemeCrash;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.appbar.SearchAppbarLayoutReportCrash;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.LoadState;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.RequestType;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gz1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1190760gz1 extends BaseModule implements InterfaceC899590ZAs {
    public final C770602sv d;
    public AppBarLayout e;
    public C03OD f;

    @Override // X.InterfaceC899590ZAs
    public final AppBarLayout LJIILL() {
        return this.e;
    }

    public C1190760gz1() {
        this(null);
    }

    public C1190760gz1(C770602sv c770602sv) {
        this.d = c770602sv;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        final boolean z;
        Object obj;
        Object next;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        C770602sv c770602sv = this.d;
        if (c770602sv != null) {
            z = c770602sv.LIZ;
        } else {
            z = true;
        }
        Iterator<T> it = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            obj = null;
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof C0Z12) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (next instanceof C0Z12) {
            obj = next;
        }
        C0Z12 c0z12 = (C0Z12) obj;
        if (c0z12 != null) {
            c0z12.LJLLILLLL(moduleContext.LIZIZ, new Observer() { // from class: X.0ZDm
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj2) {
                    AppBarLayout appBarLayout;
                    C0Z15 c0z15 = (C0Z15) obj2;
                    if (c0z15.LIZ == RequestType.REFRESH && c0z15.LIZJ == LoadState.START && z && (appBarLayout = this.e) != null) {
                        appBarLayout.setExpanded(true);
                    }
                }
            });
        }
        this.f = (C03OD) ViewModelProviders.of(moduleContext.LIZJ).get(C03OD.class);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void u(final C0ZHL moduleContext) {
        Activity activity;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.u(moduleContext);
        if (this.e == null) {
            if (((Boolean) FixAppbarLayoutThemeCrash.LIZ.getValue()).booleanValue()) {
                try {
                    this.e = new AppBarLayout(moduleContext.LIZ);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.fee1.mod1.pag.mod.appbar.AppbarLayoutModule", "oatt", "java/lang/Exception", ProfileManager.VERSION);
                    if (((Boolean) SearchAppbarLayoutReportCrash.LIZ.getValue()).booleanValue()) {
                        Lazy lazy = SearchTool.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("AppBarLayout init crash, theme=");
                        sb.append(moduleContext.LIZ.getTheme());
                        SearchTool.LJIIL(StringBuilderCache.release(sb), e);
                    }
                    moduleContext.LIZ.setTheme(R.style.__res_0x7f1201f5);
                    Resources.Theme theme = moduleContext.LIZ.getTheme();
                    if (theme == null) {
                        if (Build.VERSION.SDK_INT >= 29) {
                            Context context = moduleContext.LIZ;
                            if ((context instanceof FragmentActivity) && (activity = (Activity) context) != null) {
                                Resources.Theme themeNewTheme = ((ContextThemeWrapper) context).getResources().newTheme();
                                themeNewTheme.applyStyle(R.style.__res_0x7f1201f5, true);
                                activity.setTheme(themeNewTheme);
                            }
                        }
                    } else {
                        theme.applyStyle(R.style.__res_0x7f1201f5, true);
                    }
                    this.e = new AppBarLayout(moduleContext.LIZ);
                }
            } else {
                this.e = new AppBarLayout(moduleContext.LIZ);
            }
            AppBarLayout appBarLayout = this.e;
            if (appBarLayout != null) {
                appBarLayout.setId(R.id.w32);
                SceneContextHookUtil.setViewInvokePoint(appBarLayout, "com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.appbar.AppbarLayoutModule.onAttach()");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(appBarLayout, new ViewGroup.LayoutParams(-1, -2));
                appBarLayout.setElevation(0.0f);
                appBarLayout.setTargetElevation(0.0f);
                appBarLayout.setFadingEdgeLength(0);
                appBarLayout.setBackground(null);
                appBarLayout.addOnOffsetChangedListener(new AppBarLayout.OnOffsetChangedListener() { // from class: X.0gz2
                    @Override // com.google.android.material.appbar.AppBarLayout.OnOffsetChangedListener, com.google.android.material.appbar.AppBarLayout.BaseOnOffsetChangedListener
                    public final void onOffsetChanged(AppBarLayout appBarLayout2, int i) {
                        int position;
                        HashMap<Integer, Float> map;
                        C03OD c03od;
                        NextLiveData<HashMap<Integer, Float>> nextLiveData;
                        NextLiveData<HashMap<Integer, Float>> nextLiveData2;
                        InterfaceC1190780gz3 interfaceC1190780gz3;
                        float fAbs = Math.abs(i / appBarLayout2.getTotalScrollRange());
                        ActivityResultCaller activityResultCaller = moduleContext.LIZIZ;
                        if ((activityResultCaller instanceof InterfaceC1190780gz3) && (interfaceC1190780gz3 = (InterfaceC1190780gz3) activityResultCaller) != null) {
                            position = interfaceC1190780gz3.getPosition();
                        } else {
                            position = -1;
                        }
                        C03OD c03od2 = this.f;
                        if (c03od2 == null || (nextLiveData2 = c03od2.a) == null || (map = nextLiveData2.getValue()) == null) {
                            map = new HashMap<>();
                        }
                        if (!Intrinsics.areEqual(fAbs, map.get(Integer.valueOf(position))) && (c03od = this.f) != null && (nextLiveData = c03od.a) != null) {
                            map.put(Integer.valueOf(position), Float.valueOf(fAbs));
                            nextLiveData.setValue(map);
                        }
                    }
                });
            }
        }
    }

    @Override // X.InterfaceC899590ZAs
    public final boolean c0(View view, Integer num) {
        AppBarLayout.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(view, "view");
        AppBarLayout appBarLayout = this.e;
        if (appBarLayout == null) {
            return false;
        }
        appBarLayout.addView(view);
        if (num != null) {
            num.intValue();
            ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
            if (!(layoutParams2 instanceof AppBarLayout.LayoutParams) || (layoutParams = (AppBarLayout.LayoutParams) layoutParams2) == null) {
                return false;
            }
            layoutParams.setScrollFlags(num.intValue());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
            return true;
        }
        return true;
    }
}
