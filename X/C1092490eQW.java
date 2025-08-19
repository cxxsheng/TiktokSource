package X;

import com.bytedance.android.live.base.model.longpresspanel.ItemIdentity;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.action.OptionAction;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eQW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public class C1092490eQW extends C1092510eQY {
    public final ItemIdentity c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1092490eQW(C1092220eQ5 vo, OptionAction optionAction, ItemIdentity type) {
        super(vo, optionAction);
        Intrinsics.checkNotNullParameter(vo, "vo");
        Intrinsics.checkNotNullParameter(optionAction, "optionAction");
        Intrinsics.checkNotNullParameter(type, "type");
        this.c = type;
    }
}
