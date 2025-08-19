package X;

import android.content.Context;
import android.content.Intent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.squirtle.security.jump.safe.CreditIntentFactory;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS552S0200000_27;
import kotlin.jvm.internal.ALambdaS858S0100000_27;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0iAl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1236480iAl {
    public static Context LIZJ;
    public static C1236550iAs LIZLLL;
    public static InterfaceC1236520iAp LJI;
    public static InterfaceC1236530iAq LJII;
    public static final C1236480iAl LJIIIIZZ = new C1236480iAl();
    public static volatile AtomicBoolean LIZ = new AtomicBoolean();
    public static C1236490iAm LIZIZ = new C1236490iAm(0, false, 0, 0, 0, 0, true, new C353801Iv(true, new C353701Iu(false, 1000)), MapsKt__MapsKt.mapOf(TuplesKt.to("900", "block"), TuplesKt.to("700", "reconfirm"), TuplesKt.to("500", "warning"), TuplesKt.to("300", "report"), TuplesKt.to("100", "safe"), TuplesKt.to("101", "safe")), MapsKt__MapsKt.emptyMap(), CollectionsKt__CollectionsKt.emptyList(), new C1236660iB3(false, false, CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"https", "http"}), 10), MapsKt__MapsKt.emptyMap(), new C1236610iAy(LivePhotoEditExperiments.DEFAULT, LivePhotoEditExperiments.DEFAULT, 300), 1, 1000, false, new C1235930i9s(CollectionsKt__CollectionsJVMKt.listOf("none"), CollectionsKt__CollectionsJVMKt.listOf("none")), true, false);
    public static List<? extends InterfaceC1236470iAk> LJ = CollectionsKt__CollectionsKt.emptyList();
    public static int LJFF = 1;

    public static C1236740iBB LIZ(String str) {
        InterfaceC1236520iAp interfaceC1236520iAp;
        if (!LIZ.get() || str == null || str.length() == 0 || (interfaceC1236520iAp = LJI) == null) {
            return null;
        }
        return interfaceC1236520iAp.LIZJ(str);
    }

    /* JADX WARN: Type inference failed for: r0v35, types: [T, X.0iAJ] */
    /* JADX WARN: Type inference failed for: r1v9, types: [T, X.0iAJ] */
    public final C1236380iAb LIZIZ(Intent intent, String str) {
        boolean zLIZJ;
        String str2;
        String strLIZ;
        String strLIZ2;
        String strLIZIZ = null;
        if (!LIZ.get()) {
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Boolean bool = C1236620iAz.LIZJ;
        if (bool != null) {
            zLIZJ = bool.booleanValue();
        } else {
            zLIZJ = LIZIZ.LIZJ();
        }
        if (!zLIZJ) {
            return null;
        }
        Context context = LIZJ;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
        }
        String str3 = "external";
        if (!Intrinsics.areEqual(str, context.getPackageName())) {
            str2 = "external";
        } else {
            str2 = "internal";
        }
        if (Intrinsics.areEqual(str2, "internal")) {
            return null;
        }
        if (LIZIZ.LJFF()) {
            Context context2 = LIZJ;
            if (context2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("context");
            }
            if (Intrinsics.areEqual(str, C0HA7.LIZ(context2))) {
                str3 = "internal";
            }
            if (Intrinsics.areEqual(str3, "internal")) {
                return null;
            }
        } else {
            str3 = str2;
        }
        if (CreditIntentFactory.LIZ(intent)) {
            return null;
        }
        if (intent.hasExtra("__security_bpea_auth_through__")) {
            strLIZ = C0H25.LIZIZ(intent, "__security_bpea_auth_through__");
            intent.removeExtra("__security_bpea_auth_through__");
        } else {
            InterfaceC1236520iAp interfaceC1236520iAp = LJI;
            if (interfaceC1236520iAp != null) {
                strLIZ = interfaceC1236520iAp.LIZ();
            } else {
                strLIZ = null;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(System.currentTimeMillis());
        sb.append('_');
        sb.append(System.identityHashCode(new Object()));
        String strRelease = StringBuilderCache.release(sb);
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        Thread threadCurrentThread = ThreadMethodProxy.currentThread();
        Intrinsics.checkExpressionValueIsNotNull(threadCurrentThread, "Thread.currentThread()");
        String name = threadCurrentThread.getName();
        Intrinsics.checkExpressionValueIsNotNull(name, "Thread.currentThread().name");
        String strLIZ3 = C1281690jLg.LIZ();
        InterfaceC1236530iAq interfaceC1236530iAq = LJII;
        if (interfaceC1236530iAq != null) {
            strLIZ2 = interfaceC1236530iAq.LIZ(intent);
        } else {
            strLIZ2 = null;
        }
        InterfaceC1236530iAq interfaceC1236530iAq2 = LJII;
        if (interfaceC1236530iAq2 != null) {
            strLIZIZ = interfaceC1236530iAq2.LIZIZ(intent);
        }
        C1236380iAb c1236380iAb = new C1236380iAb(intent, jCurrentTimeMillis2, strLIZ, strLIZ3, name, strRelease, strLIZ2, strLIZIZ);
        c1236380iAb.LIZLLL = str;
        c1236380iAb.LJIL = str3;
        C1236350iAY.LIZIZ("create_jump_event", c1236380iAb, new ALambdaS858S0100000_27(c1236380iAb, 52));
        C1236350iAY.LIZIZ("collect_stack_trace", c1236380iAb, new ALambdaS858S0100000_27(c1236380iAb, 53));
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        C1236350iAY.LIZIZ("engines_total_valid_check", c1236380iAb, new ALambdaS552S0200000_27(c1236380iAb, copyOnWriteArrayList, 6));
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ?? r1 = (C1236200iAJ) C1236350iAY.LIZIZ("merge_risk_info", c1236380iAb, new ALambdaS858S0100000_27(copyOnWriteArrayList, 57));
        r1.LJ = c1236380iAb.LIZIZ;
        objectRef.element = r1;
        ?? r0 = (C1236200iAJ) C1236350iAY.LIZIZ("should_verify_risk", c1236380iAb, new ALambdaS858S0100000_27(objectRef, 55));
        objectRef.element = r0;
        c1236380iAb.LJI = r0;
        c1236380iAb.LJII = (C1236830iBK) C1236350iAY.LIZIZ("arbiter_control", c1236380iAb, new ALambdaS552S0200000_27(objectRef, c1236380iAb, 7));
        c1236380iAb.LJIILIIL = Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis);
        C1236350iAY.LIZIZ("notify_event", c1236380iAb, new ALambdaS858S0100000_27(c1236380iAb, 56));
        return c1236380iAb;
    }
}
