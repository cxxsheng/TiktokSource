package X;

import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.List;

/* renamed from: X.0ueC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public class C1716010ueC implements InterfaceC1716030ueE<Message> {
    public final /* synthetic */ C1715990ueA LIZ;

    public C1716010ueC(C1715990ueA c1715990ueA) {
        this.LIZ = c1715990ueA;
    }

    public final void LIZIZ(int i, List list) {
        String str = this.LIZ.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("paging notifyXX Prepend startIndex = ");
        sb.append(0);
        sb.append(", appendCount = ");
        sb.append(i);
        IMLog.i(str, StringBuilderCache.release(sb));
        C1715990ueA c1715990ueA = this.LIZ;
        c1715990ueA.b.refresh(list, 5, c1715990ueA.f3702m);
    }

    public final void LIZ(int i, int i2, List list) {
        String str = this.LIZ.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("paging notifyXX Append endIndex = ");
        sb.append(i);
        sb.append(", appendCount = ");
        sb.append(i2);
        IMLog.i(str, StringBuilderCache.release(sb));
        C1715990ueA c1715990ueA = this.LIZ;
        c1715990ueA.b.refresh(list, 8, c1715990ueA.n);
    }
}
