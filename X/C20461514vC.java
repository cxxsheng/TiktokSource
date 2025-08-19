package X;

import android.content.SharedPreferences;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;

/* renamed from: X.14vC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20461514vC<T> {
    public final String LIZ;

    public C20461514vC(String str) {
        this.LIZ = str;
    }

    public final void LIZ(Object obj) {
        SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(C1740710vI2.LIZJ(), "aweme-app", 0).edit();
        editorEdit.putString(this.LIZ, (String) obj);
        editorEdit.apply();
    }
}
