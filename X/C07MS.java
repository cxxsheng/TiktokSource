package X;

import com.bytedance.android.livesdk.dislike.ItemType;
import com.bytedance.android.livesdk.dislike.action.OptionAction;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07MS, reason: invalid class name */
/* loaded from: classes34.dex */
public abstract class C07MS {
    public final ItemType LIZ;
    public final OptionAction LIZIZ;

    public boolean LIZ(C07MS item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.LIZ != this.LIZ) {
            return false;
        }
        return true;
    }

    public C07MS(ItemType identity, OptionAction optionAction) {
        Intrinsics.checkNotNullParameter(identity, "identity");
        Intrinsics.checkNotNullParameter(optionAction, "optionAction");
        this.LIZ = identity;
        this.LIZIZ = optionAction;
    }
}
