package X;

import android.content.Context;
import com.ss.android.ugc.aweme.im.service.model.EnterChatParamsV2;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uww, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public abstract class AbstractC1727630uww {
    public final Context LIZ;
    public final EnterChatParamsV2 LIZIZ;

    public abstract Object LIZ(C1727620uwv c1727620uwv, Continuation<? super C1835810xlQ> continuation);

    public AbstractC1727630uww(Context context, EnterChatParamsV2 enterChatParams) {
        Intrinsics.checkNotNullParameter(enterChatParams, "enterChatParams");
        this.LIZ = context;
        this.LIZIZ = enterChatParams;
    }
}
