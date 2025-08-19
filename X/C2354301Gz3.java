package X;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.live.alphaplayer.model.DataSource;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Gz3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2354301Gz3 {
    public final LifecycleOwner LIZ;
    public C2354321Gz5 LIZIZ;
    public boolean LIZJ;
    public InterfaceC1606650rno LIZLLL;
    public InterfaceC1640440sgJ LJ;
    public InterfaceC2354451GzI LJFF;
    public final C2354371GzA LJI;
    public final C2354361Gz9 LJII;
    public final C2354351Gz8 LJIIIIZZ;
    public final C2354341Gz7 LJIIIZ;
    public final C2354391GzC LJIIJ;

    /* JADX WARN: Type inference failed for: r0v1, types: [X.1GzA] */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.1Gz9] */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.1Gz8] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.1Gz7] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.1GzC] */
    public C2354301Gz3(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.LIZ = owner;
        this.LJI = new InterfaceC21407118jK() { // from class: X.1GzA
            @Override // X.InterfaceC21407118jK
            public final void LIZ() {
                InterfaceC1606650rno interfaceC1606650rno;
                C2354301Gz3 c2354301Gz3 = this.LIZ;
                if (!c2354301Gz3.LIZJ && (interfaceC1606650rno = c2354301Gz3.LIZLLL) != null) {
                    interfaceC1606650rno.onEnd();
                }
            }

            @Override // X.InterfaceC21407118jK
            public final void LIZLLL() {
                InterfaceC1606650rno interfaceC1606650rno;
                C2354301Gz3 c2354301Gz3 = this.LIZ;
                if (!c2354301Gz3.LIZJ && (interfaceC1606650rno = c2354301Gz3.LIZLLL) != null) {
                    interfaceC1606650rno.onStart();
                }
            }

            @Override // X.InterfaceC21407118jK
            public final void LIZIZ(int i, int i2, DataSource.ScaleType scaleType) {
                View view;
                C2354321Gz5 c2354321Gz5 = this.LIZ.LIZIZ;
                if (c2354321Gz5 != null && (view = c2354321Gz5.getView()) != null) {
                    C2354301Gz3 c2354301Gz3 = this.LIZ;
                    float f = i;
                    float f2 = i2;
                    C2354481GzL.LIZ(view, f, f2, scaleType);
                    C2354481GzL.LIZIZ(view.getMeasuredWidth(), view.getMeasuredHeight(), f, f2, scaleType, c2354301Gz3.LIZLLL);
                }
            }
        };
        this.LJII = new InterfaceC21407118jK() { // from class: X.1Gz9
            @Override // X.InterfaceC21407118jK
            public final void LIZ() {
                InterfaceC1606650rno interfaceC1606650rno;
                C2354301Gz3 c2354301Gz3 = this.LIZ;
                if (c2354301Gz3.LIZJ && (interfaceC1606650rno = c2354301Gz3.LIZLLL) != null) {
                    interfaceC1606650rno.onEnd();
                }
            }

            @Override // X.InterfaceC21407118jK
            public final void LIZLLL() {
                InterfaceC1606650rno interfaceC1606650rno;
                C2354301Gz3 c2354301Gz3 = this.LIZ;
                if (c2354301Gz3.LIZJ && (interfaceC1606650rno = c2354301Gz3.LIZLLL) != null) {
                    interfaceC1606650rno.onStart();
                }
            }

            @Override // X.InterfaceC21407118jK
            public final void LIZIZ(int i, int i2, DataSource.ScaleType scaleType) {
                View view;
                C2354321Gz5 c2354321Gz5 = this.LIZ.LIZIZ;
                if (c2354321Gz5 != null && (view = c2354321Gz5.b.getView()) != null) {
                    C2354301Gz3 c2354301Gz3 = this.LIZ;
                    float f = i;
                    float f2 = i2;
                    C2354481GzL.LIZ(view, f, f2, scaleType);
                    C2354481GzL.LIZIZ(view.getMeasuredWidth(), view.getMeasuredHeight(), f, f2, scaleType, c2354301Gz3.LIZLLL);
                }
            }
        };
        this.LJIIIIZZ = new InterfaceC21406918jI() { // from class: X.1Gz8
            @Override // X.InterfaceC21406918jI
            public final /* synthetic */ void LIZJ(Map map) {
            }

            @Override // X.InterfaceC21406918jI
            public final void LIZIZ(Exception exc, String str) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("create ");
                sb.append(str);
                sb.append(" foreground failure, errorMsg: ");
                C21223317um.LIZIZ("LiveMultiPlayerController", StringBuilderCache.release(sb), exc);
            }

            @Override // X.InterfaceC21406918jI
            public final void LIZ(int i, int i2, String str, String str2, boolean z) {
                InterfaceC2354451GzI interfaceC2354451GzI = this.LIZ.LJFF;
                if (interfaceC2354451GzI != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("foreground error info: ");
                    sb.append(str2);
                    interfaceC2354451GzI.LIZ(i, i2, str, StringBuilderCache.release(sb), z);
                }
            }
        };
        this.LJIIIZ = new InterfaceC21406918jI() { // from class: X.1Gz7
            @Override // X.InterfaceC21406918jI
            public final /* synthetic */ void LIZJ(Map map) {
            }

            @Override // X.InterfaceC21406918jI
            public final void LIZIZ(Exception exc, String str) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("create ");
                sb.append(str);
                sb.append(" background failure, errorMsg: ");
                C21223317um.LIZIZ("LiveMultiPlayerController", StringBuilderCache.release(sb), exc);
            }

            @Override // X.InterfaceC21406918jI
            public final void LIZ(int i, int i2, String str, String str2, boolean z) {
                InterfaceC2354451GzI interfaceC2354451GzI = this.LIZ.LJFF;
                if (interfaceC2354451GzI != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("background error info: ");
                    sb.append(str2);
                    interfaceC2354451GzI.LIZ(i, i2, str, StringBuilderCache.release(sb), z);
                }
            }
        };
        this.LJIIJ = new InterfaceC2335641GNz() { // from class: X.1GzC
            @Override // X.InterfaceC2335641GNz
            public final void onProgress(long j) {
                InterfaceC1640440sgJ interfaceC1640440sgJ = this.a.LJ;
                if (interfaceC1640440sgJ != null) {
                    interfaceC1640440sgJ.onProgress(j);
                }
            }
        };
    }

    public static C658060Pkn LIZ(Context context) {
        if (C1640800sgt.LJFF() == 1 && !C1649330sue.LJIILJJIL()) {
            return new C1FRC();
        }
        if (C1640800sgt.LJFF() == 4) {
            return new C21245417yL(context);
        }
        return new C21246217yT(context);
    }

    public final void LIZIZ(FrameLayout foregroundContainer, FrameLayout backgroundContainer) {
        Intrinsics.checkNotNullParameter(foregroundContainer, "foregroundContainer");
        Intrinsics.checkNotNullParameter(backgroundContainer, "backgroundContainer");
        C2354321Gz5 c2354321Gz5 = this.LIZIZ;
        if (c2354321Gz5 != null) {
            c2354321Gz5.LIZJ(foregroundContainer);
            c2354321Gz5.LJIIJJI(backgroundContainer);
            c2354321Gz5.release();
        }
        this.LIZIZ = null;
    }
}
