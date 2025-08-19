package X;

import android.content.Context;
import com.bytedance.bdp.app.miniapp.se.favorite.FavorOfflineResUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.offlinezip.OfflineZipManager;
import com.tt.miniapp.offlinezip.OnOfflineResourceCheckAvailableListener;

/* renamed from: X.1EoL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public class RunnableC2296701EoL implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ Context a;

    @Override // java.lang.Runnable
    public final void run() {
        OfflineZipManager.INSTANCE.loadOfflineResource(this.a, "favorite_guide", "micro_app", new OnOfflineResourceCheckAvailableListener() { // from class: X.1EoK
            @Override // com.tt.miniapp.offlinezip.OnOfflineResourceCheckAvailableListener
            public final void onComplete(boolean z) {
                synchronized ("favorite_guide") {
                    if (!FavorOfflineResUtil.LIZ) {
                        return;
                    }
                    FavorOfflineResUtil.LIZ = false;
                    FavorOfflineResUtil.LIZ(this.LIZ.a);
                }
            }
        });
    }

    public RunnableC2296701EoL(Context context) {
        this.a = context;
    }
}
