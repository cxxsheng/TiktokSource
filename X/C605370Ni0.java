package X;

import com.bytedance.android.ec.core.event.IEventAction;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ni0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C605370Ni0 extends AbstractC552301yo {
    public final /* synthetic */ IEventAction LIZIZ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C605370Ni0(Map<String, ? extends Object> map, IEventAction iEventAction) {
        super(map);
        this.LIZIZ = iEventAction;
    }

    @Override // X.AbstractC552301yo
    public final void LIZ(String eventName, Map<String, ? extends Object> params) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZIZ.doAnyEventAction("show_product", params, new Pair[0]);
    }
}
