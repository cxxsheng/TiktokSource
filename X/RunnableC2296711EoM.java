package X;

import android.content.Context;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.offlinezip.OfflineZipManager;
import com.tt.miniapp.offlinezip.OnOfflineResourceCheckAvailableListener;

/* renamed from: X.1EoM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class RunnableC2296711EoM implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ Context a;

    @Override // java.lang.Runnable
    public final void run() {
        OfflineZipManager.INSTANCE.loadOfflineResource(this.a, "favorite_guide", "micro_game", new OnOfflineResourceCheckAvailableListener() { // from class: X.1EoN
            @Override // com.tt.miniapp.offlinezip.OnOfflineResourceCheckAvailableListener
            public final void onComplete(boolean z) {
                synchronized ("favorite_guide") {
                    if (!C2296661EoH.LIZ) {
                        return;
                    }
                    C2296661EoH.LIZ = false;
                    C2296661EoH.LIZ(this.LIZ.a);
                }
            }
        });
    }

    public RunnableC2296711EoM(Context context) {
        this.a = context;
    }
}
