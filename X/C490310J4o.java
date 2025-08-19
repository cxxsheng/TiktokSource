package X;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0J4o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C490310J4o implements InterfaceC490340J4r {
    public final Context LIZ;

    public C490310J4o(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
    }

    public static String LIZIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("multi_process_");
        sb.append(str);
        sb.append("_sp");
        return StringBuilderCache.release(sb);
    }

    public final Map<String, ?> LIZ(String biz) {
        Intrinsics.checkNotNullParameter(biz, "biz");
        SharedPreferencesC490280J4l sharedPreferencesC490280J4lLIZ = SharedPreferencesC490280J4l.LIZ(this.LIZ, LIZIZ(biz));
        if (sharedPreferencesC490280J4lLIZ != null) {
            return sharedPreferencesC490280J4lLIZ.getAll();
        }
        return null;
    }

    public final String LIZJ(String biz, String key) {
        String string;
        Intrinsics.checkNotNullParameter(biz, "biz");
        Intrinsics.checkNotNullParameter(key, "key");
        SharedPreferencesC490280J4l sharedPreferencesC490280J4lLIZ = SharedPreferencesC490280J4l.LIZ(this.LIZ, LIZIZ(biz));
        if (sharedPreferencesC490280J4lLIZ == null || (string = sharedPreferencesC490280J4lLIZ.getString(key, "")) == null) {
            return "";
        }
        return string;
    }

    public final void LIZLLL(String biz, String key) {
        Intrinsics.checkNotNullParameter(biz, "biz");
        Intrinsics.checkNotNullParameter(key, "key");
        SharedPreferencesC490280J4l sharedPreferencesC490280J4lLIZ = SharedPreferencesC490280J4l.LIZ(this.LIZ, LIZIZ(biz));
        if (sharedPreferencesC490280J4lLIZ != null) {
            SharedPreferencesEditorC490290J4m sharedPreferencesEditorC490290J4m = (SharedPreferencesEditorC490290J4m) sharedPreferencesC490280J4lLIZ.edit();
            sharedPreferencesEditorC490290J4m.remove(key);
            sharedPreferencesEditorC490290J4m.apply();
        }
    }

    public final void LJ(String biz, String key, String value) {
        Intrinsics.checkNotNullParameter(biz, "biz");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        SharedPreferencesC490280J4l sharedPreferencesC490280J4lLIZ = SharedPreferencesC490280J4l.LIZ(this.LIZ, LIZIZ(biz));
        if (sharedPreferencesC490280J4lLIZ != null) {
            SharedPreferencesEditorC490290J4m sharedPreferencesEditorC490290J4m = (SharedPreferencesEditorC490290J4m) sharedPreferencesC490280J4lLIZ.edit();
            sharedPreferencesEditorC490290J4m.LIZIZ(value, key);
            sharedPreferencesEditorC490290J4m.apply();
        }
    }
}
