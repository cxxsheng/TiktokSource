package X;

import android.graphics.Matrix;
import android.graphics.Shader;
import androidx.compose.ui.text.AndroidParagraph;
import androidx.compose.ui.text.MultiParagraphIntrinsics;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0FHg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C391690FHg {
    public final MultiParagraphIntrinsics LIZ;
    public final int LIZIZ;
    public final boolean LIZJ;
    public final float LIZLLL;
    public final float LJ;
    public final int LJFF;
    public final List<C370530EXw> LJI;
    public final List<C391720FHj> LJII;

    public final void LIZJ(int i) {
        if (i >= 0 && i < this.LIZ.LIZ.a.length()) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("offset(");
        sb.append(i);
        sb.append(") is out of bounds [0, ");
        sb.append(this.LIZ.LIZ.length());
        sb.append(')');
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalArgumentException(strRelease);
    }

    public final void LIZLLL(int i) {
        if (i >= 0 && i <= this.LIZ.LIZ.a.length()) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("offset(");
        sb.append(i);
        sb.append(") is out of bounds [0, ");
        sb.append(this.LIZ.LIZ.length());
        sb.append(']');
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalArgumentException(strRelease);
    }

    public final void LJ(int i) {
        if (i >= 0 && i < this.LJFF) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("lineIndex(");
        sb.append(i);
        sb.append(") is out of bounds [0, ");
        sb.append(this.LJFF);
        sb.append(')');
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalArgumentException(strRelease);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.util.List] */
    public C391690FHg(MultiParagraphIntrinsics multiParagraphIntrinsics, long j, int i, boolean z) {
        boolean z2;
        C370530EXw c370530EXwLIZLLL;
        int iLJI;
        this.LIZ = multiParagraphIntrinsics;
        this.LIZIZ = i;
        int i2 = 0;
        if (C0F43.LJIIIZ(j) == 0 && C0F43.LJIIIIZZ(j) == 0) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = (ArrayList) multiParagraphIntrinsics.LJ;
            int size = arrayList2.size();
            int i3 = 0;
            int i4 = 0;
            float f = 0.0f;
            while (i3 < size) {
                C391740FHl c391740FHl = (C391740FHl) arrayList2.get(i3);
                InterfaceC391670FHe interfaceC391670FHe = c391740FHl.LIZ;
                int iLJII = C0F43.LJII(j);
                if (C0F43.LIZJ(j)) {
                    iLJI = RangesKt___RangesKt.coerceAtLeast(C0F43.LJI(j) - ((int) Math.ceil(f)), i2);
                } else {
                    iLJI = C0F43.LJI(j);
                }
                long jLIZ = C0F42.LIZ(i2, iLJII, i2, iLJI);
                int i5 = this.LIZIZ - i4;
                Intrinsics.checkNotNull(interfaceC391670FHe, "null cannot be cast to non-null type androidx.compose.ui.text.platform.AndroidParagraphIntrinsics");
                AndroidParagraph androidParagraph = new AndroidParagraph((C0FIU) interfaceC391670FHe, i5, z, jLIZ);
                float height = androidParagraph.getHeight() + f;
                int i6 = i4 + androidParagraph.LIZLLL.LJ;
                arrayList.add(new C391720FHj(androidParagraph, c391740FHl.LIZIZ, c391740FHl.LIZJ, i4, i6, f, height));
                if (androidParagraph.LIZLLL.LIZJ || (i6 == this.LIZIZ && i3 != CollectionsKt__CollectionsKt.getLastIndex(this.LIZ.LJ))) {
                    i4 = i6;
                    f = height;
                    z2 = true;
                    break;
                } else {
                    i3++;
                    i4 = i6;
                    f = height;
                    i2 = 0;
                }
            }
            z2 = false;
            this.LJ = f;
            this.LJFF = i4;
            this.LIZJ = z2;
            this.LJII = arrayList;
            this.LIZLLL = C0F43.LJII(j);
            ArrayList arrayList3 = new ArrayList(arrayList.size());
            int size2 = arrayList.size();
            for (int i7 = 0; i7 < size2; i7++) {
                C391720FHj c391720FHj = (C391720FHj) arrayList.get(i7);
                List<C370530EXw> listLJIIJJI = c391720FHj.LIZ.LJIIJJI();
                ArrayList arrayList4 = new ArrayList(listLJIIJJI.size());
                int size3 = listLJIIJJI.size();
                for (int i8 = 0; i8 < size3; i8++) {
                    C370530EXw c370530EXw = listLJIIJJI.get(i8);
                    if (c370530EXw != null) {
                        c370530EXwLIZLLL = c370530EXw.LIZLLL(C0EX3.LIZ(0.0f, c391720FHj.LJFF));
                    } else {
                        c370530EXwLIZLLL = null;
                    }
                    arrayList4.add(c370530EXwLIZLLL);
                }
                CollectionsKt__MutableCollectionsKt.addAll(arrayList3, arrayList4);
            }
            int size4 = arrayList3.size();
            ArrayList arrayListPlus = arrayList3;
            if (size4 < this.LIZ.LIZIZ.size()) {
                int size5 = this.LIZ.LIZIZ.size() - arrayList3.size();
                ArrayList arrayList5 = new ArrayList(size5);
                for (int i9 = 0; i9 < size5; i9++) {
                    arrayList5.add(null);
                }
                arrayListPlus = CollectionsKt___CollectionsKt.plus((Collection) arrayList3, (Iterable) arrayList5);
            }
            this.LJI = arrayListPlus;
            return;
        }
        "Setting Constraints.minWidth and Constraints.minHeight is not supported, these should be the default zero values instead.".toString();
        throw new IllegalArgumentException("Setting Constraints.minWidth and Constraints.minHeight is not supported, these should be the default zero values instead.");
    }

    public final void LIZ(InterfaceC372460EcD interfaceC372460EcD, long j, C0FD6 c0fd6, C0FIX c0fix, AbstractC390430FCk abstractC390430FCk, int i) {
        interfaceC372460EcD.save();
        ArrayList arrayList = (ArrayList) this.LJII;
        int size = arrayList.size();
        for (int i2 = 0; i2 < size; i2++) {
            C391720FHj c391720FHj = (C391720FHj) arrayList.get(i2);
            c391720FHj.LIZ.LJII(interfaceC372460EcD, j, c0fd6, c0fix, abstractC390430FCk, i);
            interfaceC372460EcD.LJII(0.0f, c391720FHj.LIZ.getHeight());
        }
        interfaceC372460EcD.restore();
    }

    public final void LIZIZ(InterfaceC372460EcD interfaceC372460EcD, C0F22 c0f22, float f, C0FD6 c0fd6, C0FIX c0fix, AbstractC390430FCk abstractC390430FCk, int i) {
        InterfaceC372460EcD interfaceC372460EcD2 = interfaceC372460EcD;
        interfaceC372460EcD2.save();
        int i2 = i;
        AbstractC390430FCk abstractC390430FCk2 = abstractC390430FCk;
        C0FIX c0fix2 = c0fix;
        C0FD6 c0fd62 = c0fd6;
        float f2 = f;
        if (((ArrayList) this.LJII).size() <= 1 || (c0f22 instanceof C0F4U)) {
            C391730FHk.LIZ(this, interfaceC372460EcD2, c0f22, f2, c0fd62, c0fix2, abstractC390430FCk2, i2);
        } else if (c0f22 instanceof C0F4T) {
            ArrayList arrayList = (ArrayList) this.LJII;
            int size = arrayList.size();
            float fMax = 0.0f;
            float height = 0.0f;
            for (int i3 = 0; i3 < size; i3++) {
                C391720FHj c391720FHj = (C391720FHj) arrayList.get(i3);
                height += c391720FHj.LIZ.getHeight();
                fMax = Math.max(fMax, c391720FHj.LIZ.getWidth());
            }
            Shader shaderLIZIZ = ((C0F4T) c0f22).LIZIZ(C386410Eyi.LIZ(fMax, height));
            Matrix matrix = new Matrix();
            shaderLIZIZ.getLocalMatrix(matrix);
            ArrayList arrayList2 = (ArrayList) this.LJII;
            int size2 = arrayList2.size();
            for (int i4 = 0; i4 < size2; i4++) {
                C391720FHj c391720FHj2 = (C391720FHj) arrayList2.get(i4);
                interfaceC372460EcD2 = interfaceC372460EcD2;
                f2 = f2;
                c0fd62 = c0fd62;
                c0fix2 = c0fix2;
                abstractC390430FCk2 = abstractC390430FCk2;
                i2 = i2;
                c391720FHj2.LIZ.LJ(interfaceC372460EcD2, new C0FEG(shaderLIZIZ), f2, c0fd62, c0fix2, abstractC390430FCk2, i2);
                interfaceC372460EcD2.LJII(0.0f, c391720FHj2.LIZ.getHeight());
                matrix.setTranslate(0.0f, -c391720FHj2.LIZ.getHeight());
                shaderLIZIZ.setLocalMatrix(matrix);
            }
        }
        interfaceC372460EcD2.restore();
    }
}
