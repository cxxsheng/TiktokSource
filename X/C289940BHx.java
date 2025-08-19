package X;

import android.content.Context;
import android.content.SharedPreferences;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BHx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C289940BHx implements InterfaceC2314781FcP {
    public final SharedPreferences LIZ;

    @Override // X.InterfaceC2314781FcP
    public final void clear() {
        SharedPreferences.Editor editorEdit = this.LIZ.edit();
        if (editorEdit != null) {
            Iterator<String> it = this.LIZ.getAll().keySet().iterator();
            while (it.hasNext()) {
                editorEdit.remove(it.next());
            }
            editorEdit.apply();
        }
    }

    public C289940BHx(Context context, String name) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(name, "name");
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(context.getApplicationContext(), name, 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "appContext.getSharedPref…ences(name, MODE_PRIVATE)");
        this.LIZ = sharedPreferences;
    }

    @Override // X.InterfaceC2314781FcP
    public final String getString(String key, String defaultValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        String string = this.LIZ.getString(key, defaultValue);
        if (string != null) {
            return string;
        }
        return defaultValue;
    }

    @Override // X.InterfaceC2314781FcP
    public final void putString(String key, String value) {
        SharedPreferences.Editor editorPutString;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        SharedPreferences.Editor editorEdit = this.LIZ.edit();
        if (editorEdit != null && (editorPutString = editorEdit.putString(key, value)) != null) {
            editorPutString.apply();
        }
    }
}
