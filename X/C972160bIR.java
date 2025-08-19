package X;

import android.content.SharedPreferences;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.debug.tag.base.LocalTestTag;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0bIR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C972160bIR {
    public static final C972160bIR LIZ = new C972160bIR();
    public static Set<? extends Class<? extends LocalTestTag>> LIZIZ = SetsKt__SetsKt.emptySet();
    public static final ConcurrentHashMap<Class<? extends LocalTestTag>, Boolean> LIZJ = new ConcurrentHashMap<>();
    public static SharedPreferences LIZLLL;

    public static String LIZ(long j) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("计算时间: ");
        sb.append((System.currentTimeMillis() - j) / 1000.0f);
        sb.append(" s");
        return StringBuilderCache.release(sb);
    }

    public static boolean LIZIZ(Class tag) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(tag, "tag");
        long jCurrentTimeMillis = System.currentTimeMillis();
        ConcurrentHashMap<Class<? extends LocalTestTag>, Boolean> concurrentHashMap = LIZJ;
        if (concurrentHashMap.contains(tag) && concurrentHashMap.get(tag) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("命中缓存，");
            sb.append(tag.getName());
            sb.append(" = ");
            sb.append(concurrentHashMap.get(tag));
            sb.append(", ");
            sb.append(LIZ(jCurrentTimeMillis));
            String msg = StringBuilderCache.release(sb);
            Intrinsics.checkNotNullParameter(msg, "msg");
            Boolean bool = concurrentHashMap.get(tag);
            if (bool == null) {
                bool = Boolean.FALSE;
            }
            return bool.booleanValue();
        }
        SharedPreferences sharedPreferences = LIZLLL;
        SharedPreferences sharedPreferences2 = null;
        if (sharedPreferences == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sp");
            sharedPreferences = null;
        }
        if (sharedPreferences.contains(tag.getName())) {
            SharedPreferences sharedPreferences3 = LIZLLL;
            if (sharedPreferences3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sp");
            } else {
                sharedPreferences2 = sharedPreferences3;
            }
            String string = sharedPreferences2.getString(tag.getName(), "");
            boolean z = true;
            boolean zBooleanValue = false;
            if (string != null && !StringsKt__StringsKt.isBlank(string)) {
                try {
                    C959430axu c959430axuLIZ = C975960bOZ.LIZ(string);
                    if (c959430axuLIZ == null || !c959430axuLIZ.LIZ) {
                        z = false;
                    }
                    objCreateFailure = Boolean.valueOf(z);
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.deb.tag.ba.lte", "ana2va", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Boolean bool2 = Boolean.FALSE;
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    objCreateFailure = bool2;
                }
                zBooleanValue = ((Boolean) objCreateFailure).booleanValue();
            }
            LIZJ.put(tag, Boolean.valueOf(zBooleanValue));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(tag.getName());
            sb2.append(" = ");
            sb2.append(zBooleanValue);
            sb2.append(", ");
            sb2.append(LIZ(jCurrentTimeMillis));
            String msg2 = StringBuilderCache.release(sb2);
            Intrinsics.checkNotNullParameter(msg2, "msg");
            return zBooleanValue;
        }
        boolean zContains = LIZIZ.contains(tag);
        concurrentHashMap.put(tag, Boolean.valueOf(zContains));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(tag.getName());
        sb3.append(" = ");
        sb3.append(zContains);
        sb3.append(", ");
        sb3.append(LIZ(jCurrentTimeMillis));
        String msg3 = StringBuilderCache.release(sb3);
        Intrinsics.checkNotNullParameter(msg3, "msg");
        return zContains;
    }
}
