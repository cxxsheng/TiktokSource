package X;

import android.content.Context;
import android.view.View;
import android.widget.Space;
import androidx.core.widget.NestedScrollView;
import com.bytedance.android.livesdk.chatroom.msgboard.VSMsgBoardDress;
import com.bytedance.android.livesdk.chatroom.ui.VSInputPanelAttrs;
import com.bytedance.android.livesdk.interactivity.interactive.dialog.framework.VSInputSectionType;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import java.util.Map;
import t.TimonTransmit;

/* renamed from: X.0rpc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1607770rpc implements InterfaceC1607360rox, InterfaceC1607890rpo, InterfaceC1607880rpn {
    public final Context LIZ;
    public AbstractC1607590rpK LIZJ;
    public NestedScrollView LIZLLL;
    public Space LJ;
    public final C1607790rpe LJFF;
    public final C1607780rpd LJI;
    public final VSInputSectionType LIZIZ = VSInputSectionType.PAID_LIVE_PACKAGE;
    public final C1607810rpg LJII = new InterfaceC1607700rpV() { // from class: X.0rpg
        @Override // X.InterfaceC1607700rpV
        public final void LJI() {
            C1607780rpd c1607780rpd = this.LIZ.LJI;
            if (c1607780rpd != null) {
                c1607780rpd.LIZIZ();
            }
            C1607790rpe c1607790rpe = this.LIZ.LJFF;
            if (c1607790rpe != null) {
                c1607790rpe.LIZIZ();
            }
        }

        @Override // X.InterfaceC1607700rpV
        public final void LJJIIJZLJL(final boolean z) {
            NestedScrollView nestedScrollView = this.LIZ.LIZLLL;
            if (nestedScrollView != null) {
                nestedScrollView.smoothScrollTo(0, 0);
            }
            final C1607770rpc c1607770rpc = this.LIZ;
            NestedScrollView nestedScrollView2 = c1607770rpc.LIZLLL;
            if (nestedScrollView2 != null) {
                TimonTransmit.android_view_View_postDelayed(nestedScrollView2, new Runnable() { // from class: X.0rpl
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        int i;
                        Space space = c1607770rpc.LJ;
                        if (space != null) {
                            if (z) {
                                i = 0;
                            } else {
                                i = 8;
                            }
                            space.setVisibility(i);
                        }
                    }
                }, 300L);
            }
        }

        @Override // X.InterfaceC1607700rpV
        public final void LJJIJLIJ(boolean z) {
            int i;
            Space space = this.LIZ.LJ;
            if (space != null) {
                if (z) {
                    i = 0;
                } else {
                    i = 8;
                }
                space.setVisibility(i);
            }
            final C1607770rpc c1607770rpc = this.LIZ;
            Space space2 = c1607770rpc.LJ;
            if (space2 != null) {
                TimonTransmit.android_view_View_post(space2, new Runnable() { // from class: X.0rpk
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        NestedScrollView nestedScrollView = c1607770rpc.LIZLLL;
                        if (nestedScrollView != null) {
                            nestedScrollView.smoothScrollTo(0, nestedScrollView.getBottom());
                        }
                    }
                });
            }
        }
    };

    @Override // X.InterfaceC1607360rox
    public final AbstractC1607460rp7 LIZJ() {
        return null;
    }

    @Override // X.InterfaceC1607360rox
    public final VSInputSectionType LIZIZ() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1607890rpo
    public final void LJFF() {
        AbstractC1607590rpK abstractC1607590rpK = this.LIZJ;
        if (abstractC1607590rpK != null) {
            abstractC1607590rpK.LJJIIJ("");
        }
    }

    @Override // X.InterfaceC1607880rpn
    public final void LJIIJ() {
        AbstractC1607590rpK abstractC1607590rpK = this.LIZJ;
        if (abstractC1607590rpK != null) {
            abstractC1607590rpK.LJJIII("");
        }
    }

    @Override // X.InterfaceC1607360rox
    public final void LIZLLL() {
        DataCenter widgetDataCenter;
        List<VSMsgBoardDress> listLIZ;
        DataCenter widgetDataCenter2;
        VSInputPanelAttrs vSInputPanelAttrsLJIIZILJ;
        VSInputPanelAttrs vSInputPanelAttrsLJIIZILJ2;
        AbstractC1607590rpK abstractC1607590rpK = this.LIZJ;
        List<VSMsgBoardDress> listLIZJ = null;
        if (abstractC1607590rpK != null && (vSInputPanelAttrsLJIIZILJ2 = abstractC1607590rpK.LJIIZILJ()) != null) {
            widgetDataCenter = vSInputPanelAttrsLJIIZILJ2.getWidgetDataCenter();
        } else {
            widgetDataCenter = null;
        }
        C1607840rpj c1607840rpjLJIIIIZZ = C1607570rpI.LJIIIIZZ(widgetDataCenter);
        if (c1607840rpjLJIIIIZZ != null) {
            listLIZ = c1607840rpjLJIIIIZZ.LIZ();
        } else {
            listLIZ = null;
        }
        if (!CollectionUtils.isEmpty(listLIZ)) {
            this.LJI.getClass();
        }
        AbstractC1607590rpK abstractC1607590rpK2 = this.LIZJ;
        if (abstractC1607590rpK2 != null && (vSInputPanelAttrsLJIIZILJ = abstractC1607590rpK2.LJIIZILJ()) != null) {
            widgetDataCenter2 = vSInputPanelAttrsLJIIZILJ.getWidgetDataCenter();
        } else {
            widgetDataCenter2 = null;
        }
        C1607840rpj c1607840rpjLJIIIIZZ2 = C1607570rpI.LJIIIIZZ(widgetDataCenter2);
        if (c1607840rpjLJIIIIZZ2 != null) {
            listLIZJ = c1607840rpjLJIIIIZZ2.LIZJ();
        }
        if (!CollectionUtils.isEmpty(listLIZJ)) {
            this.LJFF.getClass();
        }
    }

    @Override // X.InterfaceC1607360rox
    public final void LIZ() {
        String str;
        DataCenter widgetDataCenter;
        DataCenter widgetDataCenter2;
        DataCenter widgetDataCenter3;
        VSInputPanelAttrs vSInputPanelAttrsLJIIZILJ;
        VSInputPanelAttrs vSInputPanelAttrsLJIIZILJ2;
        VSInputPanelAttrs vSInputPanelAttrsLJIIZILJ3;
        String str2;
        VSInputPanelAttrs vSInputPanelAttrsLJIIZILJ4;
        C1607930rps c1607930rps = this.LJFF.LJFF;
        String str3 = "";
        if (c1607930rps == null || (str = c1607930rps.g) == null) {
            str = "";
        }
        AbstractC1607590rpK abstractC1607590rpK = this.LIZJ;
        DataCenter widgetDataCenter4 = null;
        if (abstractC1607590rpK != null && (vSInputPanelAttrsLJIIZILJ4 = abstractC1607590rpK.LJIIZILJ()) != null) {
            widgetDataCenter = vSInputPanelAttrsLJIIZILJ4.getWidgetDataCenter();
        } else {
            widgetDataCenter = null;
        }
        VSMsgBoardDress vSMsgBoardDressLJIIIZ = C1607570rpI.LJIIIZ(widgetDataCenter, str);
        C1607920rpr c1607920rpr = this.LJI.LJI;
        if (c1607920rpr != null && (str2 = c1607920rpr.f) != null) {
            str3 = str2;
        }
        AbstractC1607590rpK abstractC1607590rpK2 = this.LIZJ;
        if (abstractC1607590rpK2 != null && (vSInputPanelAttrsLJIIZILJ3 = abstractC1607590rpK2.LJIIZILJ()) != null) {
            widgetDataCenter2 = vSInputPanelAttrsLJIIZILJ3.getWidgetDataCenter();
        } else {
            widgetDataCenter2 = null;
        }
        VSMsgBoardDress vSMsgBoardDressLJ = C1607570rpI.LJ(widgetDataCenter2, str3);
        AbstractC1607590rpK abstractC1607590rpK3 = this.LIZJ;
        if (abstractC1607590rpK3 != null && (vSInputPanelAttrsLJIIZILJ2 = abstractC1607590rpK3.LJIIZILJ()) != null) {
            widgetDataCenter3 = vSInputPanelAttrsLJIIZILJ2.getWidgetDataCenter();
        } else {
            widgetDataCenter3 = null;
        }
        if (C1607570rpI.LIZIZ(vSMsgBoardDressLJIIIZ, widgetDataCenter3)) {
            AbstractC1607590rpK abstractC1607590rpK4 = this.LIZJ;
            if (abstractC1607590rpK4 != null && (vSInputPanelAttrsLJIIZILJ = abstractC1607590rpK4.LJIIZILJ()) != null) {
                widgetDataCenter4 = vSInputPanelAttrsLJIIZILJ.getWidgetDataCenter();
            }
            if (C1607570rpI.LIZIZ(vSMsgBoardDressLJ, widgetDataCenter4)) {
                return;
            }
        }
        C1607930rps c1607930rps2 = this.LJFF.LJFF;
        if (c1607930rps2 != null) {
            c1607930rps2.g = "0";
            c1607930rps2.a.notifyDataSetChanged();
            InterfaceC1607890rpo interfaceC1607890rpo = c1607930rps2.f;
            if (interfaceC1607890rpo != null) {
                interfaceC1607890rpo.LJFF();
            }
        }
        C1607920rpr c1607920rpr2 = this.LJI.LJI;
        if (c1607920rpr2 != null) {
            c1607920rpr2.f = "0";
            c1607920rpr2.a.notifyDataSetChanged();
            InterfaceC1607880rpn interfaceC1607880rpn = c1607920rpr2.c;
            if (interfaceC1607880rpn != null) {
                interfaceC1607880rpn.LJIIJ();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x00a4  */
    @Override // X.InterfaceC1607360rox
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ() {
        /*
            Method dump skipped, instructions count: 256
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1607770rpc.LJ():void");
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0rpg] */
    public C1607770rpc(Context context) {
        this.LIZ = context;
        this.LJFF = new C1607790rpe(context, this);
        this.LJI = new C1607780rpd(context, this);
    }

    @Override // X.InterfaceC1607890rpo
    public final void LJII(VSMsgBoardDress vSMsgBoardDress) {
        String string;
        String string2;
        DataCenter widgetDataCenter;
        boolean z;
        Map<String, String> mapLJIIJJI;
        VSInputPanelAttrs vSInputPanelAttrsLJIIZILJ;
        Long lValueOf = null;
        if (vSMsgBoardDress != null) {
            string = Long.valueOf(vSMsgBoardDress.dressId).toString();
        } else {
            string = null;
        }
        if (vSMsgBoardDress != null) {
            string2 = Long.valueOf(vSMsgBoardDress.dressId).toString();
        } else {
            string2 = null;
        }
        AbstractC1607590rpK abstractC1607590rpK = this.LIZJ;
        if (abstractC1607590rpK != null && (vSInputPanelAttrsLJIIZILJ = abstractC1607590rpK.LJIIZILJ()) != null) {
            widgetDataCenter = vSInputPanelAttrsLJIIZILJ.getWidgetDataCenter();
        } else {
            widgetDataCenter = null;
        }
        boolean zLIZ = C1607570rpI.LIZ(widgetDataCenter, string2);
        if (vSMsgBoardDress != null && vSMsgBoardDress.paidType == 1) {
            z = true;
        } else {
            z = false;
        }
        boolean z2 = !z;
        AbstractC1607590rpK abstractC1607590rpK2 = this.LIZJ;
        if (abstractC1607590rpK2 != null) {
            mapLJIIJJI = abstractC1607590rpK2.LJIIJJI();
        } else {
            mapLJIIJJI = null;
        }
        C1607620rpN.LIZJ(string, zLIZ, true, z2, mapLJIIJJI);
        AbstractC1607590rpK abstractC1607590rpK3 = this.LIZJ;
        if (abstractC1607590rpK3 != null) {
            if (vSMsgBoardDress != null) {
                lValueOf = Long.valueOf(vSMsgBoardDress.dressId);
            }
            abstractC1607590rpK3.LJJIIJ(String.valueOf(lValueOf));
        }
    }

    @Override // X.InterfaceC1607880rpn
    public final void LJIIIIZZ(VSMsgBoardDress vSMsgBoardDress) {
        String string;
        String string2;
        DataCenter widgetDataCenter;
        boolean z;
        Map<String, String> mapLJIIJJI;
        VSInputPanelAttrs vSInputPanelAttrsLJIIZILJ;
        Long lValueOf = null;
        if (vSMsgBoardDress != null) {
            string = Long.valueOf(vSMsgBoardDress.dressId).toString();
        } else {
            string = null;
        }
        if (vSMsgBoardDress != null) {
            string2 = Long.valueOf(vSMsgBoardDress.dressId).toString();
        } else {
            string2 = null;
        }
        AbstractC1607590rpK abstractC1607590rpK = this.LIZJ;
        if (abstractC1607590rpK != null && (vSInputPanelAttrsLJIIZILJ = abstractC1607590rpK.LJIIZILJ()) != null) {
            widgetDataCenter = vSInputPanelAttrsLJIIZILJ.getWidgetDataCenter();
        } else {
            widgetDataCenter = null;
        }
        boolean zLIZ = C1607570rpI.LIZ(widgetDataCenter, string2);
        if (vSMsgBoardDress != null && vSMsgBoardDress.paidType == 1) {
            z = true;
        } else {
            z = false;
        }
        boolean z2 = true ^ z;
        AbstractC1607590rpK abstractC1607590rpK2 = this.LIZJ;
        if (abstractC1607590rpK2 != null) {
            mapLJIIJJI = abstractC1607590rpK2.LJIIJJI();
        } else {
            mapLJIIJJI = null;
        }
        C1607620rpN.LIZJ(string, zLIZ, false, z2, mapLJIIJJI);
        AbstractC1607590rpK abstractC1607590rpK3 = this.LIZJ;
        if (abstractC1607590rpK3 != null) {
            if (vSMsgBoardDress != null) {
                lValueOf = Long.valueOf(vSMsgBoardDress.dressId);
            }
            abstractC1607590rpK3.LJJIII(String.valueOf(lValueOf));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:127:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0271  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0184  */
    @Override // X.InterfaceC1607360rox
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View LJIIIZ(X.AbstractC1607590rpK r10) {
        /*
            Method dump skipped, instructions count: 706
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1607770rpc.LJIIIZ(X.0rpK):android.view.View");
    }

    @Override // X.InterfaceC1607360rox
    public final void LJI(VSInputSectionType vSInputSectionType, View view) {
        C1607450rp6.LIZ(vSInputSectionType, view);
    }
}
