package X;

import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AEP, reason: invalid class name */
/* loaded from: classes42.dex */
public class C1AEP<Item> {
    public final C2180391AEw<Item, ?, ?> LIZ;
    public final InterfaceC2180221AEf<Item, ?> LIZIZ;
    public final Map<Integer, InterfaceC2180221AEf<Item, ?>> LIZJ;
    public int LIZLLL;

    public InterfaceC2180221AEf LIZ(int i) {
        InterfaceC2180221AEf<Item, ?> interfaceC2180221AEf = (InterfaceC2180221AEf) ((LinkedHashMap) this.LIZJ).get(Integer.valueOf(i));
        if (interfaceC2180221AEf == null) {
            interfaceC2180221AEf = this.LIZIZ;
        }
        if (!(interfaceC2180221AEf instanceof InterfaceC2180191AEc)) {
            return null;
        }
        return interfaceC2180221AEf;
    }

    public C1AEP(C2180391AEw<Item, ?, ?> manager, C1AE8<Item> uiConfig) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        Intrinsics.checkNotNullParameter(uiConfig, "uiConfig");
        this.LIZ = manager;
        this.LIZJ = new LinkedHashMap();
        this.LIZIZ = null;
        Iterator<T> it = uiConfig.LJ.iterator();
        while (it.hasNext()) {
            InterfaceC2180221AEf provider = (InterfaceC2180221AEf) it.next();
            Map<Integer, InterfaceC2180221AEf<Item, ?>> providers = this.LIZJ;
            Intrinsics.checkNotNullParameter(provider, "provider");
            Intrinsics.checkNotNullParameter(providers, "providers");
            int i = this.LIZLLL;
            this.LIZLLL = i + 1;
            if (i != 2147483646) {
                LinkedHashMap linkedHashMap = (LinkedHashMap) providers;
                if (linkedHashMap.get(Integer.valueOf(i)) == null) {
                    linkedHashMap.put(Integer.valueOf(i), provider);
                    if (provider instanceof C2180201AEd) {
                        ((C2180201AEd) provider).LIZ = i;
                    }
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("An FluentHolderProvider is already registered for the viewType = ");
                    sb.append(i);
                    sb.append(". Already registered FluentHolderProvider is ");
                    sb.append(linkedHashMap.get(Integer.valueOf(i)));
                    throw new IllegalArgumentException(StringBuilderCache.release(sb));
                }
            } else {
                throw new IllegalArgumentException("The view type = 2147483646 is reserved for fallback holder provider (see setFallbackProvider() ). Please use another view type.");
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void LIZIZ(RecyclerView.ViewHolder holder, int i, List items) {
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(holder, "holder");
        InterfaceC2180221AEf interfaceC2180221AEfLIZ = LIZ(holder.getItemViewType());
        if (interfaceC2180221AEfLIZ != 0) {
            interfaceC2180221AEfLIZ.LIZJ(holder, items.get(i), i, this.LIZ);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("No provider found for item at position = ");
        sb.append(i);
        sb.append(" and viewType = ");
        sb.append(holder.getItemViewType());
        throw new NullPointerException(StringBuilderCache.release(sb));
    }
}
