package X;

import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.ies.abmock.ABManager;
import com.lynx.tasm.EventEmitter;
import com.lynx.tasm.behavior.ui.list.AppearEventCourier;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ebw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2289011Ebw {
    public static AppearEventCourier LIZ(EventEmitter eventEmitter, RecyclerView recyclerView, Function0 function0) {
        Intrinsics.checkNotNullParameter(eventEmitter, "eventEmitter");
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (ABManager.getInstance().getIntValue(true, "search_list_fix_appear_courier", 31744, 1) == 1) {
            return new C2289001Ebv(eventEmitter, recyclerView, function0);
        }
        return new AppearEventCourier(eventEmitter, recyclerView);
    }
}
