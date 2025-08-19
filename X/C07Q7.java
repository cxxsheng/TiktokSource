package X;

import android.content.Context;
import android.view.View;
import com.bytedance.android.livesdk.chatroom.replay.interactionmsg.danmaku.send.PanelType;
import com.bytedance.android.livesdk.chatroom.replay.interactionmsg.danmaku.send.presenter.SelectDanmuEmojiPresenter;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07Q7, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07Q7 {
    public final Context LIZ;
    public final DataCenter LIZIZ;
    public final C07Q8 LIZJ;
    public final PanelType LIZLLL;
    public boolean LJ;
    public View LJFF;

    public final View LIZ(final SelectDanmuEmojiPresenter panelContext) {
        Intrinsics.checkNotNullParameter(panelContext, "panelContext");
        if (!this.LJ) {
            this.LJ = true;
            C07Q8 c07q8 = this.LIZJ;
            C032D c032d = new C032D(c07q8.LIZLLL);
            int i = c07q8.LIZJ;
            View view = null;
            if (i != 1) {
                if (i == 2) {
                    InterfaceC1584000rDH interfaceC1584000rDH = new InterfaceC1584000rDH() { // from class: X.07QG
                        @Override // X.InterfaceC1584000rDH
                        public final void LIZ() {
                            panelContext.LIZ();
                        }

                        @Override // X.InterfaceC1584000rDH
                        public final void dismissDialog() {
                            panelContext.dismissDialog();
                        }

                        @Override // X.InterfaceC1584000rDH
                        public final void sendMsg() {
                            panelContext.sendMsg();
                        }

                        @Override // X.InterfaceC1584000rDH
                        public final void LIZIZ(C07QO c07qo) {
                            panelContext.LIZIZ(c07qo);
                        }

                        @Override // X.InterfaceC1584000rDH
                        public final void LIZJ(String str, String str2) {
                            DataCenter dataCenter = this.LIZIZ;
                            if (str == null) {
                                str = "";
                            }
                            if (str2 == null) {
                                str2 = "";
                            }
                            C1900007Pn.LIZIZ(dataCenter, str, str2);
                        }
                    };
                    InterfaceC1899607Pj interfaceC1899607PjLJ = AnonymousClass0701.LJ();
                    Context context = this.LIZ;
                    C07Q8 c07q82 = this.LIZJ;
                    View viewLIZJ = interfaceC1899607PjLJ.LIZJ(context, c07q82.LIZ, c07q82.LIZIZ, c032d, interfaceC1584000rDH);
                    if (viewLIZJ != null) {
                        panelContext.LJIILL();
                        view = viewLIZJ;
                    }
                    this.LJFF = view;
                }
            } else {
                InterfaceC1584000rDH interfaceC1584000rDH2 = new InterfaceC1584000rDH() { // from class: X.07QF
                    @Override // X.InterfaceC1584000rDH
                    public final void LIZ() {
                        panelContext.LIZ();
                    }

                    @Override // X.InterfaceC1584000rDH
                    public final void dismissDialog() {
                        panelContext.dismissDialog();
                    }

                    @Override // X.InterfaceC1584000rDH
                    public final void sendMsg() {
                        panelContext.sendMsg();
                    }

                    @Override // X.InterfaceC1584000rDH
                    public final void LIZIZ(C07QO c07qo) {
                        panelContext.LIZIZ(c07qo);
                    }

                    @Override // X.InterfaceC1584000rDH
                    public final void LIZJ(String str, String str2) {
                        DataCenter dataCenter = this.LIZIZ;
                        if (str == null) {
                            str = "";
                        }
                        if (str2 == null) {
                            str2 = "";
                        }
                        C1900007Pn.LIZIZ(dataCenter, str, str2);
                    }
                };
                InterfaceC1899607Pj interfaceC1899607PjLJ2 = AnonymousClass0701.LJ();
                Context context2 = this.LIZ;
                C07Q8 c07q83 = this.LIZJ;
                View viewLIZJ2 = interfaceC1899607PjLJ2.LIZJ(context2, c07q83.LIZ, c07q83.LIZIZ, c032d, interfaceC1584000rDH2);
                if (viewLIZJ2 != null) {
                    panelContext.LJIILL();
                    view = viewLIZJ2;
                }
                this.LJFF = view;
            }
        }
        return this.LJFF;
    }

    public C07Q7(Context context, DataCenter dataCenter, C07Q8 providerParam) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(providerParam, "providerParam");
        this.LIZ = context;
        this.LIZIZ = dataCenter;
        this.LIZJ = providerParam;
        this.LIZLLL = PanelType.EMOJI;
    }
}
