package X;

import android.os.Bundle;
import android.os.IBinder;
import androidx.core.util.Pair;
import androidx.media.MediaBrowserServiceCompat;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.List;

/* renamed from: X.1CEf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public class C2231181CEf implements IBinder.DeathRecipient {
    public final String a;
    public final C1CF6 b;
    public final Bundle c;
    public final C1CAQ d;
    public final HashMap<String, List<Pair<IBinder, Bundle>>> e = new HashMap<>();
    public MediaBrowserServiceCompat.BrowserRoot f;
    public final /* synthetic */ MediaBrowserServiceCompat g;

    @Override // android.os.IBinder.DeathRecipient
    public final void binderDied() {
        this.g.d.post(new Runnable() { // from class: X.1CEe
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C2231181CEf c2231181CEf = this.a;
                c2231181CEf.g.b.remove(((C1CAP) c2231181CEf.d).LIZ());
            }
        });
    }

    public C2231181CEf(MediaBrowserServiceCompat mediaBrowserServiceCompat, String str, int i, int i2, Bundle bundle, C1CAQ c1caq) {
        this.g = mediaBrowserServiceCompat;
        this.a = str;
        this.b = new C1CF6(str, i, i2);
        this.c = bundle;
        this.d = c1caq;
    }
}
