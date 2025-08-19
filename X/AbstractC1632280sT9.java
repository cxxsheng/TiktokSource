package X;

import X.AbstractC1632280sT9;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.util.VolatileSizeArrayList;
import java.util.concurrent.CountDownLatch;

/* renamed from: X.0sT9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public abstract class AbstractC1632280sT9<T, U extends AbstractC1632280sT9<T, U>> implements Disposable {
    public Thread d;
    public boolean e;
    public final VolatileSizeArrayList b = new VolatileSizeArrayList();
    public final VolatileSizeArrayList c = new VolatileSizeArrayList();
    public final CountDownLatch a = new CountDownLatch(1);
}
