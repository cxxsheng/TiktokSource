package X;

import Y.AConsumerS137S0100000_50;
import Y.ARunnableS386S0100000_50;
import android.content.Context;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.common.util.NetworkUtils;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.1Fl4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2320151Fl4 implements InterfaceC2320041Fkt, InterfaceC1301220jrB {
    public final Context LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final List<String> LJ;
    public final boolean LJFF;
    public final C1281390jLC LJI;
    public final InterfaceC789150Uqk LJIIIIZZ;
    public final InterfaceC1301440jrX LJIIIZ;
    public boolean LJIIJ;
    public int LJIIJJI;
    public int LJIIL;
    public Disposable LJIILJJIL;
    public final Map<String, C2320001Fkp> LJII = new HashMap();
    public long LJIILIIL = -1;

    @Override // X.InterfaceC1301220jrB
    public final void onCancel() {
        this.LJIIL = -10;
    }

    @Override // X.InterfaceC1301220jrB
    public final void onDismiss() {
        int i;
        long jCurrentTimeMillis;
        int i2 = this.LJIIJJI;
        if (i2 == 0) {
            i = 2;
        } else if (i2 == 1) {
            i = 3;
        } else {
            i = 1;
        }
        if (this.LJIILIIL > 0) {
            jCurrentTimeMillis = System.currentTimeMillis() - this.LJIILIIL;
        } else {
            jCurrentTimeMillis = -1;
        }
        C1281380jLB.LIZ(this.LIZIZ, this.LJI, i, jCurrentTimeMillis);
        LIZIZ();
    }

    @Override // X.InterfaceC1301220jrB
    public final void onShow() {
        this.LJIILIIL = System.currentTimeMillis();
        this.LJIILJJIL = AppMonitor.INSTANCE.getAppEnterBackgroundOb().subscribe(new AConsumerS137S0100000_50(this, 40));
        C1281380jLB.LIZ(this.LIZIZ, this.LJI, 0, -1L);
    }

    public final void LIZIZ() {
        ((CopyOnWriteArrayList) C2320021Fkr.LIZ().LIZIZ).remove(this);
        boolean z = true;
        if (this.LJIIJJI == 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onSuccess, packageName = ");
            sb.append(this.LIZIZ);
            sb.append(", isSilent = ");
            sb.append(this.LIZLLL);
            C2319721FkN.LJI(StringBuilderCache.release(sb), true);
            InterfaceC789150Uqk interfaceC789150Uqk = this.LJIIIIZZ;
            if (interfaceC789150Uqk != null) {
                interfaceC789150Uqk.onSuccessInMainThread(this.LIZIZ, this.LIZLLL);
            }
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onFailed, packageName = ");
            sb2.append(this.LIZIZ);
            sb2.append(", isSilent = ");
            sb2.append(this.LIZLLL);
            sb2.append(", errorCode = ");
            sb2.append(this.LJIIL);
            C2319721FkN.LJI(StringBuilderCache.release(sb2), true);
            InterfaceC789150Uqk interfaceC789150Uqk2 = this.LJIIIIZZ;
            if (interfaceC789150Uqk2 != null) {
                interfaceC789150Uqk2.onFailedInMainThread(this.LIZIZ, this.LIZLLL, this.LJIIL);
            }
        }
        C1281390jLC c1281390jLC = this.LJI;
        if (this.LJIIJJI != 0) {
            z = false;
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        if (c1281390jLC != null) {
            C2319721FkN.LJIIJJI(c1281390jLC.LJ, c1281390jLC, 21, boolValueOf);
        }
        Disposable disposable = this.LJIILJJIL;
        if (disposable != null) {
            disposable.dispose();
        }
        if (this.LIZJ) {
            C1301240jrD c1301240jrDLIZ = C1301230jrC.LIZ();
            c1301240jrDLIZ.getClass();
            ((CopyOnWriteArrayList) c1301240jrDLIZ.LIZIZ).remove(this);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:104:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00f8, code lost:
    
        r9 = java.lang.Math.max(0, java.lang.Math.min((int) java.lang.Math.ceil(((r7 * 100.0f) / r15.LJ.size()) * 1.0f), 100));
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0119, code lost:
    
        if (r4 == 0) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x011b, code lost:
    
        r9 = java.lang.Math.min(r9 + java.lang.Math.max(0, java.lang.Math.min((int) java.lang.Math.ceil(((r8 * 100.0f) / r4) * java.lang.Math.min((((java.util.HashMap) r15.LJII).size() - r7) / r15.LJ.size(), 1.0f)), 100)), 100);
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x014b, code lost:
    
        r1 = com.bytedance.memoryx.StringBuilderCache.get();
        r1.append("handleMorpheusStateMap: 进度=");
        r1.append(r9);
        r1.append(", needInstallSetStr=");
        r1.append((java.lang.Object) r6);
        X.C2319721FkN.LJI(com.bytedance.memoryx.StringBuilderCache.release(r1), true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0166, code lost:
    
        if (r15.LIZJ == false) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0168, code lost:
    
        r0 = X.C1301230jrC.LIZ().LIZ;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x016e, code lost:
    
        if (r0 == null) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0170, code lost:
    
        r0.setProgress(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0173, code lost:
    
        r0 = r15.LJIIIZ;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0175, code lost:
    
        if (r0 == null) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0177, code lost:
    
        r0.onDownloadProgressUpdate(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x017a, code lost:
    
        return;
     */
    @Override // X.InterfaceC2320041Fkt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(X.C2320001Fkp r16) {
        /*
            Method dump skipped, instructions count: 506
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2320151Fl4.LIZ(X.1Fkp):void");
    }

    public C2320151Fl4(Context context, String str, List<String> list, boolean z, boolean z2, boolean z3, C1281390jLC c1281390jLC, InterfaceC789150Uqk interfaceC789150Uqk, InterfaceC1301440jrX interfaceC1301440jrX) {
        ArrayList arrayList;
        this.LJIIJ = false;
        this.LJIIJJI = -1;
        this.LJIIL = 0;
        this.LIZ = context;
        this.LIZIZ = str;
        this.LJ = list;
        this.LIZJ = z;
        this.LIZLLL = z2;
        this.LJFF = z3;
        this.LJIIIIZZ = interfaceC789150Uqk;
        this.LJIIIZ = interfaceC1301440jrX;
        this.LJI = c1281390jLC;
        if (str != null) {
            ((CopyOnWriteArrayList) C2320021Fkr.LIZ().LIZIZ).add(this);
            if (z) {
                C1301240jrD c1301240jrDLIZ = C1301230jrC.LIZ();
                c1301240jrDLIZ.getClass();
                ((CopyOnWriteArrayList) c1301240jrDLIZ.LIZIZ).add(this);
            }
            if (!NetworkUtils.isNetworkAvailable(context)) {
                this.LJIIJJI = 1;
                this.LJIIJ = true;
                this.LJIIL = -6;
                return;
            }
            if (list == null) {
                return;
            }
            C2320111Fl0 c2320111Fl0LJ = C2320111Fl0.LJ();
            synchronized (c2320111Fl0LJ) {
                if (c2320111Fl0LJ.LJIIIIZZ) {
                    arrayList = new ArrayList(c2320111Fl0LJ.LJFF);
                } else {
                    arrayList = null;
                }
            }
            StringBuilder sb = new StringBuilder();
            if (arrayList != null) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    C2320221FlB c2320221FlB = (C2320221FlB) it.next();
                    sb.append(c2320221FlB.LIZ);
                    sb.append(Constants.COLON_SEPARATOR);
                    sb.append(c2320221FlB.LIZIZ);
                    sb.append(", ");
                }
            }
            List<C2320221FlB> listLIZLLL = C2320111Fl0.LJ().LIZLLL();
            StringBuilder sb2 = new StringBuilder();
            if (listLIZLLL != null) {
                Iterator it2 = ((ArrayList) listLIZLLL).iterator();
                while (it2.hasNext()) {
                    C2320221FlB c2320221FlB2 = (C2320221FlB) it2.next();
                    sb2.append(c2320221FlB2.LIZ);
                    sb2.append(Constants.COLON_SEPARATOR);
                    sb2.append(c2320221FlB2.LIZIZ);
                    sb2.append(", ");
                }
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("curPluginPackageName: ");
            sb3.append(str);
            sb3.append(" selfControlPlugins: ");
            sb3.append((Object) sb);
            sb3.append(" autoPlugins: ");
            sb3.append((Object) sb2);
            C2319721FkN.LJI(StringBuilderCache.release(sb3), true);
            C0VO9.LIZ(new ARunnableS386S0100000_50(this, 3));
        }
    }
}
