package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.nita.Nita;
import com.bytedance.nita.api.NitaThreadMode;
import com.bytedance.nita.view.NitaViewFactory;
import com.ss.android.ugc.aweme.homepage.ui.view.MainTab;
import com.ss.android.ugc.aweme.im.sdk.providedservices.IMCoreService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BQ0, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BQ0 extends C1BGJ {
    public static final /* synthetic */ int c = 0;
    public final String a;
    public MainTab b;

    @Override // com.bytedance.nita.api.INitaView
    public final int[] layoutResIds() {
        return new int[]{0};
    }

    @Override // com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
    public final NitaThreadMode threadMode() {
        return NitaThreadMode.MUTIPLE;
    }

    @Override // X.C1BGJ, com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
    public final NitaViewFactory viewFactory() {
        return new NitaViewFactory() { // from class: X.1BPz
            @Override // com.bytedance.nita.view.NitaViewFactory
            public final String name() {
                return NitaViewFactory.DefaultImpls.name(this);
            }

            @Override // com.bytedance.nita.view.NitaViewFactory
            public final View inflate(Context context, ViewGroup parent, int i) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(parent, "parent");
                C1BQ0 c1bq0 = (C1BQ0) Nita.INSTANCE.getNitaView(C1BQ2.LIZ(this.LIZ.a));
                Context context2 = IMCoreService.createIIMCoreServicebyMonsterPlugin(false).wrapZoomContext(context);
                Intrinsics.checkNotNull(context2);
                c1bq0.getClass();
                Intrinsics.checkNotNullParameter(context2, "context");
                c1bq0.b = C2208731BPw.LIZJ(context2, c1bq0.a);
                return new View(context);
            }
        };
    }

    @Override // com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
    public final String viewTag() {
        return C1BQ2.LIZ(this.a);
    }

    public C1BQ0(String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        this.a = tabId;
    }
}
