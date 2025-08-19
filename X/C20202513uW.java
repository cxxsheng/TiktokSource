package X;

import com.ss.android.ugc.aweme.listen.v2.player.ListenAwemeNewPlayer;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.13uW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20202513uW {
    public static final /* synthetic */ KProperty<Object>[] LIZ;

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(C20202513uW.class, "keepSpeed", "getKeepSpeed()Z", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        LIZ = new KProperty[]{mutablePropertyReference1Impl};
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [T, java.lang.Object] */
    public static boolean LIZ() {
        Boolean bool;
        C1358350lLK<Boolean> c1358350lLK = ListenAwemeNewPlayer.LJJIJIL;
        KProperty<Object> property = LIZ[0];
        c1358350lLK.getClass();
        Intrinsics.checkNotNullParameter(property, "property");
        if (c1358350lLK.LIZIZ) {
            bool = c1358350lLK.LIZJ;
        } else {
            Function0<? extends Boolean> function0 = c1358350lLK.LIZ;
            Intrinsics.checkNotNull(function0);
            ?? Invoke = function0.invoke();
            c1358350lLK.LIZJ = Invoke;
            bool = Invoke;
        }
        return bool.booleanValue();
    }
}
