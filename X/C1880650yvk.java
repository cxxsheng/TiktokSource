package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ObservableProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.0yvk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1880650yvk {
    public static final /* synthetic */ KProperty<Object>[] LJIILIIL;
    public final C1880610yvg LIZ;
    public InterfaceC679320Qdz LIZIZ;
    public final C1880680yvn LIZJ;
    public final C1880730yvs LIZLLL;
    public final C1880720yvr LJ;
    public final C1880710yvq LJFF;
    public final C1880700yvp LJI;
    public final C1880690yvo LJII;
    public final C1880640yvj LJIIIIZZ;
    public boolean LJIIIZ;
    public boolean LJIIJ;
    public final C1880660yvl LJIIJJI;
    public final C1880670yvm LJIIL;

    public final int LIZLLL() {
        return getValue(this, LJIILIIL[1]).intValue();
    }

    public final int LJ() {
        return getValue(this, LJIILIIL[2]).intValue();
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(C1880650yvk.class, "currentState", "getCurrentState()Lcom/ss/android/ugc/aweme/album/importpipeline/core/MediaProcessState;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        MutablePropertyReference1Impl mutablePropertyReference1Impl2 = new MutablePropertyReference1Impl(C1880650yvk.class, "imageCount", "getImageCount()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl2);
        MutablePropertyReference1Impl mutablePropertyReference1Impl3 = new MutablePropertyReference1Impl(C1880650yvk.class, "videoCount", "getVideoCount()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl3);
        LJIILIIL = new KProperty[]{mutablePropertyReference1Impl, mutablePropertyReference1Impl2, mutablePropertyReference1Impl3};
    }

    public final void LIZIZ() {
        C1880610yvg c1880610yvg = this.LIZ;
        c1880610yvg.LIZLLL = null;
        c1880610yvg.LIZ.clear();
        C1880680yvn c1880680yvn = this.LIZJ;
        C1880640yvj c1880640yvj = this.LJIIIIZZ;
        KProperty<?>[] kPropertyArr = LJIILIIL;
        c1880640yvj.setValue(this, kPropertyArr[0], c1880680yvn);
        setValue(this, kPropertyArr[1], 0);
        setValue(this, kPropertyArr[2], 0);
    }

    public final void LJI() {
        AbstractC1880740yvt abstractC1880740yvt;
        if (this.LJIIIZ) {
            if (LIZLLL() > 1) {
                abstractC1880740yvt = this.LJI;
            } else if (LIZLLL() == 1) {
                abstractC1880740yvt = this.LJ;
            } else {
                abstractC1880740yvt = this.LIZJ;
            }
        } else if (this.LJIIJ) {
            if (LJ() > 1) {
                abstractC1880740yvt = this.LJFF;
            } else if (LJ() == 1) {
                abstractC1880740yvt = this.LIZLLL;
            } else {
                abstractC1880740yvt = this.LIZJ;
            }
        } else {
            abstractC1880740yvt = this.LJII;
        }
        setValue(this, LJIILIIL[0], abstractC1880740yvt);
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.0yvj] */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.0yvl] */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.0yvm] */
    public C1880650yvk(C1880610yvg processContext) {
        Intrinsics.checkNotNullParameter(processContext, "processContext");
        this.LIZ = processContext;
        final C1880680yvn c1880680yvn = C1880680yvn.LIZ;
        this.LIZJ = c1880680yvn;
        this.LIZLLL = C1880730yvs.LIZ;
        this.LJ = C1880720yvr.LIZ;
        this.LJFF = C1880710yvq.LIZ;
        this.LJI = C1880700yvp.LIZ;
        this.LJII = C1880690yvo.LIZ;
        this.LJIIIIZZ = new ObservableProperty<AbstractC1880740yvt>(c1880680yvn) { // from class: X.0yvj
            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, AbstractC1880740yvt abstractC1880740yvt, AbstractC1880740yvt abstractC1880740yvt2) {
                Intrinsics.checkNotNullParameter(property, "property");
                AbstractC1880740yvt abstractC1880740yvt3 = abstractC1880740yvt2;
                AbstractC1880740yvt abstractC1880740yvt4 = abstractC1880740yvt;
                if (!Intrinsics.areEqual(abstractC1880740yvt4, abstractC1880740yvt3)) {
                    C1880610yvg c1880610yvg = this.LIZ;
                    c1880610yvg.getClass();
                    Intrinsics.checkNotNullParameter(abstractC1880740yvt4, "<set-?>");
                    c1880610yvg.LIZIZ = abstractC1880740yvt4;
                    C1880610yvg c1880610yvg2 = this.LIZ;
                    c1880610yvg2.getClass();
                    Intrinsics.checkNotNullParameter(abstractC1880740yvt3, "<set-?>");
                    c1880610yvg2.LIZJ = abstractC1880740yvt3;
                    C1880650yvk c1880650yvk = this;
                    InterfaceC679320Qdz interfaceC679320Qdz = c1880650yvk.LIZIZ;
                    if (interfaceC679320Qdz != null) {
                        interfaceC679320Qdz.LIZ(c1880650yvk.LIZ);
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("exit ");
                    sb.append(abstractC1880740yvt4.getClass().getSimpleName());
                    C1879660yu9.LIZ("MediaProcessState", StringBuilderCache.release(sb));
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("enter ");
                    sb2.append(abstractC1880740yvt3.getClass().getSimpleName());
                    C1879660yu9.LIZ("MediaProcessState", StringBuilderCache.release(sb2));
                }
            }
        };
        final int i = 0;
        this.LJIIJJI = new ObservableProperty<Integer>(i) { // from class: X.0yvl
            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, Integer num, Integer num2) {
                boolean z;
                Intrinsics.checkNotNullParameter(property, "property");
                int iIntValue = num2.intValue();
                num.intValue();
                C1880650yvk c1880650yvk = this;
                boolean z2 = true;
                if (iIntValue > 0 && c1880650yvk.LJ() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                c1880650yvk.LJIIIZ = z;
                C1880650yvk c1880650yvk2 = this;
                if (iIntValue != 0 || c1880650yvk2.LJ() <= 0) {
                    z2 = false;
                }
                c1880650yvk2.LJIIJ = z2;
                C1880650yvk c1880650yvk3 = this;
                c1880650yvk3.LJ();
                c1880650yvk3.getClass();
            }
        };
        this.LJIIL = new ObservableProperty<Integer>(i) { // from class: X.0yvm
            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, Integer num, Integer num2) {
                boolean z;
                Intrinsics.checkNotNullParameter(property, "property");
                int iIntValue = num2.intValue();
                num.intValue();
                C1880650yvk c1880650yvk = this;
                boolean z2 = true;
                if (iIntValue == 0 && c1880650yvk.LIZLLL() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                c1880650yvk.LJIIIZ = z;
                C1880650yvk c1880650yvk2 = this;
                if (iIntValue <= 0 || c1880650yvk2.LIZLLL() != 0) {
                    z2 = false;
                }
                c1880650yvk2.LJIIJ = z2;
                C1880650yvk c1880650yvk3 = this;
                c1880650yvk3.LIZLLL();
                c1880650yvk3.getClass();
            }
        };
    }

    public final void LIZ(C1880570yvc item) {
        Intrinsics.checkNotNullParameter(item, "item");
        C1880610yvg c1880610yvg = this.LIZ;
        c1880610yvg.getClass();
        c1880610yvg.LIZ.add(item);
        c1880610yvg.LIZIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("add ");
        sb.append(item);
        sb.append(", thread ");
        sb.append(ThreadMethodProxy.currentThread().getName());
        C1879660yu9.LIZJ("ProcessContext", StringBuilderCache.release(sb));
        if (C1880310yvC.LIZIZ(item)) {
            setValue(this, LJIILIIL[2], Integer.valueOf(LJ() + 1));
        }
        if (C1880310yvC.LIZ(item)) {
            setValue(this, LJIILIIL[1], Integer.valueOf(LIZLLL() + 1));
        }
        LJI();
    }

    public final void LIZJ(C1880570yvc item) {
        Intrinsics.checkNotNullParameter(item, "item");
        C1880610yvg c1880610yvg = this.LIZ;
        c1880610yvg.getClass();
        c1880610yvg.LIZ.remove(item);
        c1880610yvg.LIZIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("remove ");
        sb.append(item);
        sb.append(", thread ");
        sb.append(ThreadMethodProxy.currentThread().getName());
        C1879660yu9.LIZJ("ProcessContext", StringBuilderCache.release(sb));
        if (C1880310yvC.LIZIZ(item)) {
            setValue(this, LJIILIIL[2], Integer.valueOf(LJ() - 1));
        }
        if (C1880310yvC.LIZ(item)) {
            setValue(this, LJIILIIL[1], Integer.valueOf(LIZLLL() - 1));
        }
        LJI();
    }

    public final void LJFF(int i, int i2) {
        boolean z;
        C1880610yvg c1880610yvg = this.LIZ;
        c1880610yvg.getClass();
        boolean z2 = true;
        if (i >= 0 && i < c1880610yvg.LIZ.size()) {
            z = true;
        } else {
            z = false;
        }
        if (i2 < 0 || i2 >= c1880610yvg.LIZ.size()) {
            z2 = false;
        }
        if (z && z2) {
            C1880570yvc c1880570yvcRemove = c1880610yvg.LIZ.remove(i);
            Intrinsics.checkNotNullExpressionValue(c1880570yvcRemove, "removeAt(...)");
            c1880610yvg.LIZ.add(i2, c1880570yvcRemove);
            c1880610yvg.LIZIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("swap from ");
            sb.append(i);
            sb.append(" to ");
            sb.append(i2);
            sb.append(", thread ");
            sb.append(ThreadMethodProxy.currentThread().getName());
            C1879660yu9.LIZ("ProcessContext", StringBuilderCache.release(sb));
        }
    }
}
