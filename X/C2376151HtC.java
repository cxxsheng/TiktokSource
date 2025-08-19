package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;

/* renamed from: X.1HtC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public class C2376151HtC implements Cloneable {
    public AbstractC2376131HtA a;
    public ArrayList<C2376191HtG> b;
    public ArrayList<C2376191HtG> c;
    public ArrayList<C2376151HtC> d;
    public ArrayList<C2376151HtC> e;
    public boolean f;
    public C2376151HtC g;

    /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
    public final C2376151HtC clone() {
        try {
            C2376151HtC c2376151HtC = (C2376151HtC) super.clone();
            c2376151HtC.a = this.a.clone();
            return c2376151HtC;
        } catch (CloneNotSupportedException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.kt.com.can.gl.ani.gla", "clo1", "java/lang/CloneNotSupportedException", ProfileManager.VERSION);
            throw new AssertionError();
        }
    }

    public C2376151HtC(AbstractC2376131HtA abstractC2376131HtA) {
        this.a = abstractC2376131HtA;
    }
}
