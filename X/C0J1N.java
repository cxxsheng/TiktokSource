package X;

import com.minigame.merge.miniapp.service.suffixmeta.SuffixMetaEntity;
import com.minigame.merge.miniapp.suffixmeta.SuffixMetaService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;

/* renamed from: X.0J1N, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0J1N implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ SuffixMetaEntity a;
    public final /* synthetic */ String b;
    public final /* synthetic */ SuffixMetaService c;

    @Override // java.lang.Runnable
    public final void run() {
        if (this.a != null) {
            Iterator<C0J1S> it = this.c.mObservers.iterator();
            while (it.hasNext()) {
                it.next().onSuccess(this.a);
            }
        } else {
            Iterator<C0J1S> it2 = this.c.mObservers.iterator();
            while (it2.hasNext()) {
                it2.next().onError(this.b);
            }
        }
    }

    public C0J1N(SuffixMetaService suffixMetaService, SuffixMetaEntity suffixMetaEntity, String str) {
        this.c = suffixMetaService;
        this.a = suffixMetaEntity;
        this.b = str;
    }
}
