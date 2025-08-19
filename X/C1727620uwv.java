package X;

import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uwv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1727620uwv {
    public final List<AbstractC1727630uww> LIZ;
    public final Function1<C1835810xlQ, Unit> LIZIZ;
    public IMUser LIZJ;
    public Conversation LIZLLL;
    public SessionInfo LJ;

    /* JADX WARN: Multi-variable type inference failed */
    public C1727620uwv(List<? extends AbstractC1727630uww> interceptorList, Function1<? super C1835810xlQ, Unit> function1) {
        Intrinsics.checkNotNullParameter(interceptorList, "interceptorList");
        this.LIZ = interceptorList;
        this.LIZIZ = function1;
    }
}
