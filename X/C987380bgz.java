package X;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.ViewModel;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.locallife.aweme.groupon.container.impl.ability.pagegroupbuy.GroupBuyPageTopLeftView;
import com.bytedance.locallife.aweme.groupon.container.impl.ability.tabgroupbuy.GroupBuyTabTopLeftView;
import com.ss.android.ugc.aweme.basic.experiment.GrouponTopToolEntranceExp;
import com.ss.android.ugc.aweme.basic.experiment.TopToolConfig;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bgz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C987380bgz extends ViewModel {
    public InterfaceC987370bgy a;
    public NearbyPageType b = NearbyPageType.TAB_GROUP_BUY;

    public final void al1(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        InterfaceC987370bgy interfaceC987370bgy = this.a;
        if (interfaceC987370bgy != null) {
            interfaceC987370bgy.LIZIZ(text);
        }
    }

    public final void Yk1(ViewGroup container) {
        int i;
        Intrinsics.checkNotNullParameter(container, "container");
        InterfaceC987370bgy interfaceC987370bgy = this.a;
        if (interfaceC987370bgy != null) {
            ViewExtensionsKt.LJIIIZ(interfaceC987370bgy.getRootView());
            TopToolConfig topToolConfig = GrouponTopToolEntranceExp.LIZ;
            if (GrouponTopToolEntranceExp.LIZ(this.b)) {
                i = -1;
            } else {
                i = -2;
            }
            container.addView(interfaceC987370bgy.getRootView(), new FrameLayout.LayoutParams(-2, i));
        }
    }

    public final void Zk1(InterfaceC973680bKt containerContext) {
        InterfaceC987370bgy groupBuyPageTopLeftView;
        C982080bYR c982080bYRLIZ;
        InterfaceC982050bYO interfaceC982050bYOLJI;
        Intrinsics.checkNotNullParameter(containerContext, "containerContext");
        Context context = containerContext.getFragment().getContext();
        if (context == null) {
            return;
        }
        this.b = containerContext.getPageType();
        if (containerContext.getPageType() == NearbyPageType.TAB_GROUP_BUY) {
            InterfaceC981650bXk interfaceC981650bXkLIZ = containerContext.LIZ();
            if (interfaceC981650bXkLIZ != null && (interfaceC982050bYOLJI = interfaceC981650bXkLIZ.LJI()) != null) {
                c982080bYRLIZ = interfaceC982050bYOLJI.LIZ();
            } else {
                c982080bYRLIZ = null;
            }
            groupBuyPageTopLeftView = new GroupBuyTabTopLeftView(context, containerContext, c982080bYRLIZ);
        } else {
            groupBuyPageTopLeftView = new GroupBuyPageTopLeftView(context, containerContext);
        }
        this.a = groupBuyPageTopLeftView;
    }
}
