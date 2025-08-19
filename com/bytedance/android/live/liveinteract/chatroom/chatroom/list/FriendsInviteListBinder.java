package com.bytedance.android.live.liveinteract.chatroom.chatroom.list;

import X.C0B77;
import X.C0B78;
import X.C0B79;
import X.C0XF0;
import X.C1269204r9;
import X.C293730BWm;
import X.C294120BXz;
import X.C295180Bar;
import X.C849740XEz;
import Y.ACListenerS43S0100000_6;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.list.FriendsInviteListBinder;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.multilink.base.view.HorizontalRecyclerView;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.ss.android.ugc.aweme.R;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class FriendsInviteListBinder extends C0XF0<C0B78, C0B77> {
    public final boolean b;
    public final IRoom c;
    public final boolean d;
    public final boolean e;
    public final Function1<ILinkPlayerInfoBridge, Unit> f;
    public final Function0<Unit> g;
    public final C849740XEz h;
    public boolean i;

    @Override // X.C0XF0
    public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3cef, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        final C0B77 c0b77 = new C0B77(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        HorizontalRecyclerView horizontalRecyclerView = c0b77.a;
        if (horizontalRecyclerView != null) {
            horizontalRecyclerView.setLayoutManager(new LinearLayoutManager(horizontalRecyclerView.getContext(), 0, false));
            horizontalRecyclerView.setAdapter(this.h);
            horizontalRecyclerView.addOnChildAttachStateChangeListener(new RecyclerView.OnChildAttachStateChangeListener() { // from class: X.0B76
                @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
                public final void onChildViewDetachedFromWindow(View view) {
                    Intrinsics.checkNotNullParameter(view, "view");
                }

                @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
                public final void onChildViewAttachedToWindow(View view) {
                    RecyclerView.LayoutManager layoutManager;
                    int itemCount;
                    int childLayoutPosition;
                    String str;
                    String idString;
                    IBaseUser owner;
                    Intrinsics.checkNotNullParameter(view, "view");
                    HorizontalRecyclerView horizontalRecyclerView2 = c0b77.a;
                    Long lValueOf = null;
                    if (horizontalRecyclerView2 != null) {
                        layoutManager = horizontalRecyclerView2.getLayoutManager();
                    } else {
                        layoutManager = null;
                    }
                    if (!(layoutManager instanceof LinearLayoutManager)) {
                        layoutManager = null;
                    }
                    if (layoutManager != null) {
                        itemCount = layoutManager.getItemCount();
                    } else {
                        itemCount = 0;
                    }
                    HorizontalRecyclerView horizontalRecyclerView3 = c0b77.a;
                    if (horizontalRecyclerView3 != null) {
                        childLayoutPosition = horizontalRecyclerView3.getChildLayoutPosition(view);
                    } else {
                        childLayoutPosition = 0;
                    }
                    if (childLayoutPosition == itemCount - 1) {
                        FriendsInviteListBinder friendsInviteListBinder = this;
                        IRoom iRoom = friendsInviteListBinder.c;
                        boolean z = friendsInviteListBinder.d;
                        boolean z2 = friendsInviteListBinder.e;
                        HashMap map = new HashMap();
                        if (iRoom != null && iRoom.isLiveTypeAudio()) {
                            str = "voice_live";
                        } else {
                            str = "video_live";
                        }
                        map.put("live_type", str);
                        if (iRoom == null || (owner = iRoom.getOwner()) == null || (idString = owner.getIdString()) == null) {
                            idString = "";
                        }
                        map.put("anchor_id", idString);
                        if (iRoom != null) {
                            lValueOf = Long.valueOf(iRoom.getId());
                        }
                        map.put("room_id", String.valueOf(lValueOf));
                        map.put("request_page", "invite");
                        if (z) {
                            map.put("user_type", "anchor");
                        } else if (z2) {
                            map.put("user_type", "admin");
                        }
                        C295180Bar.LJJIII(Integer.valueOf(C0BTH.LIZ()), null, map);
                        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_invite_friend_more_button_show", map, new Object[0]);
                    }
                }
            });
        }
        return c0b77;
    }

    @Override // X.C0XF0
    public final void LIZIZ(RecyclerView.ViewHolder viewHolder, C0B78 c0b78) {
        int i;
        C0B77 viewHolder2 = (C0B77) viewHolder;
        C0B78 data = c0b78;
        Intrinsics.checkNotNullParameter(viewHolder2, "viewHolder");
        Intrinsics.checkNotNullParameter(data, "data");
        this.h.a = data.LIZ;
        boolean z = !data.LIZIZ.isEmpty();
        ViewGroup viewGroup = viewHolder2.b;
        if (viewGroup != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            viewGroup.setVisibility(i);
        }
        ViewGroup viewGroup2 = viewHolder2.b;
        if (viewGroup2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup2, new ACListenerS43S0100000_6(viewHolder2, 107));
        }
        if (z && !this.i) {
            C295180Bar.LJIIIZ("", "AI_guest", this.b, true, true, false);
            this.i = true;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FriendsInviteListBinder(boolean z, IRoom iRoom, boolean z2, boolean z3, Function1<? super ILinkPlayerInfoBridge, Unit> onInvite, Function0<Unit> showIMInvitePage) {
        Intrinsics.checkNotNullParameter(onInvite, "onInvite");
        Intrinsics.checkNotNullParameter(showIMInvitePage, "showIMInvitePage");
        this.b = z;
        this.c = iRoom;
        this.d = z2;
        this.e = z3;
        this.f = onInvite;
        this.g = showIMInvitePage;
        C849740XEz c849740XEz = new C849740XEz();
        this.h = c849740XEz;
        c849740XEz.LLLLJI(C0B79.class, new C1269204r9(new ALambdaS837S0100000_6(this, 71)));
        c849740XEz.LLLLJI(C293730BWm.class, new C294120BXz(z, onInvite));
    }
}
