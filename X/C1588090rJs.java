package X;

import com.bytedance.android.live.base.model.message.IBaseLiveMessage;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.monitor.SafetyGuard;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.api.AudienceMsgOptPanelStub;
import com.bytedance.android.livesdk.interactivity.publicscreen.panel.view.PSAudienceOperatePanelDialog;
import com.bytedance.android.livesdk.interactivity.publicscreen.panel.view.PSAudienceOperateSubPanelDialog;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rJs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1588090rJs implements InterfaceC1587000rI7 {
    public MiddlewareRoomContext LIZJ;
    public C1583490rCS LIZLLL;
    public PSAudienceOperatePanelDialog LJFF;
    public PSAudienceOperateSubPanelDialog LJI;
    public IBaseLiveMessage LJII;
    public InterfaceC1588210rK4 LJIIIIZZ;
    public final List<InterfaceC304160BpL> LIZ = new ArrayList();
    public final List<InterfaceC304160BpL> LIZIZ = new ArrayList();
    public final CompositeDisposable LJ = new CompositeDisposable();
    public final PropertyOwner<C2582509xU> LJIIIZ = new PropertyOwner<>(new C2582509xU());
    public final C304210BpQ LJIIJ = C304210BpQ.a;

    @Override // X.InterfaceC1587000rI7
    public final PropertyOwner<C2582509xU> LIZIZ() {
        return this.LJIIIZ;
    }

    @Override // X.InterfaceC1587000rI7
    public final boolean isDialogShowing() {
        if (this.LJFF == null && this.LJI == null) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1587000rI7
    public final void hidePanel() {
        try {
            PSAudienceOperatePanelDialog pSAudienceOperatePanelDialog = this.LJFF;
            if (pSAudienceOperatePanelDialog != null) {
                pSAudienceOperatePanelDialog.dismissAllowingStateLoss();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.int.pub.pa.ps", "hipan", "java/lang/Exception", ProfileManager.VERSION);
            SafetyGuard.ensureNotReachHere(e, "PSAudiencePanelDialog dismiss error");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1587000rI7
    public final void destroy() {
        ((ArrayList) this.LIZ).clear();
        ((ArrayList) this.LIZIZ).clear();
        this.LJ.clear();
        try {
            try {
                PSAudienceOperatePanelDialog pSAudienceOperatePanelDialog = this.LJFF;
                if (pSAudienceOperatePanelDialog != null) {
                    pSAudienceOperatePanelDialog.dismissAllowingStateLoss();
                }
                PSAudienceOperateSubPanelDialog pSAudienceOperateSubPanelDialog = this.LJI;
                if (pSAudienceOperateSubPanelDialog != null) {
                    pSAudienceOperateSubPanelDialog.dismissAllowingStateLoss();
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.pub.pa.ps", "des", "java/lang/Exception", ProfileManager.VERSION);
                SafetyGuard.ensureNotReachHere(e, "PSAudienceManager onDestory, dismiss error");
            }
        } finally {
            this.LJFF = null;
            this.LJI = null;
        }
    }

    @Override // X.InterfaceC1587000rI7
    public final void LIZJ() {
        if (this.LJI == null) {
            List<InterfaceC304160BpL> list = this.LIZIZ;
            ArrayList arrayList = new ArrayList();
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (((InterfaceC304160BpL) next).canShow()) {
                    arrayList.add(next);
                }
            }
            Collections.sort(arrayList, this.LJIIJ);
            C304190BpO c304190BpO = PSAudienceOperateSubPanelDialog.Companion;
            IBaseLiveMessage iBaseLiveMessage = this.LJII;
            c304190BpO.getClass();
            PSAudienceOperateSubPanelDialog pSAudienceOperateSubPanelDialog = new PSAudienceOperateSubPanelDialog();
            pSAudienceOperateSubPanelDialog.setInnerItemList(arrayList);
            pSAudienceOperateSubPanelDialog.message = iBaseLiveMessage;
            this.LJI = pSAudienceOperateSubPanelDialog;
            pSAudienceOperateSubPanelDialog.setOnDismissListener(new InterfaceC304200BpP() { // from class: X.0rK1
                @Override // X.InterfaceC304200BpP
                public final void onDismiss() {
                    InterfaceC1588210rK4 interfaceC1588210rK4 = this.LIZ.LJIIIIZZ;
                    if (interfaceC1588210rK4 != null) {
                        interfaceC1588210rK4.LIZ();
                    }
                    C1588090rJs c1588090rJs = this.LIZ;
                    c1588090rJs.LJII = null;
                    c1588090rJs.LJIIIIZZ = null;
                    c1588090rJs.LJI = null;
                }
            });
            try {
                PSAudienceOperateSubPanelDialog pSAudienceOperateSubPanelDialog2 = this.LJI;
                if (pSAudienceOperateSubPanelDialog2 != null) {
                    pSAudienceOperateSubPanelDialog2.show("PSAudience OperateSubPanel");
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.pub.pa.ps", "prsubpan2re", "java/lang/Exception", ProfileManager.VERSION);
                SafetyGuard.ensureNotReachHere(e, "PSAudienceSubPanelDialog show error");
            }
        }
    }

    @Override // X.InterfaceC1587000rI7
    public final void LIZ(AudienceMsgOptPanelStub list) {
        Intrinsics.checkNotNullParameter(list, "list");
        this.LIZLLL = list;
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0271 A[SYNTHETIC] */
    @Override // X.InterfaceC1587000rI7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZLLL(com.bytedance.android.live.base.model.message.IBaseLiveMessage r12, android.view.View r13, final X.InterfaceC1588210rK4 r14) {
        /*
            Method dump skipped, instructions count: 856
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1588090rJs.LIZLLL(com.bytedance.android.live.base.model.message.IBaseLiveMessage, android.view.View, X.0rK4):boolean");
    }
}
