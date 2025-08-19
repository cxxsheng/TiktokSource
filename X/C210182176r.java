package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.tools.kcp.spongepreference.runtime.Preference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* renamed from: X.176r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C210182176r extends RecyclerView.ViewHolder implements InterfaceC21063717Oe {
    public final boolean a;
    public final View b;
    public String c;
    public boolean d;
    public AnonymousClass1779 e;

    @Override // X.InterfaceC21063717Oe
    public final String LJIILLIIL() {
        return this.c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC21063717Oe
    public final void LJIJI(String panelType) {
        String str;
        String str2;
        String strLIZ;
        IRoom iRoomK6;
        IBaseUser owner;
        Intrinsics.checkNotNullParameter(panelType, "panelType");
        if (this.d) {
            InterfaceC15980067j.LJJLIL.getClass();
            InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
            if (interfaceC1642330sjM != null && (iRoomK6 = interfaceC1642330sjM.k6()) != null && (owner = iRoomK6.getOwner()) != null) {
                strLIZ = C1639270seQ.LIZ(owner);
            } else {
                strLIZ = null;
            }
            Preference preference = AnonymousClass1768.LJJLI;
            KProperty<?>[] kPropertyArr = AnonymousClass1768.LIZ;
            HashSet hashSet = (HashSet) preference.getValue(null, kPropertyArr[57]);
            hashSet.add(String.valueOf(strLIZ));
            preference.setValue(null, kPropertyArr[57], hashSet);
        }
        AnonymousClass1779 anonymousClass1779 = this.e;
        if (anonymousClass1779 != null && anonymousClass1779.LIZLLL) {
            HashMap map = new HashMap();
            AnonymousClass1779 anonymousClass17792 = this.e;
            if (anonymousClass17792 != null && anonymousClass17792.LJ == 0) {
                str = "recommend";
            } else {
                str = "recommend_similar";
            }
            map.put("control_type", str);
            AnonymousClass1779 anonymousClass17793 = this.e;
            if (anonymousClass17793 == null || (str2 = anonymousClass17793.LJFF) == null) {
                str2 = "";
            }
            map.put("request_id", str2);
            C1148580fsz c1148580fsz = new C1148580fsz();
            new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map);
            C20936016pX c20936016pX = new C20936016pX();
            c20936016pX.LIZIZ(LogCommon.ROOM);
            ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
            RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
            ScopeManager.LIZ.getClass();
            Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
            if (objLJFF != null) {
                ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_anchor_screen_control_show", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C210182176r(View itemView, boolean z) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = z;
        this.b = itemView;
        this.c = "";
    }
}
