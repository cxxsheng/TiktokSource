package X;

import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.ICheckChannelListener;

/* renamed from: X.0GU2, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GU2 implements ICheckChannelListener {
    public final /* synthetic */ C0GCY LIZ;

    public C0GU2(C0GCY c0gcy) {
        this.LIZ = c0gcy;
    }

    @Override // com.ss.android.ugc.effectmanager.effect.listener.ICheckChannelListener
    public final void checkChannelFailed(ExceptionResult exceptionResult) {
        C0GCY c0gcy = this.LIZ;
        C0GU1 c0gu1 = c0gcy.a;
        if (c0gu1 != null) {
            c0gu1.LJJI("douyidou", false, c0gcy.c);
        }
    }

    @Override // com.ss.android.ugc.effectmanager.effect.listener.ICheckChannelListener
    public final void checkChannelSuccess(boolean z) {
        if (z) {
            C0GCY c0gcy = this.LIZ;
            C0GU1 c0gu1 = c0gcy.a;
            if (c0gu1 != null) {
                c0gu1.LJJI("douyidou", false, c0gcy.c);
                return;
            }
            return;
        }
        C0GCY c0gcy2 = this.LIZ;
        C0GU1 c0gu12 = c0gcy2.a;
        if (c0gu12 == null) {
            return;
        }
        c0gu12.LJJLIIIJ("douyidou", c0gcy2.c);
    }
}
