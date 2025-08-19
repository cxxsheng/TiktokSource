package X;

import X.C10F9;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10F8, reason: invalid class name */
/* loaded from: classes33.dex */
public abstract class C10F8<Item, Holder extends C10F9<Item>> implements C10FB<Item> {
    public final int LIZ;
    public C784060UiX<Holder> LIZIZ;
    public C784060UiX<Holder> LIZJ;
    public C784060UiX<Holder> LIZLLL;

    public abstract Holder LIZJ(View view, C2180481AFf<Item, ?, ?> c2180481AFf);

    public C10F8(int i) {
        this.LIZ = i;
    }

    @Override // X.C10FB
    public final C10F9 LIZ(ViewGroup parent, C2180481AFf manager) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(manager, "manager");
        View root = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), this.LIZ, parent, false);
        Intrinsics.checkNotNullExpressionValue(root, "root");
        C10F9 c10f9LIZJ = LIZJ(root, manager);
        C784050UiW c784050UiW = c10f9LIZJ.b;
        C784060UiX<Holder> c784060UiX = this.LIZIZ;
        if (c784060UiX != null) {
            c784060UiX.LIZ(root, c10f9LIZJ, c784050UiW);
        }
        C784060UiX<Holder> c784060UiX2 = this.LIZJ;
        if (c784060UiX2 != null) {
            c784060UiX2.LIZ(root, c10f9LIZJ, c784050UiW);
        }
        C784060UiX<Holder> c784060UiX3 = this.LIZLLL;
        if (c784060UiX3 != null) {
            c784060UiX3.LIZ(root, c10f9LIZJ, c784050UiW);
        }
        return c10f9LIZJ;
    }

    @Override // X.C10FB
    public final void LIZIZ(List items, RecyclerView.ViewHolder holder, List payloads) {
        C10FP c10fp;
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        Object orNull = CollectionsKt___CollectionsKt.getOrNull(payloads, 0);
        if (orNull instanceof C10FP) {
            c10fp = (C10FP) orNull;
        } else {
            c10fp = null;
        }
        ((C10F9) holder).h2(c10fp);
        if (!(c10fp instanceof C10FO) && !(c10fp instanceof C10FL)) {
            boolean z = c10fp instanceof C10FN;
        }
    }
}
