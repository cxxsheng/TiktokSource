package X;

import com.bytedance.android.live.broadcast.api.model.component.ComponentDescription;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nXl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1442940nXl extends C1441660nVh {
    public final List<Pair<LiveMode, String>> LIZJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C1442940nXl(List<? extends Pair<? extends LiveMode, String>> list, Map<Integer, ComponentDescription> configs) {
        super(configs);
        Intrinsics.checkNotNullParameter(configs, "configs");
        this.LIZJ = list;
    }
}
