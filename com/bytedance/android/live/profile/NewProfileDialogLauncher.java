package com.bytedance.android.live.profile;

import X.AnonymousClass0835;
import X.C076L;
import X.C0BZU;
import X.C0BZY;
import X.C0BZZ;
import X.C1430760nE7;
import X.C1957607et;
import X.C787200Unb;
import X.C944720aaB;
import X.C954740aqL;
import X.C955460arV;
import X.C956690atU;
import X.C957190auI;
import X.C957240auN;
import X.C957450aui;
import X.C957480aul;
import X.InterfaceC1162204Zt;
import X.InterfaceC2244641CmZ;
import X.InterfaceC956770atc;
import X.InterfaceC957100au9;
import Y.AConsumerS109S0100000_22;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.android.live.base.exception.ApiException;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.base.model.user.BaseProfileInfo;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.NewProfileUser;
import com.bytedance.android.live.base.model.user.ProfileFollowInfo;
import com.bytedance.android.live.base.model.user.UserProfileDataResp;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.core.network.CustomApiServerException;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.profile.NewLiveProfileDialogFragment;
import com.bytedance.android.live.profile.NewProfileDialogLauncher;
import com.bytedance.android.live.profile.monitor.DataType;
import com.bytedance.android.live.profile.monitor.EndType;
import com.bytedance.android.live.profile.monitor.ProfileMonitor;
import com.bytedance.android.live.profile.monitor.TimeType;
import com.bytedance.android.live.profile.mysteriousman.MysteriousManDialogFragment;
import com.bytedance.android.live.profile.p008enum.ProfileMode;
import com.bytedance.android.live.profile.repository.NewProfileApi;
import com.bytedance.android.live.service.prerequest.PreRequestManager;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.chatroom.event.NewLiveProfileDialogShowEvent;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.event.FollowStatusDataErrorEvent;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function13;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class NewProfileDialogLauncher {
    public static final /* synthetic */ int LJ = 0;
    public boolean LIZ;
    public boolean LIZIZ;
    public LiveDialogFragment LIZJ;
    public final Function13<ProfileMonitor, FragmentActivity, IRoom, DataCenter, Boolean, IBaseUser, Integer, String, UserProfileEvent, ProfileMode, Long, Function3<? super ProfileMode, ? super InterfaceC2244641CmZ, ? super FragmentManager, Unit>, Function1<? super ProfileMode, Unit>, Consumer<C1430760nE7<UserProfileDataResp, UserProfileDataResp.UserProfileExtra>>> LIZLLL = new Function13<ProfileMonitor, FragmentActivity, IRoom, DataCenter, Boolean, IBaseUser, Integer, String, UserProfileEvent, ProfileMode, Long, Function3<? super ProfileMode, ? super InterfaceC2244641CmZ, ? super FragmentManager, ? extends Unit>, Function1<? super ProfileMode, ? extends Unit>, Consumer<C1430760nE7<UserProfileDataResp, UserProfileDataResp.UserProfileExtra>>>() { // from class: com.bytedance.android.live.profile.NewProfileDialogLauncher$success$1
        {
            super(13);
        }

        @Override // kotlin.jvm.functions.Function13
        public /* bridge */ /* synthetic */ Consumer<C1430760nE7<UserProfileDataResp, UserProfileDataResp.UserProfileExtra>> invoke(ProfileMonitor profileMonitor, FragmentActivity fragmentActivity, IRoom iRoom, DataCenter dataCenter, Boolean bool, IBaseUser iBaseUser, Integer num, String str, UserProfileEvent userProfileEvent, ProfileMode profileMode, Long l, Function3<? super ProfileMode, ? super InterfaceC2244641CmZ, ? super FragmentManager, ? extends Unit> function3, Function1<? super ProfileMode, ? extends Unit> function1) {
            ProfileMonitor profileMonitor2 = profileMonitor;
            IRoom room = iRoom;
            UserProfileEvent event = userProfileEvent;
            ProfileMode requestProfileMode = profileMode;
            l.longValue();
            Intrinsics.checkNotNullParameter(profileMonitor2, "profileMonitor");
            Intrinsics.checkNotNullParameter(room, "room");
            Intrinsics.checkNotNullParameter(event, "event");
            Intrinsics.checkNotNullParameter(requestProfileMode, "requestProfileMode");
            return new Consumer(event, this.this$0, room, profileMonitor2, dataCenter, bool.booleanValue(), iBaseUser, num.intValue(), str, requestProfileMode) { // from class: X.0aug
                public final /* synthetic */ UserProfileEvent b;
                public final /* synthetic */ NewProfileDialogLauncher c;
                public final /* synthetic */ IRoom d;
                public final /* synthetic */ ProfileMonitor e;
                public final /* synthetic */ DataCenter f;
                public final /* synthetic */ boolean g;
                public final /* synthetic */ IBaseUser h;
                public final /* synthetic */ String i;
                public final /* synthetic */ ProfileMode j;

                {
                    this.i = str;
                    this.j = requestProfileMode;
                }

                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    String currentUserIdStr;
                    String idString;
                    boolean z;
                    ProfileFollowInfo profileFollowInfo;
                    String idString2;
                    NewProfileUser newProfileUser;
                    NewLiveProfileDialogFragment newLiveProfileDialogFragment;
                    IMiddlewareUserCenter iMiddlewareUserCenterUser;
                    C1430760nE7 c1430760nE7 = (C1430760nE7) obj;
                    if (c1430760nE7 != null && this.a != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("livesdk_new_profile_load_success_");
                        String str2 = c1430760nE7.logId;
                        if (str2 == null) {
                            str2 = "";
                        }
                        sb.append(str2);
                        ALogger.i("NewProfileDialogLauncher", StringBuilderCache.release(sb));
                        C955460arV.LIZ(c1430760nE7);
                        IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
                        if (iMiddlewareUserService == null || (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) == null || (currentUserIdStr = iMiddlewareUserCenterUser.getCurrentUserIdStr()) == null) {
                            currentUserIdStr = GeckoXAdapter.INVALID_BUCKET_ID;
                        }
                        UserProfileEvent userProfileEvent2 = this.b;
                        IBaseUser iBaseUser2 = userProfileEvent2.user;
                        if (iBaseUser2 == null) {
                            idString = userProfileEvent2.getUserIdStr();
                        } else {
                            idString = iBaseUser2.getIdString();
                        }
                        NewProfileDialogLauncher newProfileDialogLauncher = this.c;
                        Intrinsics.checkNotNull(idString);
                        IRoom iRoom2 = this.d;
                        newProfileDialogLauncher.getClass();
                        if (C957480aul.LIZ && Intrinsics.areEqual(currentUserIdStr, idString) && !Intrinsics.areEqual(currentUserIdStr, iRoom2.getOwnerUserIdString())) {
                            z = true;
                        } else {
                            z = false;
                        }
                        NewProfileDialogLauncher newProfileDialogLauncher2 = this.c;
                        C956690atU c956690atU = NewLiveProfileDialogFragment.Companion;
                        ProfileMonitor profileMonitor3 = this.e;
                        DataCenter dataCenter2 = this.f;
                        boolean z2 = this.g;
                        IRoom iRoom3 = this.d;
                        String str3 = this.i;
                        UserProfileEvent userProfileEvent3 = this.b;
                        ProfileMode profileMode2 = this.j;
                        c956690atU.getClass();
                        newProfileDialogLauncher2.LJ(C956690atU.LIZ(profileMonitor3, dataCenter2, z2, iRoom3, str3, userProfileEvent3, c1430760nE7, 0L, profileMode2, z));
                        LiveDialogFragment liveDialogFragment = this.c.LIZJ;
                        String idString3 = null;
                        if ((liveDialogFragment instanceof NewLiveProfileDialogFragment) && (newLiveProfileDialogFragment = (NewLiveProfileDialogFragment) liveDialogFragment) != null) {
                            newLiveProfileDialogFragment.setInteractLogLabel(this.b.interactLogLabel);
                            newLiveProfileDialogFragment.setIsPreOpen(true);
                        }
                        FragmentManager supportFragmentManager = this.a.getSupportFragmentManager();
                        ProfileMonitor profileMonitor4 = this.e;
                        NewProfileDialogLauncher newProfileDialogLauncher3 = this.c;
                        profileMonitor4.LJIIIIZZ(TimeType.OpenPreLoadPanel);
                        LiveDialogFragment liveDialogFragment2 = newProfileDialogLauncher3.LIZJ;
                        if (liveDialogFragment2 != null) {
                            Intrinsics.checkNotNull(supportFragmentManager);
                            liveDialogFragment2.show(supportFragmentManager, "NewLiveProfileDialogFragment");
                        }
                        RxBus rxBusLIZJ = RxBus.LIZJ();
                        NewLiveProfileDialogShowEvent newLiveProfileDialogShowEvent = new NewLiveProfileDialogShowEvent(true);
                        newLiveProfileDialogShowEvent.setDialog(new WeakReference<>(this.c.LIZJ));
                        rxBusLIZJ.LIZ(newLiveProfileDialogShowEvent);
                        RxBus rxBusLIZJ2 = RxBus.LIZJ();
                        UserProfileDataResp userProfileDataResp = (UserProfileDataResp) c1430760nE7.data;
                        if (userProfileDataResp != null && (newProfileUser = userProfileDataResp.profileUser) != null) {
                            profileFollowInfo = newProfileUser.followInfo;
                        } else {
                            profileFollowInfo = null;
                        }
                        FollowStatusDataErrorEvent.FollowDataSource followDataSource = FollowStatusDataErrorEvent.FollowDataSource.PROFILE_FOLLOW;
                        String str4 = c1430760nE7.logId;
                        IBaseUser owner = this.d.getOwner();
                        if (owner != null) {
                            idString3 = owner.getIdString();
                        }
                        UserProfileEvent userProfileEvent4 = this.b;
                        IBaseUser iBaseUser3 = userProfileEvent4.user;
                        if (iBaseUser3 == null) {
                            idString2 = userProfileEvent4.getUserIdStr();
                        } else {
                            idString2 = iBaseUser3.getIdString();
                        }
                        rxBusLIZJ2.LIZ(new FollowStatusDataErrorEvent(profileFollowInfo, followDataSource, "", str4, idString3, idString2));
                    }
                }
            };
        }
    };

    public final void LIZ() {
        LiveDialogFragment liveDialogFragment;
        ALogger.i("NewProfileDialogLauncher", "livesdk_new_profile_dismiss");
        this.LIZIZ = true;
        if (LIZIZ() && (liveDialogFragment = this.LIZJ) != null) {
            liveDialogFragment.dismissAllowingStateLoss();
        }
        LJ(null);
    }

    public final boolean LIZIZ() {
        LiveDialogFragment liveDialogFragment = this.LIZJ;
        if ((liveDialogFragment != null && liveDialogFragment.isShowing()) || this.LIZ) {
            return true;
        }
        return false;
    }

    public final void LJ(final LiveDialogFragment liveDialogFragment) {
        Lifecycle lifecycle;
        this.LIZJ = liveDialogFragment;
        if (new SettingKey<Boolean>() { // from class: X.07zf
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue() && liveDialogFragment != null && (lifecycle = liveDialogFragment.getLifecycle()) != null) {
            lifecycle.addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0auk
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_DESTROY) {
                        onDestroy();
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                public final void onDestroy() {
                    if (Intrinsics.areEqual(this.a.LIZJ, liveDialogFragment)) {
                        this.a.LIZJ = null;
                    }
                }
            });
        }
    }

    public static void LIZLLL(int i, long j) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        C944720aaB c944720aaB = new C944720aaB("ttlive_request_new_profile_time", LiveTracingMonitor.EventModule.common);
        c944720aaB.LJIIIZ(jUptimeMillis - j);
        c944720aaB.LJIILIIL(i);
        c944720aaB.LIZJ("live");
        c944720aaB.LIZ().LIZ();
    }

    public static void LIZJ(long j, IRoom iRoom, String str) {
        String str2;
        try {
            long jCurrentTimeMillis = System.currentTimeMillis() - j;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("api_time_cost", String.valueOf(jCurrentTimeMillis));
            linkedHashMap.put("api_status", str);
            String strValueOf = String.valueOf(iRoom.getRoomId());
            if (strValueOf == null) {
                strValueOf = "";
            }
            linkedHashMap.put("room_id", strValueOf);
            linkedHashMap.put("business_type", "user_profile");
            if (new SettingKey<Boolean>() { // from class: X.0aum
                {
                    Boolean bool = Boolean.FALSE;
                }
            }.getValue().booleanValue()) {
                str2 = "new";
            } else {
                str2 = "old";
            }
            linkedHashMap.put("api_version", str2);
            MiddlewareLiveLogger.inst().sendLog("livesdk_room_interface_request_duration", linkedHashMap, new Object[0]);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.pr.new63", "lusiint10cos", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final Disposable LJFF(final ProfileMonitor profileMonitor, final FragmentActivity fragmentActivity, final IRoom room, final DataCenter dataCenter, final boolean z, final IBaseUser iBaseUser, final String str, final UserProfileEvent event, final ProfileMode requestProfileMode, long j, final Function3 function3, final Function1 function1, final boolean z2) {
        String idString;
        String secUserId;
        String currentUserIdStr;
        long j2;
        long jLongValue;
        long jLongValue2;
        int iIntValue;
        String str2;
        long j3;
        boolean z3;
        long jLIZ;
        IMiddlewareUserService iMiddlewareUserService;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        String idString2;
        String currentUserIdStr2;
        long j4;
        long jLongValue3;
        long jLongValue4;
        Single<C1430760nE7<UserProfileDataResp, UserProfileDataResp.UserProfileExtra>> singleQueryProfile;
        Single<C1430760nE7<UserProfileDataResp, UserProfileDataResp.UserProfileExtra>> singleSubscribeOn;
        Single<C1430760nE7<UserProfileDataResp, UserProfileDataResp.UserProfileExtra>> singleObserveOn;
        Long longOrNull;
        Long longOrNull2;
        IMiddlewareUserCenter iMiddlewareUserCenterUser2;
        IMiddlewareUserCenter iMiddlewareUserCenterUser3;
        String secUserId2;
        JSONObject jSONObjectLJI;
        ArrayList arrayList;
        ArrayList arrayList2;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLJI;
        IMiddlewareUserCenter iMiddlewareUserCenterUser4;
        final int i = 0;
        Intrinsics.checkNotNullParameter(profileMonitor, "profileMonitor");
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(requestProfileMode, "requestProfileMode");
        String string = "";
        if (this.LIZ) {
            profileMonitor.LIZ(EndType.NetworkRequesting, "");
            return null;
        }
        if (fragmentActivity == null) {
            profileMonitor.LIZ(EndType.HostFragmentInfoErr, "");
            return null;
        }
        final long jUptimeMillis = SystemClock.uptimeMillis();
        IBaseUser iBaseUser2 = event.user;
        if (iBaseUser2 == null) {
            idString = event.getUserIdStr();
        } else {
            idString = iBaseUser2.getIdString();
        }
        if (idString == null) {
            idString = "0";
        }
        IBaseUser iBaseUser3 = event.user;
        if (iBaseUser3 == null || (secUserId = iBaseUser3.getSecUid()) == null) {
            secUserId = event.secUserId;
        }
        this.LIZ = true;
        ALogger.i("NewProfileDialogLauncher", "livesdk_new_profile_begin_load");
        boolean zIsFromOtherIntercomRoom = event.isFromOtherIntercomRoom();
        IMiddlewareUserService iMiddlewareUserService2 = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
        if (iMiddlewareUserService2 == null || (iMiddlewareUserCenterUser4 = iMiddlewareUserService2.user()) == null || (currentUserIdStr = iMiddlewareUserCenterUser4.getCurrentUserIdStr()) == null) {
            currentUserIdStr = GeckoXAdapter.INVALID_BUCKET_ID;
        }
        InterfaceC956770atc interfaceC956770atcLIZIZ = C0BZY.LIZIZ(null, 3);
        long jLongValue5 = 0;
        if (Intrinsics.areEqual(currentUserIdStr, idString) && (interfaceC1162204ZtLJI = interfaceC956770atcLIZIZ.LJI()) != null && interfaceC1162204ZtLJI.getValue().booleanValue()) {
            InterfaceC1162204Zt<Integer> interfaceC1162204ZtLIZLLL = interfaceC956770atcLIZIZ.LIZLLL();
            if (interfaceC1162204ZtLIZLLL != null) {
                iIntValue = Integer.valueOf(interfaceC1162204ZtLIZLLL.getValue().intValue()).intValue();
            } else {
                iIntValue = 0;
            }
            InterfaceC1162204Zt<Long> interfaceC1162204ZtLJII = interfaceC956770atcLIZIZ.LJII();
            if (interfaceC1162204ZtLJII != null) {
                jLongValue = Long.valueOf(interfaceC1162204ZtLJII.getValue().longValue()).longValue();
            } else {
                jLongValue = 0;
            }
            InterfaceC1162204Zt<Long> interfaceC1162204ZtLIZIZ = interfaceC956770atcLIZIZ.LIZIZ();
            if (interfaceC1162204ZtLIZIZ != null) {
                jLongValue2 = Long.valueOf(interfaceC1162204ZtLIZIZ.getValue().longValue()).longValue();
            } else {
                jLongValue2 = 0;
            }
            InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLJI2 = interfaceC956770atcLIZIZ.LJI();
            if (interfaceC1162204ZtLJI2 != null) {
                interfaceC1162204ZtLJI2.setValue(Boolean.FALSE);
            }
            j2 = 1;
        } else {
            j2 = 0;
            jLongValue = 0;
            jLongValue2 = 0;
            iIntValue = 0;
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        C0BZZ iHostCommerceServiceLive = C0BZY.LIZJ().getIHostCommerceServiceLive();
        if (iHostCommerceServiceLive == null || (jSONObjectLJI = iHostCommerceServiceLive.LJI()) == null) {
            str2 = "";
        } else {
            Object objOpt = jSONObjectLJI.opt("live_click_products");
            if (objOpt instanceof ArrayList) {
                arrayList = (ArrayList) objOpt;
            } else {
                arrayList = null;
            }
            String strOptString = jSONObjectLJI.optString("live_explain_product");
            Object objOpt2 = jSONObjectLJI.opt("live_show_products");
            if (objOpt2 instanceof ArrayList) {
                arrayList2 = (ArrayList) objOpt2;
            } else {
                arrayList2 = null;
            }
            ArrayList arrayList3 = new ArrayList();
            if (arrayList == null || arrayList.size() <= 0) {
                str2 = "";
            } else {
                str2 = "";
                if (arrayList.get(0) instanceof String) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        Object next = it.next();
                        Intrinsics.checkNotNull(next, "null cannot be cast to non-null type kotlin.String");
                        arrayList3.add(next);
                    }
                }
            }
            Intrinsics.checkNotNull(strOptString);
            if (strOptString.length() > 0) {
                arrayList3.add(strOptString);
            }
            if (arrayList2 != null && arrayList2.size() > 0 && (arrayList2.get(0) instanceof String)) {
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    Object next2 = it2.next();
                    Intrinsics.checkNotNull(next2, "null cannot be cast to non-null type kotlin.String");
                    arrayList3.add(next2);
                }
            }
            Iterator it3 = arrayList3.iterator();
            Intrinsics.checkNotNullExpressionValue(it3, "iterator(...)");
            if (!it3.hasNext()) {
                string = str2;
            } else {
                StringBuilder sb = new StringBuilder();
                while (true) {
                    Object next3 = it3.next();
                    if (next3 == arrayList3) {
                        next3 = "(this Collection)";
                    }
                    sb.append(next3);
                    if (!it3.hasNext()) {
                        break;
                    }
                    sb.append(',');
                }
                string = sb.toString();
                if (string == null) {
                    string = str2;
                }
            }
        }
        profileMonitor.LIZLLL(DataType.IsRefreshRequest, Boolean.valueOf(z2));
        profileMonitor.LJIIIIZZ(TimeType.RequestStart);
        int iLIZ = C1957607et.LIZ(event);
        profileMonitor.LIZLLL(DataType.TargetDisplayRoleRequest, Integer.valueOf(iLIZ));
        if (C787200Unb.LIZ() && C0BZU.LIZ.getValue().intValue() > 0) {
            j3 = 1;
        } else {
            j3 = 0;
        }
        if (C957480aul.LIZ && Intrinsics.areEqual(currentUserIdStr, idString) && !Intrinsics.areEqual(currentUserIdStr, room.getOwnerUserIdString())) {
            z3 = true;
        } else {
            z3 = false;
        }
        C076L c076l = event.mCommentReportModel;
        if (c076l != null) {
            jLIZ = c076l.LIZ();
        } else {
            jLIZ = 0;
        }
        String str3 = event.mClickUserPosition;
        if ((secUserId == null || secUserId.length() == 0) && ((iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class)) == null || (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) == null || (secUserId = iMiddlewareUserCenterUser.getSecUserId(idString)) == null)) {
            secUserId = str2;
        }
        IBaseUser owner = room.getOwner();
        if (owner != null) {
            idString2 = owner.getIdString();
        } else {
            idString2 = null;
        }
        IMiddlewareUserService iMiddlewareUserService3 = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
        if (iMiddlewareUserService3 != null && (iMiddlewareUserCenterUser3 = iMiddlewareUserService3.user()) != null && (secUserId2 = iMiddlewareUserCenterUser3.getSecUserId(idString2)) != null) {
            str2 = secUserId2;
        }
        IMiddlewareUserService iMiddlewareUserService4 = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
        if (iMiddlewareUserService4 != null && (iMiddlewareUserCenterUser2 = iMiddlewareUserService4.user()) != null) {
            currentUserIdStr2 = iMiddlewareUserCenterUser2.getCurrentUserIdStr();
        } else {
            currentUserIdStr2 = null;
        }
        Long value = AnonymousClass0835.LIZ.getValue();
        profileMonitor.LIZLLL(DataType.OptimizeIdentity, value);
        profileMonitor.LIZLLL(DataType.IsMyLive, Boolean.valueOf(z3));
        if (C954740aqL.LIZIZ(idString)) {
            j4 = 2;
        } else {
            j4 = 0;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Long longOrNull3 = StringsKt__StringNumberConversionsKt.toLongOrNull(idString);
        if (longOrNull3 != null) {
            jLongValue3 = longOrNull3.longValue();
        } else {
            jLongValue3 = 0;
        }
        linkedHashMap.put("target_uid", Long.valueOf(jLongValue3));
        if (currentUserIdStr2 != null && (longOrNull2 = StringsKt__StringNumberConversionsKt.toLongOrNull(currentUserIdStr2)) != null) {
            jLongValue4 = longOrNull2.longValue();
        } else {
            jLongValue4 = 0;
        }
        linkedHashMap.put("user_id", Long.valueOf(jLongValue4));
        if (idString2 != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(idString2)) != null) {
            jLongValue5 = longOrNull.longValue();
        }
        linkedHashMap.put("anchor_id", Long.valueOf(jLongValue5));
        if (z3 && new SettingKey<Boolean>() { // from class: X.07zr
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue()) {
            NewProfileApi newProfileApi = (NewProfileApi) LiveClient.get().getService(NewProfileApi.class);
            if (newProfileApi != null) {
                long id = room.getId();
                Intrinsics.checkNotNull(value);
                singleQueryProfile = newProfileApi.queryMyLiveProfile(secUserId, str2, id, j4, iLIZ, jLIZ, zIsFromOtherIntercomRoom ? 1 : 0, j2, iIntValue, "", jLongValue, jLongValue2, j, string, value.longValue(), j3, str3, linkedHashMap, z3);
            } else {
                return null;
            }
        } else {
            NewProfileApi newProfileApi2 = (NewProfileApi) LiveClient.get().getService(NewProfileApi.class);
            if (newProfileApi2 != null) {
                long id2 = room.getId();
                Intrinsics.checkNotNull(value);
                singleQueryProfile = newProfileApi2.queryProfile(secUserId, str2, id2, j4, iLIZ, jLIZ, zIsFromOtherIntercomRoom ? 1 : 0, j2, iIntValue, "", jLongValue, jLongValue2, j, string, value.longValue(), j3, str3, linkedHashMap, z3);
            } else {
                return null;
            }
        }
        if (singleQueryProfile != null && (singleSubscribeOn = singleQueryProfile.subscribeOn(Schedulers.io())) != null && (singleObserveOn = singleSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null) {
            final String str4 = idString;
            final boolean z4 = z3;
            final String str5 = idString;
            return singleObserveOn.subscribe(new AConsumerS109S0100000_22((Function1) new Function1<C1430760nE7<UserProfileDataResp, UserProfileDataResp.UserProfileExtra>, Unit>() { // from class: com.bytedance.android.live.profile.NewProfileDialogLauncher$startNewProfileDialog$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(C1430760nE7<UserProfileDataResp, UserProfileDataResp.UserProfileExtra> c1430760nE7) {
                    NewProfileUser newProfileUser;
                    NewLiveProfileDialogFragment newLiveProfileDialogFragment;
                    NewLiveProfileDialogFragment newLiveProfileDialogFragment2;
                    ProfileFollowInfo profileFollowInfo;
                    String idString3;
                    IBaseUser owner2;
                    NewProfileUser newProfileUser2;
                    NewLiveProfileDialogFragment newLiveProfileDialogFragment3;
                    NewLiveProfileDialogFragment newLiveProfileDialogFragment4;
                    PreRequestManager preRequestManagerWu;
                    BaseProfileInfo baseProfileInfo;
                    C1430760nE7<UserProfileDataResp, UserProfileDataResp.UserProfileExtra> response = c1430760nE7;
                    Intrinsics.checkNotNullParameter(response, "response");
                    UserProfileEvent event2 = event;
                    Intrinsics.checkNotNullParameter(event2, "event");
                    ProfileMonitor profileMonitor2 = profileMonitor;
                    profileMonitor2.LJIIIIZZ(TimeType.RequestEnd);
                    profileMonitor2.LIZLLL(DataType.RequestLogId, response.logId);
                    profileMonitor2.LIZLLL(DataType.RequestSuccess, Boolean.TRUE);
                    NewProfileDialogLauncher newProfileDialogLauncher = this;
                    long j5 = jCurrentTimeMillis;
                    IRoom iRoom = room;
                    newProfileDialogLauncher.getClass();
                    NewProfileDialogLauncher.LIZJ(j5, iRoom, ProfileManager.VERSION);
                    boolean z5 = false;
                    this.LIZ = false;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("livesdk_new_profile_load_success_");
                    String str6 = response.logId;
                    if (str6 == null) {
                        str6 = "";
                    }
                    sb2.append(str6);
                    ALogger.i("NewProfileDialogLauncher", StringBuilderCache.release(sb2));
                    NewProfileDialogLauncher newProfileDialogLauncher2 = this;
                    long j6 = jUptimeMillis;
                    newProfileDialogLauncher2.getClass();
                    NewProfileDialogLauncher.LIZLLL(0, j6);
                    if (this.LIZIZ) {
                        ALogger.i("NewProfileDialogLauncher", "livesdk_new_profile_return");
                        Function1<ProfileMode, Unit> function12 = function1;
                        if (function12 != null) {
                            function12.invoke(requestProfileMode);
                        }
                        profileMonitor.LIZ(EndType.Dismissed, "");
                    } else {
                        C955460arV.LIZ(response);
                        UserProfileDataResp userProfileDataResp = response.data;
                        if (userProfileDataResp != null) {
                            newProfileUser = userProfileDataResp.profileUser;
                        } else {
                            newProfileUser = null;
                        }
                        if (newProfileUser != null && (baseProfileInfo = newProfileUser.baseProfileInfo) != null && baseProfileInfo.isMysteryMan()) {
                            z5 = true;
                        }
                        profileMonitor.LIZLLL(DataType.TargetIsMysteryMan, Boolean.valueOf(z5));
                        if (C957190auI.LIZ.getValue().booleanValue()) {
                            if (z2) {
                                if (z5) {
                                    LiveDialogFragment liveDialogFragment = this.LIZJ;
                                    if (liveDialogFragment != null) {
                                        liveDialogFragment.dismissAllowingStateLoss();
                                    }
                                    InterfaceC957100au9 interfaceC957100au9LIZ = C957240auN.LIZ();
                                    if (interfaceC957100au9LIZ != null && (preRequestManagerWu = interfaceC957100au9LIZ.wu()) != null) {
                                        preRequestManagerWu.LJI(str4);
                                    }
                                    NewProfileDialogLauncher newProfileDialogLauncher3 = this;
                                    C957450aui c957450aui = MysteriousManDialogFragment.Companion;
                                    ProfileMonitor profileMonitor3 = profileMonitor;
                                    DataCenter dataCenter2 = dataCenter;
                                    boolean z6 = z;
                                    IRoom iRoom2 = room;
                                    UserProfileEvent userProfileEvent = event;
                                    c957450aui.getClass();
                                    newProfileDialogLauncher3.LJ(C957450aui.LIZ(profileMonitor3, dataCenter2, z6, iRoom2, userProfileEvent, response));
                                    FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
                                    LiveDialogFragment liveDialogFragment2 = this.LIZJ;
                                    if (liveDialogFragment2 != null) {
                                        Intrinsics.checkNotNull(supportFragmentManager);
                                        liveDialogFragment2.show(supportFragmentManager, "MysteriousManProfile");
                                    }
                                } else {
                                    LiveDialogFragment liveDialogFragment3 = this.LIZJ;
                                    if ((liveDialogFragment3 instanceof NewLiveProfileDialogFragment) && (newLiveProfileDialogFragment4 = (NewLiveProfileDialogFragment) liveDialogFragment3) != null) {
                                        newLiveProfileDialogFragment4.update(response);
                                    }
                                }
                            } else if (z5) {
                                NewProfileDialogLauncher newProfileDialogLauncher4 = this;
                                C957450aui c957450aui2 = MysteriousManDialogFragment.Companion;
                                ProfileMonitor profileMonitor4 = profileMonitor;
                                DataCenter dataCenter3 = dataCenter;
                                boolean z7 = z;
                                IRoom iRoom3 = room;
                                UserProfileEvent userProfileEvent2 = event;
                                c957450aui2.getClass();
                                newProfileDialogLauncher4.LJ(C957450aui.LIZ(profileMonitor4, dataCenter3, z7, iRoom3, userProfileEvent2, response));
                                FragmentManager supportFragmentManager2 = fragmentActivity.getSupportFragmentManager();
                                LiveDialogFragment liveDialogFragment4 = this.LIZJ;
                                if (liveDialogFragment4 != null) {
                                    Intrinsics.checkNotNull(supportFragmentManager2);
                                    liveDialogFragment4.show(supportFragmentManager2, "MysteriousManProfile");
                                }
                            } else {
                                NewProfileDialogLauncher newProfileDialogLauncher5 = this;
                                C956690atU c956690atU = NewLiveProfileDialogFragment.Companion;
                                ProfileMonitor profileMonitor5 = profileMonitor;
                                DataCenter dataCenter4 = dataCenter;
                                boolean z8 = z;
                                IRoom iRoom4 = room;
                                String str7 = str;
                                UserProfileEvent userProfileEvent3 = event;
                                long j7 = jUptimeMillis;
                                ProfileMode profileMode = requestProfileMode;
                                boolean z9 = z4;
                                c956690atU.getClass();
                                newProfileDialogLauncher5.LJ(C956690atU.LIZ(profileMonitor5, dataCenter4, z8, iRoom4, str7, userProfileEvent3, response, j7, profileMode, z9));
                                LiveDialogFragment liveDialogFragment5 = this.LIZJ;
                                if ((liveDialogFragment5 instanceof NewLiveProfileDialogFragment) && (newLiveProfileDialogFragment3 = (NewLiveProfileDialogFragment) liveDialogFragment5) != null) {
                                    newLiveProfileDialogFragment3.setInteractLogLabel(event.interactLogLabel);
                                }
                                Function3<ProfileMode, InterfaceC2244641CmZ, FragmentManager, Unit> function32 = function3;
                                if (function32 != null) {
                                    ProfileMode profileMode2 = requestProfileMode;
                                    LiveDialogFragment liveDialogFragment6 = this.LIZJ;
                                    if (!(liveDialogFragment6 instanceof InterfaceC2244641CmZ)) {
                                        liveDialogFragment6 = null;
                                    }
                                    function32.invoke(profileMode2, liveDialogFragment6, fragmentActivity.getSupportFragmentManager());
                                } else {
                                    FragmentManager supportFragmentManager3 = fragmentActivity.getSupportFragmentManager();
                                    LiveDialogFragment liveDialogFragment7 = this.LIZJ;
                                    if (liveDialogFragment7 != null) {
                                        Intrinsics.checkNotNull(supportFragmentManager3);
                                        liveDialogFragment7.show(supportFragmentManager3, "NewLiveProfileDialogFragment");
                                    }
                                }
                            }
                        } else if (z5) {
                            NewProfileDialogLauncher newProfileDialogLauncher6 = this;
                            C957450aui c957450aui3 = MysteriousManDialogFragment.Companion;
                            ProfileMonitor profileMonitor6 = profileMonitor;
                            DataCenter dataCenter5 = dataCenter;
                            boolean z10 = z;
                            IRoom iRoom5 = room;
                            UserProfileEvent userProfileEvent4 = event;
                            c957450aui3.getClass();
                            newProfileDialogLauncher6.LJ(C957450aui.LIZ(profileMonitor6, dataCenter5, z10, iRoom5, userProfileEvent4, response));
                            FragmentManager supportFragmentManager4 = fragmentActivity.getSupportFragmentManager();
                            LiveDialogFragment liveDialogFragment8 = this.LIZJ;
                            if (liveDialogFragment8 != null) {
                                Intrinsics.checkNotNull(supportFragmentManager4);
                                liveDialogFragment8.show(supportFragmentManager4, "MysteriousManProfile");
                            }
                        } else if (z2) {
                            LiveDialogFragment liveDialogFragment9 = this.LIZJ;
                            if ((liveDialogFragment9 instanceof NewLiveProfileDialogFragment) && (newLiveProfileDialogFragment2 = (NewLiveProfileDialogFragment) liveDialogFragment9) != null) {
                                newLiveProfileDialogFragment2.update(response);
                            }
                        } else {
                            NewProfileDialogLauncher newProfileDialogLauncher7 = this;
                            C956690atU c956690atU2 = NewLiveProfileDialogFragment.Companion;
                            ProfileMonitor profileMonitor7 = profileMonitor;
                            DataCenter dataCenter6 = dataCenter;
                            boolean z11 = z;
                            IRoom iRoom6 = room;
                            String str8 = str;
                            UserProfileEvent userProfileEvent5 = event;
                            long j8 = jUptimeMillis;
                            ProfileMode profileMode3 = requestProfileMode;
                            boolean z12 = z4;
                            c956690atU2.getClass();
                            newProfileDialogLauncher7.LJ(C956690atU.LIZ(profileMonitor7, dataCenter6, z11, iRoom6, str8, userProfileEvent5, response, j8, profileMode3, z12));
                            LiveDialogFragment liveDialogFragment10 = this.LIZJ;
                            if ((liveDialogFragment10 instanceof NewLiveProfileDialogFragment) && (newLiveProfileDialogFragment = (NewLiveProfileDialogFragment) liveDialogFragment10) != null) {
                                newLiveProfileDialogFragment.setInteractLogLabel(event.interactLogLabel);
                            }
                            Function3<ProfileMode, InterfaceC2244641CmZ, FragmentManager, Unit> function33 = function3;
                            if (function33 != null) {
                                ProfileMode profileMode4 = requestProfileMode;
                                LiveDialogFragment liveDialogFragment11 = this.LIZJ;
                                if (!(liveDialogFragment11 instanceof InterfaceC2244641CmZ)) {
                                    liveDialogFragment11 = null;
                                }
                                function33.invoke(profileMode4, liveDialogFragment11, fragmentActivity.getSupportFragmentManager());
                            } else {
                                FragmentManager supportFragmentManager5 = fragmentActivity.getSupportFragmentManager();
                                LiveDialogFragment liveDialogFragment12 = this.LIZJ;
                                if (liveDialogFragment12 != null) {
                                    Intrinsics.checkNotNull(supportFragmentManager5);
                                    liveDialogFragment12.show(supportFragmentManager5, "NewLiveProfileDialogFragment");
                                }
                            }
                        }
                        if (!z2) {
                            RxBus rxBusLIZJ = RxBus.LIZJ();
                            NewLiveProfileDialogShowEvent newLiveProfileDialogShowEvent = new NewLiveProfileDialogShowEvent(true);
                            newLiveProfileDialogShowEvent.setDialog(new WeakReference<>(this.LIZJ));
                            rxBusLIZJ.LIZ(newLiveProfileDialogShowEvent);
                        }
                        RxBus rxBusLIZJ2 = RxBus.LIZJ();
                        UserProfileDataResp userProfileDataResp2 = response.data;
                        if (userProfileDataResp2 != null && (newProfileUser2 = userProfileDataResp2.profileUser) != null) {
                            profileFollowInfo = newProfileUser2.followInfo;
                        } else {
                            profileFollowInfo = null;
                        }
                        FollowStatusDataErrorEvent.FollowDataSource followDataSource = FollowStatusDataErrorEvent.FollowDataSource.PROFILE_FOLLOW;
                        String str9 = response.logId;
                        IRoom iRoom7 = room;
                        if (iRoom7 != null && (owner2 = iRoom7.getOwner()) != null) {
                            idString3 = owner2.getIdString();
                        } else {
                            idString3 = null;
                        }
                        rxBusLIZJ2.LIZ(new FollowStatusDataErrorEvent(profileFollowInfo, followDataSource, "", str9, idString3, str4));
                    }
                    return Unit.INSTANCE;
                }
            }, 23), new AConsumerS109S0100000_22((Function1) new Function1<Throwable, Unit>() { // from class: com.bytedance.android.live.profile.NewProfileDialogLauncher$startNewProfileDialog$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                    CustomApiServerException customApiServerException;
                    String xTtLogId;
                    Integer numValueOf;
                    int errorCode;
                    String xTtLogId2;
                    String message;
                    IBaseUser owner2;
                    CustomApiServerException customApiServerException2;
                    NewLiveProfileDialogFragment newLiveProfileDialogFragment;
                    ApiException apiException;
                    Throwable th2 = th;
                    ProfileMonitor profileMonitor2 = profileMonitor;
                    profileMonitor2.LJIIIIZZ(TimeType.RequestEnd);
                    DataType dataType = DataType.RequestLogId;
                    boolean z5 = th2 instanceof CustomApiServerException;
                    String idString3 = null;
                    if (z5) {
                        customApiServerException = (CustomApiServerException) th2;
                    } else {
                        customApiServerException = null;
                    }
                    String str6 = "";
                    if (customApiServerException == null || (xTtLogId = customApiServerException.getXTtLogId()) == null) {
                        xTtLogId = "";
                    }
                    profileMonitor2.LIZLLL(dataType, xTtLogId);
                    profileMonitor2.LIZLLL(DataType.RequestSuccess, Boolean.FALSE);
                    DataType dataType2 = DataType.ErrorCode;
                    if ((th2 instanceof ApiException) && (apiException = (ApiException) th2) != null) {
                        numValueOf = Integer.valueOf(apiException.getErrorCode());
                    } else {
                        numValueOf = null;
                    }
                    profileMonitor2.LIZLLL(dataType2, numValueOf);
                    if (z2) {
                        LiveDialogFragment liveDialogFragment = this.LIZJ;
                        if ((liveDialogFragment instanceof NewLiveProfileDialogFragment) && (newLiveProfileDialogFragment = (NewLiveProfileDialogFragment) liveDialogFragment) != null) {
                            newLiveProfileDialogFragment.updateFail();
                        }
                    }
                    NewProfileDialogLauncher newProfileDialogLauncher = this;
                    long j5 = jCurrentTimeMillis;
                    IRoom iRoom = room;
                    newProfileDialogLauncher.getClass();
                    NewProfileDialogLauncher.LIZJ(j5, iRoom, "0");
                    this.LIZ = false;
                    boolean z6 = th2 instanceof ApiServerException;
                    if (z6) {
                        errorCode = ((ApiException) th2).getErrorCode();
                    } else {
                        errorCode = -1;
                    }
                    NewProfileDialogLauncher.LIZLLL(errorCode, jUptimeMillis);
                    if (z6) {
                        ApiServerException apiServerException = (ApiServerException) th2;
                        if (!TextUtils.isEmpty(apiServerException.getPrompt())) {
                            ToastUtil.centerToast(apiServerException.getPrompt());
                        }
                    }
                    RxBus rxBusLIZJ = RxBus.LIZJ();
                    FollowStatusDataErrorEvent.FollowDataSource followDataSource = FollowStatusDataErrorEvent.FollowDataSource.PROFILE_FOLLOW;
                    if (!z5 || (customApiServerException2 = (CustomApiServerException) th2) == null || (xTtLogId2 = customApiServerException2.getXTtLogId()) == null) {
                        xTtLogId2 = "";
                    }
                    IRoom iRoom2 = room;
                    if (iRoom2 != null && (owner2 = iRoom2.getOwner()) != null) {
                        idString3 = owner2.getIdString();
                    }
                    rxBusLIZJ.LIZ(new FollowStatusDataErrorEvent(null, followDataSource, "api request error", xTtLogId2, String.valueOf(idString3), str5));
                    if (!(th2 instanceof Exception)) {
                        message = "";
                    } else {
                        message = th2.getMessage();
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("livesdk_new_profile_load_error!-");
                    sb2.append(message);
                    ALogger.i("NewProfileDialogLauncher", StringBuilderCache.release(sb2));
                    ProfileMonitor profileMonitor3 = profileMonitor;
                    EndType endType = EndType.NetworkRequestError;
                    if (message != null) {
                        str6 = message;
                    }
                    profileMonitor3.LIZ(endType, str6);
                    Function1<ProfileMode, Unit> function12 = function1;
                    if (function12 != null) {
                        function12.invoke(requestProfileMode);
                    }
                    return Unit.INSTANCE;
                }
            }, 23));
        }
        return null;
    }
}
