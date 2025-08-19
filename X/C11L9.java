package X;

import android.content.SharedPreferences;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.11L9, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11L9 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;

    @Override // java.lang.Runnable
    public final void run() {
        SharedPreferences sharedPreferencesLIZIZ = C11L3.LIZIZ("sp_game_download_retain");
        if (sharedPreferencesLIZIZ != null) {
            SharedPreferences.Editor editorEdit = sharedPreferencesLIZIZ.edit();
            editorEdit.putString(this.a, this.b);
            editorEdit.apply();
        }
    }

    public C11L9(String str, String str2) {
        this.a = str;
        this.b = str2;
    }
}
