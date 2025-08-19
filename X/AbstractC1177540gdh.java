package X;

import android.content.res.Configuration;
import android.os.Handler;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.discover.absettings.SearchAmbientRefactorAB;
import com.ss.android.ugc.aweme.discover.commodity.experiment.ECSearchAmbientOptAB;
import com.ss.android.ugc.aweme.discover.model.PopWindowViewModel;
import com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel;
import com.ss.android.ugc.aweme.helper.ambient.PropertyManager;
import com.ss.android.ugc.aweme.helper.ambient.PropertyManagerViewModel;
import com.ss.android.ugc.aweme.helper.ambient.ScrollBackgroundManager;
import com.ss.android.ugc.aweme.helper.ambient.SearchBackgroundScrollViewModel;
import com.ss.android.ugc.aweme.helper.ambient.SearchTabStatusViewModel;
import com.ss.android.ugc.aweme.helper.ambient.appbar.GuideSearchAmbientHelper;
import com.ss.android.ugc.tools.utils.UIUtils;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.ALambdaS963S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gdh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public abstract class AbstractC1177540gdh<T> extends ViewModel implements C0YHP, InterfaceC901630ZIo, InterfaceC1177910geI, C0ZDP {
    public SearchBackgroundScrollViewModel d;
    public boolean f;
    public WeakReference<FragmentActivity> g;
    public PropertyManager h;
    public InterfaceC1177480gdb i;
    public final Set<InterfaceC1177850geC> a = new LinkedHashSet();
    public final Set<InterfaceC1177850geC> b = new LinkedHashSet();
    public final Set<InterfaceC1177850geC> c = new LinkedHashSet();
    public int e = UIUtils.getScreenWidth(AppContextManager.INSTANCE.getApplicationContext());

    public InterfaceC1177890geG Yk1() {
        return null;
    }

    public void cl1(C1177600gdn scrollViewHolder, boolean z) {
        Intrinsics.checkNotNullParameter(scrollViewHolder, "scrollViewHolder");
    }

    public abstract void fl1(C0ZDS c0zds);

    public abstract void il1();

    @Override // X.C0YHP, android.content.ComponentCallbacks
    public final /* synthetic */ void onLowMemory() {
    }

    public InterfaceC1177480gdb Zk1() {
        return this.i;
    }

    @Override // X.InterfaceC1177910geI
    public final boolean mq() {
        return this.f;
    }

    public AbstractC1177540gdh() {
        C0YHO.d.LIZ(this);
    }

    public void el1() {
        this.f = false;
        GuideSearchAmbientHelper.LJIIL.LIZ = 0.0f;
        for (InterfaceC1177850geC interfaceC1177850geC : this.a) {
            ECSearchAmbientOptAB.LIZ.getClass();
            if (!ECSearchAmbientOptAB.LIZIZ || !(interfaceC1177850geC instanceof C1177600gdn) || ((C1177600gdn) interfaceC1177850geC).LIZIZ != 1) {
                interfaceC1177850geC.setOffset(0.0f);
                interfaceC1177850geC.setScale(1.0f);
                interfaceC1177850geC.LIZ(0.0f);
                View targetView = interfaceC1177850geC.getTargetView();
                targetView.setVisibility(8);
                targetView.setBackground(null);
            }
        }
        InterfaceC1177480gdb interfaceC1177480gdbZk1 = Zk1();
        if (interfaceC1177480gdbZk1 != null) {
            interfaceC1177480gdbZk1.Gg(this.c);
            interfaceC1177480gdbZk1.Ye(this);
        }
    }

    public void dl1() {
        for (InterfaceC1177850geC interfaceC1177850geC : this.c) {
            interfaceC1177850geC.setOffset(0.0f);
            interfaceC1177850geC.setScale(1.0f);
            interfaceC1177850geC.LIZ(0.0f);
        }
        PropertyManager propertyManager = this.h;
        if (propertyManager != null) {
            propertyManager.reset();
            QmiHandler.removeMessages2((Handler) propertyManager.u.getValue(), 0);
            QmiHandler.removeMessages2((Handler) propertyManager.u.getValue(), 1);
            propertyManager.bl1().clear();
            propertyManager.el1(new C1177660gdt(7, 12), propertyManager.d, false);
            ((HashSet) propertyManager.d).clear();
            FragmentActivity fragmentActivityZk1 = propertyManager.Zk1();
            if (fragmentActivityZk1 != null) {
                PropertyManagerViewModel propertyManagerViewModelLIZ = C03OF.LIZ(fragmentActivityZk1);
                propertyManagerViewModelLIZ.getClass();
                ((LiveData) propertyManagerViewModelLIZ.a.getValue()).removeObservers(fragmentActivityZk1);
                propertyManagerViewModelLIZ.b = true;
            }
            propertyManager.al1(PopWindowViewModel.class, new ALambdaS963S0100000_26(propertyManager, 17));
            propertyManager.al1(SearchBackgroundScrollViewModel.class, new ALambdaS963S0100000_26(propertyManager, 16));
            if (!SearchAmbientRefactorAB.LIZ()) {
                propertyManager.al1(SearchTabStatusViewModel.class, new ALambdaS963S0100000_26(propertyManager, 18));
            }
            propertyManager.al1(SearchIntermediateViewModel.class, new ALambdaS963S0100000_26(propertyManager, 15));
        }
        this.h = null;
        InterfaceC1177480gdb interfaceC1177480gdbZk1 = Zk1();
        if (interfaceC1177480gdbZk1 != null) {
            interfaceC1177480gdbZk1.release();
        }
        hl1(null);
        this.f = false;
        GuideSearchAmbientHelper.LJIIL.LIZ = 0.0f;
    }

    public void hl1(InterfaceC1177480gdb interfaceC1177480gdb) {
        this.i = interfaceC1177480gdb;
    }

    @Override // X.C0YHP, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        C0YHO.d.getClass();
        this.e = C0YHO.e;
        il1();
    }

    @Override // X.InterfaceC901630ZIo
    public void Mq(float f) {
        C1177870geE c1177870geELIZ;
        SearchBackgroundScrollViewModel searchBackgroundScrollViewModel;
        InterfaceC1177890geG interfaceC1177890geGYk1 = Yk1();
        if (interfaceC1177890geGYk1 != null && (c1177870geELIZ = interfaceC1177890geGYk1.LIZ(f)) != null && (searchBackgroundScrollViewModel = this.d) != null && !Intrinsics.areEqual(((LiveData) searchBackgroundScrollViewModel.a.getValue()).getValue(), c1177870geELIZ)) {
            ((LiveData) searchBackgroundScrollViewModel.a.getValue()).setValue(c1177870geELIZ);
        }
    }

    public void bl1(FragmentActivity context) {
        PropertyManager propertyManager;
        Intrinsics.checkNotNullParameter(context, "context");
        this.g = new WeakReference<>(context);
        ScrollBackgroundManager scrollBackgroundManagerLIZIZ = C0ZIJ.LIZIZ(context);
        InterfaceC1177480gdb interfaceC1177480gdb = null;
        if (scrollBackgroundManagerLIZIZ != null) {
            propertyManager = scrollBackgroundManagerLIZIZ.a;
        } else {
            propertyManager = null;
        }
        this.h = propertyManager;
        if (scrollBackgroundManagerLIZIZ != null) {
            interfaceC1177480gdb = scrollBackgroundManagerLIZIZ.b;
        }
        hl1(interfaceC1177480gdb);
        this.d = (SearchBackgroundScrollViewModel) ViewModelProviders.of(context).get(SearchBackgroundScrollViewModel.class);
    }

    public final void gl1(C1177600gdn c1177600gdn, boolean z) {
        if (z) {
            this.b.add(c1177600gdn);
            this.a.add(c1177600gdn);
        } else {
            this.c.add(c1177600gdn);
            this.a.add(c1177600gdn);
            InterfaceC1177480gdb interfaceC1177480gdbZk1 = Zk1();
            if (interfaceC1177480gdbZk1 != null) {
                interfaceC1177480gdbZk1.x6(c1177600gdn);
            }
        }
        cl1(c1177600gdn, z);
    }

    public void al1(FragmentActivity context, C0ZDS c0zds, boolean z) {
        boolean z2;
        boolean z3;
        Intrinsics.checkNotNullParameter(context, "context");
        PropertyManager propertyManager = this.h;
        if (propertyManager != null) {
            propertyManager.b = this;
        }
        InterfaceC1177480gdb interfaceC1177480gdbZk1 = Zk1();
        if (interfaceC1177480gdbZk1 != null) {
            interfaceC1177480gdbZk1.ng(this);
        }
        if (!(c0zds instanceof Object)) {
            c0zds = null;
        }
        fl1(c0zds);
        PropertyManager propertyManager2 = this.h;
        if (propertyManager2 != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[PropertyManager] onBind visible:");
            sb.append(z);
            C1177920geJ.LIZIZ(StringBuilderCache.release(sb));
            if (z) {
                if (!C860140Xhx.LIZ() && !C0ZIX.LIZ(propertyManager2.Zk1())) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                propertyManager2.jl1(1.0f, 8, z3, null);
            } else if (SearchAmbientRefactorAB.LIZ()) {
                if (!C860140Xhx.LIZ() && !C0ZIX.LIZ(propertyManager2.Zk1())) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                propertyManager2.jl1(0.0f, 8, z2, null);
            }
        }
        il1();
    }
}
