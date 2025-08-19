package X;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.xiaomi.clientreport.data.Config;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("applog_event_drop_length")
/* renamed from: X.01Ee, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C341701Ee {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: X.01EX
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Long.valueOf(C385001Uv.LJ("ab_repo_cold_boot").LIZLLL(Config.DEFAULT_MAX_FILE_LENGTH, "applog_event_drop_length", "com/ss/android/ugc/aweme/experiment/AppLogEventDropLength", "default"));
        }
    });
}
