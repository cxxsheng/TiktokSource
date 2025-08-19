package X;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;

/* renamed from: X.19ti, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21726319ti {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Context context) {
        C0IPD.LIZ(context).getClass();
        if (C0IPD.LIZ != null && !TextUtils.isEmpty("KEY_LAST_CB_D_EEROR_TTCB_CONTENT")) {
            SharedPreferences.Editor editorEdit = C0IPD.LIZ.edit();
            editorEdit.remove("KEY_LAST_CB_D_EEROR_TTCB_CONTENT");
            editorEdit.apply();
        }
    }
}
