package X;

import X.AbstractC758630Tic;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import io.reactivex.disposables.Disposable;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TiV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC758560TiV<T_DATA extends AbstractC758630Tic> {
    public boolean LIZ;
    public AbstractC758610Tia<T_DATA> LIZIZ;
    public Disposable LIZJ;
    public final Object LIZLLL = new Object();

    public abstract boolean LIZ();

    public abstract void LIZIZ(CreationData creationData, List<String> list, List<String> list2);

    public abstract Disposable LIZLLL(CreationData creationData, AbstractC758520TiR abstractC758520TiR);

    public abstract Set<String> LJ();

    public final void LIZJ(C758600TiZ result) {
        Intrinsics.checkNotNullParameter(result, "result");
        synchronized (this.LIZLLL) {
            this.LIZIZ = result;
        }
    }

    public final void onEditPageEvent(CreationData creationData, AbstractC758520TiR event) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(event, "event");
        if (LJ().contains(event.LIZ)) {
            synchronized (this.LIZLLL) {
                if (this.LIZ && LIZ()) {
                    return;
                }
                if (LJ().contains(event.LIZ)) {
                    this.LIZ = true;
                    this.LIZJ = LIZLLL(creationData, event);
                }
            }
        }
    }
}
