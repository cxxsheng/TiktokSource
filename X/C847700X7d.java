package X;

import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.ies.ezlist.EzListConfig;
import com.bytedance.ies.ezlist.adapter.EzListAdapter;
import com.bytedance.ies.ezlist.adapter.multi.holder.EzViewHolder;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0X7d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public class C847700X7d<Key, Value> extends EzListAdapter<Key, Value> {

    /* renamed from: m, reason: collision with root package name */
    public final C777790UWg f2430m;

    public final <T> T LLLLLLLLLL(Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        C777790UWg c777790UWg = this.f2430m;
        c777790UWg.getClass();
        T t2 = (T) c777790UWg.LIZ.get(clazz);
        if (t2 == null) {
            return null;
        }
        return t2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C847700X7d(EzListConfig<Value> config, LifecycleOwner lifecycleOwner) {
        super(config, lifecycleOwner);
        Intrinsics.checkNotNullParameter(config, "config");
        this.f2430m = new C777790UWg();
    }

    public final void LLLLLLLLL(Class<?> clazz, Object dependency) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(dependency, "dependency");
        C777790UWg c777790UWg = this.f2430m;
        c777790UWg.getClass();
        if (!c777790UWg.LIZ.containsKey(clazz)) {
            c777790UWg.LIZ.put(clazz, dependency);
        }
    }

    @Override // com.bytedance.ies.ezlist.adapter.EzListAdapter, com.bytedance.ies.ezlist.adapter.multi.EzMultiTypeAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i, List list) {
        onBindViewHolder((EzViewHolder<Object>) viewHolder, i, (List<Object>) list);
    }
}
