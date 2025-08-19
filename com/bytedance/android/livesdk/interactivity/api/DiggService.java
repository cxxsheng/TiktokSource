package com.bytedance.android.livesdk.interactivity.api;

import X.AbstractC1608460rqj;
import X.AbstractC1608470rqk;
import X.AbstractC1608480rql;
import X.AbstractC1609490rsO;
import X.C04YG;
import X.C1427760n9H;
import X.C1608340rqX;
import X.C1608370rqa;
import X.C1608490rqm;
import X.C1609100rrl;
import X.C1609170rrs;
import X.C1609540rsT;
import X.C1637570sbg;
import X.C1709506fy;
import X.C1709906g2;
import X.C1756906nc;
import X.C261750A7m;
import X.C941030aUE;
import X.C945080aal;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1407480mcZ;
import X.InterfaceC1585630rFu;
import X.InterfaceC1608350rqY;
import X.InterfaceC1608390rqc;
import X.InterfaceC1608440rqh;
import X.InterfaceC1608450rqi;
import X.InterfaceC1608500rqn;
import X.InterfaceC1609120rrn;
import X.InterfaceC1609200rrv;
import X.InterfaceC1609480rsN;
import X.InterfaceC1708806fr;
import X.InterfaceC1876707Go;
import X.InterfaceC915710ZpO;
import X.InterfaceC957390auc;
import X.InterfaceC958000avb;
import android.content.Context;
import android.view.ViewGroup;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.interactivity.like.DigAccessibilityWidget;
import com.bytedance.android.livesdk.interactivity.like.DiggApi;
import com.bytedance.android.livesdk.interactivity.like.DiggWidget;
import com.bytedance.android.livesdk.interactivity.like.controller.DiggCountFlipperLayoutControllerImpl;
import com.bytedance.android.livesdk.interactivity.like.controller.DoubleLikeManager;
import com.bytedance.android.livesdk.interactivity.like.view.FakeDiggView;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.message.model.DoubleLikeUserDetail;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.Observable;
import io.reactivex.functions.Consumer;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public class DiggService implements IDiggService {
    @Override // com.bytedance.android.livesdk.interactivity.api.IBaseDiggService
    public Class<? extends LiveRecyclableWidget> digAccessibilityWidget() {
        return DigAccessibilityWidget.class;
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IDiggService
    public Class<? extends LiveRecyclableWidget> getDiggWidgetClass() {
        return DiggWidget.class;
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IDiggService
    public InterfaceC915710ZpO getFakeDiggView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new FakeDiggView(context);
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IBaseDiggService
    public AbstractC1608480rql provideDiggAvatarAnimationController(InterfaceC1608440rqh initializer) {
        Intrinsics.checkNotNullParameter(initializer, "initializer");
        return new C1608490rqm();
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IBaseDiggService
    public AbstractC1609490rsO provideDiggCountFlipperLayoutController(InterfaceC1609480rsN initializer) {
        Intrinsics.checkNotNullParameter(initializer, "initializer");
        return new DiggCountFlipperLayoutControllerImpl(initializer);
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IBaseDiggService
    public AbstractC1608460rqj provideDiggHeartAnimationController(InterfaceC1608450rqi initializer) {
        Intrinsics.checkNotNullParameter(initializer, "initializer");
        return new AbstractC1608460rqj() { // from class: X.0rqf
            {
                Intrinsics.checkNotNullParameter(null, "initializer");
            }
        };
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IBaseDiggService
    public AbstractC1608470rqk provideDiggThankAnimationController(InterfaceC1608500rqn initializer) {
        Intrinsics.checkNotNullParameter(initializer, "initializer");
        return new AbstractC1608470rqk() { // from class: X.0rqg
            {
                Intrinsics.checkNotNullParameter(null, "initializer");
            }
        };
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IBaseDiggService
    public InterfaceC1608350rqY provideDoubleLikeManager(MiddlewareRoomContext roomContext) {
        Intrinsics.checkNotNullParameter(roomContext, "roomContext");
        DoubleLikeManager doubleLikeManager = new DoubleLikeManager(roomContext);
        doubleLikeManager.cV0(new InterfaceC1608390rqc() { // from class: X.0rqW
            public static void LIZIZ(C1597420rYv c1597420rYv) {
                boolean zBooleanValue;
                String str;
                InterfaceC1702306eo<Boolean> interfaceC1702306eoIsAnchor;
                RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
                if (roomContextLIZLLL != null && (interfaceC1702306eoIsAnchor = roomContextLIZLLL.isAnchor()) != null) {
                    zBooleanValue = interfaceC1702306eoIsAnchor.getValue().booleanValue();
                } else {
                    zBooleanValue = false;
                }
                ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
                Pair[] pairArr = new Pair[4];
                pairArr[0] = TuplesKt.to("double_like_ID", String.valueOf(c1597420rYv.LIZIZ));
                pairArr[1] = TuplesKt.to("order", String.valueOf(c1597420rYv.LIZJ));
                pairArr[2] = TuplesKt.to("trigger_ucnt", String.valueOf(c1597420rYv.LIZLLL));
                if (zBooleanValue) {
                    str = "anchor";
                } else {
                    str = "audience";
                }
                pairArr[3] = TuplesKt.to("user_type", str);
                iLiveLoggerLIZLLL.sendLog("livesdk_double_like_trigger", MapsKt__MapsKt.mapOf(pairArr), Room.class, C274780Aj3.class);
            }

            @Override // X.InterfaceC1608390rqc
            public final void LIZ(InterfaceC1608350rqY vm, int i) {
                Intrinsics.checkNotNullParameter(vm, "vm");
            }

            @Override // X.InterfaceC1608390rqc
            public final void LJIIIIZZ(DoubleLikeManager vm, C1597420rYv detail) {
                Intrinsics.checkNotNullParameter(vm, "vm");
                Intrinsics.checkNotNullParameter(detail, "detail");
                LIZIZ(detail);
            }

            @Override // X.InterfaceC1608390rqc
            public final void LJIIIZ(InterfaceC1608350rqY vm, List<? extends DoubleLikeUserDetail> userRank) {
                Intrinsics.checkNotNullParameter(vm, "vm");
                Intrinsics.checkNotNullParameter(userRank, "userRank");
            }

            @Override // X.InterfaceC1608390rqc
            public final void LJIIJJI(InterfaceC1608350rqY vm, C1597420rYv detail) {
                Intrinsics.checkNotNullParameter(vm, "vm");
                Intrinsics.checkNotNullParameter(detail, "detail");
                LIZIZ(detail);
            }

            @Override // X.InterfaceC1608390rqc
            public final void LJII(DoubleLikeManager vm, int i, int i2, Text normalText, Text joinText) {
                Intrinsics.checkNotNullParameter(vm, "vm");
                Intrinsics.checkNotNullParameter(normalText, "normalText");
                Intrinsics.checkNotNullParameter(joinText, "joinText");
            }
        }, false);
        doubleLikeManager.cV0(C1608370rqa.a, false);
        return doubleLikeManager;
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IDiggService
    public InterfaceC1407480mcZ provideDiggBarrageLauncher(Context context, ViewGroup viewGroup) {
        return new C1609540rsT(context, viewGroup);
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IBaseDiggService
    public InterfaceC1609200rrv getDefaultTapController(Context context, InterfaceC1609120rrn initializer) {
        Intrinsics.checkNotNullParameter(initializer, "initializer");
        if (context == null) {
            return null;
        }
        return new C1609100rrl(context, initializer);
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IBaseDiggService
    public InterfaceC958000avb getLikeView(Context context, DataCenter dataCenter) {
        if (context != null && dataCenter != null) {
            return new C1609170rrs(context, dataCenter);
        }
        return null;
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IBaseDiggService
    public boolean needPerformHapticFeedback(DataCenter dataCenter, long j) {
        C1709906g2 c1709906g2LIZ;
        InterfaceC1162704Zy<InterfaceC1708806fr> interfaceC1162704ZyAl1;
        InterfaceC1708806fr value;
        RoomContext.R9.getClass();
        RoomContext roomContextLIZ = C04YG.LIZ(j, dataCenter);
        if (roomContextLIZ != null && (c1709906g2LIZ = C1709506fy.LIZ(roomContextLIZ)) != null && (interfaceC1162704ZyAl1 = c1709906g2LIZ.al1()) != null && (value = interfaceC1162704ZyAl1.getValue()) != null) {
            return value.LLLII();
        }
        return true;
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IDiggService
    public void sendDiggMessage(Room room, final int i) {
        InterfaceC1162204Zt<Long> cameraId;
        if (((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().isLogin() && room != null) {
            RoomAuthStatus roomAuthStatus = room.getRoomAuthStatus();
            if (roomAuthStatus != null && !roomAuthStatus.enableDigg) {
                return;
            }
            DiggApi diggApi = (DiggApi) LiveClient.get().getService(DiggApi.class);
            long id = room.getId();
            InterfaceC1876707Go interfaceC1876707GoLJIIJJI = C1756906nc.LJIIJJI();
            long jLJIJI = 0;
            if (interfaceC1876707GoLJIIJJI != null) {
                Long value = null;
                RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
                if (roomContextLIZLLL != null && (cameraId = roomContextLIZLLL.getCameraId()) != null) {
                    value = cameraId.getValue();
                }
                jLJIJI = interfaceC1876707GoLJIIJJI.LJIJI(room, value);
            }
            Observable<C941030aUE<C261750A7m>> observableDigg = diggApi.digg(id, i, jLJIJI, null, null, null);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            observableDigg.compose(new C945080aal()).subscribe(new Consumer() { // from class: X.0r0z
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) {
                    InterfaceC1702406ep<C1576350r0w> interfaceC1702406epG11;
                    C1576350r0w value2;
                    C1578090r3k c1578090r3k = C1578090r3k.LIZ;
                    int i2 = i;
                    Intrinsics.checkNotNullParameter(c1578090r3k, "<this>");
                    InterfaceC1583400rCJ interfaceC1583400rCJLIZ = C1674706aM.LIZ(null, null);
                    if (interfaceC1583400rCJLIZ != null && (interfaceC1702406epG11 = interfaceC1583400rCJLIZ.G11()) != null && (value2 = interfaceC1702406epG11.getValue()) != null) {
                        value2.LJFF += i2;
                    }
                }
            }, RxUtil.LIZIZ);
        }
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IBaseDiggService
    public InterfaceC957390auc provideDiggHandler(long j, String diggTargetUid, String str) {
        Intrinsics.checkNotNullParameter(diggTargetUid, "diggTargetUid");
        return new C1427760n9H(j, diggTargetUid, str);
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IDiggService
    public void loadInPublicScreenContext(InterfaceC1585630rFu publicScreenContext, RoomContext roomContext, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(publicScreenContext, "publicScreenContext");
        Intrinsics.checkNotNullParameter(roomContext, "roomContext");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        int i = C1608340rqX.c;
        if (!roomContext.LLFZ()) {
            publicScreenContext.OD0(new C1608340rqX(roomContext));
        }
    }
}
