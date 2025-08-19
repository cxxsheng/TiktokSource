package X;

import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.ezlist.EzListConfig;
import com.bytedance.ies.ezlist.adapter.EzListAdapter;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XGp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public abstract class AbstractC850160XGp<Value> extends EzListAdapter<Unit, Value> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC850160XGp(EzListConfig<Value> config, LifecycleOwner lifecycleOwner) {
        super(config, lifecycleOwner);
        Intrinsics.checkNotNullParameter(config, "config");
    }
}
