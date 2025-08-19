package X;

import Y.AActionS423S0200000_51;
import Y.AConsumerS138S0100000_51;
import Y.AConsumerS294S0200000_51;
import Y.AConsumerS91S0100000_3;
import Y.AOSubscribeS24S2100000_12;
import Y.AOSubscribeS380S0200000_50;
import android.animation.ValueAnimator;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livesdk.chatroom.api.RoomRetrofitApi;
import com.bytedance.android.livesdk.log.LiveTraceLogger;
import com.bytedance.android.livesdkapi.depend.live.IAnchorBacktrackService;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.common.file.FileUtils;
import com.ss.android.ugc.bytex.async.stack.delegate.hook.AsyncTaskHook;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HO6, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HO6 implements IAnchorBacktrackService, OnMessageListener {
    public final String a;
    public DataCenter b;
    public IMessageManager c;
    public C0AN7 e;
    public C2525209oF f;
    public Disposable g;
    public Disposable h;
    public Disposable i;
    public int j;
    public ValueAnimator k;
    public ValueAnimator l;
    public IAnchorBacktrackService.State d = IAnchorBacktrackService.State.IDLE;

    /* renamed from: m, reason: collision with root package name */
    public final C1GAV f4981m = new C1GAV(this);

    @Override // com.bytedance.android.livesdkapi.depend.live.IAnchorBacktrackService
    public final int LIZJ() {
        return this.j;
    }

    @Override // com.bytedance.android.livesdkapi.depend.live.IAnchorBacktrackService
    public final IAnchorBacktrackService.State getState() {
        return this.d;
    }

    @Override // com.bytedance.android.livesdkapi.depend.live.IAnchorBacktrackService
    public final String LJFF() {
        C2525209oF c2525209oF = this.f;
        if (c2525209oF == null) {
            return "";
        }
        return c2525209oF.a;
    }

    @Override // com.bytedance.android.livesdkapi.depend.live.IAnchorBacktrackService
    public final long getDuration() {
        C2525209oF c2525209oF = this.f;
        if (c2525209oF == null) {
            return 0L;
        }
        return c2525209oF.f - c2525209oF.e;
    }

    public final void LJIIIIZZ() {
        ValueAnimator valueAnimator = this.k;
        if (valueAnimator != null) {
            valueAnimator.removeAllUpdateListeners();
            this.k.cancel();
            this.k = null;
        }
        ValueAnimator valueAnimator2 = this.l;
        if (valueAnimator2 != null) {
            valueAnimator2.removeAllListeners();
            this.l.cancel();
            this.l = null;
        }
    }

    @Override // com.bytedance.android.livesdkapi.depend.live.IAnchorBacktrackService
    public final void release() {
        LJIIIIZZ();
        Disposable disposable = this.g;
        if (disposable != null && !disposable.isDisposed()) {
            this.g.dispose();
        }
        Disposable disposable2 = this.h;
        if (disposable2 != null && !disposable2.isDisposed()) {
            this.h.dispose();
        }
        Disposable disposable3 = this.i;
        if (disposable3 != null && !disposable3.isDisposed()) {
            this.i.isDisposed();
        }
        IMessageManager iMessageManager = this.c;
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener(this);
        }
        this.c = null;
        this.b = null;
    }

    @Override // com.bytedance.android.livesdkapi.depend.live.IAnchorBacktrackService
    public final void LIZLLL() {
        String str;
        if (LJII(IAnchorBacktrackService.State.BACKTRACK_DOING)) {
            LJIIIIZZ();
            C1713006gX.LIZLLL().getClass();
            RoomRetrofitApi roomRetrofitApi = (RoomRetrofitApi) LiveClient.get().getService(RoomRetrofitApi.class);
            DataCenter dataCenter = this.b;
            long jLongValue = 0;
            if (dataCenter != null) {
                jLongValue = ((Long) dataCenter.get("data_room_id", (String) 0L)).longValue();
            }
            C0AN7 c0an7 = this.e;
            if (c0an7 != null) {
                str = c0an7.LIZJ;
            } else {
                str = "";
            }
            Observable<C1430760nE7<Void, Extra>> observableAnchorCancelBacktrack = roomRetrofitApi.anchorCancelBacktrack(jLongValue, str);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            this.i = observableAnchorCancelBacktrack.compose(new C945080aal()).subscribe(RxUtil.LIZJ, RxUtil.LIZIZ);
        }
        this.f = null;
        LJIIJ(IAnchorBacktrackService.State.BACKTRACK_DONE, IAnchorBacktrackService.State.IDLE);
    }

    @Override // com.bytedance.android.livesdkapi.depend.live.IAnchorBacktrackService
    public final void LIZIZ() {
        DataCenter dataCenter;
        IAnchorBacktrackService.State state = IAnchorBacktrackService.State.IDLE;
        if (!LJII(state) || (dataCenter = this.b) == null) {
            return;
        }
        if (this.c == null) {
            IMessageManager iMessageManager = (IMessageManager) dataCenter.get("data_message_manager", (String) null);
            this.c = iMessageManager;
            if (iMessageManager != null) {
                iMessageManager.addMessageListener(MessageType.ANCHOR_BACK_RECORD_MESSAGE.getIntType(), this);
            }
        }
        LJIIJ(state, IAnchorBacktrackService.State.BACKTRACK_DOING);
        C1713006gX.LIZLLL().getClass();
        RoomRetrofitApi roomRetrofitApi = (RoomRetrofitApi) LiveClient.get().getService(RoomRetrofitApi.class);
        long jLongValue = ((Long) this.b.get("data_room_id", (String) 0L)).longValue();
        int iIntValue = C1769806ph.LIZ.getValue().intValue() * 60;
        if (iIntValue <= 0) {
            iIntValue = 300;
        }
        this.g = roomRetrofitApi.queryAnchorBacktrack(jLongValue, iIntValue).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe(new AConsumerS138S0100000_51(this, 55), new AConsumerS138S0100000_51(this, 56));
        this.b.lambda$put$1("data_save_back_record_preview_info", null);
        this.b.lambda$put$1("cmd_screenshot_live_room", this.f4981m);
    }

    public final boolean LJII(IAnchorBacktrackService.State state) {
        if (state == this.d) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ(List list) {
        if (!CollectionUtils.isEmpty(list)) {
            AsyncTaskHook.execute(new C0HR2(), list.toArray(new String[0]));
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        if (iMessage != null && iMessage.getIntType() == MessageType.ANCHOR_BACK_RECORD_MESSAGE.getIntType()) {
            IAnchorBacktrackService.State state = IAnchorBacktrackService.State.BACKTRACK_DOING;
            if (!LJII(state)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("check state error, current state: ");
                sb.append(this.d);
                LJIIIZ("handle message error", StringBuilderCache.release(sb));
                return;
            }
            C2525209oF c2525209oF = (C2525209oF) iMessage;
            if (!TextUtils.equals(this.e.LIZJ, c2525209oF.c)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("check executionId error, current id: ");
                sb2.append(this.e.LIZJ);
                sb2.append(", message id: ");
                sb2.append(c2525209oF.c);
                LJIIIZ("handle message error", StringBuilderCache.release(sb2));
                return;
            }
            LJIIIIZZ();
            if (c2525209oF.d && !TextUtils.isEmpty(c2525209oF.a) && !CollectionUtils.isEmpty(c2525209oF.b)) {
                this.f = c2525209oF;
                LJIIJ(state, IAnchorBacktrackService.State.BACKTRACK_DONE);
                return;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("invalid message, executionId: ");
            sb3.append(c2525209oF.c);
            sb3.append(", success: ");
            sb3.append(c2525209oF.d);
            LJIIIZ("handle message error", StringBuilderCache.release(sb3));
            LJIIJ(state, IAnchorBacktrackService.State.IDLE);
        }
    }

    @Override // com.bytedance.android.livesdkapi.depend.live.IAnchorBacktrackService
    public final void LJI(final Context context) {
        IAnchorBacktrackService.State state = IAnchorBacktrackService.State.BACKTRACK_DONE;
        if (!LJII(state)) {
            return;
        }
        LJIIJ(state, IAnchorBacktrackService.State.SAVE_DRAFT);
        ArrayList arrayList = new ArrayList();
        String[] strArr = new String[this.f.b.size()];
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < this.f.b.size(); i++) {
            String str = this.f.b.get(i);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.a);
            sb.append(File.separator);
            sb.append(i);
            sb.append("_");
            sb.append(Uri.parse(str).getLastPathSegment());
            String strRelease = StringBuilderCache.release(sb);
            arrayList.add(new Pair(str, strRelease));
            strArr[i] = strRelease;
            arrayList2.add(strRelease);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(this.a);
        String str2 = File.separator;
        sb2.append(str2);
        sb2.append(this.f.c);
        sb2.append(".mp4");
        final String strRelease2 = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(this.a);
        sb3.append(str2);
        sb3.append(this.f.c);
        sb3.append("_");
        sb3.append(System.currentTimeMillis());
        sb3.append(".mp4");
        final String strRelease3 = StringBuilderCache.release(sb3);
        arrayList2.add(strRelease2);
        this.h = Observable.concat(Observable.create(new AOSubscribeS380S0200000_50(this, arrayList, 3)), Observable.create(new C1824906ya(this, strArr, strRelease2)).subscribeOn(Schedulers.io()), Observable.create(new ObservableOnSubscribe() { // from class: X.0Otj
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter observableEmitter) {
                C1HO6 c1ho6 = this.LIZ;
                String str3 = strRelease3;
                String str4 = strRelease2;
                c1ho6.getClass();
                try {
                    File file = new File(str3);
                    FileUtils.LIZIZ(new File(str4), file);
                    if (file.exists()) {
                        observableEmitter.onNext(100);
                        observableEmitter.onComplete();
                    } else {
                        observableEmitter.onError(new RuntimeException("rename file failed."));
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.ch.bac3.liv32", "lam11ren3fitas7", "java/lang/Exception", ProfileManager.VERSION);
                    observableEmitter.onError(e);
                }
            }
        }).subscribeOn(Schedulers.io()), Observable.create(new ObservableOnSubscribe() { // from class: X.15CE
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter observableEmitter) {
                C1HO6 c1ho6 = this.LIZ;
                String str3 = strRelease3;
                Context context2 = context;
                c1ho6.getClass();
                IHostBusiness iHostBusiness = (IHostBusiness) ServiceManager.getService(IHostBusiness.class);
                C20521815Bt c20521815Bt = new C20521815Bt();
                Intrinsics.checkNotNullParameter(str3, "<set-?>");
                c20521815Bt.LIZJ = str3;
                c20521815Bt.LIZLLL = 360000;
                iHostBusiness.checkImportVideo(context2, c20521815Bt, new C15CF(c1ho6, observableEmitter, str3, iHostBusiness, context2));
            }
        })).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3(this, 673), new AConsumerS294S0200000_51(this, arrayList2, 8), new AActionS423S0200000_51(this, arrayList2, 2));
    }

    public C1HO6(DataCenter dataCenter, String str) {
        this.a = str;
        this.b = dataCenter;
        IMessageManager iMessageManager = (IMessageManager) dataCenter.get("data_message_manager", (String) null);
        this.c = iMessageManager;
        if (iMessageManager != null) {
            iMessageManager.addMessageListener(MessageType.ANCHOR_BACK_RECORD_MESSAGE.getIntType(), this);
        }
    }

    public final void LJIIIZ(String str, String str2) {
        String str3;
        HashMap map = new HashMap();
        map.put("event_name", str);
        map.put("event_info", str2);
        C0AN7 c0an7 = this.e;
        if (c0an7 == null) {
            str3 = "";
        } else {
            str3 = c0an7.LIZJ;
        }
        map.put("execution_id", str3);
        LiveTraceLogger.inst().LJIIJJI("ttlive_anchor_backtrack", map);
    }

    public final void LJIIJ(IAnchorBacktrackService.State state, IAnchorBacktrackService.State state2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pre state: ");
        sb.append(state);
        sb.append(", cur state: ");
        sb.append(state2);
        LJIIIZ("state_change", StringBuilderCache.release(sb));
        this.d = state2;
        DataCenter dataCenter = this.b;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("data_backtrack_state_changed", new C1773306qG(state, state2));
        }
    }

    @Override // com.bytedance.android.livesdkapi.depend.live.IAnchorBacktrackService
    public final void LJ(Context context, String str) {
        IAnchorBacktrackService.State state = IAnchorBacktrackService.State.BACKTRACK_DONE;
        if (!LJII(state)) {
            return;
        }
        LJIIJ(state, IAnchorBacktrackService.State.DOWNLOAD);
        ArrayList arrayList = new ArrayList();
        String[] strArr = new String[this.f.b.size()];
        ArrayList arrayList2 = new ArrayList();
        for (int i = 0; i < this.f.b.size(); i++) {
            String str2 = this.f.b.get(i);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.a);
            sb.append(File.separator);
            sb.append(i);
            sb.append("_");
            sb.append(Uri.parse(str2).getLastPathSegment());
            String strRelease = StringBuilderCache.release(sb);
            arrayList.add(new Pair(str2, strRelease));
            strArr[i] = strRelease;
            arrayList2.add(strRelease);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(this.a);
        sb2.append(File.separator);
        sb2.append(this.f.c);
        sb2.append(".mp4");
        String strRelease2 = StringBuilderCache.release(sb2);
        arrayList2.add(strRelease2);
        this.h = Observable.concat(Observable.create(new AOSubscribeS380S0200000_50(this, arrayList, 3)), Observable.create(new C1824906ya(this, strArr, strRelease2)).subscribeOn(Schedulers.io()), Observable.create(new AOSubscribeS24S2100000_12(context, str, strRelease2, 4)).subscribeOn(Schedulers.io())).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3(this, 674), new AConsumerS294S0200000_51(this, arrayList2, 9), new AActionS423S0200000_51(this, arrayList2, 3));
    }
}
