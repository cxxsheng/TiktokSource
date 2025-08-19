package X;

import android.content.Context;
import com.ss.android.ugc.aweme.basicmodule.shark.adapter.lynx.LynxElementAdapter;
import com.ss.android.ugc.aweme.basicmodule.shark.api.model.AbsElement;
import com.ss.android.ugc.aweme.basicmodule.shark.impl.ui.SharkContainerView;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bpJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C992540bpJ {
    public static final /* synthetic */ int LJIIJJI = 0;
    public String LIZ = "diamond";
    public String LIZIZ = "";
    public String LIZJ = "";
    public InterfaceC992730bpc LIZLLL;
    public InterfaceC992670bpW LJ;
    public boolean LJFF;
    public C992680bpX LJI;
    public InterfaceC992740bpd<?> LJII;
    public InterfaceC992690bpY LJIIIIZZ;
    public final boolean LJIIIZ;
    public final Map<String, InterfaceC989000bjb<?, ?>> LJIIJ;

    public C992540bpJ() {
        new LinkedHashMap();
        new LinkedHashMap();
        new LinkedHashMap();
        this.LJI = new C992680bpX(false);
        this.LJIIIZ = true;
        this.LJIIJ = new LinkedHashMap();
    }

    public final void LIZIZ(LynxElementAdapter adapter) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        this.LJIIJ.put("lynx", adapter);
    }

    public final SharkContainerView LIZ(Context context, AbstractC992620bpR dslGlobalConfig) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dslGlobalConfig, "dslGlobalConfig");
        SharkContainerView sharkContainerView = new SharkContainerView(this, dslGlobalConfig, context);
        final InterfaceC992740bpd<?> interfaceC992740bpd = sharkContainerView.a.LJII;
        if (interfaceC992740bpd != null) {
            sharkContainerView.b.LJII.LJ = new InterfaceC830800Wbj() { // from class: X.0bpI
                @Override // X.InterfaceC830800Wbj
                public final C830810Wbk LIZ(AbsElement<?> card) {
                    Intrinsics.checkNotNullParameter(card, "card");
                    Object objLIZIZ = interfaceC992740bpd.LIZIZ(card);
                    if (objLIZIZ instanceof C830810Wbk) {
                        return (C830810Wbk) objLIZIZ;
                    }
                    return null;
                }
            };
        }
        sharkContainerView.onCreate();
        return sharkContainerView;
    }
}
