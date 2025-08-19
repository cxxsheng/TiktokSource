package X;

import com.ss.android.ugc.aweme.discover.mixfeed.SearchDynamicTabResponse;
import com.ss.android.ugc.aweme.discover.tabguide.TabImageViewModel;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.tab.DynamicTabModule;
import com.ss.android.ugc.aweme.helper.ambient.SearchTabStatusViewModel;
import com.ss.android.ugc.aweme.search.vm.SearchUpdateDynamicTabViewModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0giP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class RunnableC1180460giP implements Runnable {
    public CallbackRunnable _d_p;
    public boolean a;
    public final /* synthetic */ Ref.ObjectRef<C1180500giT> b;
    public final /* synthetic */ DynamicTabModule c;
    public final /* synthetic */ C1180540giX d;
    public final /* synthetic */ SearchDynamicTabResponse e;
    public final /* synthetic */ String f;
    public final /* synthetic */ Integer g;

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a) {
            return;
        }
        this.a = true;
        C1180500giT c1180500giT = this.b.element;
        if (c1180500giT != null) {
            c1180500giT.LIZLLL = System.currentTimeMillis();
        }
        DynamicTabModule dynamicTabModule = this.c;
        SearchUpdateDynamicTabViewModel searchUpdateDynamicTabViewModel = (SearchUpdateDynamicTabViewModel) dynamicTabModule.f.getValue();
        SearchTabStatusViewModel searchTabStatusViewModel = (SearchTabStatusViewModel) this.c.g.getValue();
        C1180540giX c1180540giX = this.d;
        SearchDynamicTabResponse searchDynamicTabResponse = this.e;
        TabImageViewModel tabImageViewModel = (TabImageViewModel) this.c.h.getValue();
        C1180500giT c1180500giT2 = this.b.element;
        if (c1180500giT2 == null) {
            c1180500giT2 = new C1180500giT();
        }
        dynamicTabModule.I0(searchUpdateDynamicTabViewModel, searchTabStatusViewModel, c1180540giX, searchDynamicTabResponse, tabImageViewModel, c1180500giT2, this.f, this.g.intValue());
    }

    public RunnableC1180460giP(Ref.ObjectRef<C1180500giT> objectRef, DynamicTabModule dynamicTabModule, C1180540giX c1180540giX, SearchDynamicTabResponse searchDynamicTabResponse, String str, Integer num) {
        this.b = objectRef;
        this.c = dynamicTabModule;
        this.d = c1180540giX;
        this.e = searchDynamicTabResponse;
        this.f = str;
        this.g = num;
    }
}
