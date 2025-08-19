package X;

import android.content.Context;
import android.content.SharedPreferences;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ky1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C538860Ky1 {
    public static final /* synthetic */ int LIZ = 0;

    public static SharedPreferences.Editor LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(context, "js_kv_methods_20191113", 0).edit();
        Intrinsics.checkNotNullExpressionValue(editorEdit, "edit(...)");
        return editorEdit;
    }
}
