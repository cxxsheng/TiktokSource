package com.bytedance.android.format.live.rips.servicelogic;

import X.C1E0X;
import X.C2237791CbW;
import X.C2268311Dje;
import X.C2277461DyP;
import X.C2277471DyQ;
import X.C2277921Dz9;
import X.C2277931DzA;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1728110uxi;
import X.InterfaceC2277881Dz5;
import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.format.live.FormatLiveEvent$FormatCommonEvent;
import com.bytedance.android.format.live.FormatLiveFragment;
import com.bytedance.android.format.live.model.FormatLiveMonitorData;
import com.bytedance.android.format.live.rips.api.IFormatLiveMessageApi;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveEngineServiceLogic;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveLogServiceLogic;
import com.bytedance.android.format.live.room.task.GetFormatLiveRoomDataTask;
import com.bytedance.android.format.live.room.task.PingFormatLiveTask;
import com.bytedance.android.format.model.FormatLivePlayInfo;
import com.bytedance.android.format.model.FormatLiveRoom;
import com.bytedance.android.format.utils.ConstValue$LeaveReason;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.disposables.Disposable;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes46.dex */
public class FormatLiveEngineServiceLogic extends RipsServiceLogic {
    public static final /* synthetic */ KProperty<Object>[] j;
    public final ReadOnlyProperty c;
    public final ReadOnlyProperty d;
    public final ReadOnlyProperty e;
    public final C2237791CbW f;
    public C1E0X g;
    public PingFormatLiveTask h;
    public final Context i;

    public InterfaceC2277881Dz5 LJIIZILJ() {
        return new InterfaceC2277881Dz5() { // from class: X.1DyO
            @Override // X.InterfaceC2277881Dz5
            public final void LIZIZ() {
            }

            @Override // X.InterfaceC2277881Dz5
            public final void LJFF() {
                EventBusWrapper.post(new FormatLiveEvent$FormatCommonEvent(FormatLiveEvent$FormatCommonEvent.CODE.RESUME_ERROR));
            }

            @Override // X.InterfaceC2277881Dz5
            public final void LIZ() {
                Fragment fragment;
                EventBusWrapper.post(new C2277441DyN());
                Object obj = this.LIZ.getInjectionAware().get(Fragment.class, null);
                if ((obj instanceof FormatLiveFragment) && (fragment = (Fragment) obj) != null) {
                    ALogger.i("FormatLiveFragment", "finish");
                    FormatLiveFragment.e = false;
                    FragmentActivity activity = fragment.getActivity();
                    if (activity != null) {
                        activity.finish();
                    }
                }
            }

            @Override // X.InterfaceC2277881Dz5
            public final void LIZLLL(FormatLiveRoom room) {
                Intrinsics.checkNotNullParameter(room, "room");
                EventBusWrapper.post(new C2277431DyM(room));
            }

            @Override // X.InterfaceC2277881Dz5
            public final void LJ(FormatLivePlayInfo info) {
                C2277931DzA c2277931DzA;
                InterfaceC1162204Zt<String> interfaceC1162204ZtYl1;
                String word;
                InterfaceC1162204Zt<String> interfaceC1162204ZtYl12;
                String value;
                Intrinsics.checkNotNullParameter(info, "info");
                EventBusWrapper.post(new C2277201Dxz(info));
                Context context = this.LIZ.i;
                IFormatLiveMessageApi iFormatLiveMessageApi = null;
                if (context != null) {
                    iFormatLiveMessageApi = (IFormatLiveMessageApi) RipsDslKt.getRipsService(context, IFormatLiveMessageApi.class, RipsScene.FamiliarList);
                }
                C2277931DzA c2277931DzA2 = this.LIZ.LJIJ().c;
                if ((c2277931DzA2 == null || (interfaceC1162204ZtYl12 = c2277931DzA2.yl1()) == null || (value = interfaceC1162204ZtYl12.getValue()) == null || value.length() == 0) && !C2278721E1b.LIZIZ(info.getOpeningChat()) && (c2277931DzA = this.LIZ.LJIJ().c) != null && (interfaceC1162204ZtYl1 = c2277931DzA.yl1()) != null) {
                    FormatLivePlayInfo.TextData openingChat = info.getOpeningChat();
                    if (openingChat == null || (word = openingChat.getWord()) == null) {
                        word = "";
                    }
                    interfaceC1162204ZtYl1.setValue(word);
                }
                if (iFormatLiveMessageApi != null) {
                    iFormatLiveMessageApi.showOuterWelcome();
                }
            }

            @Override // X.InterfaceC2277881Dz5
            public final void LIZJ(FormatLiveRoom room) {
                C2277931DzA c2277931DzA;
                String value;
                C2277911Dz8 value2;
                InterfaceC1702306eo<C2277911Dz8> interfaceC1702306eoLl1;
                InterfaceC1702306eo<String> interfaceC1702306eoZl1;
                Intrinsics.checkNotNullParameter(room, "room");
                if (new SSettingKey<Boolean>() { // from class: X.0Opk
                    {
                        Boolean bool = Boolean.TRUE;
                    }
                }.getValue().booleanValue()) {
                    C2277931DzA c2277931DzA2 = this.LIZ.LJIJ().c;
                    if (c2277931DzA2 == null || (interfaceC1702306eoZl1 = c2277931DzA2.zl1()) == null || (value = interfaceC1702306eoZl1.getValue()) == null) {
                        value = "";
                    }
                    FormatLivePlayInfo formatLivePlayInfoLIZ = C2277211Dy0.LIZ(value);
                    if (formatLivePlayInfoLIZ != null) {
                        FormatLiveEngineServiceLogic formatLiveEngineServiceLogic = this.LIZ;
                        C2277931DzA c2277931DzA3 = formatLiveEngineServiceLogic.LJIJ().c;
                        if (c2277931DzA3 != null && (interfaceC1702306eoLl1 = c2277931DzA3.Ll1()) != null) {
                            value2 = interfaceC1702306eoLl1.getValue();
                            if (value2 != null) {
                                if (!value2.LIZIZ) {
                                    value2.LJI = 0L;
                                }
                                value2.LIZ();
                            }
                        } else {
                            value2 = null;
                        }
                        FormatLiveLogServiceLogic formatLiveLogServiceLogicLJIJI = formatLiveEngineServiceLogic.LJIJI();
                        if (formatLiveLogServiceLogicLJIJI != null) {
                            KProperty<Object>[] kPropertyArr = FormatLiveLogServiceLogic.f;
                            formatLiveLogServiceLogicLJIJI.LJIJ("format_live_tech_enter_room_success", null);
                        }
                        FormatLiveLogServiceLogic formatLiveLogServiceLogicLJIJI2 = formatLiveEngineServiceLogic.LJIJI();
                        if (formatLiveLogServiceLogicLJIJI2 != null) {
                            formatLiveLogServiceLogicLJIJI2.LJIL(FormatLiveMonitorData.ROOM_ENTER, null, 0, "");
                        }
                        if (value2 != null) {
                            value2.LIZIZ = true;
                        }
                        this.LIZ.LJIJJ(formatLivePlayInfoLIZ);
                    } else {
                        this.LIZ.f.LIZ(C2277891Dz6.class, null);
                    }
                } else {
                    this.LIZ.f.LIZ(C2277891Dz6.class, null);
                }
                EventBusWrapper.post(new C2277421DyL(room));
                Context context = this.LIZ.i;
                if (context != null) {
                    RipsDslKt.getRipsService(context, IFormatLiveMessageApi.class, RipsScene.FamiliarList);
                }
                C2277931DzA c2277931DzA4 = this.LIZ.LJIJ().c;
                if ((c2277931DzA4 != null && C2277361DyF.LIZJ(c2277931DzA4)) || ((c2277931DzA = this.LIZ.LJIJ().c) != null && C2277361DyF.LIZLLL(c2277931DzA))) {
                    this.LIZ.f.LIZ(GetFormatLiveRoomDataTask.class, null);
                }
            }
        };
    }

    public final FormatLiveServiceLogic LJIJ() {
        return (FormatLiveServiceLogic) this.c.getValue(this, j[0]);
    }

    public final FormatLiveLogServiceLogic LJIJI() {
        return (FormatLiveLogServiceLogic) this.e.getValue(this, j[2]);
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        super.onCreate();
        EventBusWrapper.register(this);
        FormatLiveLogServiceLogic formatLiveLogServiceLogicLJIJI = LJIJI();
        if (formatLiveLogServiceLogicLJIJI != null) {
            KProperty<Object>[] kPropertyArr = FormatLiveLogServiceLogic.f;
            formatLiveLogServiceLogicLJIJI.LJIIZILJ("avatar_live_show", null);
        }
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onDestroy() {
        super.onDestroy();
        PingFormatLiveTask pingFormatLiveTask = this.h;
        if (pingFormatLiveTask != null) {
            Disposable disposable = pingFormatLiveTask.LJI;
            if (disposable != null) {
                disposable.dispose();
            }
            ActivityStack.removeAppBackGroundListener(pingFormatLiveTask.LJIIJ);
        }
        EventBusWrapper.unregister(this);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(FormatLiveEngineServiceLogic.class, "formatLiveServiceLogic", "getFormatLiveServiceLogic()Lcom/bytedance/android/format/live/rips/servicelogic/FormatLiveServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(FormatLiveEngineServiceLogic.class, "formatRtcServiceLogic", "getFormatRtcServiceLogic()Lcom/bytedance/android/format/live/rips/servicelogic/FormatLiveRtcServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(FormatLiveEngineServiceLogic.class, "logServiceLogic", "getLogServiceLogic()Lcom/bytedance/android/format/live/rips/servicelogic/FormatLiveLogServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl3);
        j = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    public final void LJIJJLI(ConstValue$LeaveReason reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.f.LIZ(C2277921Dz9.class, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("leave_reason", reason)));
    }

    @Subscribe
    public final void onEvent(C2277471DyQ event) {
        Intrinsics.checkNotNullParameter(event, "event");
        LJIILLIIL(FormatLiveEvent$FormatCommonEvent.CODE.EXIT_BY_CALL);
        Function0<Unit> function0 = event.LIZ;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final void LJIILLIIL(FormatLiveEvent$FormatCommonEvent.CODE code) {
        if (code == FormatLiveEvent$FormatCommonEvent.CODE.EXIT_BY_SWIPE) {
            LJIJJLI(ConstValue$LeaveReason.CLOSE_BY_USER_SWIPE);
            return;
        }
        if (code != FormatLiveEvent$FormatCommonEvent.CODE.EXIT_BY_CLOSE && code != FormatLiveEvent$FormatCommonEvent.CODE.EXIT_BY_PUBLISH_SUCCESS && code != FormatLiveEvent$FormatCommonEvent.CODE.EXIT_BY_DELETE_PLAY_SUCCESS) {
            if (code == FormatLiveEvent$FormatCommonEvent.CODE.EXIT_BY_CALL) {
                LJIJJLI(ConstValue$LeaveReason.ACCEPT_CALL);
                return;
            } else {
                if (code != FormatLiveEvent$FormatCommonEvent.CODE.EXIT_BY_TIME_OUT) {
                    return;
                }
                LJIJJLI(ConstValue$LeaveReason.BACKGROUND_TIME_OUT);
                return;
            }
        }
        LJIJJLI(ConstValue$LeaveReason.CLOSE_BY_USER_CLICK);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(FormatLiveEvent$FormatCommonEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        switch (C2268311Dje.LIZ[event.LIZ.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
                LJIILLIIL(event.LIZ);
                break;
            case 6:
                LJIILLIIL(event.LIZ);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormatLiveEngineServiceLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.c = getInjectionAware().LJIIIZ(this, FormatLiveServiceLogic.class, null);
        this.d = getInjectionAware().LJIIIZ(this, FormatLiveRtcServiceLogic.class, null);
        this.e = getInjectionAware().LJI(this, FormatLiveLogServiceLogic.class, null);
        this.f = new C2237791CbW();
        this.i = (Context) getInjectionAware().get(Context.class, null);
    }

    public void LJIJJ(FormatLivePlayInfo playInfo) {
        long productId;
        String roomId;
        InterfaceC1162704Zy<C2277461DyP> interfaceC1162704ZyCl1;
        InterfaceC1162704Zy<FormatLiveRoom> interfaceC1162704ZyPl1;
        FormatLiveRoom value;
        InterfaceC1162704Zy<FormatLiveRoom> interfaceC1162704ZyPl12;
        FormatLiveRoom value2;
        FormatLiveRoom.AvatarInfo avatarInfo;
        Intrinsics.checkNotNullParameter(playInfo, "playInfo");
        C2277931DzA c2277931DzA = LJIJ().c;
        if (c2277931DzA != null) {
            InterfaceC1162704Zy<FormatLivePlayInfo> interfaceC1162704ZyOl1 = c2277931DzA.ol1();
            if (interfaceC1162704ZyOl1 != null) {
                interfaceC1162704ZyOl1.setValue(playInfo);
            }
            InterfaceC1162204Zt<Integer> interfaceC1162204ZtKl1 = c2277931DzA.Kl1();
            if (interfaceC1162204ZtKl1 != null) {
                interfaceC1162204ZtKl1.setValue(Integer.valueOf(playInfo.getTaskType()));
            }
        }
        C2277461DyP c2277461DyP = new C2277461DyP();
        c2277461DyP.LIZLLL(playInfo.getAvatarUid());
        FormatLivePlayInfo.Product product = playInfo.getProduct();
        long avatarUid = 0;
        if (product != null) {
            productId = product.getProductId();
        } else {
            productId = 0;
        }
        c2277461DyP.LJ(productId);
        c2277461DyP.LJFF(playInfo.getTaskType());
        c2277461DyP.LIZLLL = true;
        c2277461DyP.LJ = "play_detail";
        c2277461DyP.LIZLLL = true;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("receive play detail product author id is  ");
        sb.append(c2277461DyP.LIZ());
        sb.append(" product id is ");
        sb.append(c2277461DyP.LIZIZ());
        sb.append("  current room author id is ");
        if (c2277931DzA != null && (interfaceC1162704ZyPl12 = c2277931DzA.pl1()) != null && (value2 = interfaceC1162704ZyPl12.getValue()) != null && (avatarInfo = value2.getAvatarInfo()) != null) {
            avatarUid = avatarInfo.getAvatarUid();
        }
        sb.append(avatarUid);
        sb.append(" current roomid is ");
        if (c2277931DzA == null || (interfaceC1162704ZyPl1 = c2277931DzA.pl1()) == null || (value = interfaceC1162704ZyPl1.getValue()) == null || (roomId = value.getRoomId()) == null) {
            roomId = "";
        }
        sb.append(roomId);
        ALogger.i("FormatLiveServiceLogic", StringBuilderCache.release(sb));
        if (c2277931DzA != null && (interfaceC1162704ZyCl1 = c2277931DzA.Cl1()) != null) {
            interfaceC1162704ZyCl1.setValue(c2277461DyP);
        }
        LJIIZILJ().LJ(playInfo);
    }
}
