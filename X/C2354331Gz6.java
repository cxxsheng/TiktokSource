package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.livesdkapi.depend.live.gift.IPlayerLoopListener;
import com.ss.android.ugc.aweme.live.alphaplayer.listener.ILoopListener;
import com.ss.android.ugc.aweme.live.alphaplayer.model.MaskSrc;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Gz6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2354331Gz6 implements InterfaceC1605650rmC {
    public static Boolean LJIIL;
    public Context LIZ;
    public LifecycleOwner LIZIZ;
    public InterfaceC1606650rno LIZJ;
    public C2354571GzU LIZLLL;
    public IPlayerLoopListener LJ;
    public InterfaceC2354451GzI LJFF;
    public C658060Pkn LJII;
    public final Object LJI = new Object();
    public boolean LJIIIIZZ = true;
    public final C2354471GzK LJIIIZ = new InterfaceC21407118jK() { // from class: X.1GzK
        @Override // X.InterfaceC21407118jK
        public final void LIZ() {
            InterfaceC1606650rno interfaceC1606650rno = this.LIZ.LIZJ;
            if (interfaceC1606650rno != null) {
                interfaceC1606650rno.onEnd();
            }
        }

        @Override // X.InterfaceC21407118jK
        public final void LIZLLL() {
            InterfaceC1606650rno interfaceC1606650rno = this.LIZ.LIZJ;
            if (interfaceC1606650rno != null) {
                interfaceC1606650rno.onStart();
            }
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code restructure failed: missing block: B:75:0x0112, code lost:
        
            if (r10 > r9) goto L91;
         */
        /* JADX WARN: Code restructure failed: missing block: B:78:0x0117, code lost:
        
            if (r10 > r9) goto L60;
         */
        /* JADX WARN: Code restructure failed: missing block: B:90:0x0136, code lost:
        
            if (r10 > r9) goto L91;
         */
        /* JADX WARN: Removed duplicated region for block: B:60:0x00e7  */
        @Override // X.InterfaceC21407118jK
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void LIZIZ(int r12, int r13, com.ss.android.ugc.aweme.live.alphaplayer.model.DataSource.ScaleType r14) {
            /*
                Method dump skipped, instructions count: 446
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: X.C2354471GzK.LIZIZ(int, int, com.ss.android.ugc.aweme.live.alphaplayer.model.DataSource$ScaleType):void");
        }
    };
    public final C2354381GzB LJIIJ = new InterfaceC21406918jI() { // from class: X.1GzB
        @Override // X.InterfaceC21406918jI
        public final /* synthetic */ void LIZJ(Map map) {
        }

        @Override // X.InterfaceC21406918jI
        public final void LIZIZ(Exception exc, String str) {
            C21223317um.LIZIZ("LiveTextureViewPlayerController", "", exc);
        }

        @Override // X.InterfaceC21406918jI
        public final void LIZ(int i, int i2, String str, String str2, boolean z) {
            C2354331Gz6 c2354331Gz6 = this.LIZ;
            synchronized (c2354331Gz6.LJI) {
                InterfaceC2354451GzI interfaceC2354451GzI = c2354331Gz6.LJFF;
                if (interfaceC2354451GzI != null) {
                    interfaceC2354451GzI.LIZ(i, i2, str, str2, z);
                }
            }
        }
    };
    public final C2354411GzE LJIIJJI = new ILoopListener() { // from class: X.1GzE
        @Override // com.ss.android.ugc.aweme.live.alphaplayer.listener.ILoopListener
        public final boolean needContinueLoop() {
            IPlayerLoopListener iPlayerLoopListener = this.LIZ.LJ;
            if (iPlayerLoopListener != null) {
                return iPlayerLoopListener.needContinueLoop();
            }
            return true;
        }
    };

    public final View LIZJ() {
        C2354571GzU c2354571GzU = this.LIZLLL;
        if (c2354571GzU != null) {
            return c2354571GzU.getView();
        }
        return null;
    }

    public final void LIZLLL() {
        C2354571GzU c2354571GzU = this.LIZLLL;
        if (c2354571GzU != null) {
            c2354571GzU.release();
        }
        this.LJII = null;
        this.LIZIZ = null;
        this.LIZ = null;
    }

    public final void LIZ(ViewGroup container) {
        Intrinsics.checkNotNullParameter(container, "container");
        C2354571GzU c2354571GzU = this.LIZLLL;
        if (c2354571GzU != null) {
            c2354571GzU.LIZ(container);
        }
    }

    public final void LIZIZ(ViewGroup container) {
        Intrinsics.checkNotNullParameter(container, "container");
        C2354571GzU c2354571GzU = this.LIZLLL;
        if (c2354571GzU != null) {
            c2354571GzU.LIZJ(container);
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.1GzK] */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.1GzB] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.1GzE] */
    public C2354331Gz6(Context context) {
        this.LIZ = context;
    }

    public final void LJ(C1GEZ maskSrc) {
        Intrinsics.checkNotNullParameter(maskSrc, "maskSrc");
        C2354571GzU c2354571GzU = this.LIZLLL;
        if (c2354571GzU != null) {
            MaskSrc maskSrc2 = new MaskSrc();
            maskSrc2.setName(maskSrc.LIZ);
            maskSrc2.setType(maskSrc.LIZIZ);
            maskSrc2.setWidth(maskSrc.LIZJ);
            maskSrc2.setHeight(maskSrc.LIZLLL);
            maskSrc2.setText(maskSrc.LJ);
            maskSrc2.setTextColor(maskSrc.LJFF);
            maskSrc2.setTextSize(maskSrc.LJI);
            maskSrc2.setBold(maskSrc.LJII);
            maskSrc2.setBitmap(maskSrc.LJIIIIZZ);
            maskSrc2.setUseBitmapSize(maskSrc.LJIIIZ);
            c2354571GzU.LJIIIZ(maskSrc2);
        }
    }
}
