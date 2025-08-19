package X;

import com.bytedance.minigame.merge.appbase.media.chooser.data.BdpMediaHandleHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;

/* renamed from: X.0JF0, reason: invalid class name */
/* loaded from: classes4.dex */
public class C0JF0 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ boolean a;
    public final /* synthetic */ List b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ C493010JEy d;

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        BdpMediaHandleHelper.Companion companion = BdpMediaHandleHelper.Companion;
        C493010JEy c493010JEy = this.d;
        companion.handleChooseMediaResultSync(c493010JEy.LIZJ.LIZLLL, this.a, this.b, c493010JEy.LIZ.getMaxDuration(), this.c, new C493020JEz(this));
    }

    public C0JF0(C493010JEy c493010JEy, boolean z, List list, boolean z2) {
        this.d = c493010JEy;
        this.a = z;
        this.b = list;
        this.c = z2;
    }
}
