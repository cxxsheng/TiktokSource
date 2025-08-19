package X;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.squirtle.security.jump.api.JudgeType;
import com.bytedance.squirtle.security.jump.api.ReturnType;
import com.bytedance.squirtle.security.jump.safe.CreditIntentFactory;
import com.bytedance.squirtle.security.jump.ui.UIMessage;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.Map;

/* renamed from: X.0iBJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1236820iBJ implements InterfaceC1236930iBU {
    public UIMessage LIZ;
    public boolean LIZIZ;
    public final C1236410iAe LIZJ = new C1236410iAe(JudgeType.TYPE_SECLINK_CHECK, null, 12);
    public final RunnableC1236850iBM LIZLLL = new Runnable() { // from class: X.0iBM
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            C1236820iBJ c1236820iBJ = this.a;
            if (c1236820iBJ.LIZ == null && !c1236820iBJ.LIZIZ && c1236820iBJ.LJI.get() != null) {
                C1236820iBJ c1236820iBJ2 = this.a;
                UIMessage uIMessage = new UIMessage(c1236820iBJ2.LJII, 2);
                uIMessage.LJFF = c1236820iBJ2.LJFF.LJ;
                c1236820iBJ2.LIZ = uIMessage;
                uIMessage.LIZIZ();
            }
        }
    };
    public final /* synthetic */ C1236810iBI LJ;
    public final /* synthetic */ C1236380iAb LJFF;
    public final /* synthetic */ WeakReference LJI;
    public final /* synthetic */ Context LJII;
    public final /* synthetic */ boolean LJIIIIZZ;
    public final /* synthetic */ C1236200iAJ LJIIIZ;

    public final void LIZLLL() {
        if (this.LIZIZ) {
            return;
        }
        this.LJ.LIZIZ.postDelayed(this.LIZLLL, 200L);
    }

    @Override // X.InterfaceC1236930iBU
    public final void LIZJ() {
        String str;
        int i;
        C1236200iAJ c1236200iAJ;
        if (this.LIZIZ) {
            return;
        }
        QmiHandler.removeCallbacks2(this.LJ.LIZIZ, this.LIZLLL);
        Map<String, Object> map = this.LIZJ.LIZLLL;
        if (map != null) {
            map.put("hit_strategy", 9);
        }
        C1236380iAb c1236380iAb = this.LJFF;
        C1236830iBK c1236830iBK = c1236380iAb.LJII;
        if (c1236830iBK == null || (str = c1236830iBK.LIZ) == null) {
            str = "";
        }
        ReturnType returnType = ReturnType.BLOCK;
        if (c1236830iBK != null) {
            i = c1236830iBK.LIZJ;
            c1236200iAJ = c1236830iBK.LIZLLL;
        } else {
            i = 0;
            c1236200iAJ = null;
        }
        c1236380iAb.LJII = new C1236830iBK(str, returnType, i, c1236200iAJ, 16);
        C1236620iAz.LIZIZ.LIZ(c1236380iAb, true);
        Context context = (Context) this.LJI.get();
        if (context != null) {
            UIMessage uIMessage = new UIMessage(context, 1);
            uIMessage.LIZJ = this.LJII.getString(R.string.__res_0x7f118515);
            uIMessage.LJFF = this.LJFF.LJ;
            uIMessage.LIZIZ();
        }
    }

    @Override // X.InterfaceC1236930iBU
    public final void LIZIZ(int i) {
        String str;
        int i2;
        C1236200iAJ c1236200iAJ;
        if (this.LIZIZ) {
            return;
        }
        QmiHandler.removeCallbacks2(this.LJ.LIZIZ, this.LIZLLL);
        Map<String, Object> map = this.LIZJ.LIZLLL;
        if (map != null) {
            map.put("hit_strategy", Integer.valueOf(i));
        }
        Context context = (Context) this.LJI.get();
        if (context != null) {
            if (!this.LJIIIIZZ) {
                TransmitHandler transmitHandler = CreditIntentFactory.LIZ;
                new CreditIntentFactory.CreditIntent(this.LJFF.LIZIZ).LIZ(context);
                C1236380iAb c1236380iAb = this.LJFF;
                C1236830iBK c1236830iBK = c1236380iAb.LJII;
                if (c1236830iBK == null || (str = c1236830iBK.LIZ) == null) {
                    str = "";
                }
                ReturnType returnType = ReturnType.PASS;
                if (c1236830iBK != null) {
                    i2 = c1236830iBK.LIZJ;
                    c1236200iAJ = c1236830iBK.LIZLLL;
                } else {
                    i2 = 0;
                    c1236200iAJ = null;
                }
                c1236380iAb.LJII = new C1236830iBK(str, returnType, i2, c1236200iAJ, 16);
                C1236620iAz.LIZIZ.LIZ(c1236380iAb, false);
                return;
            }
            this.LJ.LJ(context, this.LJFF);
        }
    }

    @Override // X.InterfaceC1236930iBU
    public final void onError(int i) {
        String str;
        int i2;
        C1236200iAJ c1236200iAJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onError() called with: errCode = ");
        sb.append(i);
        StringBuilderCache.release(sb);
        if (this.LIZIZ) {
            return;
        }
        QmiHandler.removeCallbacks2(this.LJ.LIZIZ, this.LIZLLL);
        Map<String, Object> map = this.LIZJ.LIZLLL;
        if (map != null) {
            map.put("hit_strategy", Integer.valueOf(i));
        }
        Context context = (Context) this.LJI.get();
        if (context != null) {
            if (!this.LJIIIIZZ) {
                TransmitHandler transmitHandler = CreditIntentFactory.LIZ;
                new CreditIntentFactory.CreditIntent(this.LJFF.LIZIZ).LIZ(context);
                C1236380iAb c1236380iAb = this.LJFF;
                C1236830iBK c1236830iBK = c1236380iAb.LJII;
                if (c1236830iBK == null || (str = c1236830iBK.LIZ) == null) {
                    str = "";
                }
                ReturnType returnType = ReturnType.PASS;
                if (c1236830iBK != null) {
                    i2 = c1236830iBK.LIZJ;
                    c1236200iAJ = c1236830iBK.LIZLLL;
                } else {
                    i2 = 0;
                    c1236200iAJ = null;
                }
                c1236380iAb.LJII = new C1236830iBK(str, returnType, i2, c1236200iAJ, 16);
                C1236620iAz.LIZIZ.LIZ(c1236380iAb, false);
                return;
            }
            this.LJ.LJ(context, this.LJFF);
        }
    }

    @Override // X.InterfaceC1236930iBU
    public final void LIZ(long j, boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onFinish() called with: costTime = ");
        sb.append(j);
        sb.append(", isError = ");
        sb.append(z);
        StringBuilderCache.release(sb);
        this.LIZIZ = true;
        QmiHandler.removeCallbacks2(this.LJ.LIZIZ, this.LIZLLL);
        UIMessage uIMessage = this.LIZ;
        if (uIMessage != null) {
            uIMessage.LIZ();
        }
        Map<String, Object> map = this.LIZJ.LIZLLL;
        if (map != null) {
            map.put("cost_time", Long.valueOf(j));
        }
        this.LJIIIZ.LIZJ.add(this.LIZJ);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0iBM] */
    public C1236820iBJ(C1236810iBI c1236810iBI, C1236380iAb c1236380iAb, WeakReference weakReference, Context context, boolean z, C1236200iAJ c1236200iAJ) {
        this.LJ = c1236810iBI;
        this.LJFF = c1236380iAb;
        this.LJI = weakReference;
        this.LJII = context;
        this.LJIIIIZZ = z;
        this.LJIIIZ = c1236200iAJ;
    }
}
