package X;

import com.bytedance.android.livesdk.chatroom.replay.interactionmsg.danmaku.send.PanelType;
import com.bytedance.android.livesdk.chatroom.replay.interactionmsg.danmaku.send.VSInputPanelLayout;
import com.bytedance.android.livesdk.chatroom.vs_base.base.view.InputLinearLayout;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.subjects.BehaviorSubject;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.07Q0, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07Q0 extends AbstractC1901107Py implements InterfaceC1900307Pq {
    public boolean l;

    @Override // X.AbstractC1901107Py
    public final List<String> LJIIL() {
        return null;
    }

    @Override // X.C07QI
    public final void LJFF() {
        C1900107Po keyBoardObservable;
        super.LJFF();
        InputLinearLayout inputLinearLayout = this.g;
        if (inputLinearLayout != null && (keyBoardObservable = inputLinearLayout.getKeyBoardObservable()) != null) {
            keyBoardObservable.LIZIZ(this);
        }
    }

    @Override // X.AbstractC1901107Py
    public final void LJI(C07QK view) {
        C1900107Po keyBoardObservable;
        Intrinsics.checkNotNullParameter(view, "view");
        super.LJI(view);
        InputLinearLayout inputLinearLayout = this.g;
        if (inputLinearLayout != null && (keyBoardObservable = inputLinearLayout.getKeyBoardObservable()) != null) {
            keyBoardObservable.LIZ(this);
        }
    }

    @Override // X.InterfaceC1900307Pq
    public final void updateSoftKeyboardState(boolean z, int i) {
        if (z) {
            TimonTransmit.android_view_View_postDelayed(LJIILIIL().oV(), new Runnable() { // from class: X.07QB
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int iLJIIJJI = this.a.LJIIJJI();
                    this.a.getClass();
                    if (iLJIIJJI > 10) {
                        C07Q0 c07q0 = this.a;
                        if (!c07q0.l) {
                            c07q0.l = true;
                            VSInputPanelLayout vSInputPanelLayoutOV = c07q0.LJIILIIL().oV();
                            final C07Q0 c07q02 = this.a;
                            TimonTransmit.android_view_View_postDelayed(vSInputPanelLayoutOV, new Runnable() { // from class: X.07Q5
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    String str;
                                    C07QD c07qd;
                                    BehaviorSubject<PanelType> behaviorSubject;
                                    DataCenter dataCenter = c07q02.b;
                                    if (dataCenter != null && (str = (String) dataCenter.get("VSCommentFirstShowingPanel")) != null && str.hashCode() == 96632902 && str.equals("emoji")) {
                                        VSInputPanelLayout vSInputPanelLayoutOV2 = c07q02.LJIILIIL().oV();
                                        PanelType panelType = PanelType.EMOJI;
                                        vSInputPanelLayoutOV2.getClass();
                                        Intrinsics.checkNotNullParameter(panelType, "panelType");
                                        if (vSInputPanelLayoutOV2.d.get(panelType) != null && (c07qd = c07q02.j) != null && (behaviorSubject = c07qd.LIZJ) != null) {
                                            behaviorSubject.onNext(panelType);
                                        }
                                    }
                                }
                            }, 200L);
                        }
                    }
                }
            }, 500L);
        }
    }
}
