package X;

import android.content.Context;
import android.content.SharedPreferences;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18i3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21399218i3 {
    public final SharedPreferences LIZ;

    public final int LIZ() {
        return this.LIZ.getInt("local_test_time_mode", 0);
    }

    public final long LIZIZ(String str) {
        return this.LIZ.getLong(str, 0L);
    }

    public C21399218i3(Context context) {
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(context, "campaign_time", 0);
        Intrinsics.checkExpressionValueIsNotNull(sharedPreferences, "context.getSharedPrefere…e\", Context.MODE_PRIVATE)");
        this.LIZ = sharedPreferences;
    }
}
