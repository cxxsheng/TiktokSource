package X;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.PdpViewModelHelper;
import com.bytedance.android.shopping.anchorv4.params.AnchorV4Param;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CwG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C333930CwG {
    public final C333950CwI LIZ;
    public final InterfaceC334070CwU LIZIZ;
    public InterfaceC333960CwJ LIZJ;
    public int LIZLLL;
    public RunnableC333970CwK LJ;

    public static void LIZ(InterfaceC333960CwJ interfaceC333960CwJ) {
        if (interfaceC333960CwJ == null) {
            return;
        }
        C0B0T lifecycleOwner = interfaceC333960CwJ.getLifecycleOwner();
        lifecycleOwner.getClass();
        lifecycleOwner.LIZ(Lifecycle.State.DESTROYED);
        lifecycleOwner.a.getLifecycle().removeObserver(lifecycleOwner);
        PdpViewModelHelper.INSTANCE.clearViewModelByKey(interfaceC333960CwJ.getViewModelStore(), interfaceC333960CwJ.LJFF());
    }

    public final void LIZIZ(Bundle bundle) {
        boolean z;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        InterfaceC334070CwU interfaceC334070CwU = this.LIZIZ;
        AnchorV4Param defaultPageParams = interfaceC334070CwU.getDefaultPageParams();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("product_detail_");
        int i = this.LIZLLL;
        this.LIZLLL = i + 1;
        sb.append(i);
        InterfaceC333960CwJ interfaceC333960CwJCreatePage = interfaceC334070CwU.createPage(defaultPageParams, bundle, StringBuilderCache.release(sb));
        InterfaceC333960CwJ interfaceC333960CwJ = this.LIZJ;
        if (interfaceC333960CwJ == null) {
            z = true;
        } else {
            z = false;
            LIZ(interfaceC333960CwJ);
            this.LJ = new RunnableC333970CwK(this);
        }
        C331850Csu c331850CsuLJ = interfaceC333960CwJCreatePage.LJ();
        this.LIZ.LIZ.addView(c331850CsuLJ.LIZ, -1, -1);
        View view = c331850CsuLJ.LIZIZ;
        if (view != null && (viewGroup2 = this.LIZ.LIZIZ) != null) {
            viewGroup2.addView(view, -1, -1);
        }
        View view2 = c331850CsuLJ.LIZJ;
        if (view2 != null && (viewGroup = this.LIZ.LIZJ) != null) {
            viewGroup.addView(view2, -1, -1);
        }
        if (!z) {
            this.LIZ.LIZ(false);
        }
        C0B0T lifecycleOwner = interfaceC333960CwJCreatePage.getLifecycleOwner();
        lifecycleOwner.a.getLifecycle().addObserver(lifecycleOwner);
        this.LIZJ = interfaceC333960CwJCreatePage;
    }

    public C333930CwG(Context context, C333950CwI container, InterfaceC334070CwU creator) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(creator, "creator");
        this.LIZ = container;
        this.LIZIZ = creator;
    }
}
