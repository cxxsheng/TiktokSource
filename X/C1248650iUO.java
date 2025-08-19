package X;

import android.content.ComponentName;
import android.content.Intent;
import com.bytedance.helios.binder.impl.BinderEvent;
import com.bytedance.helios.binder.impl.BinderMonitor;
import com.bytedance.helios.sdk.HeliosEnvImpl;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0iUO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1248650iUO {
    public static boolean LIZ(Intent intent) {
        if ((intent.getPackage() != null && (!Intrinsics.areEqual(intent.getPackage(), BinderMonitor.LJFF.get().LIZJ))) || intent.getComponent() == null) {
            return true;
        }
        ComponentName component = intent.getComponent();
        if (component == null) {
            Intrinsics.throwNpe();
        }
        Intrinsics.checkExpressionValueIsNotNull(component, "intent.component!!");
        if (!Intrinsics.areEqual(component.getPackageName(), BinderMonitor.LJFF.get().LIZJ)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x0291, code lost:
    
        if (r23.readInt() != 0) goto L107;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZIZ(java.lang.String r21, java.lang.reflect.Method r22, android.os.Parcel r23) throws java.lang.IllegalAccessException, java.lang.NoSuchFieldException, java.lang.SecurityException, java.lang.IllegalArgumentException {
        /*
            Method dump skipped, instructions count: 994
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1248650iUO.LIZIZ(java.lang.String, java.lang.reflect.Method, android.os.Parcel):boolean");
    }

    public static void LIZJ(C1248650iUO c1248650iUO, String str, String str2, Intent intent, String str3, Throwable th) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        c1248650iUO.getClass();
        Method method = C462250Hxk.LIZ;
        Intrinsics.checkExpressionValueIsNotNull(HeliosEnvImpl.get(), "HeliosEnvImpl.get()");
        String strLIZIZ = C462250Hxk.LIZIZ(intent, !r0.LJI());
        if (strLIZIZ.length() != 0) {
            BinderEvent binderEvent = new BinderEvent(null);
            binderEvent.c = str;
            binderEvent.b = "Sharing";
            binderEvent.h = C025Z.LIZIZ(str, th);
            C1247950iTG c1247950iTG = C1247950iTG.LJIILIIL;
            Intrinsics.checkExpressionValueIsNotNull(c1247950iTG, "LifecycleMonitor.get()");
            String str4 = c1247950iTG.LIZLLL;
            Intrinsics.checkExpressionValueIsNotNull(str4, "LifecycleMonitor.get().topActivityName");
            binderEvent.d = str4;
            String strLIZJ = c1247950iTG.LIZJ();
            Intrinsics.checkExpressionValueIsNotNull(strLIZJ, "LifecycleMonitor.get().activityStackString");
            binderEvent.e = strLIZJ;
            HeliosEnvImpl heliosEnvImpl = HeliosEnvImpl.get();
            Intrinsics.checkExpressionValueIsNotNull(heliosEnvImpl, "HeliosEnvImpl.get()");
            heliosEnvImpl.LJIILLIIL();
            String str5 = "";
            if (StringsKt__StringsKt.isBlank("")) {
                str5 = "null";
            }
            binderEvent.i = str5;
            binderEvent.f = str3;
            StringBuilder sb = StringBuilderCache.get();
            String action = intent.getAction();
            if (action == null) {
                action = "unknown";
            }
            sb.append(action);
            sb.append('@');
            sb.append(intent.getPackage());
            sb.append('@');
            sb.append(intent.getData());
            binderEvent.j = StringBuilderCache.release(sb);
            binderEvent.k = strLIZIZ;
            binderEvent.f7558m = str2;
            binderEvent.l.add("Sharing");
            binderEvent.l.add("LinkStart");
            C1248540iUD c1248540iUD = C1248500iU9.LIZ;
            binderEvent.n = c1248540iUD.LIZ;
            binderEvent.o = c1248540iUD.LIZIZ;
            binderEvent.p = c1248540iUD.LIZJ;
            binderEvent.q = false;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("BinderEvent :");
            sb2.append(binderEvent);
            C1247770iSy.LJ("SharingInterceptor", StringBuilderCache.release(sb2));
            C1247580iSf.LIZIZ(binderEvent);
        }
    }
}
