package X;

import com.ss.android.ugc.tools.AVViewConfig;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.1FCX, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FCX {
    public static final /* synthetic */ KProperty<Object>[] LIZ;

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(C1FCX.class, "styleLaunchHandler", "getStyleLaunchHandler()Lcom/ss/android/ugc/tools/launcher/IStyleLaunchHandler;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        LIZ = new KProperty[]{mutablePropertyReference1Impl};
    }

    public final AVViewConfig LIZ() {
        C1FCZ value;
        Function1<AVViewConfig, Unit> function1Vg;
        if (AVViewConfig.LJIIJ.compareAndSet(false, true) && (value = AVViewConfig.LJIIIZ.getValue(this, LIZ[0])) != null && (function1Vg = value.vg()) != null) {
            function1Vg.invoke(AVViewConfig.LJIIIIZZ);
        }
        return AVViewConfig.LJIIIIZZ;
    }
}
