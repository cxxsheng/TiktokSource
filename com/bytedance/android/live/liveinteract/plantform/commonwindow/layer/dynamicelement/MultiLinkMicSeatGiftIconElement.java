package com.bytedance.android.live.liveinteract.plantform.commonwindow.layer.dynamicelement;

import X.AbstractC664970Pvw;
import X.C07SC;
import X.C0C2Z;
import X.C0CI6;
import X.C309360Bxj;
import X.C309430Bxq;
import X.C664550PvG;
import X.C665270PwQ;
import X.InterfaceC311380C2j;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.plantform.dynamicframe.model.GiftIconElementInfo;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.videotalk.quickinteract.QuickInteractTask;
import com.bytedance.android.live.liveinteract.videotalk.quickinteract.interactView.LinkMicQuickInteractView;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import kotlin.jvm.internal.ALambdaS591S0200000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class MultiLinkMicSeatGiftIconElement extends AbstractC664970Pvw<C664550PvG> {
    public LinkMicQuickInteractView LIZIZ;
    public final boolean LIZJ;
    public int LIZLLL;

    public final GiftIconElementInfo LIZIZ() {
        C665270PwQ c665270PwQ;
        HashMap<String, C665270PwQ> map;
        T t2 = this.LIZ;
        if (t2 != 0 && (map = t2.LJIIIIZZ) != null) {
            c665270PwQ = map.get("GIFT_ICON");
        } else {
            c665270PwQ = null;
        }
        if (!(c665270PwQ instanceof GiftIconElementInfo)) {
            return null;
        }
        return (GiftIconElementInfo) c665270PwQ;
    }

    public final void LIZLLL() {
        C0CI6 c0ci6;
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge;
        String fanTicketDisplayStr;
        C0CI6 c0ci62;
        C0CI6 c0ci63;
        GiftIconElementInfo giftIconElementInfoLIZIZ = LIZIZ();
        String str = "0";
        boolean z = true;
        int i = 0;
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge2 = null;
        if (giftIconElementInfoLIZIZ != null) {
            C0C2Z c0c2z = InterfaceC311380C2j.LJJJJJL;
            C664550PvG c664550PvG = (C664550PvG) this.LIZ;
            if (c664550PvG != null && (c0ci63 = c664550PvG.LJIIJ) != null) {
                iLinkPlayerInfoBridge2 = c0ci63.LIZ;
            }
            c0c2z.getClass();
            if (C0C2Z.LIZJ(iLinkPlayerInfoBridge2)) {
                InterfaceC311380C2j interfaceC311380C2jLIZ = C0C2Z.LIZ();
                if (interfaceC311380C2jLIZ != null) {
                    String strValueOf = String.valueOf(giftIconElementInfoLIZIZ.LIZJ());
                    String strLJII = giftIconElementInfoLIZIZ.LJII();
                    if (strLJII != null) {
                        str = strLJII;
                    }
                    interfaceC311380C2jLIZ.zd(new QuickInteractTask(strValueOf, str, 0, giftIconElementInfoLIZIZ.LJI(), QuickInteractTask.Source.Dynamic), true);
                }
            } else {
                LinkMicQuickInteractView linkMicQuickInteractView = this.LIZIZ;
                if (linkMicQuickInteractView != null) {
                    linkMicQuickInteractView.LJIIIZ(giftIconElementInfoLIZIZ.LJII());
                }
            }
            if (giftIconElementInfoLIZIZ.LIZLLL() != 1) {
                z = false;
            }
            LinkMicQuickInteractView linkMicQuickInteractView2 = this.LIZIZ;
            if (linkMicQuickInteractView2 != null) {
                if (!z) {
                    i = 8;
                }
                linkMicQuickInteractView2.setVisibility(i);
                return;
            }
            return;
        }
        LinkMicQuickInteractView linkMicQuickInteractView3 = this.LIZIZ;
        if (linkMicQuickInteractView3 != null) {
            LinkMicQuickInteractView.LIZ(linkMicQuickInteractView3, true, false, 2);
            linkMicQuickInteractView3.x = "0";
            linkMicQuickInteractView3.n.LJI();
        }
        C664550PvG c664550PvG2 = (C664550PvG) this.LIZ;
        if (c664550PvG2 != null && (c0ci6 = c664550PvG2.LJIIJ) != null && (iLinkPlayerInfoBridge = c0ci6.LIZ) != null && (fanTicketDisplayStr = iLinkPlayerInfoBridge.getFanTicketDisplayStr()) != null) {
            C0C2Z c0c2z2 = InterfaceC311380C2j.LJJJJJL;
            C664550PvG c664550PvG3 = (C664550PvG) this.LIZ;
            if (c664550PvG3 != null && (c0ci62 = c664550PvG3.LJIIJ) != null) {
                iLinkPlayerInfoBridge2 = c0ci62.LIZ;
            }
            c0c2z2.getClass();
            if (C0C2Z.LIZJ(iLinkPlayerInfoBridge2)) {
                InterfaceC311380C2j interfaceC311380C2jLIZ2 = C0C2Z.LIZ();
                if (interfaceC311380C2jLIZ2 != null) {
                    interfaceC311380C2jLIZ2.zd(new QuickInteractTask(C309430Bxq.LJJJJZI(), fanTicketDisplayStr, 0L, null, null, null, 0, null, false, null, null, null, null, 8188), true);
                }
            } else {
                LinkMicQuickInteractView linkMicQuickInteractView4 = this.LIZIZ;
                if (linkMicQuickInteractView4 != null) {
                    linkMicQuickInteractView4.LJIIIZ(fanTicketDisplayStr);
                }
            }
        }
        LJ(this.LIZLLL);
    }

    public final void LIZJ(QuickInteractTask task) {
        Intrinsics.checkNotNullParameter(task, "task");
        if (LIZIZ() == null) {
            InterfaceC311380C2j.LJJJJJL.getClass();
            InterfaceC311380C2j interfaceC311380C2jLIZ = C0C2Z.LIZ();
            if (interfaceC311380C2jLIZ != null) {
                interfaceC311380C2jLIZ.zd(task, true);
            }
        }
    }

    public final void LIZ(QuickInteractTask task) {
        Intrinsics.checkNotNullParameter(task, "task");
        if (LIZIZ() == null || task.LJII == QuickInteractTask.Source.Dynamic) {
            Text text = task.LJIIIZ;
            if (text != null) {
                C07SC.LIZ(text, new ALambdaS591S0200000_15(task, this, 1));
                return;
            }
            LinkMicQuickInteractView linkMicQuickInteractView = this.LIZIZ;
            if (linkMicQuickInteractView == null) {
                return;
            }
            linkMicQuickInteractView.LIZJ(task);
        }
    }

    public final void LJ(int i) {
        Integer numValueOf;
        LinkMicQuickInteractView linkMicQuickInteractView;
        String idString;
        C0CI6 c0ci6;
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge;
        IBaseUser user;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateVisibility one position:");
        T t2 = this.LIZ;
        String ownerUserIdString = null;
        if (t2 != 0) {
            numValueOf = Integer.valueOf(t2.LIZ);
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(" visibility:");
        sb.append(i);
        sb.append(" lastVisible:");
        sb.append(this.LIZLLL);
        ALogger.i("MultiLinkMicSeatGiftIconElement-DEBUG", StringBuilderCache.release(sb));
        if (this.LIZJ) {
            C664550PvG c664550PvG = (C664550PvG) this.LIZ;
            if (c664550PvG != null && (c0ci6 = c664550PvG.LJIIJ) != null && (iLinkPlayerInfoBridge = c0ci6.LIZ) != null && (user = iLinkPlayerInfoBridge.getUser()) != null) {
                idString = user.getIdString();
            } else {
                idString = null;
            }
            Room currentRoom = C309360Bxj.LJIIJ().getCurrentRoom();
            if (currentRoom != null) {
                ownerUserIdString = currentRoom.getOwnerUserIdString();
            }
            if (Intrinsics.areEqual(idString, ownerUserIdString) && i == 0) {
                return;
            }
        }
        this.LIZLLL = i;
        if (LIZIZ() == null && (linkMicQuickInteractView = this.LIZIZ) != null) {
            linkMicQuickInteractView.setVisibility(i);
        }
    }

    public MultiLinkMicSeatGiftIconElement(LinkMicQuickInteractView linkMicQuickInteractView, boolean z) {
        this.LIZIZ = linkMicQuickInteractView;
        this.LIZJ = z;
    }
}
