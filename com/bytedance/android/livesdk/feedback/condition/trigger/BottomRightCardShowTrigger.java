package com.bytedance.android.livesdk.feedback.condition.trigger;

import X.C0ZS3;
import X.C1546005uh;
import X.C1616760s47;
import X.InterfaceC1623930sFg;
import X.InterfaceC652690Pc8;
import Y.AConsumerS109S0100000_22;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.room.api.messagewindow.container.MsgWindowPosition;
import com.bytedance.android.live.room.api.messagewindow.service.IMsgWindowService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.feedback.condition.trigger.base.TriggerId;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS354S0000000_2;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.AFLambdaS357S0000000_5;
import kotlin.jvm.internal.AFLambdaS380S0000000_22;
import kotlin.jvm.internal.ALambdaS906S0100000_22;

/* loaded from: classes16.dex */
public final class BottomRightCardShowTrigger extends C0ZS3<Boolean> implements Observer<KVData> {
    public final DataCenter c;
    public final List<Object> d;
    public final TriggerId e;

    public BottomRightCardShowTrigger() {
        throw null;
    }

    @Override // X.C0ZS4
    public final TriggerId getId() {
        return this.e;
    }

    @Override // X.C0ZS3, X.C0ZS4
    public final void startObserve() {
        InterfaceC1623930sFg interfaceC1623930sFgCardStateDispatcher;
        C1616760s47 c1616760s47LIZIZ;
        Observable<T> observable;
        Observable observableObserveOn;
        Disposable disposableSubscribe;
        String idStr;
        Room room;
        super.startObserve();
        DataCenter dataCenter = this.c;
        if (dataCenter != null) {
            dataCenter.observe("cmd_interact_player_view_change", this);
            dataCenter.observe("data_live_interactive_component_show", this);
            dataCenter.observe("data_promotion_right_card_container_show", this);
            dataCenter.observe("data_paid_live_ticket_card_show", this);
            dataCenter.observe("data_bottom_right_state", this);
            dataCenter.observe("cmd_video_talkroom_state_change", this);
            dataCenter.observe("data_is_blind_box_banner_present", this);
            C1546005uh c1546005uh = C1546005uh.LIZ;
            Integer value = c1546005uh.getValue();
            if (value != null && value.intValue() == 1) {
                dataCenter.observe("data_right_bottom_banner_container_show", this);
            }
            Integer value2 = c1546005uh.getValue();
            if (value2 != null && value2.intValue() == 0) {
                dataCenter.observe("data_right_bottom_banner_show", this);
            }
            dataCenter.observe("paid_live_show_share_ticket_panel", this);
            Pair<String, ? extends Object>[] pairArr = new Pair[1];
            DataCenter dataCenter2 = this.c;
            if (dataCenter2 != null && (room = DataCenterExtensionsKt.room(dataCenter2)) != null) {
                idStr = room.getIdStr();
            } else {
                idStr = null;
            }
            pairArr[0] = TuplesKt.to("roomId", idStr);
            LIZJ("startObserve", pairArr);
        }
        IMsgWindowService iMsgWindowService = (IMsgWindowService) ServiceManager.getService(IMsgWindowService.class);
        if (iMsgWindowService != null && (interfaceC1623930sFgCardStateDispatcher = iMsgWindowService.cardStateDispatcher(this.c)) != null && (c1616760s47LIZIZ = interfaceC1623930sFgCardStateDispatcher.LIZIZ()) != null && (observable = c1616760s47LIZIZ.LIZIZ) != 0 && (observableObserveOn = observable.observeOn(AndroidSchedulers.mainThread())) != null && (disposableSubscribe = observableObserveOn.subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 195), 80), new AConsumerS109S0100000_22((Function1) AFLambdaS380S0000000_22.get$arr$(96), 80))) != null) {
            LIZIZ(disposableSubscribe);
        }
    }

    public final boolean LJI() {
        IMsgWindowService iMsgWindowService;
        InterfaceC652690Pc8 interfaceC652690Pc8CardRecorder;
        List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Boolean[]{Boolean.valueOf(LJII("data_live_interactive_component_show", null)), Boolean.valueOf(LJII("data_promotion_right_card_container_show", null)), Boolean.valueOf(LJII("data_paid_live_ticket_card_show", null)), Boolean.valueOf(LJII("data_is_blind_box_banner_present", null)), Boolean.valueOf(LJII("data_right_bottom_banner_container_show", null)), Boolean.valueOf(LJII("cmd_interact_player_view_change", AFLambdaS380S0000000_22.get$arr$(95))), Boolean.valueOf(LJII("data_bottom_right_state", AFLambdaS357S0000000_5.get$arr$(55))), Boolean.valueOf(LJII("cmd_video_talkroom_state_change", AFLambdaS354S0000000_2.get$arr$(56))), Boolean.valueOf(LJII("paid_live_show_share_ticket_panel", AFLambdaS355S0000000_3.get$arr$(464)))});
        if ((listListOf instanceof Collection) && listListOf.isEmpty()) {
            DataCenter dataCenter = this.c;
            iMsgWindowService = (IMsgWindowService) ServiceManager.getService(IMsgWindowService.class);
            return iMsgWindowService != null ? false : false;
        }
        Iterator it = listListOf.iterator();
        while (it.hasNext()) {
            if (((Boolean) it.next()).booleanValue()) {
                break;
            }
        }
        DataCenter dataCenter2 = this.c;
        iMsgWindowService = (IMsgWindowService) ServiceManager.getService(IMsgWindowService.class);
        if (iMsgWindowService != null || (interfaceC652690Pc8CardRecorder = iMsgWindowService.cardRecorder()) == null || !interfaceC652690Pc8CardRecorder.LIZ(dataCenter2, MsgWindowPosition.BOTTOM_RIGHT)) {
            return false;
        }
        List<Object> list = this.d;
        if (list != null && (!(list instanceof Collection) || !list.isEmpty())) {
            Iterator<T> it2 = list.iterator();
            while (it2.hasNext()) {
                if (interfaceC652690Pc8CardRecorder.LIZIZ(dataCenter2, it2.next(), MsgWindowPosition.BOTTOM_RIGHT)) {
                    return false;
                }
            }
        }
        return true;
    }

    public BottomRightCardShowTrigger(DataCenter dataCenter) {
        this.c = dataCenter;
        this.d = null;
        this.e = TriggerId.BOTTOM_RIGHT_CARD_SHOW;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0012  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    @Override // androidx.lifecycle.Observer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onChanged(java.lang.Object r6) {
        /*
            Method dump skipped, instructions count: 304
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.feedback.condition.trigger.BottomRightCardShowTrigger.onChanged(java.lang.Object):void");
    }

    public final <T> boolean LJII(String str, Function1<? super T, Boolean> function1) {
        Boolean boolInvoke;
        DataCenter dataCenter = this.c;
        Boolean bool = null;
        if (dataCenter != null) {
            bool = (Object) dataCenter.get(str, (String) null);
        }
        if (bool == null) {
            return false;
        }
        if (bool instanceof Boolean) {
            return bool.booleanValue();
        }
        if (function1 == null || (boolInvoke = function1.invoke(bool)) == null) {
            return false;
        }
        return boolInvoke.booleanValue();
    }
}
