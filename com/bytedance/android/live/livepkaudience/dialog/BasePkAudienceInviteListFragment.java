package com.bytedance.android.live.livepkaudience.dialog;

import X.C05F3;
import X.C0B99;
import X.C0BP1;
import X.C0BXL;
import X.C0BXO;
import X.C0BXV;
import X.C0BXW;
import X.C0XF0;
import X.C1621630sBy;
import X.C1686406cF;
import X.C1752906my;
import X.C267220ASn;
import X.C293950BXi;
import X.C293960BXj;
import X.C293980BXl;
import X.C293990BXm;
import X.C294000BXn;
import X.C294010BXo;
import X.C294060BXt;
import X.C294090BXw;
import X.C294340BYv;
import X.C297250BeC;
import X.C849740XEz;
import X.C981103lm;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.banner.BannerWidget;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.model.LinkPlayerInfo;
import com.bytedance.android.live.liveinteract.plantform.model.PlayerInfoListData;
import com.bytedance.android.live.livepkaudience.base.LinkPkUserInfoCenter;
import com.bytedance.android.live.livepkaudience.view.PkOnlineFriendsCircleContainer;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.live.utils.HostEnv;
import com.bytedance.android.livehostapi.business.IHostSocial;
import com.bytedance.android.livehostapi.business.IMiddlewareHostSocial;
import com.bytedance.android.livesdk.config.LIVE_ENABLE_ANCHOR_INVITE_FRIENDS;
import com.bytedance.android.livesdk.config.LIVE_ENABLE_AUDIENCE_INVITE_FRIENDS;
import com.bytedance.android.livesdk.message.linker.utils.ModelXCastToKt;
import com.bytedance.android.livesdk.utils.TimeUtil;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Lists;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.WidgetManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.ALambdaS479S0200000_6;
import kotlin.jvm.internal.ALambdaS531S0200000_6;
import kotlin.jvm.internal.ALambdaS889S0100000_5;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt___SequencesKt;

/* loaded from: classes52.dex */
public abstract class BasePkAudienceInviteListFragment extends C0BXO {
    public static final /* synthetic */ int A = 0;
    public RecyclerView f;
    public C849740XEz g;
    public LinearLayout h;
    public LinearLayout j;
    public Room l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f5986m;
    public View o;
    public TextView p;
    public TextView q;
    public View r;
    public PkOnlineFriendsCircleContainer s;
    public int w;
    public boolean x;
    public BannerWidget y;
    public final LinkedList<Object> k = new LinkedList<>();
    public final boolean n = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().isTalkRoomAdmin();

    /* renamed from: t, reason: collision with root package name */
    public final List<C294000BXn> f5987t = new ArrayList();
    public final List<LinkPlayerInfo> u = new ArrayList();
    public final List<C0BXW> v = new ArrayList();
    public final Function1<String, Boolean> z = new ALambdaS889S0100000_5(this, 72);

    public abstract LinkPkUserInfoCenter CV();

    public abstract boolean EV();

    public abstract DataCenter HV();

    @Override // X.AbstractC293330BUy, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/live/livepkaudience/dialog/BasePkAudienceInviteListFragment";
    }

    @Override // X.AbstractC293330BUy, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "BasePkAudienceInviteListFragment";
    }

    @Override // X.AbstractC293330BUy
    public String getTitle() {
        return "";
    }

    @Override // X.AbstractC293330BUy
    public float uV() {
        return UtilityKotlinExtentionsKt.LJIIJJI(C1752906my.LIZJ(C1621630sBy.LJI()) * 1.2f) - 48;
    }

    public final boolean FV() {
        CopyOnWriteArrayList<LinkPlayerInfo> copyOnWriteArrayList;
        String idString;
        String idString2 = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUser().getIdString();
        LinkPkUserInfoCenter linkPkUserInfoCenterCV = CV();
        if (linkPkUserInfoCenterCV != null && (copyOnWriteArrayList = linkPkUserInfoCenterCV.d) != null && !copyOnWriteArrayList.isEmpty()) {
            Iterator<LinkPlayerInfo> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                IBaseUser user = it.next().getUser();
                if (user != null) {
                    idString = user.getIdString();
                } else {
                    idString = null;
                }
                if (Intrinsics.areEqual(idString, idString2)) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    @Deprecated(message = "Deprecated in Java")
    public final void setUserVisibleHint(boolean z) {
        BannerWidget bannerWidget;
        super.setUserVisibleHint(z);
        RecyclerView recyclerView = this.f;
        if (recyclerView != null) {
            recyclerView.setNestedScrollingEnabled(z);
        }
        RecyclerView recyclerView2 = this.f;
        if (recyclerView2 != null) {
            recyclerView2.requestLayout();
        }
        if (z && (bannerWidget = this.y) != null) {
            bannerWidget.Ig();
        }
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        String idStr;
        User owner;
        super.onCreate(bundle);
        Room currentRoom = ((ILiveRoomService) ServiceManager.LJIIJ(IRoomService.class)).getCurrentRoom();
        this.l = currentRoom;
        if (currentRoom != null && (owner = currentRoom.getOwner()) != null) {
            idStr = owner.getIdStr();
        } else {
            idStr = null;
        }
        this.f5986m = Intrinsics.areEqual(idStr, ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUser().getIdString());
    }

    @Override // X.C0BXO
    public final void onFailed(Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        if (getView() == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(throwable);
        LinearLayout linearLayout = this.j;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        RecyclerView recyclerView = this.f;
        if (recyclerView != null) {
            recyclerView.setVisibility(8);
        }
        LinearLayout linearLayout2 = this.h;
        if (linearLayout2 != null) {
            linearLayout2.setVisibility(0);
        }
    }

    public final void GV(boolean z) {
        boolean zBooleanValue;
        boolean z2 = this.f5986m;
        boolean z3 = false;
        if (LiveFlavorUtils.isDouyin) {
            if (z2) {
                Boolean value = LIVE_ENABLE_ANCHOR_INVITE_FRIENDS.INSTANCE.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                zBooleanValue = value.booleanValue();
            } else {
                Boolean value2 = LIVE_ENABLE_AUDIENCE_INVITE_FRIENDS.INSTANCE.getValue();
                Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
                zBooleanValue = value2.booleanValue();
            }
            if (zBooleanValue) {
                C0BXL c0bxl = (C0BXL) this.e;
                if (this.f5986m || C267220ASn.LIZLLL()) {
                    z3 = true;
                }
                c0bxl.LIZLLL(z3, z);
                return;
            }
        }
        ((C0BXL) this.e).LJ(false);
    }

    @Override // X.C0BXO
    public final void AV(List<? extends IMiddlewareHostSocial.InviteFriendsConfig.Friend> invitedList) {
        Room room;
        String idString;
        Intrinsics.checkNotNullParameter(invitedList, "invitedList");
        Context context = getContext();
        if (context == null || (room = this.l) == null) {
            return;
        }
        ((IMiddlewareHostSocial) ServiceManager.LJIIJ(IHostSocial.class)).inviteFriendsByIM(context, invitedList, new ALambdaS479S0200000_6(room, this, 53));
        Set set = SequencesKt___SequencesKt.toSet(SequencesKt___SequencesKt.map(SequencesKt___SequencesKt.filter(CollectionsKt___CollectionsKt.asSequence(invitedList), AFLambdaS358S0000000_6.get$arr$(BalanceExecutionNormalLow.ID)), AFLambdaS358S0000000_6.get$arr$(161)));
        Sequence<C0BXW> sequenceFilter = SequencesKt___SequencesKt.filter(CollectionsKt___CollectionsKt.asSequence(this.k), AFLambdaS358S0000000_6.get$arr$(159));
        Intrinsics.checkNotNull(sequenceFilter, "null cannot be cast to non-null type kotlin.sequences.Sequence<R of kotlin.sequences.SequencesKt___SequencesKt.filterIsInstance>");
        for (C0BXW c0bxw : sequenceFilter) {
            IBaseUser user = c0bxw.LIZ.getUser();
            if (user != null) {
                idString = user.getIdString();
            } else {
                idString = null;
            }
            if (set.contains(String.valueOf(idString))) {
                c0bxw.LIZ.lastInvitedTimeMillis = TimeUtil.LIZJ();
            }
        }
        C849740XEz c849740XEz = this.g;
        if (c849740XEz != null) {
            c849740XEz.notifyDataSetChanged();
        }
    }

    @Override // X.C0BXO
    public final void wV(List<? extends LinkPlayerInfo> linkPlayerInfos) {
        String idString;
        Intrinsics.checkNotNullParameter(linkPlayerInfos, "linkPlayerInfos");
        if (getView() == null) {
            return;
        }
        String currentUserIdStr = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr();
        ArrayList arrayList = new ArrayList();
        for (Object obj : linkPlayerInfos) {
            IBaseUser user = ((LinkPlayerInfo) obj).getUser();
            if (user != null) {
                idString = user.getIdString();
            } else {
                idString = null;
            }
            if (!Intrinsics.areEqual(idString, currentUserIdStr)) {
                arrayList.add(obj);
            }
        }
        if (Lists.isEmpty(arrayList)) {
            ((C0BXL) this.e).LJFF();
            return;
        }
        this.k.clear();
        this.k.addAll(arrayList);
        C849740XEz c849740XEz = this.g;
        if (c849740XEz != null) {
            c849740XEz.notifyDataSetChanged();
        }
        RecyclerView recyclerView = this.f;
        if (recyclerView != null) {
            recyclerView.setVisibility(0);
        }
        LinearLayout linearLayout = this.j;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        LinearLayout linearLayout2 = this.h;
        if (linearLayout2 == null) {
            return;
        }
        linearLayout2.setVisibility(8);
    }

    @Override // X.C0BXO
    public final void xV(C0BXV body) {
        User owner;
        Intrinsics.checkNotNullParameter(body, "body");
        LinearLayout linearLayout = this.j;
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
        }
        LinearLayout linearLayout2 = this.h;
        if (linearLayout2 != null) {
            linearLayout2.setVisibility(8);
        }
        RecyclerView recyclerView = this.f;
        if (recyclerView != null) {
            recyclerView.setVisibility(8);
        }
        Room room = this.l;
        if ((room != null && (owner = room.getOwner()) != null && owner.getSecret() == 1) || (!this.f5986m && this.n)) {
            View view = this.r;
            if (view != null) {
                view.setVisibility(0);
            }
            PkOnlineFriendsCircleContainer pkOnlineFriendsCircleContainer = this.s;
            if (pkOnlineFriendsCircleContainer != null) {
                pkOnlineFriendsCircleContainer.setVisibility(8);
                return;
            }
            return;
        }
        List<C1686406cF> list = body.LIZ;
        if (list != null) {
            if (Lists.isEmpty(list)) {
                View view2 = this.r;
                if (view2 != null) {
                    view2.setVisibility(0);
                }
                TextView textView = this.p;
                if (textView != null) {
                    textView.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119b65));
                }
            } else {
                View view3 = this.r;
                if (view3 != null) {
                    view3.setVisibility(8);
                }
                PkOnlineFriendsCircleContainer pkOnlineFriendsCircleContainer2 = this.s;
                if (pkOnlineFriendsCircleContainer2 != null) {
                    pkOnlineFriendsCircleContainer2.LIZ(list);
                }
                PkOnlineFriendsCircleContainer pkOnlineFriendsCircleContainer3 = this.s;
                if (pkOnlineFriendsCircleContainer3 != null) {
                    pkOnlineFriendsCircleContainer3.setVisibility(0);
                }
                TextView textView2 = this.p;
                if (textView2 != null) {
                    textView2.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119b69));
                }
            }
        }
        TextView textView3 = this.q;
        if (textView3 != null) {
            textView3.setText(body.LIZIZ);
        }
        TextView textView4 = this.p;
        if (textView4 != null) {
            textView4.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119b69));
        }
        TextView textView5 = this.p;
        if (textView5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView5, C05F3.LIZ(500L, new ALambdaS890S0100000_6(this, 454)));
        }
    }

    @Override // X.C0BXO
    public final void zV(User user) {
        Room room;
        String idString;
        Intrinsics.checkNotNullParameter(user, "user");
        Context context = getContext();
        if (context == null || (room = this.l) == null) {
            return;
        }
        ((IMiddlewareHostSocial) ServiceManager.LJIIJ(IHostSocial.class)).inviteFriendByIM(context, user, new ALambdaS479S0200000_6(room, this, 52));
        int i = -1;
        if (!((ArrayList) this.v).isEmpty()) {
            Iterator<Object> it = this.k.iterator();
            int i2 = 0;
            LinkPlayerInfo linkPlayerInfo = null;
            while (it.hasNext()) {
                Object next = it.next();
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                if (next instanceof C0BXW) {
                    C0BXW c0bxw = (C0BXW) next;
                    IBaseUser user2 = c0bxw.LIZ.getUser();
                    if (user2 != null) {
                        idString = user2.getIdString();
                    } else {
                        idString = null;
                    }
                    if (Intrinsics.areEqual(idString, user.getIdString())) {
                        linkPlayerInfo = c0bxw.LIZ;
                        i = i2;
                    }
                }
                i2 = i3;
            }
            if (linkPlayerInfo != null) {
                if (linkPlayerInfo.isActive && linkPlayerInfo.listUserType == 2) {
                    linkPlayerInfo.isInviting = true;
                }
                linkPlayerInfo.lastInvitedTimeMillis = TimeUtil.LIZJ();
            }
        }
        C849740XEz c849740XEz = this.g;
        if (c849740XEz != null) {
            c849740XEz.notifyItemChanged(i);
        }
    }

    @Override // X.C0BXO
    public final void BV(PlayerInfoListData data) {
        boolean z;
        String str;
        String str2;
        LinkPlayerInfo linkPlayerInfo;
        Intrinsics.checkNotNullParameter(data, "data");
        if (getView() == null) {
            return;
        }
        List<ILinkPlayerInfoBridge> playerInfo = data.getPlayerInfo();
        if (playerInfo != null && !playerInfo.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            LinearLayout linearLayout = this.j;
            if (linearLayout != null) {
                linearLayout.setVisibility(0);
            }
            LinearLayout linearLayout2 = this.h;
            if (linearLayout2 != null) {
                linearLayout2.setVisibility(8);
            }
            RecyclerView recyclerView = this.f;
            if (recyclerView != null) {
                recyclerView.setVisibility(8);
                return;
            }
            return;
        }
        if (((ArrayList) this.u).size() + ((ArrayList) this.v).size() + ((ArrayList) this.f5987t).size() == ModelXCastToKt.castToRealModelList(data.getPlayerInfo()).size()) {
            return;
        }
        LinearLayout linearLayout3 = this.j;
        if (linearLayout3 != null) {
            linearLayout3.setVisibility(8);
        }
        LinearLayout linearLayout4 = this.h;
        if (linearLayout4 != null) {
            linearLayout4.setVisibility(8);
        }
        RecyclerView recyclerView2 = this.f;
        if (recyclerView2 != null) {
            recyclerView2.setVisibility(0);
        }
        ((ArrayList) this.f5987t).clear();
        ((ArrayList) this.u).clear();
        ((ArrayList) this.v).clear();
        this.w = 0;
        List<ILinkPlayerInfoBridge> playerInfo2 = data.getPlayerInfo();
        if (playerInfo2 == null) {
            playerInfo2 = CollectionsKt__CollectionsKt.emptyList();
        }
        for (ILinkPlayerInfoBridge iLinkPlayerInfoBridge : playerInfo2) {
            int listUserType = iLinkPlayerInfoBridge.getListUserType();
            if (listUserType == 1) {
                Object model = ModelXCastToKt.toModel(iLinkPlayerInfoBridge);
                if (model != null) {
                    ((ArrayList) this.u).add(model);
                }
            } else if (listUserType == 2 && (linkPlayerInfo = (LinkPlayerInfo) ModelXCastToKt.toModel(iLinkPlayerInfoBridge)) != null) {
                ((ArrayList) this.v).add(new C0BXW(linkPlayerInfo));
            }
        }
        LinkedList<Object> linkedList = this.k;
        linkedList.clear();
        linkedList.add(C293980BXl.LIZ);
        this.w++;
        if (!((ArrayList) this.u).isEmpty()) {
            if (((ArrayList) this.u).size() > 3) {
                linkedList.addAll(((ArrayList) this.u).subList(0, 3));
                this.w += 3;
                linkedList.add(C293990BXm.LIZ);
                if (this.f5986m) {
                    C294060BXt.LJ(EV());
                }
            } else {
                linkedList.addAll(this.u);
                this.w += ((ArrayList) this.u).size();
            }
        }
        if (!((ArrayList) this.v).isEmpty()) {
            linkedList.addAll(this.v);
        }
        C849740XEz c849740XEz = this.g;
        if (c849740XEz != null) {
            c849740XEz.notifyDataSetChanged();
        }
        boolean zEV = EV();
        DataCenter dataCenterHV = HV();
        if (dataCenterHV != null) {
            str = (String) dataCenterHV.get("data_task_name_when_open_invite_panel", "");
        } else {
            str = null;
        }
        if (!C294060BXt.LIZIZ()) {
            HashMap map = new HashMap();
            C297250BeC.LJIIIZ(Integer.valueOf(((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene()), map);
            C297250BeC.LJIILIIL(Integer.valueOf(((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene()), map);
            if (zEV) {
                str2 = "voice_live";
            } else {
                str2 = "video_live";
            }
            map.put("live_type", str2);
            map.put("enter_from", "live_detail");
            map.put("user_type", "link_user");
            if (!TextUtils.isEmpty(str)) {
                map.put("is_task", ProfileManager.VERSION);
                Intrinsics.checkNotNull(str);
                map.put("activity_name", str);
            }
            C294060BXt.LJI("livesdk_anchor_connection_invite_show", map, new Object[0]);
        }
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        String strLJJIII;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.f = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.weg);
        this.h = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.error);
        this.j = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.hsp);
        this.g = new C849740XEz();
        RecyclerView recyclerView = this.f;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
            recyclerView.setAdapter(this.g);
            if (this.f5986m || this.n) {
                recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.0BXN
                    public static final int f = C1621630sBy.LIZJ(32.0f);
                    public static final int g = C1621630sBy.LIZJ(16.0f);
                    public static final int h = C1621630sBy.LIZJ(60.0f);
                    public static final int i = C1621630sBy.LIZJ(14.0f);
                    public final Paint a;
                    public final Paint b;
                    public final Paint c;
                    public final Rect d = new Rect();
                    public final boolean e = false;

                    {
                        Paint paint = new Paint(1);
                        this.a = paint;
                        paint.setColor(-1);
                        Paint paint2 = new Paint(1);
                        this.b = paint2;
                        float f2 = i;
                        paint2.setTextSize(f2);
                        paint2.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"));
                        Paint paint3 = new Paint(1);
                        this.c = paint3;
                        paint3.setTextSize(f2);
                        paint3.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#57161823"));
                    }

                    public final String LIZLLL(int i2, List list) {
                        Object obj = list.get(i2);
                        if (!(obj instanceof LinkPlayerInfo) && !(obj instanceof C293990BXm) && !(obj instanceof C293950BXi)) {
                            if (list.get(i2) instanceof C294000BXn) {
                                return C1621630sBy.LJJIII(R.string.__res_0x7f119cd5);
                            }
                            if (list.get(i2) instanceof C0BXW) {
                                return C1621630sBy.LJJIII(R.string.__res_0x7f119cd6);
                            }
                            return "";
                        }
                        return C1621630sBy.LJJIII(R.string.__res_0x7f119cd4);
                    }

                    public final boolean LJ(int i2, List list) {
                        if (i2 != 0 && i2 < list.size()) {
                            if (list.get(i2) instanceof LinkPlayerInfo) {
                                return !(list.get(i2 - 1) instanceof LinkPlayerInfo);
                            }
                            if (!(list.get(i2) instanceof C0BXW)) {
                                return false;
                            }
                            return !(list.get(i2 - 1) instanceof C0BXW);
                        }
                        if (!this.e) {
                            return false;
                        }
                        return true;
                    }

                    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                    public final void onDraw(Canvas canvas, RecyclerView recyclerView2, RecyclerView.State state) {
                        String str;
                        if (recyclerView2.getAdapter() != null) {
                            List<?> list = ((C849740XEz) recyclerView2.getAdapter()).a;
                            int childCount = recyclerView2.getChildCount();
                            for (int i2 = 0; i2 < childCount; i2++) {
                                View childAt = recyclerView2.getChildAt(i2);
                                int childLayoutPosition = recyclerView2.getChildLayoutPosition(childAt);
                                if (LJ(childLayoutPosition, list)) {
                                    int top = childAt.getTop();
                                    int i3 = f;
                                    canvas.drawRect(0.0f, top - i3, recyclerView2.getWidth(), childAt.getTop(), this.a);
                                    this.b.getTextBounds(LIZLLL(childLayoutPosition, list), 0, LIZLLL(childLayoutPosition, list).length(), this.d);
                                    canvas.drawText(LIZLLL(childLayoutPosition, list), g, (childAt.getTop() - (i3 / 2)) + (this.d.height() / 2), this.b);
                                    Object obj = list.get(childLayoutPosition);
                                    if (!(obj instanceof LinkPlayerInfo) && !(obj instanceof C293990BXm) && !(obj instanceof C293950BXi)) {
                                        str = "";
                                    } else {
                                        str = "贡献排序";
                                    }
                                    canvas.drawText(str, (childAt.getRight() - r2) - h, (childAt.getTop() - (i3 / 2)) + (this.d.height() / 2), this.c);
                                }
                            }
                        }
                    }

                    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                    public final void onDrawOver(Canvas canvas, RecyclerView recyclerView2, RecyclerView.State state) {
                        if (recyclerView2.getAdapter() != null && recyclerView2.getLayoutManager() != null) {
                            List<?> list = ((C849740XEz) recyclerView2.getAdapter()).a;
                            int iFindFirstVisibleItemPosition = ((LinearLayoutManager) recyclerView2.getLayoutManager()).findFirstVisibleItemPosition();
                            if (recyclerView2.findViewHolderForAdapterPosition(iFindFirstVisibleItemPosition) != null) {
                                View view2 = recyclerView2.findViewHolderForAdapterPosition(iFindFirstVisibleItemPosition).itemView;
                                if (LJ(iFindFirstVisibleItemPosition + 1, list)) {
                                    if (iFindFirstVisibleItemPosition != 0) {
                                        canvas.drawRect(0.0f, view2.getTop() - recyclerView2.getWidth(), recyclerView2.getWidth(), Math.min(f, view2.getBottom()), this.a);
                                        this.b.getTextBounds(LIZLLL(iFindFirstVisibleItemPosition, list), 0, LIZLLL(iFindFirstVisibleItemPosition, list).length(), this.d);
                                        canvas.drawText(LIZLLL(iFindFirstVisibleItemPosition, list), g, ((this.d.height() / 2) - (r6 / 2)) + r5, this.b);
                                    }
                                } else if (iFindFirstVisibleItemPosition != 0) {
                                    canvas.drawRect(0.0f, 0.0f, recyclerView2.getWidth(), f, this.a);
                                    this.b.getTextBounds(LIZLLL(iFindFirstVisibleItemPosition, list), 0, LIZLLL(iFindFirstVisibleItemPosition, list).length(), this.d);
                                    canvas.drawText(LIZLLL(iFindFirstVisibleItemPosition, list), g, (r5 / 2) + (this.d.height() / 2), this.b);
                                }
                                canvas.save();
                            }
                        }
                    }

                    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                    public final void getItemOffsets(Rect rect, View view2, RecyclerView recyclerView2, RecyclerView.State state) {
                        if (recyclerView2.getAdapter() != null) {
                            if (LJ(recyclerView2.getChildLayoutPosition(view2), ((C849740XEz) recyclerView2.getAdapter()).a)) {
                                rect.top = f;
                            }
                        }
                    }
                });
            }
        }
        C849740XEz c849740XEz = this.g;
        if (c849740XEz != null) {
            c849740XEz.a = this.k;
            c849740XEz.LLLLJI(C293980BXl.class, new C0B99(EV(), new ALambdaS531S0200000_6(this, view, 25)));
            c849740XEz.LLLLJI(C294010BXo.class, new C0XF0<C294010BXo, C981103lm>() { // from class: X.03ll
                @Override // X.C0XF0
                public final void LIZIZ(RecyclerView.ViewHolder holder, C294010BXo item) {
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    Intrinsics.checkNotNullParameter(item, "item");
                    View view2 = holder.itemView;
                    Intrinsics.checkNotNull(view2, "null cannot be cast to non-null type android.widget.TextView");
                    item.getClass();
                    ((TextView) view2).setText((CharSequence) null);
                }

                @Override // X.C0XF0
                public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
                    Intrinsics.checkNotNullParameter(inflater, "inflater");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3d01, parent, false);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                    return new RecyclerView.ViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate) { // from class: X.03lm
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                            Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "itemView");
                        }
                    };
                }
            });
            c849740XEz.LLLLJI(C0BXW.class, new C294340BYv(EV(), new ALambdaS890S0100000_6(this, 456)));
            c849740XEz.LLLLJI(C293990BXm.class, new C294090BXw(new Function0<Unit>() { // from class: com.bytedance.android.live.livepkaudience.dialog.BasePkAudienceInviteListFragment$onViewCreated$2$3
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    BasePkAudienceInviteListFragment basePkAudienceInviteListFragment = this.this$0;
                    basePkAudienceInviteListFragment.k.remove(basePkAudienceInviteListFragment.w);
                    BasePkAudienceInviteListFragment basePkAudienceInviteListFragment2 = this.this$0;
                    if (basePkAudienceInviteListFragment2.f5986m) {
                        C294060BXt.LIZLLL(basePkAudienceInviteListFragment2.EV());
                    }
                    if (((ArrayList) this.this$0.u).size() > 10) {
                        BasePkAudienceInviteListFragment basePkAudienceInviteListFragment3 = this.this$0;
                        basePkAudienceInviteListFragment3.k.addAll(basePkAudienceInviteListFragment3.w, ((ArrayList) basePkAudienceInviteListFragment3.u).subList(3, 10));
                        BasePkAudienceInviteListFragment basePkAudienceInviteListFragment4 = this.this$0;
                        int i = basePkAudienceInviteListFragment4.w + 7;
                        basePkAudienceInviteListFragment4.w = i;
                        basePkAudienceInviteListFragment4.k.add(i, new C293950BXi(((ArrayList) basePkAudienceInviteListFragment4.u).size() - 10));
                        BasePkAudienceInviteListFragment basePkAudienceInviteListFragment5 = this.this$0;
                        if (basePkAudienceInviteListFragment5.f5986m) {
                            C294060BXt.LJ(basePkAudienceInviteListFragment5.EV());
                        }
                    } else {
                        BasePkAudienceInviteListFragment basePkAudienceInviteListFragment6 = this.this$0;
                        LinkedList<Object> linkedList = basePkAudienceInviteListFragment6.k;
                        int i2 = basePkAudienceInviteListFragment6.w;
                        ArrayList arrayList = (ArrayList) basePkAudienceInviteListFragment6.u;
                        linkedList.addAll(i2, arrayList.subList(3, arrayList.size()));
                        BasePkAudienceInviteListFragment basePkAudienceInviteListFragment7 = this.this$0;
                        basePkAudienceInviteListFragment7.w += ((ArrayList) basePkAudienceInviteListFragment7.u).size() - 3;
                    }
                    C849740XEz c849740XEz2 = this.this$0.g;
                    if (c849740XEz2 != null) {
                        c849740XEz2.notifyDataSetChanged();
                    }
                    return Unit.INSTANCE;
                }
            }));
            c849740XEz.LLLLJI(C293950BXi.class, new C293960BXj(new Function0<Unit>() { // from class: com.bytedance.android.live.livepkaudience.dialog.BasePkAudienceInviteListFragment$onViewCreated$2$4
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    BasePkAudienceInviteListFragment basePkAudienceInviteListFragment = this.this$0;
                    if (basePkAudienceInviteListFragment.f5986m) {
                        C294060BXt.LIZLLL(basePkAudienceInviteListFragment.EV());
                    }
                    BasePkAudienceInviteListFragment basePkAudienceInviteListFragment2 = this.this$0;
                    basePkAudienceInviteListFragment2.k.remove(basePkAudienceInviteListFragment2.w);
                    BasePkAudienceInviteListFragment basePkAudienceInviteListFragment3 = this.this$0;
                    LinkedList<Object> linkedList = basePkAudienceInviteListFragment3.k;
                    int i = basePkAudienceInviteListFragment3.w;
                    ArrayList arrayList = (ArrayList) basePkAudienceInviteListFragment3.u;
                    linkedList.addAll(i, arrayList.subList(10, arrayList.size()));
                    BasePkAudienceInviteListFragment basePkAudienceInviteListFragment4 = this.this$0;
                    basePkAudienceInviteListFragment4.w += ((ArrayList) basePkAudienceInviteListFragment4.u).size() - 10;
                    C849740XEz c849740XEz2 = this.this$0.g;
                    if (c849740XEz2 != null) {
                        c849740XEz2.notifyDataSetChanged();
                    }
                    return Unit.INSTANCE;
                }
            }));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vt6), C05F3.LIZ(500L, new ALambdaS890S0100000_6(this, 457)));
        this.o = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._33h_res_0x7f0ac302);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.l7__res_0x7f0a5234);
        if (!this.f5986m && this.n) {
            textView.setVisibility(8);
        }
        textView.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119b65));
        textView.setBackground(ContextCompat.getDrawable(textView.getContext(), R.drawable.__res_0x7f086550));
        this.p = textView;
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_hint);
        if (HostEnv.LIZIZ()) {
            strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119cc9);
        } else {
            strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119b6a);
        }
        textView2.setText(strLJJIII);
        this.q = textView2;
        this.r = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.hoe);
        this.s = (PkOnlineFriendsCircleContainer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.jlh);
        if (this.x) {
            this.y = new BannerWidget(((ILiveRoomService) ServiceManager.LJIIJ(IRoomService.class)).getCurrentRoom(), 22L, "invite_connection_panel", null, new C0BP1() { // from class: X.0BXP
                @Override // X.C0BP1
                public final void LIZ(Map map, boolean z) {
                }

                @Override // X.C0BP1
                public final boolean LIZIZ() {
                    return this.LIZ.getUserVisibleHint();
                }
            });
            WidgetManager.of(this, view).load(R.id.iu__res_0x7f0a3cdd, this.y);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d39a9, viewGroup, false);
    }
}
