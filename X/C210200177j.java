package X;

import android.text.TextUtils;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.live.api.IFollowInfo;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.177j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C210200177j extends RecyclerView.ViewHolder implements InterfaceC21063717Oe {
    public final InterfaceC210216177z a;
    public final MutableLiveData<C210207177q> b;
    public final C20903816kL c;
    public int d;
    public final InterfaceC20907116ks e;
    public C210184176t f;
    public IRoom g;
    public final HashMap<String, String> h;
    public int i;
    public final AnonymousClass1780 j;

    @Override // X.InterfaceC21063717Oe
    public final String LJIILLIIL() {
        String idStr;
        IRoom iRoom = this.g;
        if (iRoom == null || (idStr = iRoom.getIdStr()) == null) {
            return "";
        }
        return idStr;
    }

    public final boolean h2(IBaseUser iBaseUser) {
        InterfaceC20907116ks interfaceC20907116ks = this.e;
        if (interfaceC20907116ks != null) {
            Iterator<IBaseUser> it = interfaceC20907116ks.getLinkUserCenter().LJFF().iterator();
            while (it.hasNext()) {
                if (TextUtils.equals(C1639270seQ.LIZ(it.next()), C1639270seQ.LIZ(iBaseUser))) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public final boolean i2(IBaseUser iBaseUser) {
        InterfaceC20907116ks interfaceC20907116ks;
        InterfaceC20938316pu interfaceC20938316puLIZIZ = C20901916k2.LIZIZ();
        if (interfaceC20938316puLIZIZ != null && interfaceC20938316puLIZIZ.T1() && (interfaceC20907116ks = this.e) != null) {
            Iterator<IBaseUser> it = interfaceC20907116ks.getLinkUserCenter().LLILII().iterator();
            while (it.hasNext()) {
                if (TextUtils.equals(C1639270seQ.LIZ(it.next()), C1639270seQ.LIZ(iBaseUser))) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // X.InterfaceC21063717Oe
    public final void LJIJI(String panelType) {
        String str;
        String strLJFF;
        String strLIZLLL;
        String strLJIIZILJ;
        String strLIZIZ;
        LiveMode streamType;
        String str2;
        IRoom iRoom;
        IRoom iRoom2;
        IBaseUser owner;
        Intrinsics.checkNotNullParameter(panelType, "panelType");
        C210184176t c210184176t = this.f;
        if (c210184176t != null) {
            str = c210184176t.LJII;
            if (str == null) {
                str = "";
            }
        } else {
            str = "link_banner";
        }
        this.h.put("enter_from", panelType);
        this.h.put("source", str);
        HashMap<String, String> map = this.h;
        C20900016jj c20900016jjLJJJJZI = C20901916k2.LJJJJZI();
        if (c20900016jjLJJJJZI == null) {
            strLJFF = "";
        } else {
            strLJFF = c20900016jjLJJJJZI.LJFF();
        }
        map.put("invite_mode", strLJFF);
        HashMap<String, String> map2 = this.h;
        C20900016jj c20900016jjLJJJJZI2 = C20901916k2.LJJJJZI();
        if (c20900016jjLJJJJZI2 == null) {
            strLIZLLL = "";
        } else {
            strLIZLLL = c20900016jjLJJJJZI2.LIZLLL();
        }
        map2.put("battle_mode", strLIZLLL);
        HashMap<String, String> map3 = this.h;
        C20900016jj c20900016jjLJJJJZI3 = C20901916k2.LJJJJZI();
        if (c20900016jjLJJJJZI3 == null) {
            strLJIIZILJ = "";
        } else {
            strLJIIZILJ = c20900016jjLJJJJZI3.LJIIZILJ();
        }
        map3.put("room_status", strLJIIZILJ);
        HashMap<String, String> map4 = this.h;
        C20900016jj c20900016jjLJJJJZI4 = C20901916k2.LJJJJZI();
        if (c20900016jjLJJJJZI4 == null) {
            strLIZIZ = "";
        } else {
            strLIZIZ = c20900016jjLJJJJZI4.LIZIZ();
        }
        map4.put("connection_sub_type", strLIZIZ);
        HashMap<String, String> map5 = this.h;
        IRoom iRoom3 = this.g;
        LiveMode streamType2 = null;
        if (iRoom3 != null) {
            streamType = iRoom3.getStreamType();
        } else {
            streamType = null;
        }
        LiveMode liveMode = LiveMode.SCREEN_RECORD;
        String str3 = ProfileManager.VERSION;
        if (streamType != liveMode) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        map5.put("is_game", str2);
        HashMap<String, String> map6 = this.h;
        IRoom iRoomLIZ = C20986716xi.LIZ();
        if (iRoomLIZ != null) {
            streamType2 = iRoomLIZ.getStreamType();
        }
        if (streamType2 != liveMode) {
            str3 = "0";
        }
        map6.put("is_anchor_game", str3);
        this.h.put("channel_id", "");
        this.h.put("pk_id", "");
        C210184176t c210184176t2 = this.f;
        if (c210184176t2 != null && (iRoom = c210184176t2.LIZ) != null) {
            this.h.put("watch_uv", String.valueOf(Integer.valueOf(iRoom.getUserCount())));
            C210184176t c210184176t3 = this.f;
            if (c210184176t3 != null && (iRoom2 = c210184176t3.LIZ) != null && iRoom2.getOwner() != null && (owner = iRoom2.getOwner()) != null && owner.getFollowInfo() != null) {
                HashMap<String, String> map7 = this.h;
                IBaseUser owner2 = iRoom2.getOwner();
                Intrinsics.checkNotNull(owner2);
                IFollowInfo followInfo = owner2.getFollowInfo();
                Intrinsics.checkNotNull(followInfo);
                map7.put("recommend_anchor_fans", String.valueOf(followInfo.getFollowerCount()));
            }
        }
        C210184176t c210184176t4 = this.f;
        if (c210184176t4 != null) {
            this.h.put("available_cnt", String.valueOf(Integer.valueOf(c210184176t4.LJIIIZ)));
        }
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(this.h);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_connectioninvite_anchoricon_show", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C210200177j(InterfaceC210216177z uiStyle, AnonymousClass1780 listener) {
        Intrinsics.checkNotNullParameter(uiStyle, "uiStyle");
        Intrinsics.checkNotNullParameter(listener, "listener");
        View view = uiStyle.getView();
        Intrinsics.checkNotNull(view);
        super(view);
        MutableLiveData<C210207177q> mutableLiveData = new MutableLiveData<>();
        this.b = mutableLiveData;
        this.c = C20901916k2.LJIIIZ();
        this.e = C20901916k2.LJIJI();
        this.h = new HashMap<>();
        this.a = uiStyle;
        uiStyle.LIZIZ(mutableLiveData);
        this.j = listener;
    }
}
