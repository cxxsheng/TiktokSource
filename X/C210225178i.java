package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.livesdk.link.model.IButton;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.178i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C210225178i extends RecyclerView.ViewHolder implements InterfaceC21063717Oe {
    public C210228178l a;

    @Override // X.InterfaceC21063717Oe
    public final String LJIILLIIL() {
        return "";
    }

    @Override // X.InterfaceC21063717Oe
    public final void LJIJI(String panelType) {
        Intrinsics.checkNotNullParameter(panelType, "panelType");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C210225178i(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
    }

    public final void h2(int i) {
        String str;
        String userId;
        String str2;
        IRoom iRoom;
        String string;
        IBaseUser iBaseUser;
        IButton iButton;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C210228178l c210228178l = this.a;
        if (c210228178l != null && c210228178l.LJII == 0) {
            str = "invite";
        } else {
            str = "invited";
        }
        linkedHashMap.put("tab", str);
        String str3 = "";
        linkedHashMap.put("channel_id", "");
        String str4 = "0";
        linkedHashMap.put("pk_id", "0");
        linkedHashMap.put("anchor_connect_status", "0");
        C210228178l c210228178l2 = this.a;
        if (c210228178l2 != null && (iButton = c210228178l2.LJ) != null && iButton.getButtonStatus() == 1) {
            str4 = ProfileManager.VERSION;
        }
        linkedHashMap.put("right_user_status", str4);
        C210228178l c210228178l3 = this.a;
        if (c210228178l3 == null || (iBaseUser = c210228178l3.LIZ) == null || (userId = iBaseUser.getUserId()) == null) {
            userId = "";
        }
        linkedHashMap.put("right_user_id", userId);
        C210228178l c210228178l4 = this.a;
        if (c210228178l4 != null && (iRoom = c210228178l4.LIZIZ) != null && (string = Long.valueOf(iRoom.getRoomId()).toString()) != null) {
            str3 = string;
        }
        linkedHashMap.put("right_room_id", str3);
        if (i == 0) {
            str2 = "reply";
        } else {
            str2 = "pk_invite";
        }
        linkedHashMap.put("btn_type", str2);
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_pk_invite_record_page_click", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }
}
