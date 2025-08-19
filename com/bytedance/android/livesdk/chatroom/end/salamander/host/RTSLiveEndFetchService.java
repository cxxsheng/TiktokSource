package com.bytedance.android.livesdk.chatroom.end.salamander.host;

import X.C0B27;
import X.C1634230sWI;
import X.C1637570sbg;
import X.C277170Amu;
import X.C919980ZwH;
import X.C941030aUE;
import X.C945080aal;
import X.C947000adr;
import X.C947050adw;
import X.C950020aij;
import X.InterfaceC918970Zue;
import X.InterfaceC947030adu;
import X.InterfaceC947090ae0;
import Y.AConsumerS109S0100000_22;
import android.content.Context;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import com.bytedance.android.live.base.model.user.FollowInfo;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.room.IMiddlewareRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.end.api.LiveEndApi;
import com.bytedance.android.livesdk.chatroom.end.tabliveguide.api.EndPageTabliveApi;
import com.bytedance.android.livesdk.chatroom.model.EndingPageAnchorInfo;
import com.bytedance.android.livesdk.chatroom.model.LiveEndInfo;
import com.bytedance.android.livesdk.end.EndingPageGuideCardInfo;
import com.bytedance.android.livesdk.end.LiveEndPageData;
import com.bytedance.android.livesdk.event.FollowStatusDataErrorEvent;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.Observable;
import io.reactivex.functions.BiFunction;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS435S0000000_22;
import kotlin.jvm.internal.ALambdaS495S0200000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class RTSLiveEndFetchService implements InterfaceC947090ae0 {
    public final DataCenter LIZ;
    public final Fragment LIZIZ;
    public final Context LIZJ;
    public final C947000adr LIZLLL;
    public Long LJ;

    @Override // X.InterfaceC947090ae0
    public final void LIZ(C947050adw params) {
        Observable<C941030aUE<LiveEndInfo>> liveEndInfo;
        InterfaceC918970Zue interfaceC918970Zue;
        Observable<C941030aUE<LiveEndInfo>> liveEndInfo2;
        InterfaceC918970Zue interfaceC918970Zue2;
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZLLL.LJIIIIZZ();
        if (C277170Amu.LIZ.getValue().LIZ()) {
            LiveEndApi liveEndApi = (LiveEndApi) C919980ZwH.LIZ().getService(LiveEndApi.class);
            Observable<C941030aUE<C0B27>> endPageTabliveData = null;
            if (liveEndApi != null) {
                liveEndInfo2 = liveEndApi.getLiveEndInfo(Long.valueOf(params.LIZIZ), params.LIZLLL, Long.valueOf(params.LJ), params.LJFF);
            } else {
                liveEndInfo2 = null;
            }
            EndPageTabliveApi endPageTabliveApi = (EndPageTabliveApi) C919980ZwH.LIZ().getService(EndPageTabliveApi.class);
            if (endPageTabliveApi != null) {
                String str = params.LIZJ;
                if (str == null) {
                    str = "";
                }
                endPageTabliveData = endPageTabliveApi.getEndPageTabliveData(str, String.valueOf(params.LIZIZ), "end_page");
            }
            final AFLambdaS435S0000000_22 aFLambdaS435S0000000_22 = AFLambdaS435S0000000_22.get$arr$(57);
            Observable observableZip = Observable.zip(liveEndInfo2, endPageTabliveData, new BiFunction(aFLambdaS435S0000000_22) { // from class: X.0adx
                public final /* synthetic */ Function2 LIZ;

                {
                    Intrinsics.checkNotNullParameter(aFLambdaS435S0000000_22, "function");
                    this.LIZ = aFLambdaS435S0000000_22;
                }

                @Override // io.reactivex.functions.BiFunction
                public final /* synthetic */ Object apply(Object obj, Object obj2) {
                    return this.LIZ.invoke(obj, obj2);
                }
            });
            if (observableZip != null) {
                C1637570sbg c1637570sbg = RxUtil.LIZ;
                Observable observableCompose = observableZip.compose(new C945080aal());
                if (observableCompose != null && (interfaceC918970Zue2 = (InterfaceC918970Zue) observableCompose.as(C1634230sWI.LIZLLL(this.LIZIZ))) != null) {
                    interfaceC918970Zue2.LIZJ(new AConsumerS109S0100000_22((Function1) new ALambdaS495S0200000_22(this, params, 40), 54), new AConsumerS109S0100000_22((Function1) new ALambdaS495S0200000_22(this, params, 41), 54));
                    return;
                }
                return;
            }
            return;
        }
        LiveEndApi liveEndApi2 = (LiveEndApi) C919980ZwH.LIZ().getService(LiveEndApi.class);
        if (liveEndApi2 == null || (liveEndInfo = liveEndApi2.getLiveEndInfo(Long.valueOf(params.LIZIZ), params.LIZLLL, Long.valueOf(params.LJ), params.LJFF)) == null) {
            return;
        }
        C1637570sbg c1637570sbg2 = RxUtil.LIZ;
        Observable<R> observableCompose2 = liveEndInfo.compose(new C945080aal());
        if (observableCompose2 == 0 || (interfaceC918970Zue = (InterfaceC918970Zue) observableCompose2.as(C1634230sWI.LIZLLL(this.LIZIZ))) == null) {
            return;
        }
        interfaceC918970Zue.LIZJ(new AConsumerS109S0100000_22((Function1) new ALambdaS495S0200000_22(this, params, 42), 54), new AConsumerS109S0100000_22((Function1) new ALambdaS495S0200000_22(this, params, 43), 54));
    }

    public final LiveEndPageData LIZJ(EndingPageGuideCardInfo guideCardInfo, LiveEndInfo data) {
        String idStr;
        Room room;
        User owner;
        Room room2;
        User owner2;
        Intrinsics.checkNotNullParameter(guideCardInfo, "guideCardInfo");
        Intrinsics.checkNotNullParameter(data, "data");
        EndingPageAnchorInfo anchorInfo = data.getAnchorInfo();
        Boolean boolValueOf = null;
        if (anchorInfo != null && (room2 = anchorInfo.getRoom()) != null && (owner2 = room2.getOwner()) != null) {
            idStr = owner2.getIdStr();
        } else {
            idStr = null;
        }
        String strValueOf = String.valueOf(idStr);
        EndingPageAnchorInfo anchorInfo2 = data.getAnchorInfo();
        if (anchorInfo2 != null && (room = anchorInfo2.getRoom()) != null && (owner = room.getOwner()) != null) {
            boolValueOf = Boolean.valueOf(owner.isFollowing());
        }
        return C950020aij.LIZ(guideCardInfo, this.LJ, strValueOf, boolValueOf, this.LIZJ);
    }

    public static void LIZIZ(FollowInfo followInfo, String str, String str2) {
        String str3;
        String str4 = str;
        InterfaceC947030adu interfaceC947030aduFollowTeaAndTraceMonitor = ((IMiddlewareRoomService) ServiceManager.LJIIJ(IMiddlewareRoomService.class)).followTeaAndTraceMonitor();
        String strLIZIZ = interfaceC947030aduFollowTeaAndTraceMonitor.LIZIZ(followInfo);
        if (TextUtils.isEmpty(strLIZIZ)) {
            str3 = ProfileManager.VERSION;
        } else {
            str3 = "0";
        }
        FollowStatusDataErrorEvent.FollowDataSource followDataSource = FollowStatusDataErrorEvent.FollowDataSource.END_LIVE_FOLLOW;
        if (str4 == null) {
            str4 = "";
        }
        interfaceC947030aduFollowTeaAndTraceMonitor.LIZ(str3, followDataSource, strLIZIZ, str4, str2, followInfo, "");
    }

    public RTSLiveEndFetchService(DataCenter dataCenter, Fragment fragment, Context context, C947000adr performanceLogger) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(performanceLogger, "performanceLogger");
        this.LIZ = dataCenter;
        this.LIZIZ = fragment;
        this.LIZJ = context;
        this.LIZLLL = performanceLogger;
    }
}
