package X;

import android.content.SharedPreferences;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.11L6, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11L6 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ List a;
    public final /* synthetic */ C11L3 b;

    @Override // java.lang.Runnable
    public final void run() {
        this.b.getClass();
        SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(C11XO.LIZ(), "sp_game_promote_download_event", 0).edit();
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            editorEdit.remove((String) it.next());
        }
        editorEdit.apply();
    }

    public C11L6(C11L3 c11l3, List list) {
        this.b = c11l3;
        this.a = list;
    }
}
