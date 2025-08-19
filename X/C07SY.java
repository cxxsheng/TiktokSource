package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Deque;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07SY, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07SY extends AbstractC1907307Si<C07SS> {
    public final InterfaceC1907907So<C07SS> LIZ;
    public final Deque<C07SS> LIZIZ;

    @Override // X.AbstractC1907307Si
    public final InterfaceC1907907So<C07SS> LIZ() {
        return this.LIZ;
    }

    public final Deque<C07SS> LIZLLL() {
        return this.LIZIZ;
    }

    @Override // X.AbstractC1907307Si
    public final C07SS LIZIZ() {
        try {
            Iterator<C07SS> it = this.LIZIZ.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                C07SS next = it.next();
                InterfaceC1907907So<C07SS> interfaceC1907907So = this.LIZ;
                Intrinsics.checkNotNull(next);
                interfaceC1907907So.LIZJ(next);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.ch.rep2.int13.dan.ut.OfficialDanmakuShooter", "tak", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return (C07SS) ((LinkedList) this.LIZIZ).pollFirst();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C07SY(C07SZ danmakuReceiver) {
        super(danmakuReceiver);
        Intrinsics.checkNotNullParameter(danmakuReceiver, "danmakuReceiver");
        this.LIZ = danmakuReceiver;
        this.LIZIZ = new LinkedList();
    }
}
