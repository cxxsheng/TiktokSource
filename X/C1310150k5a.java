package X;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0k5a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1310150k5a {
    public final Map<Integer, AbstractC1310120k5X<?>> LIZ = new LinkedHashMap();
    public final C1310160k5b LIZIZ = new AbstractC1310120k5X<Object>() { // from class: X.0k5b
        @Override // X.AbstractC1310120k5X
        public final Object LIZ(InterfaceC1310030k5O data) {
            Intrinsics.checkNotNullParameter(data, "data");
            return null;
        }

        @Override // X.AbstractC1310120k5X
        public final AbstractC1309930k5E<Object> LIZIZ(View itemView) {
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            return null;
        }

        @Override // X.AbstractC1310120k5X
        public final int LIZLLL() {
            return 0;
        }

        @Override // X.AbstractC1310120k5X
        public final View LIZJ(ViewGroup parent) {
            Intrinsics.checkNotNullParameter(parent, "parent");
            View view = new View(parent.getContext());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new RecyclerView.LayoutParams(0, 0));
            return view;
        }
    };
}
