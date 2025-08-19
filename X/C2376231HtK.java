package X;

import android.animation.FloatEvaluator;
import android.animation.IntEvaluator;
import android.animation.TypeEvaluator;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;

/* renamed from: X.1HtK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public class C2376231HtK implements Cloneable {
    public static final TypeEvaluator g = new IntEvaluator();
    public static final TypeEvaluator h = new FloatEvaluator();
    public Class b;
    public InterfaceC2376261HtN c;
    public TypeEvaluator e;
    public Object f;
    public final Object[] d = new Object[1];
    public String a = "";

    public Object LIZJ() {
        return this.f;
    }

    static {
        new HashMap();
        new HashMap();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.a);
        sb.append(": ");
        sb.append(this.c.toString());
        return StringBuilderCache.release(sb);
    }

    @Override // 
    /* renamed from: LIZIZ, reason: merged with bridge method [inline-methods] */
    public C2376231HtK clone() {
        try {
            C2376231HtK c2376231HtK = (C2376231HtK) super.clone();
            c2376231HtK.a = this.a;
            c2376231HtK.c = this.c.mo32clone();
            c2376231HtK.e = this.e;
            return c2376231HtK;
        } catch (CloneNotSupportedException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.kt.com.can.gl.ani.glp", "clo1", "java/lang/CloneNotSupportedException", ProfileManager.VERSION);
            return null;
        }
    }

    public void LIZ(float f) {
        this.f = this.c.LJ(f);
    }

    public void LJFF(float... fArr) {
        this.b = Float.TYPE;
        this.c = C2376421Htd.LIZIZ(fArr);
    }
}
