package X;

import android.content.SharedPreferences;
import com.bytedance.common.utility.persistent.SharedPrefsEditorCompat;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jIV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1279720jIV {
    public static final SharedPreferences LIZ = KevaSpAopHook.getSharedPreferences(AppContextManager.INSTANCE.getApplicationContext(), "notice_account_related_sp", 0);

    @JvmStatic
    public static final void LIZ(String group, String content) {
        SharedPreferences.Editor editorEdit;
        Intrinsics.checkNotNullParameter(group, "group");
        Intrinsics.checkNotNullParameter(content, "content");
        SharedPreferences sharedPreferences = LIZ;
        if (sharedPreferences != null) {
            editorEdit = sharedPreferences.edit();
            if (editorEdit != null) {
                editorEdit.putString(group, content);
            }
        } else {
            editorEdit = null;
        }
        SharedPrefsEditorCompat.apply(editorEdit);
    }
}
