package X;

import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0doL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class RunnableC1068820doL implements Runnable {
    public CallbackRunnable _d_p;
    public Fragment a;

    @Override // java.lang.Runnable
    public final void run() {
        CommentService.LIZ.getClass();
        InterfaceC1057080dVP interfaceC1057080dVP = (InterfaceC1057080dVP) CommentServiceImpl.LLLL().LLLILZJ(InterfaceC1057080dVP.class, this.a);
        if (interfaceC1057080dVP != null) {
            interfaceC1057080dVP.hide();
        }
    }
}
