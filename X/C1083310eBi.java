package X;

import com.ss.android.ugc.aweme.feed.ui.masklayer2.action.OptionAction;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eBi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public class C1083310eBi extends AbstractC1083370eBo implements InterfaceC1083380eBp {
    public final IMContact a;
    public final OptionAction b;

    public C1083310eBi(IMContact contact, OptionAction optionAction) {
        Intrinsics.checkNotNullParameter(contact, "contact");
        Intrinsics.checkNotNullParameter(optionAction, "optionAction");
        this.a = contact;
        this.b = optionAction;
    }
}
