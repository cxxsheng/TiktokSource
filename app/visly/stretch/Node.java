package app.visly.stretch;

import X.C20978083p;
import X.C2296541Eo5;
import X.C2296551Eo6;
import X.C2296561Eo7;
import X.C2296571Eo8;
import X.InterfaceC2296591EoA;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public class Node {
    public static final C2296571Eo8 Companion = new Object() { // from class: X.1Eo8
    };
    public List<Node> children;
    public final String id;
    public final String idPath;
    public InterfaceC2296591EoA measure;
    public long rustptr;
    public Style style;

    private final native void nAddChild(long j, long j2, long j3);

    private final native float[] nComputeLayout(long j, long j2, float f, float f2);

    private final native long nConstruct(long j, long j2, long[] jArr);

    private final native long nConstructLeaf(long j, long j2, MeasureFuncImpl measureFuncImpl);

    private final native void nFree(long j, long j2);

    private final native boolean nIsDirty(long j, long j2);

    private final native void nMarkDirty(long j, long j2);

    private final native long nRemoveChild(long j, long j2, long j3);

    private final native long nRemoveChildAtIndex(long j, long j2, int i);

    private final native long nReplaceChildAtIndex(long j, long j2, int i, long j3);

    private final native void nSetChildren(long j, long j2, long[] jArr);

    private final native void nSetMeasure(long j, long j2, MeasureFuncImpl measureFuncImpl);

    private final native boolean nSetStyle(long j, long j2, long j3);

    public final List<Node> getChildren() {
        return this.children;
    }

    public final String getId() {
        return this.id;
    }

    public final String getIdPath() {
        return this.idPath;
    }

    public final Style getStyle() {
        return this.style;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.1Eo8] */
    static {
        Stretch.Companion.getClass();
        C2296561Eo7.LIZ();
    }

    public final void markDirty() {
        synchronized (Stretch.class) {
            if (this.rustptr != -1) {
                Stretch.Companion.getClass();
                nMarkDirty(Stretch.ptr, this.rustptr);
            }
        }
    }

    public final void markDirtyAll() {
        markDirty();
        Iterator<T> it = this.children.iterator();
        while (it.hasNext()) {
            ((Node) it.next()).markDirtyAll();
        }
    }

    public final void free() {
        synchronized (Stretch.class) {
            this.style.free();
            if (this.rustptr != -1) {
                Stretch.Companion.getClass();
                nFree(Stretch.ptr, this.rustptr);
                this.rustptr = -1L;
            }
        }
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Node(id='");
        sb.append(this.id);
        sb.append("', style=");
        sb.append(this.style);
        sb.append(", children=");
        sb.append(this.children);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void addChild(Node child) {
        Intrinsics.checkNotNullParameter(child, "child");
        synchronized (Stretch.class) {
            if (this.rustptr != -1 && child.rustptr != -1) {
                Stretch.Companion.getClass();
                nAddChild(Stretch.ptr, this.rustptr, child.rustptr);
                this.children.add(child);
            }
        }
    }

    public final void setStyle(Style style) {
        Intrinsics.checkNotNullParameter(style, "style");
        synchronized (Stretch.class) {
            if (this.rustptr != -1 && style.getRustptr() != -1) {
                Stretch.Companion.getClass();
                nSetStyle(Stretch.ptr, this.rustptr, style.getRustptr());
                this.style = style;
            }
        }
    }

    public final C2296541Eo5 computeLayout(C2296551Eo6<Float> size) {
        float fFloatValue;
        float fFloatValue2;
        C2296541Eo5 c2296541Eo5;
        Intrinsics.checkNotNullParameter(size, "size");
        synchronized (Stretch.class) {
            if (this.rustptr != -1) {
                Stretch.Companion.getClass();
                long j = Stretch.ptr;
                long j2 = this.rustptr;
                Float f = size.LIZ;
                if (f != null) {
                    fFloatValue = f.floatValue() - 0.01f;
                } else {
                    fFloatValue = Float.NaN;
                }
                Float f2 = size.LIZIZ;
                if (f2 != null) {
                    fFloatValue2 = f2.floatValue() - 0.01f;
                } else {
                    fFloatValue2 = Float.NaN;
                }
                c2296541Eo5 = (C2296541Eo5) C20978083p.LIZ(0, nComputeLayout(j, j2, fFloatValue, fFloatValue2)).getSecond();
            } else {
                throw new IllegalArgumentException("rustptr is null");
            }
        }
        return c2296541Eo5;
    }

    public Node(String id, String idPath, Style style) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(idPath, "idPath");
        Intrinsics.checkNotNullParameter(style, "style");
        synchronized (Stretch.class) {
            ArrayList arrayList = new ArrayList();
            this.id = id;
            this.idPath = idPath;
            Stretch.Companion.getClass();
            long j = Stretch.ptr;
            long rustptr = style.getRustptr();
            int size = arrayList.size();
            long[] jArr = new long[size];
            for (int i = 0; i < size; i++) {
                jArr[i] = ((Node) arrayList.get(i)).rustptr;
            }
            this.rustptr = nConstruct(j, rustptr, jArr);
            this.style = style;
            this.children = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
        }
    }

    public Node(String id, String idPath, Style style, List<? extends Node> children) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(idPath, "idPath");
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(children, "children");
        synchronized (Stretch.class) {
            this.id = id;
            this.idPath = idPath;
            Stretch.Companion.getClass();
            long j = Stretch.ptr;
            long rustptr = style.getRustptr();
            int size = children.size();
            long[] jArr = new long[size];
            for (int i = 0; i < size; i++) {
                jArr[i] = children.get(i).rustptr;
            }
            this.rustptr = nConstruct(j, rustptr, jArr);
            this.style = style;
            this.children = CollectionsKt___CollectionsKt.toMutableList((Collection) children);
        }
    }

    public Node(String id, String idPath, Style style, InterfaceC2296591EoA measure) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(idPath, "idPath");
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(measure, "measure");
        synchronized (Stretch.class) {
            this.id = id;
            this.idPath = idPath;
            Stretch.Companion.getClass();
            this.rustptr = nConstructLeaf(Stretch.ptr, style.getRustptr(), new MeasureFuncImpl(new WeakReference(measure)));
            this.style = style;
            this.children = new ArrayList();
        }
    }
}
