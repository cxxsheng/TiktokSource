package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1D8Q, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1D8Q {
    public final Aweme LIZ;
    public final List<IMContact> LIZIZ;
    public final Function0<Unit> LIZJ;

    public C1D8Q(Aweme aweme, List<IMContact> contactList, Function0<Unit> nextAction) {
        Intrinsics.checkNotNullParameter(contactList, "contactList");
        Intrinsics.checkNotNullParameter(nextAction, "nextAction");
        this.LIZ = aweme;
        this.LIZIZ = contactList;
        this.LIZJ = nextAction;
    }
}
