package X;

import com.facebook.imagepipeline.producers.Consumer;
import com.facebook.imagepipeline.producers.ProducerListener;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;

/* renamed from: X.0z7n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public abstract class AbstractC1888120z7n<T> extends AbstractRunnableC1238520iE3<T> {
    public CallbackRunnable _d_p;
    public final Consumer<T> b;
    public final ProducerListener c;
    public final String d;
    public final String e;

    public Map LJFF() {
        return null;
    }

    public Map<String, String> LJI(T t2) {
        return null;
    }

    @Override // X.AbstractRunnableC1238520iE3
    public void LIZJ() {
        ProducerListener producerListener = this.c;
        String str = this.e;
        String str2 = this.d;
        producerListener.requiresExtraMap(str);
        producerListener.onProducerFinishWithCancellation(str, str2, null);
        this.b.onCancellation();
    }

    @Override // X.AbstractRunnableC1238520iE3
    public void LIZLLL(Exception exc) {
        Map<String, String> mapLJFF;
        ProducerListener producerListener = this.c;
        String str = this.e;
        String str2 = this.d;
        if (producerListener.requiresExtraMap(str)) {
            mapLJFF = LJFF();
        } else {
            mapLJFF = null;
        }
        producerListener.onProducerFinishWithFailure(str, str2, exc, mapLJFF);
        this.b.onFailure(exc);
    }

    @Override // X.AbstractRunnableC1238520iE3
    public void LJ(T t2) {
        Map<String, String> mapLJI;
        ProducerListener producerListener = this.c;
        String str = this.e;
        String str2 = this.d;
        if (producerListener.requiresExtraMap(str)) {
            mapLJI = LJI(t2);
        } else {
            mapLJI = null;
        }
        producerListener.onProducerFinishWithSuccess(str, str2, mapLJI);
        this.b.onNewResult(t2, 1);
    }

    public AbstractC1888120z7n(Consumer<T> consumer, ProducerListener producerListener, String str, String str2) {
        this.b = consumer;
        this.c = producerListener;
        this.d = str;
        this.e = str2;
        producerListener.onProducerStart(str2, str);
    }
}
