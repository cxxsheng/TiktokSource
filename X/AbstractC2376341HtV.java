package X;

import android.animation.TypeEvaluator;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;

/* renamed from: X.1HtV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public abstract class AbstractC2376341HtV implements InterfaceC2376261HtN {
    @Override // X.InterfaceC2376261HtN
    public abstract /* synthetic */ Object LJ(float f);

    public void LJI() {
    }

    public abstract /* synthetic */ Class getType();

    @Override // X.InterfaceC2376261HtN
    public void setEvaluator(TypeEvaluator typeEvaluator) {
    }

    /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
    public ArrayList<AbstractC2376471Hti> LIZLLL() {
        return C2376351HtW.c;
    }

    public AbstractC2376341HtV() {
    }

    @Override // X.InterfaceC2376261HtN
    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public InterfaceC2376261HtN m30clone() {
        try {
            return (InterfaceC2376261HtN) super.clone();
        } catch (CloneNotSupportedException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.kt.com.can.gl.ani.glp4", "clo1", "java/lang/CloneNotSupportedException", ProfileManager.VERSION);
            return null;
        }
    }
}
