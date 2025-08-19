package X;

import com.ss.android.ugc.aweme.publish.dataprefetch.task.CoverPrefetchTask;
import com.ss.android.ugc.aweme.publish.dataprefetch.task.PackCoverFramePrefetchTask;
import com.ss.android.ugc.aweme.publish.dataprefetch.task.PublishPreConfigTask;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import io.reactivex.disposables.Disposable;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TiU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C758550TiU implements InterfaceC758620Tib {
    public final CreationData LIZ;
    public final List<AbstractC758560TiV<?>> LIZIZ;
    public final AtomicBoolean LIZJ;

    public C758550TiU(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        this.LIZ = creationData;
        List<AbstractC758560TiV<?>> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new CoverPrefetchTask());
        if (C767150TwM.LIZIZ(creationData)) {
            listMutableListOf.add(new PackCoverFramePrefetchTask());
        }
        listMutableListOf.add(new PublishPreConfigTask());
        this.LIZIZ = listMutableListOf;
        this.LIZJ = new AtomicBoolean(false);
    }

    public final void LIZ(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        if (!this.LIZJ.compareAndSet(false, true)) {
            return;
        }
        Iterator<T> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            AbstractC758560TiV abstractC758560TiV = (AbstractC758560TiV) it.next();
            synchronized (abstractC758560TiV.LIZLLL) {
                Disposable disposable = abstractC758560TiV.LIZJ;
                if (disposable != null) {
                    disposable.dispose();
                }
            }
        }
    }

    @Override // X.InterfaceC758620Tib
    public void onEditPageEvent(CreationData creationData, AbstractC758520TiR event) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(event, "event");
        Iterator<T> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            ((AbstractC758560TiV) it.next()).onEditPageEvent(creationData, event);
        }
    }
}
