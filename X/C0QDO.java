package X;

import com.bytedance.android.live.multilink.layoutconfig.model.LayoutConfigModel;
import com.bytedance.android.live.multilink.layoutconfig.resource.producer.ProducerResStep;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QDO, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0QDO implements C0QDZ {
    public final /* synthetic */ C0QDJ LIZ;
    public final /* synthetic */ C668750Q4w LIZIZ;
    public final /* synthetic */ C408340Fsz LIZJ;

    @Override // X.C0QDZ
    public final void LIZ(LayoutConfigModel uiLayoutConfig) {
        Intrinsics.checkNotNullParameter(uiLayoutConfig, "uiLayoutConfig");
        this.LIZ.LIZLLL(this.LIZIZ.LJ(), "onSuccess, load layoutConfig from geckoOffline success!");
        C0QDB c0qdb = this.LIZ.LIZJ;
        if (c0qdb == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consumer");
            c0qdb = null;
        }
        c0qdb.LIZJ(this.LIZIZ, this.LIZJ, uiLayoutConfig, ProducerResStep.GeckoOffline);
    }

    @Override // X.C0QDZ
    public final void onFailed(Throwable th) {
        C0QDJ c0qdj = this.LIZ;
        C0Q5D c0q5dLJ = this.LIZIZ.LJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GeckoOfflineResProducer#onFailed, throwable = ");
        sb.append(th);
        c0qdj.LIZLLL(c0q5dLJ, StringBuilderCache.release(sb));
        C0QDB c0qdb = this.LIZ.LIZJ;
        if (c0qdb == null) {
            Intrinsics.throwUninitializedPropertyAccessException("consumer");
            c0qdb = null;
        }
        c0qdb.LIZIZ(this.LIZIZ, this.LIZJ);
    }

    public C0QDO(C0QDJ c0qdj, C668750Q4w c668750Q4w, C408340Fsz c408340Fsz) {
        this.LIZ = c0qdj;
        this.LIZIZ = c668750Q4w;
        this.LIZJ = c408340Fsz;
    }
}
