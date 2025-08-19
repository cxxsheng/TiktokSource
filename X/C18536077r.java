package X;

import com.bytedance.android.livesdkapi.room.handler.toolbar.NewToolbarButtonConstants;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.077r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C18536077r {
    public static NewToolbarButtonConstants LIZ(int i) {
        if (NewToolbarButtonConstants.LIZLLL == null) {
            NewToolbarButtonConstants.LIZLLL = CollectionsKt__CollectionsKt.arrayListOf(NewToolbarButtonConstants.CommerceCart.INSTANCE, C18568078x.LJ, NewToolbarButtonConstants.MiniApp.LJ, NewToolbarButtonConstants.Welfare.LJ, NewToolbarButtonConstants.GamePromote.LJ, C18537077s.LJ, C1931207ad.LJ, NewToolbarButtonConstants.LifeGroupon.LJ, NewToolbarButtonConstants.TicketSale.LJ, C1861807Av.LJ, C18560078p.LJ, NewToolbarButtonConstants.ToolbarVR.LJ, NewToolbarButtonConstants.ToolbarMultiCamera.INSTANCE, C1861907Aw.LJ, new NewToolbarButtonConstants() { // from class: X.077t
            }, C1765406oz.LJ, C18553078i.LJ, C18543077y.LJ, C1814306ws.LJ, C1814806wx.LJ, AnonymousClass0785.LJ, C1765906p4.LJ, C18539077u.LJ, C1810706wI.LJ, C1765306oy.LJ, C18463074w.LJ, C1765706p2.LJ, C1765506p0.LJ, C18462074v.LJ, C1765206ox.LJ, C1826006yl.LJ);
        }
        ArrayList<NewToolbarButtonConstants> arrayList = NewToolbarButtonConstants.LIZLLL;
        NewToolbarButtonConstants newToolbarButtonConstants = null;
        if (arrayList == null) {
            return null;
        }
        Iterator<NewToolbarButtonConstants> it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            NewToolbarButtonConstants next = it.next();
            if (next.getId() == i) {
                newToolbarButtonConstants = next;
                break;
            }
        }
        return newToolbarButtonConstants;
    }
}
