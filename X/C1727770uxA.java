package X;

import android.content.res.Resources;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uxA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1727770uxA implements IRequestListener<Conversation> {
    public final /* synthetic */ Continuation<C1835810xlQ> a;
    public final /* synthetic */ C1727670ux0 b;
    public final /* synthetic */ C1727620uwv c;

    @Override // com.bytedance.im.core.client.callback.IRequestListener
    public final void onFailure(IMError iMError) throws Resources.NotFoundException {
        String string;
        Continuation<C1835810xlQ> continuation = this.a;
        C1727670ux0 c1727670ux0 = this.b;
        c1727670ux0.getClass();
        C1727840uxH c1727840uxH = new C1727840uxH();
        c1727840uxH.LIZ = 304;
        if (iMError == null || (string = iMError.getStatusMsg()) == null) {
            string = C1740710vI2.LJFF().getString(R.string.__res_0x7f113d7d);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        }
        c1727840uxH.LIZJ = string;
        c1727840uxH.LJII = c1727670ux0.LIZIZ;
        if (iMError != null) {
            iMError.getLogId();
        }
        Result.m1866constructorimpl(c1727840uxH);
        continuation.resumeWith(c1727840uxH);
    }

    @Override // com.bytedance.im.core.client.callback.IRequestListener
    public final void onSuccess(Conversation conversation) {
        C1727840uxH c1727840uxH;
        Conversation conversation2 = conversation;
        Continuation<C1835810xlQ> continuation = this.a;
        C1727670ux0 c1727670ux0 = this.b;
        C1727620uwv c1727620uwv = this.c;
        c1727670ux0.getClass();
        if (conversation2 != null) {
            c1727620uwv.LIZLLL = conversation2;
            c1727840uxH = null;
        } else {
            IMLog2.LIZJ(IMModuleTag.ENTER_CHAT_ACTION, "consult chat doesn't exist!");
            c1727840uxH = new C1727840uxH();
            c1727840uxH.LIZ = 301;
            c1727840uxH.LIZJ = C1740710vI2.LJFF().getString(R.string.__res_0x7f113d7e);
            c1727840uxH.LJII = c1727670ux0.LIZIZ;
        }
        Result.m1866constructorimpl(c1727840uxH);
        continuation.resumeWith(c1727840uxH);
    }

    public C1727770uxA(SafeContinuation safeContinuation, C1727670ux0 c1727670ux0, C1727620uwv c1727620uwv) {
        this.a = safeContinuation;
        this.b = c1727670ux0;
        this.c = c1727620uwv;
    }
}
