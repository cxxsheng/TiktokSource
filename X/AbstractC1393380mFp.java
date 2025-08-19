package X;

import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.dependence.beauty.data.BeautyComposerInfo;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.tools.CukaieManifest;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: X.0mFp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public abstract class AbstractC1393380mFp {
    public final C0RJM LIZ;
    public final InterfaceC1393600mGB LIZIZ;
    public final InterfaceC690940Qwj LIZJ;
    public boolean LIZLLL;
    public final InterfaceC699930RQu LJ;
    public final C0R23 LJFF;
    public final boolean LJI = false;
    public List<BeautyComposerInfo> LJII;
    public LifecycleOwner LJIIIIZZ;

    public abstract void LIZ(LifecycleOwner lifecycleOwner);

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZIZ(boolean z) {
        C0R72 c0r72;
        try {
            if (!this.LIZJ.fM0().equals("record")) {
                return;
            }
            this.LIZ.p(false);
            if (this.LJII == null) {
                this.LJII = new ArrayList();
            }
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (BeautyComposerInfo beautyComposerInfo : this.LJII) {
                arrayList.add(beautyComposerInfo.a);
                arrayList2.add(beautyComposerInfo.b);
                InterfaceC699930RQu interfaceC699930RQu = this.LJ;
                if (interfaceC699930RQu != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("update beauty:");
                    sb.append(beautyComposerInfo.a);
                    sb.append(" ");
                    sb.append(beautyComposerInfo.b);
                    interfaceC699930RQu.i(StringBuilderCache.release(sb));
                }
            }
            int iIndexOf = arrayList.indexOf("EFFECT_ID_TYPE_FILTER");
            C0R23 c0r23 = this.LJFF;
            if (c0r23 != null) {
                c0r72 = (C0R72) c0r23.Zq().getValue();
            } else {
                c0r72 = null;
            }
            if (iIndexOf >= 0 && iIndexOf < this.LJII.size() && (c0r72 == null || !this.LJFF.So0(c0r72.LIZ))) {
                ArrayList arrayList3 = new ArrayList();
                for (int i = 0; i < iIndexOf; i++) {
                    arrayList3.add(this.LJII.get(i));
                }
                ArrayList arrayList4 = new ArrayList();
                while (true) {
                    iIndexOf++;
                    if (iIndexOf >= this.LJII.size()) {
                        break;
                    } else {
                        arrayList4.add(this.LJII.get(iIndexOf));
                    }
                }
                if (this.LIZIZ.LIZLLL()) {
                    if (this.LJI) {
                        this.LIZ.LLLLLLLLL(arrayList3);
                    } else {
                        this.LIZ.LJJJI(arrayList3);
                    }
                } else if (this.LJI) {
                    this.LIZ.LLLLLLLLL(Collections.emptyList());
                } else {
                    this.LIZ.LJJJI(Collections.emptyList());
                }
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "BeautyPresenter_updateBeautyAndFilter");
                transmitHandler.postDelayed(new RunnableC1393610mGC(this, z, arrayList4), 250L);
                return;
            }
            if (this.LIZIZ.LIZLLL()) {
                if (this.LJI && !z) {
                    this.LIZ.LLLLLLLLL(C1393550mG6.LIZ(this.LJII));
                    return;
                } else {
                    this.LIZ.LJJJI(C1393550mG6.LIZ(this.LJII));
                    return;
                }
            }
            if (this.LJI && !z) {
                this.LIZ.LLLLLLLLL(Collections.emptyList());
            } else {
                this.LIZ.LJJJI(Collections.emptyList());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.cre.rec1.bea.bea1", "ubeaandfil", "java/lang/Exception", ProfileManager.VERSION);
            if (!CukaieManifest.LIZJ()) {
                InterfaceC699930RQu interfaceC699930RQu2 = this.LJ;
                if (interfaceC699930RQu2 != null) {
                    interfaceC699930RQu2.LIZ(e);
                    return;
                }
                return;
            }
            throw new RuntimeException("thx to contact dengchong.999 ...", e);
        }
    }

    public AbstractC1393380mFp(C705610RfI c705610RfI, C1393390mFq c1393390mFq, InterfaceC690940Qwj interfaceC690940Qwj, C0R23 c0r23, InterfaceC699930RQu interfaceC699930RQu) {
        this.LIZ = c705610RfI;
        this.LIZIZ = c1393390mFq;
        this.LIZJ = interfaceC690940Qwj;
        this.LJ = interfaceC699930RQu;
        this.LJFF = c0r23;
    }
}
