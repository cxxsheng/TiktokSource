package com.bytedance.android.live.profile.ui.component;

import X.C0BZY;
import X.C1458150nwI;
import X.C1484600ocx;
import X.C1486650ogG;
import X.C1588110rJu;
import X.C1621630sBy;
import X.C1808406vv;
import X.C274780Aj3;
import X.C951190akc;
import X.C951200akd;
import X.C951210ake;
import X.C951220akf;
import X.C951240akh;
import X.C954840aqV;
import X.InterfaceC1162204Zt;
import X.InterfaceC1591810rPs;
import X.InterfaceC1636390sZm;
import X.InterfaceC953360ao7;
import X.InterfaceC953630aoY;
import android.content.Context;
import android.graphics.drawable.NinePatchDrawable;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.ActivityBadges;
import com.bytedance.android.live.base.model.user.GiftExhibitionHomeStats;
import com.bytedance.android.live.base.model.user.HonorWallUi;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.IBaseUserBase;
import com.bytedance.android.live.base.model.user.NewProfileUser;
import com.bytedance.android.live.base.model.user.ProfileCustomSkin;
import com.bytedance.android.live.base.model.user.ProfileFansClub;
import com.bytedance.android.live.base.model.user.ProfileFansClubData;
import com.bytedance.android.live.base.model.user.ProfileHighScoreSong;
import com.bytedance.android.live.base.model.user.ProfileSkin;
import com.bytedance.android.live.base.model.user.SubscribeInfo;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.LiveCountDisplayUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.profile.ui.base.ComponentType;
import com.bytedance.android.live.profile.ui.base.ProfileContextKt;
import com.bytedance.android.live.profile.ui.component.base.DataAssembler;
import com.bytedance.android.live.revlink.api.ILinkService;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.utils.ResizableImageLoader;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdkapi.depend.model.live.IGroupLiveData;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomOthersData;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes16.dex */
public final class ProfileHonourWallComponent extends DataAssembler<C951210ake> {
    public static final /* synthetic */ int LJIIIZ = 0;
    public final InterfaceC953360ao7 LJI;
    public final Lazy LJII;
    public final int LJIIIIZZ;

    public final InterfaceC953360ao7 LJJI() {
        return this.LJI;
    }

    @Override // X.InterfaceC955240ar9
    public ComponentType getComponentType() {
        return ComponentType.OldHonourWall.INSTANCE;
    }

    @Override // X.InterfaceC955240ar9
    public void LJIIIIZZ(NewProfileUser newUser) {
        Intrinsics.checkNotNullParameter(newUser, "newUser");
        ALogger.i("NewUserProfile_ProfilePre", "ProfileHonourWallComponent update");
    }

    public static final class Companion {
        public static void LIZ(ActivityBadges activityBadges, DataAssembler assembler) {
            List<ActivityBadges.NewProfileBadge> list;
            Intrinsics.checkNotNullParameter(assembler, "assembler");
            if (activityBadges != null && (list = activityBadges.badges) != null) {
                for (ActivityBadges.NewProfileBadge newProfileBadge : list) {
                    Intrinsics.checkNotNull(newProfileBadge);
                    assembler.LJIIIZ(new C951220akf(newProfileBadge));
                }
            }
        }

        public static void LIZIZ(NewProfileUser user, DataAssembler assembler) {
            Intrinsics.checkNotNullParameter(user, "user");
            Intrinsics.checkNotNullParameter(assembler, "assembler");
            String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a3cd);
            Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
            assembler.LJIIJ(new C951210ake(8, strLJJIII, true), new ALambdaS853S0100000_22(user, 343));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProfileHonourWallComponent(InterfaceC953360ao7 hostBehavior, ViewGroup container) {
        super(hostBehavior, container);
        Intrinsics.checkNotNullParameter(hostBehavior, "hostBehavior");
        Intrinsics.checkNotNullParameter(container, "container");
        this.LJI = hostBehavior;
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 344));
        this.LJIIIIZZ = UtilityKotlinExtentionsKt.LJIIJ(109);
    }

    @Override // com.bytedance.android.live.profile.ui.component.base.DataAssembler
    /* renamed from: LJJIFFI, reason: merged with bridge method [inline-methods] */
    public ViewGroup.LayoutParams LJIJI(int i, C951210ake data) {
        int iLJIIJ;
        Intrinsics.checkNotNullParameter(data, "data");
        if (this.LJI.LLIIIL()) {
            return new ViewGroup.LayoutParams(((Number) this.LJII.getValue()).intValue(), UtilityKotlinExtentionsKt.LJIIJ(48));
        }
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(this.LJIIIIZZ, UtilityKotlinExtentionsKt.LJIIJ(48));
        if (i == 0) {
            iLJIIJ = 0;
        } else {
            iLJIIJ = UtilityKotlinExtentionsKt.LJIIJ(8);
        }
        layoutParams.leftMargin = iLJIIJ;
        return layoutParams;
    }

    @Override // com.bytedance.android.live.profile.ui.component.base.DataAssembler
    /* renamed from: LJJ, reason: merged with bridge method [inline-methods] */
    public View LJIILJJIL(C951210ake data, NewProfileUser user) {
        HonorWallUi honorWallUi;
        Map<Integer, HonorWallUi.HonorWallBg> map;
        boolean z;
        boolean z2;
        HonorWallUi honorWallUi2;
        Map<Integer, HonorWallUi.HonorWallBg> map2;
        GiftExhibitionHomeStats giftExhibitionHomeStats;
        C1484600ocx pkLinkUserInfoCenter;
        String str;
        int iLJIILIIL;
        String str2;
        IRoom value;
        IRoomOthersData roomOthers;
        IGroupLiveData groupData;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        String currentUserIdStr;
        int iLJIILIIL2;
        Object obj;
        InterfaceC1162204Zt<IRoom> room;
        IRoom value2;
        Intrinsics.checkNotNullParameter(data, "data");
        String str3 = "user";
        Intrinsics.checkNotNullParameter(user, "user");
        int i = data.LIZ;
        String ownerUserIdString = null;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 5) {
                                if (i != 8) {
                                    return null;
                                }
                                this.LJI.LIZ().il1();
                                final Context context = LJIIZILJ().getContext();
                                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                                return new C951200akd(context) { // from class: X.0aki
                                    public View f;

                                    @Override // X.C951200akd
                                    public int getWallBgUiIndex() {
                                        return 8;
                                    }

                                    public final View getTextLayout() {
                                        return this.f;
                                    }

                                    public final void setTextLayout(View view) {
                                        this.f = view;
                                    }

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(context, null, 0);
                                        Intrinsics.checkNotNullParameter(context, "context");
                                        this.f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContainer().getContext()), R.layout.__res_0x7f0d406c, getContainer(), true);
                                    }

                                    @Override // X.C951200akd, android.view.View
                                    public final boolean onTouchEvent(MotionEvent motionEvent) {
                                        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                                        if (boolValueOf != null) {
                                            boolean zBooleanValue = boolValueOf.booleanValue();
                                            try {
                                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                                    v2.LIZJ(zBooleanValue, motionEvent, this);
                                                    return zBooleanValue;
                                                }
                                            } catch (Exception e) {
                                                CatcherTrace.reportThrowable(e, "c.b.a.l.pr.ui.com3.v.hon1.ProfileHonourWallKtvCardView", "com_bytedance_android_live_profile_ui_component_view_honour_ProfileHonourWallKtvCardView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                                            }
                                            return zBooleanValue;
                                        }
                                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                                    }

                                    @Override // X.C951200akd, X.InterfaceC953320ao3
                                    public final /* bridge */ /* synthetic */ void LIZIZ(C951210ake c951210ake, NewProfileUser newProfileUser) {
                                        LIZIZ(c951210ake, newProfileUser);
                                    }

                                    @Override // X.C951200akd, X.InterfaceC953320ao3
                                    public final /* bridge */ /* synthetic */ void LJFF(C951210ake c951210ake, ProfileSkin profileSkin) {
                                        LJFF(c951210ake, profileSkin);
                                    }

                                    @Override // X.C951200akd
                                    /* renamed from: LJ */
                                    public final void LJFF(C951210ake data2, ProfileSkin skin) {
                                        Intrinsics.checkNotNullParameter(data2, "data");
                                        Intrinsics.checkNotNullParameter(skin, "skin");
                                        super.LJFF(data2, skin);
                                    }

                                    @Override // X.C951200akd
                                    /* renamed from: LIZLLL */
                                    public final void LIZIZ(C951210ake data2, NewProfileUser user2) {
                                        TextView textView;
                                        TextView textView2;
                                        String countStr;
                                        Intrinsics.checkNotNullParameter(data2, "data");
                                        Intrinsics.checkNotNullParameter(user2, "user");
                                        super.LIZIZ(data2, user2);
                                        View view = this.f;
                                        String countSubStr = null;
                                        if (view != null) {
                                            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.content);
                                        } else {
                                            textView = null;
                                        }
                                        View view2 = this.f;
                                        if (view2 != null) {
                                            textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.zcf);
                                        } else {
                                            textView2 = null;
                                        }
                                        C953670aoc.LIZ(textView);
                                        if (textView != null) {
                                            ProfileHighScoreSong profileHighScoreSong = user2.highScoreSong;
                                            if (profileHighScoreSong != null) {
                                                countStr = profileHighScoreSong.getCountStr();
                                            } else {
                                                countStr = null;
                                            }
                                            textView.setText(countStr);
                                        }
                                        if (textView2 != null) {
                                            ProfileHighScoreSong profileHighScoreSong2 = user2.highScoreSong;
                                            if (profileHighScoreSong2 != null) {
                                                countSubStr = profileHighScoreSong2.getCountSubStr();
                                            }
                                            textView2.setText(countSubStr);
                                        }
                                    }
                                };
                            }
                            this.LJI.LIZ().hl1();
                            Context context2 = LJIIZILJ().getContext();
                            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                            return new C951240akh(context2);
                        }
                        this.LJI.LIZ().R31();
                        final Context context3 = LJIIZILJ().getContext();
                        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                        return new C951200akd(context3) { // from class: X.0akm
                            public C951300akn f;

                            @Override // X.C951200akd
                            public int getWallBgUiIndex() {
                                return 4;
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(context3, null, 0);
                                Intrinsics.checkNotNullParameter(context3, "context");
                            }

                            @Override // X.C951200akd, android.view.View
                            public final boolean onTouchEvent(MotionEvent motionEvent) {
                                Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                                if (boolValueOf != null) {
                                    boolean zBooleanValue = boolValueOf.booleanValue();
                                    try {
                                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                            v2.LIZJ(zBooleanValue, motionEvent, this);
                                            return zBooleanValue;
                                        }
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.b.a.l.pr.ui.com3.v.hon1.ProfileSubscribeVIPCardView", "com_bytedance_android_live_profile_ui_component_view_honour_ProfileSubscribeVIPCardView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                                    }
                                    return zBooleanValue;
                                }
                                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                            }

                            @Override // X.C951200akd, X.InterfaceC953320ao3
                            public final /* bridge */ /* synthetic */ void LIZIZ(C951210ake c951210ake, NewProfileUser newProfileUser) {
                                LIZIZ(c951210ake, newProfileUser);
                            }

                            @Override // X.C951200akd, X.InterfaceC953320ao3
                            public final /* bridge */ /* synthetic */ void LJFF(C951210ake c951210ake, ProfileSkin profileSkin) {
                                LJFF(c951210ake, profileSkin);
                            }

                            @Override // X.C951200akd
                            /* renamed from: LJ */
                            public final void LJFF(C951210ake data2, ProfileSkin skin) {
                                ProfileCustomSkin.HonorWallUI honorWallUI;
                                Intrinsics.checkNotNullParameter(data2, "data");
                                Intrinsics.checkNotNullParameter(skin, "skin");
                                ProfileCustomSkin profileCustomSkin = skin.skin;
                                if (profileCustomSkin != null && (honorWallUI = profileCustomSkin.honorWallSkin) != null) {
                                    String str4 = honorWallUI.titleColor;
                                    String color = honorWallUI.contentColor;
                                    C953670aoc.LJ(getTitleView(), str4);
                                    C953670aoc.LJ(getArrowIcon(), str4);
                                    C951300akn c951300akn = this.f;
                                    if (c951300akn != null) {
                                        Intrinsics.checkNotNull(color);
                                        Intrinsics.checkNotNullParameter(color, "color");
                                        C953670aoc.LJ(c951300akn.LIZIZ, color);
                                    }
                                }
                            }

                            @Override // X.C951200akd
                            /* renamed from: LIZLLL */
                            public final void LIZIZ(C951210ake data2, NewProfileUser user2) {
                                TextView textView;
                                Pair<String, String> pairLIZIZ;
                                Intrinsics.checkNotNullParameter(data2, "data");
                                Intrinsics.checkNotNullParameter(user2, "user");
                                super.LIZIZ(data2, user2);
                                C951300akn c951300akn = new C951300akn(getContainer());
                                this.f = c951300akn;
                                SubscribeInfo subscribeInfo = user2.subscribeInfo;
                                C953670aoc.LIZ(c951300akn.LIZJ);
                                if (subscribeInfo == null) {
                                    pairLIZIZ = LiveCountDisplayUtil.LIZIZ(0L);
                                    Intrinsics.checkNotNullExpressionValue(pairLIZIZ, "getNumberWithSuffix(...)");
                                } else {
                                    String str4 = subscribeInfo.memberCountStr;
                                    if (str4 == null) {
                                        if (subscribeInfo.memberCountSubStr == null) {
                                            pairLIZIZ = LiveCountDisplayUtil.LIZIZ(subscribeInfo.memberCount);
                                            Intrinsics.checkNotNullExpressionValue(pairLIZIZ, "getNumberWithSuffix(...)");
                                        }
                                    } else {
                                        TextView textView2 = c951300akn.LIZJ;
                                        if (textView2 != null) {
                                            textView2.setText(str4);
                                        }
                                    }
                                    String str5 = subscribeInfo.memberCountSubStr;
                                    if (str5 == null || (textView = c951300akn.LIZLLL) == null) {
                                        return;
                                    }
                                    textView.setText(str5);
                                    return;
                                }
                                TextView textView3 = c951300akn.LIZJ;
                                if (textView3 != null) {
                                    String str6 = (String) pairLIZIZ.first;
                                    str6.toString();
                                    textView3.setText(str6);
                                }
                                TextView textView4 = c951300akn.LIZLLL;
                                if (textView4 != null) {
                                    Object[] objArr = new Object[1];
                                    Object obj2 = pairLIZIZ.second;
                                    if (obj2 == null) {
                                        obj2 = "";
                                    }
                                    objArr[0] = obj2;
                                    textView4.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f11a796, objArr));
                                }
                            }
                        };
                    }
                    if (LJIIZILJ().getChildCount() >= 6) {
                        return null;
                    }
                    Context context4 = LJIIZILJ().getContext();
                    Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                    return new C951190akc(context4);
                }
                if (!C1808406vv.LIZ() || (giftExhibitionHomeStats = user.giftExhibitionInfo) == null) {
                    return null;
                }
                if (giftExhibitionHomeStats.unlightedNum <= 0 && (giftExhibitionHomeStats == null || giftExhibitionHomeStats.lightedNum <= 0)) {
                    return null;
                }
                InterfaceC953630aoY iPkAudienceLinkOutServiceProxy = C0BZY.LIZJ().getIPkAudienceLinkOutServiceProxy();
                if (iPkAudienceLinkOutServiceProxy != null) {
                    pkLinkUserInfoCenter = iPkAudienceLinkOutServiceProxy.getPkLinkUserInfoCenter();
                } else {
                    pkLinkUserInfoCenter = null;
                }
                C1458150nwI linkUserInfoCenter = C0BZY.LIZJ().getIInteractService().getLinkUserInfoCenter();
                HashMap map3 = new HashMap();
                map3.put("card_type", "old");
                if (this.LJI.getTargetType() == 1) {
                    str = "normal_entrance";
                } else {
                    str = "nabob_sponsor";
                }
                map3.put("giftwall_entrance_type", str);
                InterfaceC1591810rPs interfaceC1591810rPsLIZ = C0BZY.LIZ();
                if (interfaceC1591810rPsLIZ != null && (room = interfaceC1591810rPsLIZ.getRoom()) != null && (value2 = room.getValue()) != null) {
                    ownerUserIdString = value2.getOwnerUserIdString();
                }
                IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
                if (iMiddlewareUserService != null && (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) != null && (currentUserIdStr = iMiddlewareUserCenterUser.getCurrentUserIdStr()) != null) {
                    if (pkLinkUserInfoCenter != null) {
                        iLJIILIIL2 = pkLinkUserInfoCenter.LJIIIZ(currentUserIdStr);
                    } else if (linkUserInfoCenter != null) {
                        iLJIILIIL2 = linkUserInfoCenter.LJIILIIL(currentUserIdStr);
                    } else {
                        iLJIILIIL2 = -1;
                    }
                    if (Intrinsics.areEqual(ownerUserIdString, currentUserIdStr)) {
                        obj = "anchor";
                    } else if (iLJIILIIL2 != -1) {
                        obj = "guest";
                    } else {
                        List<IBaseUser> groupMemberList = ((InterfaceC1636390sZm) C1486650ogG.LIZJ(InterfaceC1636390sZm.class)).getGroupMemberList();
                        if (groupMemberList == null) {
                            obj = "user";
                        } else {
                            Iterator<T> it = groupMemberList.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                }
                                Object next = it.next();
                                if (Intrinsics.areEqual(((IBaseUserBase) next).getIdString(), currentUserIdStr)) {
                                    if (next != null) {
                                        obj = "group_member";
                                    }
                                }
                            }
                            obj = "user";
                        }
                    }
                    map3.put("user_type", obj);
                }
                String idStr = user.baseProfileInfo.getIdStr();
                Intrinsics.checkNotNullExpressionValue(idStr, "<get-idStr>(...)");
                if (pkLinkUserInfoCenter != null) {
                    iLJIILIIL = pkLinkUserInfoCenter.LJIIIZ(idStr);
                } else if (linkUserInfoCenter != null) {
                    idStr.toString();
                    iLJIILIIL = linkUserInfoCenter.LJIILIIL(idStr);
                } else {
                    iLJIILIIL = -1;
                }
                idStr.toString();
                if (Intrinsics.areEqual(ownerUserIdString, idStr)) {
                    str3 = "anchor";
                } else if (iLJIILIIL != -1) {
                    str3 = "guest";
                } else {
                    List<IBaseUser> groupMemberList2 = ((InterfaceC1636390sZm) C1486650ogG.LIZJ(InterfaceC1636390sZm.class)).getGroupMemberList();
                    if (groupMemberList2 != null) {
                        Iterator<T> it2 = groupMemberList2.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                break;
                            }
                            Object next2 = it2.next();
                            if (Intrinsics.areEqual(((IBaseUserBase) next2).getIdString(), idStr)) {
                                if (next2 != null) {
                                    map3.put("group_member_id", idStr);
                                    str3 = "group_member";
                                }
                            }
                        }
                    }
                }
                map3.put("to_user_type", str3);
                C954840aqV c954840aqVLIZIZ = this.LJI.LIZIZ();
                if (c954840aqVLIZIZ != null && ProfileContextKt.LJI(c954840aqVLIZIZ)) {
                    str2 = "open_package";
                } else {
                    str2 = LiveAudienceAvatarConfig.DEFAULT;
                }
                map3.put("show_from", str2);
                InterfaceC1162204Zt<IRoom> room2 = C0BZY.LIZ().getRoom();
                if (room2 != null && (value = room2.getValue()) != null && (roomOthers = value.getRoomOthers()) != null && (groupData = roomOthers.getGroupData()) != null && groupData.getIsGroupLive() == 1) {
                    map3.put("is_grouped_lived", ProfileManager.VERSION);
                }
                ((ILinkService) C1486650ogG.LIZJ(ILinkService.class)).getRevenueLinkDataHolder();
                MiddlewareLiveLogger.inst().sendLog("livesdk_giftwall_profile_card_show", map3, C1588110rJu.LIZ(), IRoom.class, C274780Aj3.class);
                final Context context5 = LJIIZILJ().getContext();
                Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
                return new C951200akd(context5) { // from class: X.0akj
                    public C951270akk f;

                    @Override // X.C951200akd
                    public int getWallBgUiIndex() {
                        return 3;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(context5, null, 0);
                        Intrinsics.checkNotNullParameter(context5, "context");
                    }

                    @Override // X.C951200akd, android.view.View
                    public final boolean onTouchEvent(MotionEvent motionEvent) {
                        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                        if (boolValueOf != null) {
                            boolean zBooleanValue = boolValueOf.booleanValue();
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    v2.LIZJ(zBooleanValue, motionEvent, this);
                                    return zBooleanValue;
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.l.pr.ui.com3.v.hon1.ProfileGiftExhibitionCardView", "com_bytedance_android_live_profile_ui_component_view_honour_ProfileGiftExhibitionCardView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                            }
                            return zBooleanValue;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                    }

                    @Override // X.C951200akd, X.InterfaceC953320ao3
                    public final /* bridge */ /* synthetic */ void LIZIZ(C951210ake c951210ake, NewProfileUser newProfileUser) {
                        LIZIZ(c951210ake, newProfileUser);
                    }

                    @Override // X.C951200akd, X.InterfaceC953320ao3
                    public final /* bridge */ /* synthetic */ void LJFF(C951210ake c951210ake, ProfileSkin profileSkin) {
                        LJFF(c951210ake, profileSkin);
                    }

                    @Override // X.C951200akd
                    /* renamed from: LJ */
                    public final void LJFF(C951210ake data2, ProfileSkin skin) {
                        ProfileCustomSkin.HonorWallUI honorWallUI;
                        Intrinsics.checkNotNullParameter(data2, "data");
                        Intrinsics.checkNotNullParameter(skin, "skin");
                        ProfileCustomSkin profileCustomSkin = skin.skin;
                        if (profileCustomSkin != null && (honorWallUI = profileCustomSkin.honorWallSkin) != null) {
                            String str4 = honorWallUI.titleColor;
                            C953670aoc.LJ(getTitleView(), str4);
                            C953670aoc.LJ(getArrowIcon(), str4);
                            C951270akk c951270akk = this.f;
                            if (c951270akk != null) {
                                String str5 = honorWallUI.contentColor;
                                C953670aoc.LJ(c951270akk.LIZIZ, str5);
                                C953670aoc.LJ(c951270akk.LIZJ, str5);
                                C953670aoc.LJ(c951270akk.LIZLLL, str5);
                            }
                        }
                    }

                    @Override // X.C951200akd
                    /* renamed from: LIZLLL */
                    public final void LIZIZ(C951210ake data2, NewProfileUser user2) {
                        int i2;
                        Intrinsics.checkNotNullParameter(data2, "data");
                        Intrinsics.checkNotNullParameter(user2, "user");
                        super.LIZIZ(data2, user2);
                        GiftExhibitionHomeStats giftExhibitionHomeStats2 = user2.giftExhibitionInfo;
                        if (giftExhibitionHomeStats2 != null) {
                            C951270akk c951270akk = new C951270akk(getContainer());
                            int i3 = giftExhibitionHomeStats2.lightedNum;
                            int i4 = giftExhibitionHomeStats2.unlightedNum + i3;
                            C953670aoc.LIZ(c951270akk.LIZIZ);
                            C953670aoc.LIZ(c951270akk.LIZLLL);
                            TextView textView = c951270akk.LIZIZ;
                            if (textView != null) {
                                textView.setText(String.valueOf(i3));
                            }
                            TextView textView2 = c951270akk.LIZLLL;
                            if (textView2 != null) {
                                textView2.setText(String.valueOf(i4));
                            }
                            ImageView imageView = c951270akk.LJ;
                            if (imageView != null) {
                                if (i3 == i4 && i3 != 0) {
                                    i2 = 0;
                                } else {
                                    i2 = 4;
                                }
                                imageView.setVisibility(i2);
                            }
                            this.f = c951270akk;
                        }
                    }
                };
            }
            if (!new SettingKey<Boolean>() { // from class: X.0aoW
                {
                    Boolean bool = Boolean.TRUE;
                }
            }.getValue().booleanValue() || ((honorWallUi2 = user.honorWallUi) != null && (map2 = honorWallUi2.bgs) != null && map2.get(2) != null)) {
                if (this.LJI.LIZJ() == 1 && this.LJI.getTargetType() == 2) {
                    z = true;
                } else {
                    z = false;
                }
                if (this.LJI.LIZJ() == 0 && this.LJI.getTargetType() == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                SubscribeInfo subscribeInfo = user.subscribeInfo;
                if (subscribeInfo != null && subscribeInfo.isMember && !z && !z2) {
                    this.LJI.LIZ().R31();
                }
                final Context context6 = LJIIZILJ().getContext();
                Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
                return new C951200akd(context6) { // from class: X.0akp
                    public C951330akq f;
                    public int g;

                    @Override // X.C951200akd
                    public int getWallBgUiIndex() {
                        return this.g;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(context6, null, 0);
                        Intrinsics.checkNotNullParameter(context6, "context");
                        this.g = 2;
                    }

                    @Override // X.C951200akd, android.view.View
                    public final boolean onTouchEvent(MotionEvent motionEvent) {
                        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                        if (boolValueOf != null) {
                            boolean zBooleanValue = boolValueOf.booleanValue();
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    v2.LIZJ(zBooleanValue, motionEvent, this);
                                    return zBooleanValue;
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.l.pr.ui.com3.v.hon1.ProfileFansClubCardView", "com_bytedance_android_live_profile_ui_component_view_honour_ProfileFansClubCardView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                            }
                            return zBooleanValue;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                    }

                    @Override // X.C951200akd, X.InterfaceC953320ao3
                    public final /* bridge */ /* synthetic */ void LIZIZ(C951210ake c951210ake, NewProfileUser newProfileUser) {
                        LIZIZ(c951210ake, newProfileUser);
                    }

                    @Override // X.C951200akd, X.InterfaceC953320ao3
                    public final /* bridge */ /* synthetic */ void LJFF(C951210ake c951210ake, ProfileSkin profileSkin) {
                        LJFF(c951210ake, profileSkin);
                    }

                    @Override // X.C951200akd
                    /* renamed from: LJ */
                    public final void LJFF(C951210ake data2, ProfileSkin skin) {
                        ProfileCustomSkin.HonorWallUI honorWallUI;
                        Intrinsics.checkNotNullParameter(data2, "data");
                        Intrinsics.checkNotNullParameter(skin, "skin");
                        ProfileCustomSkin profileCustomSkin = skin.skin;
                        if (profileCustomSkin != null && (honorWallUI = profileCustomSkin.honorWallSkin) != null) {
                            String str4 = honorWallUI.titleColor;
                            String color = honorWallUI.contentColor;
                            C953670aoc.LJ(getTitleView(), str4);
                            C953670aoc.LJ(getArrowIcon(), str4);
                            C951330akq c951330akq = this.f;
                            if (c951330akq != null) {
                                Intrinsics.checkNotNull(color);
                                Intrinsics.checkNotNullParameter(color, "color");
                                C953670aoc.LJ(c951330akq.LIZLLL, color);
                                C953670aoc.LJ(c951330akq.LJ, color);
                                C953670aoc.LJ(c951330akq.LJFF, color);
                            }
                        }
                    }

                    @Override // X.C951200akd
                    /* renamed from: LIZLLL */
                    public final void LIZIZ(C951210ake data2, NewProfileUser user2) {
                        boolean zIsShopFansClubMode;
                        final IImageModel toShowIcon;
                        ProfileFansClubData data3;
                        ProfileFansClubData data4;
                        ProfileFansClubData.ProfileUserBadge profileUserBadge;
                        ProfileFansClubData data5;
                        ProfileFansClubData data6;
                        ProfileFansClubData.ProfileUserBadge profileUserBadge2;
                        InterfaceC1162204Zt<IRoom> room3;
                        IRoom value3;
                        IRoomAuthStatus roomAuthStatus;
                        Intrinsics.checkNotNullParameter(data2, "data");
                        Intrinsics.checkNotNullParameter(user2, "user");
                        InterfaceC1591810rPs interfaceC1591810rPsLIZ2 = C0BZY.LIZ();
                        boolean z3 = false;
                        if (interfaceC1591810rPsLIZ2 != null && (room3 = interfaceC1591810rPsLIZ2.getRoom()) != null && (value3 = room3.getValue()) != null && (roomAuthStatus = value3.getRoomAuthStatus()) != null) {
                            zIsShopFansClubMode = roomAuthStatus.isShopFansClubMode();
                            if (zIsShopFansClubMode) {
                                this.g = 6;
                            }
                        } else {
                            zIsShopFansClubMode = false;
                        }
                        super.LIZIZ(data2, user2);
                        if (!(data2 instanceof C951340akr)) {
                            return;
                        }
                        C951330akq c951330akq = new C951330akq(getContainer());
                        this.f = c951330akq;
                        if (((C951340akr) data2).LIZLLL) {
                            if (zIsShopFansClubMode) {
                                c951330akq.LIZ(user2.shopFansClub);
                                return;
                            } else {
                                c951330akq.LIZ(user2.fansClub);
                                return;
                            }
                        }
                        final String str4 = null;
                        if (zIsShopFansClubMode) {
                            ProfileFansClub profileFansClub = user2.shopFansClub;
                            if (profileFansClub != null && (data6 = profileFansClub.getData()) != null && (profileUserBadge2 = data6.badge) != null) {
                                toShowIcon = profileUserBadge2.getToShowShopFansClubIcon();
                            } else {
                                toShowIcon = null;
                            }
                            ProfileFansClub profileFansClub2 = user2.shopFansClub;
                            if (profileFansClub2 != null && (data5 = profileFansClub2.getData()) != null) {
                                str4 = data5.clubName;
                            }
                        } else {
                            ProfileFansClub profileFansClub3 = user2.fansClub;
                            if (profileFansClub3 != null && (data4 = profileFansClub3.getData()) != null && (profileUserBadge = data4.badge) != null) {
                                toShowIcon = profileUserBadge.getToShowIcon();
                            } else {
                                toShowIcon = null;
                            }
                            ProfileFansClub profileFansClub4 = user2.fansClub;
                            if (profileFansClub4 != null && (data3 = profileFansClub4.getData()) != null) {
                                str4 = data3.clubName;
                            }
                        }
                        final C951330akq c951330akq2 = this.f;
                        if (c951330akq2 == null) {
                            return;
                        }
                        SubscribeInfo subscribeInfo2 = user2.subscribeInfo;
                        if (subscribeInfo2 != null) {
                            z3 = subscribeInfo2.isMember;
                        }
                        if (toShowIcon == null) {
                            if (z3) {
                                TextView textView = c951330akq2.LJ;
                                if (textView != null) {
                                    UtilityKotlinExtentionsKt.LJIL(textView);
                                }
                            } else {
                                TextView textView2 = c951330akq2.LIZLLL;
                                if (textView2 != null) {
                                    UtilityKotlinExtentionsKt.LJIL(textView2);
                                }
                            }
                            View view = c951330akq2.LIZIZ;
                            if (view == null) {
                                return;
                            }
                            UtilityKotlinExtentionsKt.LJIJJ(view);
                            return;
                        }
                        View view2 = c951330akq2.LIZIZ;
                        if (view2 == null) {
                            return;
                        }
                        TimonTransmit.android_view_View_post(view2, new Runnable() { // from class: X.0aoS
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                IImageModel iImageModel = toShowIcon;
                                if (iImageModel == null) {
                                    return;
                                }
                                ResizableImageLoader.Companion companion = ResizableImageLoader.LIZLLL;
                                final C951330akq c951330akq3 = c951330akq2;
                                View view3 = c951330akq3.LIZIZ;
                                final String str5 = str4;
                                InterfaceC1606730rnw interfaceC1606730rnw = new InterfaceC1606730rnw() { // from class: X.0aoR
                                    @Override // X.InterfaceC1606730rnw
                                    public final void onFail() {
                                    }

                                    @Override // X.InterfaceC1606730rnw
                                    public final void LIZ(NinePatchDrawable ninePatchDrawable) {
                                        ViewGroup.LayoutParams layoutParams;
                                        Intrinsics.checkNotNullParameter(ninePatchDrawable, "ninePatchDrawable");
                                        View view4 = c951330akq3.LIZIZ;
                                        if (view4 != null && (layoutParams = view4.getLayoutParams()) != null) {
                                            layoutParams.height = C1621630sBy.LIZJ(16.0f);
                                        }
                                        TextView textView3 = c951330akq3.LIZJ;
                                        if (textView3 != null) {
                                            String str6 = str5;
                                            if (str6 == null) {
                                                str6 = "";
                                            }
                                            textView3.setText(str6);
                                        }
                                    }
                                };
                                companion.getClass();
                                ResizableImageLoader.Companion.LIZ(view3, iImageModel, interfaceC1606730rnw, 0.0f);
                            }
                        });
                    }
                };
            }
            return null;
        }
        if (new SettingKey<Boolean>() { // from class: X.0aoX
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue() && ((honorWallUi = user.honorWallUi) == null || (map = honorWallUi.bgs) == null || map.get(1) == null)) {
            return null;
        }
        final Context context7 = LJIIZILJ().getContext();
        Intrinsics.checkNotNullExpressionValue(context7, "getContext(...)");
        return new C951200akd(context7) { // from class: X.0akg
            public final HSImageView f;

            @Override // X.C951200akd
            public int getWallBgUiIndex() {
                return 1;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context7, null, 0);
                Intrinsics.checkNotNullParameter(context7, "context");
                HSImageView hSImageView = new HSImageView(context7);
                this.f = hSImageView;
                FrameLayout container = getContainer();
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                layoutParams.topMargin = UtilityKotlinExtentionsKt.LJIIJ(3);
                container.addView(hSImageView, layoutParams);
            }

            @Override // X.C951200akd, android.view.View
            public final boolean onTouchEvent(MotionEvent motionEvent) {
                Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                if (boolValueOf != null) {
                    boolean zBooleanValue = boolValueOf.booleanValue();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            v2.LIZJ(zBooleanValue, motionEvent, this);
                            return zBooleanValue;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.l.pr.ui.com3.v.hon1.ProfileLevelCardView", "com_bytedance_android_live_profile_ui_component_view_honour_ProfileLevelCardView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }

            @Override // X.C951200akd, X.InterfaceC953320ao3
            public final /* bridge */ /* synthetic */ void LIZIZ(C951210ake c951210ake, NewProfileUser newProfileUser) {
                LIZIZ(c951210ake, newProfileUser);
            }

            @Override // X.C951200akd
            /* renamed from: LIZLLL */
            public final void LIZIZ(C951210ake data2, NewProfileUser user2) {
                List<String> urls;
                Intrinsics.checkNotNullParameter(data2, "data");
                Intrinsics.checkNotNullParameter(user2, "user");
                super.LIZIZ(data2, user2);
                IImageModel iImageModel = user2.grade;
                if (iImageModel != null && (urls = iImageModel.getUrls()) != null && (!urls.isEmpty())) {
                    int iLIZJ = C1621630sBy.LIZJ(iImageModel.getWidth());
                    int iLIZJ2 = C1621630sBy.LIZJ(iImageModel.getHeight());
                    HSImageView hSImageView = this.f;
                    ViewGroup.LayoutParams layoutParams = hSImageView.getLayoutParams();
                    layoutParams.width = iLIZJ;
                    layoutParams.height = iLIZJ2;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(hSImageView, layoutParams);
                    ImageLoader.LJFF(this.f, iImageModel);
                }
            }
        };
    }
}
