package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.oscar.threads.DispatchType;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0WSf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C827700WSf {
    public static final /* synthetic */ KProperty[] LJFF;
    public final String LIZIZ;
    public final int LIZJ = 2;
    public final boolean LIZLLL = false;
    public final boolean LJ = false;
    public final Lazy LIZ = C0G0J.LIZ(new ALambdaS851S0100000_20(this, 215));

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(C827700WSf.class), "dispatchType", "getDispatchType()Lcom/bytedance/oscar/threads/DispatchType;");
        Reflection.property1(propertyReference1Impl);
        LJFF = new KProperty[]{propertyReference1Impl};
    }

    public final DispatchType LIZ() {
        Lazy lazy = this.LIZ;
        KProperty[] kPropertyArr = LJFF;
        return (DispatchType) lazy.getValue();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TaskProperty(name='");
        sb.append(this.LIZIZ);
        sb.append("', ");
        sb.append("dispatchType=");
        sb.append(LIZ());
        sb.append(", ");
        sb.append("toggleOn=");
        sb.append(this.LIZLLL);
        sb.append(", ");
        sb.append("autoFinish=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C827700WSf(String str) {
        this.LIZIZ = str;
    }
}
