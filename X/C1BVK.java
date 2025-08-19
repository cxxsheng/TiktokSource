package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.nita.Nita;
import com.bytedance.nita.view.NitaViewFactory;
import com.ss.android.ugc.aweme.homepage.tab.ui.bottom.MainBottomTabViewNew;
import com.ss.android.ugc.aweme.im.sdk.providedservices.IMCoreService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BVK, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BVK implements NitaViewFactory {
    public static final C1BVK LIZ = new C1BVK();

    @Override // com.bytedance.nita.view.NitaViewFactory
    public final String name() {
        return NitaViewFactory.DefaultImpls.name(this);
    }

    public static MainBottomTabViewNew LIZJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Context contextWrapZoomContext = IMCoreService.createIIMCoreServicebyMonsterPlugin(false).wrapZoomContext(context);
        Intrinsics.checkNotNull(contextWrapZoomContext);
        return new MainBottomTabViewNew(contextWrapZoomContext);
    }

    @Override // com.bytedance.nita.view.NitaViewFactory
    public final View inflate(Context context, ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        C1BW2 c1bw2 = (C1BW2) Nita.INSTANCE.getNitaView("HomeBottomTabContainerNitaView");
        c1bw2.getClass();
        c1bw2.a = LIZJ(context);
        return new View(context);
    }
}
