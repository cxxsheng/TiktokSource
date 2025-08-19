package X;

import android.content.SharedPreferences;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.11L8, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11L8 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ String a;

    @Override // java.lang.Runnable
    public final void run() {
        SharedPreferences sharedPreferencesLIZIZ = C11L3.LIZIZ("sp_game_download_install_correct");
        if (sharedPreferencesLIZIZ != null) {
            SharedPreferences.Editor editorEdit = sharedPreferencesLIZIZ.edit();
            editorEdit.putString("nativemodel_install_correct_timestamp", this.a);
            editorEdit.apply();
        }
    }

    public C11L8(String str) {
        this.a = str;
    }
}
