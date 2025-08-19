package X;

import Y.ACListenerS43S0100000_6;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentPagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.liveinteract.plantform.model.LinkPlayerInfo;
import com.bytedance.android.live.livepkaudience.base.LinkPkUserInfoCenter;
import com.bytedance.android.live.livepkaudience.dialog.PkAudienceListApplyDialogFragment;
import com.bytedance.android.live.livepkaudience.dialog.PkWithAudienceSettingDialog;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.live.utils.HostEnv;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.model.interact.LinkInitResult;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.widget.LinkNoScrollViewPager;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.google.android.material.tabs.TabLayout;
import com.ss.android.ugc.aweme.R;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BSp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C292720BSp extends AbstractC292740BSr {
    public static final /* synthetic */ int w = 0;
    public View f;
    public ViewGroup g;
    public LinkNoScrollViewPager h;
    public FragmentPagerAdapter j;
    public boolean k;
    public PkWithAudienceSettingDialog l;

    /* renamed from: m, reason: collision with root package name */
    public PkAudienceListApplyDialogFragment f1399m;
    public C292600BSd n;
    public DataCenter o;
    public int p;
    public Room s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f1400t;
    public String q = "";
    public int r = -1;
    public final C292710BSo u = new InterfaceC1698806eF() { // from class: X.0BSo
        @Override // X.InterfaceC1698806eF
        public final void onChanged(Object obj) {
            Integer num = (Integer) obj;
            if (num != null) {
                if (num.intValue() == 0) {
                    ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.wV(), R.id._78_res_0x7f0a05ab)).setText(R.string.__res_0x7f119abd);
                } else if (num.intValue() == 1) {
                    ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.wV(), R.id._78_res_0x7f0a05ab)).setText(R.string.__res_0x7f119ad2);
                } else {
                    if (num.intValue() != 2) {
                        return;
                    }
                    ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.wV(), R.id._78_res_0x7f0a05ab)).setText(R.string.__res_0x7f11a1f5);
                }
            }
        }
    };
    public final C292730BSq v = new InterfaceC292760BSt<Integer>() { // from class: X.0BSq
        @Override // X.InterfaceC292760BSt
        public final void run(Integer num) throws Resources.NotFoundException {
            Integer num2 = num;
            if (num2 != null) {
                C292720BSp c292720BSp = this.LIZ;
                int iIntValue = num2.intValue();
                LinkNoScrollViewPager linkNoScrollViewPagerXV = c292720BSp.xV();
                if (linkNoScrollViewPagerXV != null) {
                    linkNoScrollViewPagerXV.setCurrentItem(iIntValue);
                }
            }
        }
    };

    @Override // X.AbstractC293330BUy, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/live/livepkaudience/dialog/PkAdminInviteFragment";
    }

    @Override // X.AbstractC293330BUy, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "PkAdminInviteFragment";
    }

    @Override // X.AbstractC293330BUy
    public final String getTitle() {
        return "";
    }

    @Override // X.AbstractC293330BUy
    public final float uV() {
        return 432.0f;
    }

    @Override // X.AbstractC293330BUy
    public final ViewGroup vV() {
        return wV();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDetach() {
        super.onDetach();
        C0C7H.LJIIJ().LJIIIZ(this.u);
    }

    public final ViewGroup wV() {
        ViewGroup viewGroup = this.g;
        if (viewGroup != null) {
            return viewGroup;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mTopView");
        return null;
    }

    public final LinkNoScrollViewPager xV() {
        LinkNoScrollViewPager linkNoScrollViewPager = this.h;
        if (linkNoScrollViewPager != null) {
            return linkNoScrollViewPager;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mViewPager");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void zV() {
        Integer num = (Integer) C0C7H.LJIIJ().LIZIZ;
        if (num != null) {
            if (num.intValue() == 0) {
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(wV(), R.id._78_res_0x7f0a05ab)).setText(R.string.__res_0x7f119abd);
            } else if (num.intValue() == 1) {
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(wV(), R.id._78_res_0x7f0a05ab)).setText(R.string.__res_0x7f119ad2);
            } else if (num.intValue() == 2) {
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(wV(), R.id._78_res_0x7f0a05ab)).setText(R.string.__res_0x7f11a1f5);
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(wV(), R.id._78_res_0x7f0a05ab), new ACListenerS43S0100000_6(this, 203));
        C0C7H.LJIIJ().LJI(this.u);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        LinkPkUserInfoCenter linkUserCenter;
        CopyOnWriteArrayList<LinkPlayerInfo> copyOnWriteArrayList;
        LinkPkUserInfoCenter linkUserCenter2;
        LinkPkUserInfoCenter linkUserCenter3;
        CopyOnWriteArrayList<LinkPlayerInfo> copyOnWriteArrayList2;
        LinkPkUserInfoCenter linkUserCenter4;
        Room room;
        LinkInitResult linkInitResult;
        InterfaceC1162204Zt<Room> room2;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d39c3, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        this.f = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        LinkNoScrollViewPager linkNoScrollViewPager = (LinkNoScrollViewPager) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.zyd);
        Intrinsics.checkNotNullParameter(linkNoScrollViewPager, "<set-?>");
        this.h = linkNoScrollViewPager;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (room2 = roomContextLIZLLL.getRoom()) != null) {
            room2.getValue();
        }
        C0BVC c0bvc = this.c;
        if (c0bvc == null) {
            return null;
        }
        C292730BSq c292730BSq = this.v;
        DataCenter dataCenter = this.o;
        int i = this.r;
        PkAudienceListApplyDialogFragment pkAudienceListApplyDialogFragment = new PkAudienceListApplyDialogFragment();
        pkAudienceListApplyDialogFragment.f5988J = c292730BSq;
        pkAudienceListApplyDialogFragment.c = c0bvc;
        pkAudienceListApplyDialogFragment.u = dataCenter;
        pkAudienceListApplyDialogFragment.L = i;
        this.f1399m = pkAudienceListApplyDialogFragment;
        C0BVC mDialog = this.c;
        Intrinsics.checkNotNullExpressionValue(mDialog, "mDialog");
        DataCenter dataCenter2 = this.o;
        int i2 = this.r;
        boolean z = this.f1400t;
        C292600BSd c292600BSd = new C292600BSd();
        c292600BSd.h = dataCenter2;
        c292600BSd.c = mDialog;
        c292600BSd.k = i2;
        c292600BSd.l = z;
        this.n = c292600BSd;
        final FragmentManager childFragmentManager = getChildFragmentManager();
        this.j = new FragmentPagerAdapter(childFragmentManager) { // from class: X.0B9a
            @Override // androidx.viewpager.widget.PagerAdapter
            public final int getCount() {
                return 2;
            }

            @Override // androidx.fragment.app.FragmentPagerAdapter
            public final Fragment getItem(int i3) {
                if (i3 == 0) {
                    PkAudienceListApplyDialogFragment pkAudienceListApplyDialogFragment2 = this.a.f1399m;
                    if (pkAudienceListApplyDialogFragment2 != null) {
                        return pkAudienceListApplyDialogFragment2;
                    }
                    Intrinsics.throwUninitializedPropertyAccessException("applyDialogFragment");
                    return null;
                }
                C292600BSd c292600BSd2 = this.a.n;
                if (c292600BSd2 != null) {
                    return c292600BSd2;
                }
                Intrinsics.throwUninitializedPropertyAccessException("inviteDialogFragment");
                return null;
            }
        };
        xV().addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: X.0B4f
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrollStateChanged(int i3) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrolled(int i3, float f, int i4) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i3) {
                String str;
                Long lValueOf;
                User owner;
                String idStr;
                Boolean boolValueOf;
                Object obj;
                String idStr2;
                User owner2;
                Room currentRoom = ((ILiveRoomService) ServiceManager.LJIIJ(IRoomService.class)).getCurrentRoom();
                String str2 = "0";
                String str3 = "voice_live";
                String str4 = "apply";
                if (i3 == 0) {
                    PkAudienceListApplyDialogFragment pkAudienceListApplyDialogFragment2 = this.a.f1399m;
                    if (pkAudienceListApplyDialogFragment2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("applyDialogFragment");
                        pkAudienceListApplyDialogFragment2 = null;
                    }
                    if (pkAudienceListApplyDialogFragment2.C) {
                        HashMap map = new HashMap();
                        if (currentRoom != null) {
                            boolValueOf = Boolean.valueOf(currentRoom.isLiveTypeAudio());
                        } else {
                            boolValueOf = null;
                        }
                        Intrinsics.checkNotNull(boolValueOf);
                        if (boolValueOf.booleanValue()) {
                            obj = "voice_live";
                        } else {
                            obj = "video_live";
                        }
                        map.put("live_type", obj);
                        if (currentRoom == null || (owner2 = currentRoom.getOwner()) == null || (idStr2 = owner2.getIdStr()) == null) {
                            idStr2 = "0";
                        }
                        map.put("anchor_id", idStr2);
                        map.put("room_id", String.valueOf(currentRoom.getId()));
                        map.put("request_page", "apply");
                        Pair pairLIZ = C294060BXt.LIZ();
                        map.put(pairLIZ.getFirst(), pairLIZ.getSecond());
                        C297250BeC.LJIIJ(map);
                        C297250BeC.LJIILJJIL(map);
                        C297250BeC.LJIILIIL(Integer.valueOf(C267220ASn.LIZ()), map);
                        C2359291HGy.LIZLLL().sendLog("livesdk_anchor_invite_user_button_show", map, new Object[0]);
                    }
                }
                if (i3 == 1) {
                    HashMap map2 = new HashMap();
                    if (currentRoom == null || !currentRoom.isLiveTypeAudio()) {
                        str3 = "video_live";
                    }
                    map2.put("live_type", str3);
                    if (currentRoom != null && (owner = currentRoom.getOwner()) != null && (idStr = owner.getIdStr()) != null) {
                        str2 = idStr;
                    }
                    map2.put("anchor_id", str2);
                    if (currentRoom != null) {
                        lValueOf = Long.valueOf(currentRoom.getId());
                    } else {
                        lValueOf = null;
                    }
                    map2.put("room_id", String.valueOf(lValueOf));
                    map2.put("request_page", "invite");
                    Pair pairLIZ2 = C294060BXt.LIZ();
                    map2.put(pairLIZ2.getFirst(), pairLIZ2.getSecond());
                    C297250BeC.LJIIJ(map2);
                    C297250BeC.LJIILIIL(Integer.valueOf(C267220ASn.LIZ()), map2);
                    C2359291HGy.LIZLLL().sendLog("livesdk_anchor_invite_user_button_show", map2, new Object[0]);
                }
                if (i3 != 0) {
                    str4 = "invite";
                }
                String str5 = this.a.q;
                String str6 = "seat";
                if (!Intrinsics.areEqual(str5, "seat")) {
                    str6 = "card";
                    if (!Intrinsics.areEqual(str5, "card")) {
                        str6 = "icon";
                    }
                }
                DataCenter dataCenter3 = this.a.o;
                if (dataCenter3 != null) {
                    str = (String) dataCenter3.get("data_task_name_when_open_invite_panel", "");
                } else {
                    str = null;
                }
                Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("live_type", "video_live"), C294060BXt.LIZ(), TuplesKt.to("request_page", str4), TuplesKt.to("enter_from", str6));
                if (!TextUtils.isEmpty(str)) {
                    mapMutableMapOf.put("is_task", ProfileManager.VERSION);
                    Intrinsics.checkNotNull(str);
                    mapMutableMapOf.put("activity_name", str);
                }
                C297250BeC.LJIIJ(mapMutableMapOf);
                C297250BeC.LJIILIIL(Integer.valueOf(C267220ASn.LIZ()), mapMutableMapOf);
                C294060BXt.LJI("anchor_invite_page_show", mapMutableMapOf, new Object[0]);
            }
        });
        LinkNoScrollViewPager linkNoScrollViewPagerXV = xV();
        FragmentPagerAdapter fragmentPagerAdapter = this.j;
        if (fragmentPagerAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPagerAdapter");
            fragmentPagerAdapter = null;
        }
        linkNoScrollViewPagerXV.setAdapter(fragmentPagerAdapter);
        xV().setCurrentItem(this.p);
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d39bd, (ViewGroup) null);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup2 = (ViewGroup) viewInflate;
        Intrinsics.checkNotNullParameter(viewGroup2, "<set-?>");
        this.g = viewGroup2;
        TabLayout tabLayout = (TabLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(wV(), R.id._0tf_res_0x7f0aae86);
        tabLayout.addTab(tabLayout.newTab());
        tabLayout.addTab(tabLayout.newTab());
        View view = this.f;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRoot");
            view = null;
        }
        tabLayout.setupWithViewPager((ViewPager) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zyd));
        TabLayout.Tab tabAt = tabLayout.getTabAt(0);
        if (tabAt != null) {
            tabAt.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119cef));
            tabAt.setTag(C1621630sBy.LJJIII(R.string.__res_0x7f119cef));
        }
        TabLayout.Tab tabAt2 = tabLayout.getTabAt(1);
        if (tabAt2 != null) {
            tabAt2.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119cf6));
            tabAt2.setTag(C1621630sBy.LJJIII(R.string.__res_0x7f119cf6));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(wV(), R.id.xv3), new ACListenerS43S0100000_6(this, 204));
        PluginProperty<Boolean> pluginProperty = LivePluginProperties.VIDEO_TALK_INTEGRATION_GUIDE_SETTING_DOT_SHOWN;
        if (!pluginProperty.LIZ().booleanValue() && (room = this.s) != null && (linkInitResult = room.linkInitResult) != null && linkInitResult.isFirstInit) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(wV(), R.id.xw9).setVisibility(0);
            C289910BHu.LJ(pluginProperty, Boolean.TRUE);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(wV(), R.id.close), new ACListenerS43S0100000_6(this, 205));
        if (this.k) {
            UtilityKotlinExtentionsKt.LJIJI(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(wV(), R.id.lmm));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(wV(), R.id.amz).setVisibility(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(wV(), R.id._78_res_0x7f0a05ab).setVisibility(8);
        } else {
            UtilityKotlinExtentionsKt.LJIJI(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(wV(), R.id.lmm));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(wV(), R.id.amz).setVisibility(8);
            if (HostEnv.LIZIZ()) {
                if (this.r != -1) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(wV(), R.id._78_res_0x7f0a05ab).setVisibility(8);
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(wV(), R.id._78_res_0x7f0a05ab).setVisibility(0);
                    zV();
                }
            } else {
                if (!HostEnv.LIZ()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(wV(), R.id._78_res_0x7f0a05ab).setVisibility(0);
                }
                zV();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(wV(), R.id.close).setVisibility(0);
            }
        }
        DataCenter dataCenter3 = this.o;
        if (dataCenter3 != null) {
            dataCenter3.lambda$put$1("data_video_talk_dot_with_number_show", "");
        }
        if (this.k) {
            InterfaceC316670CMs.r2.getClass();
            InterfaceC316670CMs interfaceC316670CMsLIZ = C316590CMk.LIZ();
            if (interfaceC316670CMsLIZ != null && (linkUserCenter4 = interfaceC316670CMsLIZ.getLinkUserCenter()) != null) {
                linkUserCenter4.g.clear();
                linkUserCenter4.g.addAll(linkUserCenter4.f);
            }
            InterfaceC316670CMs interfaceC316670CMsLIZ2 = C316590CMk.LIZ();
            if (interfaceC316670CMsLIZ2 != null && (linkUserCenter3 = interfaceC316670CMsLIZ2.getLinkUserCenter()) != null && (copyOnWriteArrayList2 = linkUserCenter3.f) != null && copyOnWriteArrayList2.size() == 0) {
                xV().setCurrentItem(1);
            }
        } else {
            InterfaceC294550BZq.q2.getClass();
            InterfaceC294550BZq interfaceC294550BZqLIZ = C294560BZr.LIZ();
            if (interfaceC294550BZqLIZ != null && (linkUserCenter2 = interfaceC294550BZqLIZ.getLinkUserCenter()) != null) {
                linkUserCenter2.g.clear();
                linkUserCenter2.g.addAll(linkUserCenter2.f);
            }
            InterfaceC294550BZq interfaceC294550BZqLIZ2 = C294560BZr.LIZ();
            if (interfaceC294550BZqLIZ2 != null && (linkUserCenter = interfaceC294550BZqLIZ2.getLinkUserCenter()) != null && (copyOnWriteArrayList = linkUserCenter.f) != null && copyOnWriteArrayList.size() == 0) {
                xV().setCurrentItem(1);
            }
        }
        View view2 = this.f;
        if (view2 != null) {
            return view2;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mRoot");
        return null;
    }
}
