package com.bytedance.android.livesdk.audiencerecord;

import X.C1360205Dx;
import X.C1396020mK5;
import X.C1637570sbg;
import X.C1713006gX;
import X.C1769906pi;
import X.C1963007fl;
import X.C1HOJ;
import X.C1HOK;
import X.C2294091Ek8;
import X.C2525209oF;
import X.C941030aUE;
import X.C945080aal;
import X.InterfaceC1766906pE;
import X.InterfaceC2294141EkD;
import Y.AActionS609S0100000_51;
import Y.AConsumerS138S0100000_51;
import Y.AOSubscribeS80S1100000_3;
import android.animation.ValueAnimator;
import android.text.TextUtils;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.audiencerecord.BacktrackServiceImp;
import com.bytedance.android.livesdk.audiencerecord.api.BacktrackState;
import com.bytedance.android.livesdk.audiencerecord.api.LiveAudienceBackRecordApi;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdkapi.depend.live.ILiveRecordService;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS935S0100000_51;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class BacktrackServiceImp implements InterfaceC2294141EkD, OnMessageListener, InterfaceC1766906pE, Observer<KVData> {
    public final DataCenter a;
    public final Room b;
    public final C2294091Ek8 c;
    public final C1360205Dx d;
    public final C1HOK e;
    public final CompositeDisposable f;
    public IMessageManager g;
    public Disposable h;
    public ValueAnimator i;
    public C1HOJ j;
    public String k;
    public boolean l;

    @Override // X.InterfaceC2294141EkD
    public final void LIZ() {
        this.l = true;
    }

    @Override // X.InterfaceC2294141EkD
    public final C1HOJ LIZJ() {
        return this.j;
    }

    @Override // X.InterfaceC2294141EkD
    public final C2294091Ek8 LIZLLL() {
        return this.c;
    }

    @Override // X.InterfaceC2294141EkD
    public final String LJFF() {
        return this.k;
    }

    @Override // X.InterfaceC2294141EkD
    public final void cancel() {
        LJII(BacktrackState.IDLE);
    }

    @Override // X.InterfaceC2294141EkD
    public final void LJ() {
        this.k = null;
        this.l = false;
        this.f.clear();
        ValueAnimator valueAnimator = this.i;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        Disposable disposable = this.h;
        if (disposable != null) {
            disposable.dispose();
        }
        this.c.LJFF(BacktrackState.IDLE);
        LIZIZ();
    }

    @Override // X.InterfaceC2294141EkD
    public final void release() {
        if (this.c.LIZ == BacktrackState.BACKTRACK_DOING) {
            this.d.LIZ("exit_room");
        }
        LJII(BacktrackState.IDLE);
        IMessageManager iMessageManager = this.g;
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener(this);
        }
        C1713006gX.LIZLLL().LJ().LJII(this);
    }

    @Override // X.InterfaceC2294141EkD
    public final void LIZIZ() {
        long id;
        Disposable disposableSubscribe;
        this.c.LJFF(BacktrackState.STARTED);
        C1713006gX.LIZLLL().getClass();
        LiveAudienceBackRecordApi liveAudienceBackRecordApi = (LiveAudienceBackRecordApi) LiveClient.get().getService(LiveAudienceBackRecordApi.class);
        Room room = this.b;
        long j = 0;
        if (room != null) {
            id = room.getId();
        } else {
            id = 0;
        }
        Long value = C1769906pi.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        long jLongValue = value.longValue();
        Long value2 = new SSettingKey<Long>() { // from class: X.17rR
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
        long jLongValue2 = value2.longValue();
        C1HOJ c1hoj = this.j;
        if (c1hoj != null) {
            j = c1hoj.LJI;
        }
        Observable<C941030aUE<C1HOJ>> observableQueryAudienceBacktrack = liveAudienceBackRecordApi.queryAudienceBacktrack(id, jLongValue, jLongValue2, j);
        if (observableQueryAudienceBacktrack != null) {
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            Observable<R> observableCompose = observableQueryAudienceBacktrack.compose(new C945080aal());
            if (observableCompose != 0 && (disposableSubscribe = observableCompose.subscribe(new AConsumerS138S0100000_51((Function1) new ALambdaS935S0100000_51(this, 15), 12), new AConsumerS138S0100000_51((Function1) new ALambdaS935S0100000_51(this, 16), 12))) != null) {
                this.f.add(disposableSubscribe);
            }
        }
    }

    public final void LJI(String str) {
        LJII(BacktrackState.ERROR);
        ToastUtil.centerToast(R.string.__res_0x7f11a02e);
        this.d.LIZ(str);
    }

    public final void LJII(BacktrackState backtrackState) {
        this.k = null;
        this.l = false;
        this.j = null;
        this.f.clear();
        ValueAnimator valueAnimator = this.i;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        Disposable disposable = this.h;
        if (disposable != null) {
            disposable.dispose();
        }
        this.c.LJFF(backtrackState);
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        KVData kVData = (KVData) obj;
        if (kVData != null) {
            IMessageManager iMessageManager = null;
            if ("data_message_manager".equals(kVData.getKey())) {
                Object data = kVData.getData();
                if (data instanceof IMessageManager) {
                    iMessageManager = (IMessageManager) data;
                }
                this.g = iMessageManager;
                if (iMessageManager != null) {
                    iMessageManager.addMessageListener(MessageType.ANCHOR_BACK_RECORD_MESSAGE.getIntType(), this);
                }
            }
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        String str;
        if (iMessage != null && (iMessage instanceof C2525209oF)) {
            Disposable disposable = this.h;
            if (disposable != null) {
                disposable.dispose();
            }
            ValueAnimator valueAnimator = this.i;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            C2525209oF c2525209oF = (C2525209oF) iMessage;
            if (c2525209oF.d) {
                String str2 = c2525209oF.c;
                C1HOJ c1hoj = this.j;
                if (c1hoj != null) {
                    str = c1hoj.LJ;
                } else {
                    str = null;
                }
                if (TextUtils.equals(str2, str)) {
                    C1HOJ c1hoj2 = this.j;
                    if (c1hoj2 != null) {
                        c1hoj2.LIZ = c2525209oF.a;
                        c1hoj2.LIZIZ = c2525209oF.b;
                    }
                    this.c.LJFF(BacktrackState.PREVIEWING);
                    LJIIIIZZ(this.c.LIZIZ);
                    return;
                }
            }
            LJI("server");
        }
    }

    public final void LJIIIIZZ(float f) {
        List<String> list;
        final String strLIZIZ = C1963007fl.LIZIZ();
        this.c.LJFF(BacktrackState.BACKTRACK_DOING);
        C1HOK c1hok = this.e;
        C1HOJ c1hoj = this.j;
        if (c1hoj != null) {
            list = c1hoj.LIZIZ;
        } else {
            list = null;
        }
        c1hok.getClass();
        ArrayList arrayList = new ArrayList();
        Observable observableLIZ = C1396020mK5.LIZ(list, arrayList, f, 98.0f);
        Observable observableCreate = Observable.create(new AOSubscribeS80S1100000_3(arrayList, strLIZIZ, 0));
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        Observable observableDoOnComplete = Observable.concat(observableLIZ, observableCreate).doOnDispose(new AActionS609S0100000_51(arrayList, 4)).doOnComplete(new AActionS609S0100000_51(arrayList, 5));
        Intrinsics.checkNotNullExpressionValue(observableDoOnComplete, "doOnComplete(...)");
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        Disposable disposableSubscribe = observableDoOnComplete.compose(new C945080aal()).subscribe(new AConsumerS138S0100000_51((Function1) new ALambdaS935S0100000_51(this, 23), 12), new AConsumerS138S0100000_51((Function1) new ALambdaS935S0100000_51(this, 24), 12), new Action() { // from class: X.1HOI
            @Override // io.reactivex.functions.Action
            public final void run() {
                this.a.d.LIZIZ();
                BacktrackServiceImp backtrackServiceImp = this.a;
                backtrackServiceImp.k = strLIZIZ;
                backtrackServiceImp.c.LJFF(BacktrackState.DONE);
                this.a.a.lambda$put$1("cmd_show_aud_backtrack_finished_popup", new Object());
            }
        });
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        this.f.add(disposableSubscribe);
    }

    @Override // X.InterfaceC1766906pE
    public final void TO(ILiveRecordService.PublishStatus status, int i) {
        Intrinsics.checkNotNullParameter(status, "status");
        if (status == ILiveRecordService.PublishStatus.PUBLISH_FINISH && this.l) {
            LJII(BacktrackState.IDLE);
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.1HOK] */
    public BacktrackServiceImp(Room room, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.a = dataCenter;
        this.b = room;
        C2294091Ek8 c2294091Ek8 = new C2294091Ek8();
        this.c = c2294091Ek8;
        this.d = new C1360205Dx(room, c2294091Ek8);
        this.e = new Object() { // from class: X.1HOK
        };
        this.f = new CompositeDisposable();
        IMessageManager iMessageManager = (IMessageManager) dataCenter.get("data_message_manager");
        this.g = iMessageManager;
        if (iMessageManager != null) {
            iMessageManager.addMessageListener(MessageType.ANCHOR_BACK_RECORD_MESSAGE.getIntType(), this);
        } else {
            dataCenter.observe("data_message_manager", this);
        }
        C1713006gX.LIZLLL().LJ().LJIIIZ(this);
    }
}
