package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.live.link.constants.UserListInviteType;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.scope.ScopeManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.175h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C210146175h extends RecyclerView.ViewHolder implements InterfaceC21063717Oe {
    public long a;
    public String b;

    @Override // X.InterfaceC21063717Oe
    public final String LJIILLIIL() {
        return String.valueOf(this.a);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C210146175h(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.b = "";
    }

    @Override // X.InterfaceC21063717Oe
    public final void LJIJI(String panelType) {
        String string;
        InterfaceC20941316qO linkUserCenter;
        List<IAnchorLinkUser> onlineUserList;
        String str;
        int iLJFF;
        Intrinsics.checkNotNullParameter(panelType, "panelType");
        HashMap map = new HashMap();
        if (C20903616kJ.LIZJ()) {
            string = "2";
        } else {
            InterfaceC20872216fF interfaceC20872216fFLJJII = C20901916k2.LJJII();
            if (interfaceC20872216fFLJJII == null || (linkUserCenter = interfaceC20872216fFLJJII.getLinkUserCenter()) == null || (onlineUserList = linkUserCenter.getOnlineUserList()) == null || (string = Integer.valueOf(onlineUserList.size()).toString()) == null) {
                string = "";
            }
        }
        map.put("anchor_connect_status", string);
        if (C20903616kJ.LIZJ()) {
            str = "pk_participate";
        } else {
            str = "link_participate";
        }
        map.put("source", str);
        map.put("theme", this.b);
        C20903816kL c20903816kLLJIIIZ = C20901916k2.LJIIIZ();
        if (c20903816kLLJIIIZ != null) {
            iLJFF = c20903816kLLJIIIZ.LJFF();
        } else {
            iLJFF = 0;
        }
        map.put("invitee_list", UserListInviteType.LIZ(iLJFF, null));
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map);
        C20936016pX c20936016pX = new C20936016pX();
        C20903916kM.LIZIZ(c20936016pX);
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_vote_theme_show", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }
}
