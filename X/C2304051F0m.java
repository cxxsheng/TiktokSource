package X;

import android.content.Context;
import android.content.SharedPreferences;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1F0m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2304051F0m {
    public final SharedPreferences LIZ;
    public final SharedPreferences.Editor LIZIZ;

    public final String LIZIZ(String str, String str2) {
        return this.LIZ.getString(str, str2);
    }

    public final void LIZ(String str, String str2) {
        this.LIZIZ.putString(str, str2);
        this.LIZIZ.commit();
    }

    public final void LIZJ(String str, String str2) {
        this.LIZIZ.putString(str, str2);
        this.LIZIZ.apply();
    }

    public C2304051F0m(Context context, String str) {
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(context, str, 0);
        Intrinsics.checkExpressionValueIsNotNull(sharedPreferences, "context.getSharedPrefere…me, Context.MODE_PRIVATE)");
        this.LIZ = sharedPreferences;
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        Intrinsics.checkExpressionValueIsNotNull(editorEdit, "preferences.edit()");
        this.LIZIZ = editorEdit;
    }
}
