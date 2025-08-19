package X;

import Y.ARunnableS95S0300000_46;
import android.os.Looper;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.Executor;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AFJ, reason: invalid class name */
/* loaded from: classes42.dex */
public class C1AFJ<Data> {
    public static final /* synthetic */ int LJ = 0;
    public final boolean LIZ;
    public volatile Data LIZIZ;
    public final ArrayList<C1AFQ<Data>> LIZJ;
    public C1AFF LIZLLL;

    public Data LIZ() {
        return this.LIZIZ;
    }

    public C1AFJ() {
        this(false);
    }

    public C1AFJ(boolean z) {
        this.LIZ = z;
        this.LIZJ = new ArrayList<>();
    }

    public final C1AFK LIZIZ(final Function1 filter) {
        Intrinsics.checkNotNullParameter(filter, "filter");
        return new C1AFJ<Data>(this, filter) { // from class: X.1AFK
            public final C1AFJ<Data> LJFF;
            public final Function1<Data, Boolean> LJI;

            @Override // X.C1AFJ
            public final Data LIZ() {
                Data dataLIZ = this.LJFF.LIZ();
                if (!this.LJI.invoke(dataLIZ).booleanValue()) {
                    return null;
                }
                return dataLIZ;
            }

            @Override // X.C1AFJ
            public final void LJI(C1AFQ<Data> observer) {
                Intrinsics.checkNotNullParameter(observer, "observer");
                this.LJFF.LJI(new C1AFN(observer, this.LJI));
                super.LJI(observer);
            }

            @Override // X.C1AFJ
            public final void LJII(C1AFQ<Data> observer) {
                C1AFQ<Data> next;
                Intrinsics.checkNotNullParameter(observer, "observer");
                synchronized (this.LJFF.LIZJ) {
                    Iterator<C1AFQ<Data>> it = this.LJFF.LIZJ.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            C1AFQ<Data> c1afq = next;
                            if ((c1afq instanceof C1AFN) && Intrinsics.areEqual(((C1AFN) c1afq).LIZ, observer)) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                }
                C1AFJ<Data> c1afj = this.LJFF;
                C1AFQ<Data> c1afq2 = next;
                if (c1afq2 == null) {
                    return;
                }
                c1afj.LJII(c1afq2);
                super.LJII(observer);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(false);
                Intrinsics.checkNotNullParameter(this, "source");
                Intrinsics.checkNotNullParameter(filter, "filter");
                this.LJFF = this;
                this.LJI = filter;
            }
        };
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.1AFM] */
    public final C1AFM LIZJ(final Function1 mapper) {
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        return new C1AFJ<NewData>(this, mapper) { // from class: X.1AFM
            public final C1AFJ<Data> LJFF;
            public final Function1<Data, NewData> LJI;

            @Override // X.C1AFJ
            public final NewData LIZ() {
                return (NewData) this.LJI.invoke(this.LJFF.LIZ());
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.C1AFJ
            public final void LJI(C1AFQ<NewData> observer) {
                Intrinsics.checkNotNullParameter(observer, "observer");
                this.LJFF.LJI(new C1AFO(observer, this.LJI));
                super.LJI(observer);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.C1AFJ
            public final void LJII(C1AFQ<NewData> observer) {
                C1AFQ<Data> next;
                Intrinsics.checkNotNullParameter(observer, "observer");
                synchronized (this.LJFF.LIZJ) {
                    Iterator<C1AFQ<Data>> it = this.LJFF.LIZJ.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            C1AFQ<Data> c1afq = next;
                            if ((c1afq instanceof C1AFO) && Intrinsics.areEqual(((C1AFO) c1afq).LIZ, observer)) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                }
                C1AFJ<Data> c1afj = this.LJFF;
                C1AFQ<Data> c1afq2 = next;
                if (c1afq2 == null) {
                    return;
                }
                c1afj.LJII(c1afq2);
                super.LJII(observer);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(false);
                Intrinsics.checkNotNullParameter(this, "source");
                Intrinsics.checkNotNullParameter(mapper, "mapper");
                this.LJFF = this;
                this.LJI = mapper;
            }
        };
    }

    public final C1AFL LIZLLL(final Executor executor) {
        Intrinsics.checkNotNullParameter(executor, "executor");
        return new C1AFJ<Data>(this, executor) { // from class: X.1AFL
            public final C1AFJ<Data> LJFF;
            public final Executor LJI;

            @Override // X.C1AFJ
            public final Data LIZ() {
                return this.LJFF.LIZ();
            }

            @Override // X.C1AFJ
            public final void LJI(C1AFQ<Data> observer) {
                Intrinsics.checkNotNullParameter(observer, "observer");
                this.LJFF.LJI(new C1AFP(observer, this.LJI));
                super.LJI(observer);
            }

            @Override // X.C1AFJ
            public final void LJII(C1AFQ<Data> observer) {
                C1AFQ<Data> next;
                Intrinsics.checkNotNullParameter(observer, "observer");
                synchronized (this.LJFF.LIZJ) {
                    Iterator<C1AFQ<Data>> it = this.LJFF.LIZJ.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            C1AFQ<Data> c1afq = next;
                            if ((c1afq instanceof C1AFP) && Intrinsics.areEqual(((C1AFP) c1afq).LIZ, observer)) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                }
                C1AFJ<Data> c1afj = this.LJFF;
                C1AFQ<Data> c1afq2 = next;
                if (c1afq2 == null) {
                    return;
                }
                c1afj.LJII(c1afq2);
                super.LJII(observer);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(false);
                Intrinsics.checkNotNullParameter(this, "source");
                Intrinsics.checkNotNullParameter(executor, "executor");
                this.LJFF = this;
                this.LJI = executor;
            }
        };
    }

    public void LJII(C1AFQ<Data> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        synchronized (this.LIZJ) {
            int iIndexOf = this.LIZJ.indexOf(observer);
            if (iIndexOf != -1) {
                this.LIZJ.remove(iIndexOf);
            }
        }
    }

    public final void LJ(Data data) {
        if (this.LIZ && Intrinsics.areEqual(data, this.LIZIZ)) {
            return;
        }
        this.LIZIZ = data;
        Iterator it = CollectionsKt___CollectionsKt.toMutableList((Collection) this.LIZJ).iterator();
        while (it.hasNext()) {
            ((C1AFQ) it.next()).update(data);
        }
        C1AFF c1aff = this.LIZLLL;
        if (c1aff != null) {
            c1aff.update(data);
        }
    }

    public void LJI(C1AFQ<Data> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        synchronized (this.LIZJ) {
            if (!this.LIZJ.contains(observer)) {
                this.LIZJ.add(observer);
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Observer ");
                sb.append(observer);
                sb.append(" is already registered.");
                String strRelease = StringBuilderCache.release(sb);
                strRelease.toString();
                throw new IllegalStateException(strRelease);
            }
        }
    }

    public final void LJFF(LifecycleOwner lifecycleOwner, C1AFQ<Data> observer) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (lifecycleOwner.getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED) {
            return;
        }
        if (!Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            C1AE2.LIZIZ.execute(new ARunnableS95S0300000_46(lifecycleOwner, this, observer, 2));
        } else {
            LJI(observer);
            lifecycleOwner.getLifecycle().addObserver(new C1AEI(lifecycleOwner, this, observer));
        }
    }
}
