package com.bytedance.android.live.liveinteract.interact.audience.fragment.v2;

import X.C0BST;
import X.C0BV2;
import X.C0BV3;
import X.C1621630sBy;
import X.C295760Bbn;
import X.C309360Bxj;
import X.C849740XEz;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.model.PlayerInfoListData;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IMiddlewareHostSocial;
import com.bytedance.android.livesdk.chatroom.model.interact.INoticeInfo;
import com.bytedance.android.livesdk.utils.TimeUtil;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS7S1210000_5;
import kotlin.jvm.internal.ALambdaS889S0100000_5;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes52.dex */
public abstract class BaseTalkInviteListFragmentV2 extends C0BV3 {
    public RecyclerView f;
    public C849740XEz g;
    public TextView h;
    public LinearLayout j;
    public TextView k;

    /* renamed from: m, reason: collision with root package name */
    public boolean f5881m;
    public C0BV2 q;
    public final Function1<String, Boolean> r;
    public final IRoom l = C309360Bxj.LJIIJ().getCurrentRoom();
    public final boolean n = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().isTalkRoomAdmin();
    public boolean o = true;
    public final List<ILinkPlayerInfoBridge> p = new ArrayList();

    public abstract ILinkUserInfoCenter<ILinkPlayerInfoBridge> FV();

    @Override // X.C0BW2, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/live/liveinteract/interact/audience/fragment/v2/BaseTalkInviteListFragmentV2";
    }

    @Override // X.C0BW2, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "BaseTalkInviteListFragmentV2";
    }

    @Override // X.C0BW2
    public final String getTitle() {
        return "";
    }

    @Override // X.C0BW2
    public final float vV() {
        return 100.0f;
    }

    public BaseTalkInviteListFragmentV2() {
        ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
        this.r = new ALambdaS889S0100000_5(this, 44);
    }

    @Override // X.C0BV3
    public final void onFailed(Throwable throwable) {
        C0BV2 c0bv2;
        List<?> list;
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        C849740XEz c849740XEz = this.g;
        if ((c849740XEz == null || (list = c849740XEz.a) == null || list.isEmpty()) && (c0bv2 = this.q) != null) {
            c0bv2.xa();
        }
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        String ownerUserIdString;
        super.onCreate(bundle);
        IRoom iRoom = this.l;
        if (iRoom != null) {
            ownerUserIdString = iRoom.getOwnerUserIdString();
        } else {
            ownerUserIdString = null;
        }
        this.f5881m = Intrinsics.areEqual(ownerUserIdString, ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr());
    }

    @Override // X.C0BV3
    public final void EV(PlayerInfoListData data) {
        List<?> list;
        C0BV2 c0bv2;
        Intrinsics.checkNotNullParameter(data, "data");
        if (getView() == null) {
            return;
        }
        List<ILinkPlayerInfoBridge> playerInfo = data.getPlayerInfo();
        if (playerInfo == null) {
            playerInfo = CollectionsKt__CollectionsKt.emptyList();
        }
        C849740XEz c849740XEz = this.g;
        if (c849740XEz != null) {
            list = c849740XEz.a;
        } else {
            list = null;
        }
        boolean z = true;
        if ((list == null || list.isEmpty()) && (c0bv2 = this.q) != null) {
            c0bv2.eD();
        }
        if (playerInfo != null && !playerInfo.isEmpty()) {
            z = false;
        }
        if (z) {
            LinearLayout linearLayout = this.j;
            if (linearLayout != null) {
                linearLayout.setVisibility(0);
            }
            RecyclerView recyclerView = this.f;
            if (recyclerView != null) {
                recyclerView.setVisibility(8);
            }
            TextView textView = this.k;
            if (textView != null) {
                textView.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119cee));
                return;
            }
            return;
        }
        LinearLayout linearLayout2 = this.j;
        if (linearLayout2 != null) {
            linearLayout2.setVisibility(8);
        }
        RecyclerView recyclerView2 = this.f;
        if (recyclerView2 != null) {
            recyclerView2.setVisibility(0);
        }
        ((ArrayList) this.p).clear();
        ((ArrayList) this.p).addAll(playerInfo);
        C849740XEz c849740XEz2 = this.g;
        if (c849740XEz2 == null) {
            return;
        }
        c849740XEz2.notifyDataSetChanged();
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.f = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.l71);
        this.j = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.l7c);
        this.k = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.l7d);
        this.h = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.l7o);
        this.g = new C849740XEz();
        RecyclerView recyclerView = this.f;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
            recyclerView.setAdapter(this.g);
        }
        C849740XEz c849740XEz = this.g;
        if (c849740XEz != null) {
            c849740XEz.setItems(this.p);
            c849740XEz.LLLLJI(ILinkPlayerInfoBridge.class, new C295760Bbn(this.o, new ALambdaS890S0100000_6(this, 141)));
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [T, com.bytedance.android.livesdkapi.depend.model.live.IRoom] */
    @Override // X.C0BV3
    public final void CV(IBaseUser user, List<? extends INoticeInfo> list) {
        String idString;
        Intrinsics.checkNotNullParameter(user, "user");
        Context context = getContext();
        if (context == null) {
            return;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ?? r0 = this.l;
        if (r0 == 0) {
            return;
        }
        objectRef.element = r0;
        boolean z = C0BST.LIZ;
        int i = 0;
        if (list != null && !list.isEmpty()) {
            boolean needPush = list.get(0).getNeedPush();
            String action = list.get(0).getAction();
            if (action == null) {
                action = "";
            }
            IMiddlewareHostSocial iMiddlewareHostSocial = (IMiddlewareHostSocial) ServiceManager.getService(IMiddlewareHostSocial.class);
            if (iMiddlewareHostSocial != null) {
                iMiddlewareHostSocial.inviteFriendByIM(context, user, new ALambdaS7S1210000_5(objectRef, (Ref.ObjectRef<IRoom>) needPush, (boolean) action, (String) this, (BaseTalkInviteListFragmentV2) 0));
            }
        }
        int i2 = -1;
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge = null;
        for (ILinkPlayerInfoBridge iLinkPlayerInfoBridge2 : this.p) {
            int i3 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            ILinkPlayerInfoBridge iLinkPlayerInfoBridge3 = iLinkPlayerInfoBridge2;
            IBaseUser user2 = iLinkPlayerInfoBridge3.getUser();
            if (user2 != null) {
                idString = user2.getIdString();
            } else {
                idString = null;
            }
            if (Intrinsics.areEqual(idString, user.getIdString())) {
                i2 = i;
                iLinkPlayerInfoBridge = iLinkPlayerInfoBridge3;
            }
            i = i3;
        }
        if (iLinkPlayerInfoBridge == null) {
            return;
        }
        iLinkPlayerInfoBridge.setLastInvitedTimeMillis(TimeUtil.LIZJ());
        C849740XEz c849740XEz = this.g;
        if (c849740XEz != null) {
            c849740XEz.notifyItemChanged(i2);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d39ad, viewGroup, false);
    }
}
