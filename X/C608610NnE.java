package X;

import com.bytedance.android.ec.core.arch.viewmodel.BaseViewModel;
import com.bytedance.android.ec.core.event.IEventAction;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NnE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C608610NnE extends AbstractC608550Nn8 {
    public final /* synthetic */ IEventAction LIZIZ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C608610NnE(Map map, BaseViewModel baseViewModel) {
        super(map);
        this.LIZIZ = baseViewModel;
    }

    @Override // X.AbstractC608550Nn8
    public final void LIZ(String eventName, Map<String, ? extends Object> params) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZIZ.doAnyEventAction("click_product", params, new Pair[0]);
    }
}
