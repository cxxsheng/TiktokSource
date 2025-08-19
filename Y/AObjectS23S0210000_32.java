package Y;

import X.AnonymousClass1768;
import X.C1148580fsz;
import X.C1148680ft9;
import X.C176D;
import X.C20936016pX;
import X.InterfaceC1615890s2i;
import X.InterfaceC20867216eR;
import android.content.Context;
import android.view.View;
import android.view.WindowManager;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.revlink.impl.multianchor.dialog.ui.SelectRelinkAnchorListView;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public class AObjectS23S0210000_32 implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public boolean z2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static final Object invoke$2(AObjectS23S0210000_32 aObjectS23S0210000_32, Object obj) {
        SelectRelinkAnchorListView selectRelinkAnchorListView = (SelectRelinkAnchorListView) aObjectS23S0210000_32.l0;
        IBaseUser iBaseUser = (IBaseUser) aObjectS23S0210000_32.l1;
        boolean z = aObjectS23S0210000_32.z2;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        selectRelinkAnchorListView.getClass();
        if (z) {
            ToastUtil.centerToast(R.string.__res_0x7f11ad72);
        } else {
            String str = "";
            if (it.isSelected()) {
                ArrayList<String> arrayList = selectRelinkAnchorListView.b;
                String idString = iBaseUser.getIdString();
                if (idString != null) {
                    str = idString;
                }
                arrayList.remove(str);
            } else {
                ArrayList<String> arrayList2 = selectRelinkAnchorListView.b;
                String idString2 = iBaseUser.getIdString();
                if (idString2 != null) {
                    str = idString2;
                }
                arrayList2.add(str);
            }
            InterfaceC1615890s2i interfaceC1615890s2i = selectRelinkAnchorListView.c;
            if (interfaceC1615890s2i != null) {
                interfaceC1615890s2i.onAnchorSelected(selectRelinkAnchorListView.b);
            }
            it.setSelected(!it.isSelected());
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$0(AObjectS23S0210000_32 aObjectS23S0210000_32, Object obj) {
        String str;
        boolean z;
        boolean z2 = aObjectS23S0210000_32.z2;
        IRoom iRoom = (IRoom) aObjectS23S0210000_32.l0;
        C176D c176d = (C176D) aObjectS23S0210000_32.l1;
        AnonymousClass1768.LJJIJIL(z2);
        HashMap map = new HashMap();
        String anchorId = iRoom.getAnchorId();
        anchorId.toString();
        map.put("anchor_id", anchorId);
        map.put("room_id", String.valueOf(iRoom.getId()));
        Context context = c176d.getContext();
        if (context != null) {
            Object systemService = context.getSystemService("window");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
            int rotation = ((WindowManager) systemService).getDefaultDisplay().getRotation();
            if (rotation != 0 && rotation != 2) {
                z = false;
            } else {
                z = true;
            }
            map.put("room_orientation", String.valueOf(z));
        }
        if (!z2) {
            str = "off";
        } else {
            str = "on";
        }
        map.put("gift_guest_switch_type", str);
        map.put("send_gift_scene", "video_anchor_pk");
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("gift_guest_switch", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return Unit.INSTANCE;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public static final Object invoke$1(AObjectS23S0210000_32 aObjectS23S0210000_32, Object obj) {
        String str;
        String str2;
        int rotation;
        boolean z = aObjectS23S0210000_32.z2;
        IRoom iRoom = (IRoom) aObjectS23S0210000_32.l0;
        C176D c176d = (C176D) aObjectS23S0210000_32.l1;
        AnonymousClass1768.LJIL(z);
        HashMap map = new HashMap();
        String anchorId = iRoom.getAnchorId();
        anchorId.toString();
        map.put("anchor_id", anchorId);
        map.put("room_id", String.valueOf(iRoom.getId()));
        Context context = c176d.getContext();
        if (context != null) {
            Object systemService = context.getSystemService("window");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
            WindowManager windowManager = (WindowManager) systemService;
            if (windowManager.getDefaultDisplay() != null && (rotation = windowManager.getDefaultDisplay().getRotation()) != 0 && rotation != 2) {
                str2 = ProfileManager.VERSION;
            } else {
                str2 = "0";
            }
            map.put("room_orientation", str2);
        }
        if (z) {
            str = "on";
        } else {
            str = "off";
        }
        map.put("gift_guest_switch_type", str);
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("gift_guest_switch", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return Unit.INSTANCE;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    public AObjectS23S0210000_32(Object obj, Object obj2, boolean z, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.z2 = z;
    }
}
