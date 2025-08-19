package X;

import com.bytedance.android.livesdk.dislike.ItemType;
import com.bytedance.android.livesdk.dislike.action.OptionAction;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07MT, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07MT extends C07MS {
    public final C1891107Mc LIZJ;

    @Override // X.C07MS
    public final boolean LIZ(C07MS item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (!(item instanceof C07MT) || !((C07MT) item).LIZJ.LIZ(this.LIZJ)) {
            return false;
        }
        return super.LIZ(item);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C07MT(C1891107Mc vo, OptionAction optionAction, ItemType identity) {
        super(identity, optionAction);
        Intrinsics.checkNotNullParameter(vo, "vo");
        Intrinsics.checkNotNullParameter(optionAction, "optionAction");
        Intrinsics.checkNotNullParameter(identity, "identity");
        this.LIZJ = vo;
    }
}
