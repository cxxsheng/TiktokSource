package X;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.event.EcomModuleViewEvent;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.viewmodel.ShoppingGuideViewModel;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FsL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2324661FsL extends AbstractC2294651El2<C2325331FtQ, C2324651FsK> {
    public final ShoppingGuideViewModel LIZ;
    public final Set<Integer> LIZIZ = new LinkedHashSet();

    @Override // X.AbstractC2294651El2
    public final boolean LIZIZ(int i) {
        return i == 15;
    }

    @Override // X.AbstractC2294651El2
    public final int LIZ(InterfaceC1101290eei data) {
        Intrinsics.checkNotNullParameter(data, "data");
        return 15;
    }

    public C2324661FsL(ShoppingGuideViewModel shoppingGuideViewModel) {
        this.LIZ = shoppingGuideViewModel;
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [X.1FsK] */
    @Override // X.AbstractC2294651El2
    public final C2324651FsK LIZJ(ViewGroup parent) throws Throwable {
        Activity activity;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = parent.getContext();
        if (context instanceof Activity) {
            activity = (Activity) context;
        } else {
            activity = null;
        }
        Context context2 = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        final View viewLIZIZ = C19281310Oq.LIZIZ(activity, R.layout.__res_0x7f0d0776, context2, parent);
        return new AbstractC2324271Fri<C2325331FtQ>(this, viewLIZIZ) { // from class: X.1FsK
            public final /* synthetic */ C2324661FsL c;

            @Override // X.AbstractC2324271Fri, X.AbstractC2294591Ekw, X.InterfaceC2294611Eky
            public final int LJIIL() {
                return 0;
            }

            @Override // X.AbstractC2324271Fri, X.AbstractC2294591Ekw, X.InterfaceC2294611Eky
            public final int LJJZ() {
                return 0;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.AbstractC2294591Ekw
            public final void LLJILJIL() {
                C2325331FtQ c2325331FtQ = (C2325331FtQ) this.b;
                if (c2325331FtQ == null || this.c.LIZIZ.contains(Integer.valueOf(c2325331FtQ.hashCode()))) {
                    return;
                }
                this.c.LIZIZ.add(Integer.valueOf(c2325331FtQ.hashCode()));
                EcomModuleViewEvent ecomModuleViewEvent = new EcomModuleViewEvent();
                C2324661FsL c2324661FsL = this.c;
                ecomModuleViewEvent.LJ = "new_session";
                ecomModuleViewEvent.LIZLLL = c2325331FtQ.LIZIZ;
                ShoppingGuideViewModel shoppingGuideViewModel = c2324661FsL.LIZ;
                this.itemView.getContext();
                ecomModuleViewEvent.LIZJ(shoppingGuideViewModel, null, null);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewLIZIZ);
                Intrinsics.checkNotNullParameter(viewLIZIZ, "itemView");
                this.c = this;
            }
        };
    }
}
