package com.bytedance.android.gamecp.business.download.ai;

import X.AnonymousClass1208;
import X.C0AED;
import X.C0PH5;
import X.C19598611fJ;
import X.C19606211gX;
import X.C19606711gc;
import X.C19607811gn;
import X.C19611011hJ;
import X.C1EWE;
import X.C646030PFm;
import X.InterfaceC19606011gV;
import X.RunnableC19606611gb;
import Y.AConsumerS126S0100000_39;
import android.content.Context;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.core.service.IGameCpLiveOuterService;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.business.download.ai.AiDownloadPredictor;
import com.bytedance.android.gamecp.common.utils.UtilsKt;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.model.Room;
import com.bytedance.android.gamecp.host_api.model.toolbar.LiveToolbarData;
import com.bytedance.android.gamecp.host_api.model.toolbar.ToolbarComponentData;
import com.bytedance.android.gamecp.host_api.util.gson.GsonHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class AiDownloadPredictor implements WeakHandler.IHandler {
    public final Context a;
    public final long b;
    public final String c;
    public final String d;
    public final CompositeDisposable e;
    public C19606211gX f;
    public long g;
    public boolean h;
    public boolean i;
    public boolean j;
    public boolean k;
    public Disposable l;

    /* renamed from: m, reason: collision with root package name */
    public final WeakHandler f5393m;
    public final RunnableC19606611gb n;
    public final List<C0AED> o;
    public final List<String> p;

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
    }

    public final Room LJ() {
        return HostProxy.getHostService().getLiveService().LIZJ();
    }

    public final boolean LJFF() {
        if (C19607811gn.LIZ.getValue().LJIIJJI()) {
            InterfaceC19606011gV interfaceC19606011gV = (InterfaceC19606011gV) C646030PFm.LIZ(InterfaceC19606011gV.class);
            if (interfaceC19606011gV == null) {
                return false;
            }
            return interfaceC19606011gV.isGameCPRoom(String.valueOf(this.b), this.c, this.d);
        }
        Room roomLJ = LJ();
        if (roomLJ == null || !roomLJ.isGameCPRoom()) {
            return false;
        }
        return true;
    }

    public final void LJII() {
        QmiHandler.removeCallbacks2(this.f5393m, this.n);
        this.j = true;
        this.i = false;
        ((ArrayList) this.p).clear();
        HostProxy.getHostService().getAiService().stopGamePredict();
        if (C19607811gn.LIZ.getValue().LJIIJJI()) {
            Disposable disposable = this.l;
            if (disposable != null) {
                disposable.dispose();
            }
            this.l = null;
            this.k = false;
        }
    }

    public final boolean LIZLLL() throws JSONException {
        if (!LJFF()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("非联运直播间，跳过 ");
            sb.append(this.c);
            sb.append('-');
            sb.append(this.d);
            GameCPLogger.LIZIZ("AiDownloadPredictor", StringBuilderCache.release(sb));
            return false;
        }
        if (!this.i) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("延迟期间，轮询算法包功能被关闭，不再触发智能讲解 ");
            sb2.append(this.c);
            sb2.append('-');
            sb2.append(this.d);
            GameCPLogger.LIZIZ("AiDownloadPredictor", StringBuilderCache.release(sb2));
            return false;
        }
        LIZJ(LJ());
        return true;
    }

    public final void LJI() {
        Boolean boolIsIntroducingCardManually;
        int iLJFF;
        if (C19598611fJ.LIZ.getValue().booleanValue()) {
            return;
        }
        C19607811gn c19607811gn = C19607811gn.LIZ;
        if (c19607811gn.getValue().LIZ() && LIZJ(LJ())) {
            if (!LJFF()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("非联运直播间，跳过 ");
                sb.append(this.c);
                sb.append('-');
                sb.append(this.d);
                GameCPLogger.LIZIZ("AiDownloadPredictor", StringBuilderCache.release(sb));
                return;
            }
            this.i = true;
            boolean zLJIIJJI = c19607811gn.getValue().LJIIJJI();
            if (zLJIIJJI && this.k) {
                C1EWE.LIZIZ(4, "AiDownloadPredictor", "onLoad, 倒计时已经在进行中，不重复执行");
                return;
            }
            IGameCpLiveOuterService iGameCpLiveOuterService = (IGameCpLiveOuterService) C646030PFm.LIZ(InterfaceC19606011gV.class);
            if (iGameCpLiveOuterService != null) {
                boolIsIntroducingCardManually = iGameCpLiveOuterService.isIntroducingCardManually(String.valueOf(this.b), this.c, this.d);
            } else {
                boolIsIntroducingCardManually = null;
            }
            C19611011hJ value = c19607811gn.getValue();
            if (((!value.LJIIJJI() || !value.LJIIJ()) && !c19607811gn.getValue().LJIIJ()) || Intrinsics.areEqual(boolIsIntroducingCardManually, Boolean.TRUE)) {
                iLJFF = c19607811gn.getValue().LJFF();
            } else {
                iLJFF = c19607811gn.getValue().LJI();
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onLoad, room = ");
            sb2.append(this.c);
            sb2.append('-');
            sb2.append(this.d);
            sb2.append(" and delay =");
            sb2.append(iLJFF);
            sb2.append(", 开启智能讲解 optFix=");
            sb2.append(zLJIIJJI);
            C1EWE.LIZIZ(4, "AiDownloadPredictor", StringBuilderCache.release(sb2));
            long j = iLJFF;
            this.g = j;
            if (zLJIIJJI) {
                this.k = true;
                Disposable disposable = this.l;
                if (disposable != null) {
                    disposable.dispose();
                }
                this.l = null;
                this.e.clear();
                Disposable disposableSubscribe = Observable.timer(j, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).doOnDispose(new Action() { // from class: X.11gf
                    @Override // io.reactivex.functions.Action
                    public final void run() {
                        C1EWE.LIZIZ(4, "AiDownloadPredictor", "doOnDispose");
                    }
                }).subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS923S0100000_39(this, 36), 17));
                AnonymousClass1208.LIZ(disposableSubscribe, this.e);
                this.l = disposableSubscribe;
                return;
            }
            AnonymousClass1208.LIZ(Observable.timer(j, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS923S0100000_39(this, 37), 17)), this.e);
            return;
        }
        GameCPLogger.LIZIZ("AiDownloadPredictor", "onLoad, 自动讲解功能未开启");
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0114  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIIZZ() {
        /*
            Method dump skipped, instructions count: 279
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.download.ai.AiDownloadPredictor.LJIIIIZZ():void");
    }

    public final boolean LIZIZ(C0AED c0aed) {
        if (!LIZJ(LJ())) {
            return false;
        }
        if (!C19606711gc.LIZ(false) && C0PH5.LIZ(this.a, c0aed.p)) {
            return false;
        }
        return true;
    }

    public final JSONObject LIZ(List<? extends C0AED> list) throws JSONException {
        Object obj;
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        boolean zLJIIL = C19607811gn.LIZ.getValue().LJIIL();
        for (C0AED c0aed : list) {
            JSONArray jSONArray2 = new JSONArray();
            List<String> list2 = c0aed.n;
            if (list2 != null) {
                Iterator<T> it = list2.iterator();
                while (it.hasNext()) {
                    jSONArray2.put(it.next());
                }
            }
            if (zLJIIL && UtilsKt.LIZIZ(c0aed.c)) {
                jSONObject.putOpt("game_id", c0aed.c);
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.putOpt("id", c0aed.c);
            jSONObject2.putOpt("name", c0aed.getGameName());
            jSONObject2.putOpt("android_package_size", c0aed.f1343m);
            jSONObject2.putOpt("tags", jSONArray2);
            jSONObject2.putOpt("game_category_id", Long.valueOf(c0aed.r));
            jSONObject2.putOpt("game_tag_id", Long.valueOf(c0aed.s));
            jSONObject2.putOpt("download_status", c0aed.b);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.putOpt("game_info", jSONObject2);
            jSONArray.put(jSONObject3);
        }
        jSONObject.putOpt("games", jSONArray);
        if (C19607811gn.LIZ.getValue().LJIIIZ()) {
            obj = ProfileManager.VERSION;
        } else {
            obj = "0";
        }
        jSONObject.putOpt("trans_target", obj);
        if (zLJIIL) {
            jSONObject.putOpt("user_id", HostProxy.getHostService().getUserService().getCurUserId());
        }
        return jSONObject;
    }

    public final boolean LIZJ(Room room) throws JSONException {
        LiveToolbarData toolbarData;
        List<ToolbarComponentData> toolbarDataList;
        Object next;
        String ownerUserId;
        Long roomId;
        String string = null;
        boolean zCanAutoIntro = false;
        if (C19607811gn.LIZ.getValue().LJIIJJI()) {
            InterfaceC19606011gV interfaceC19606011gV = (InterfaceC19606011gV) C646030PFm.LIZ(InterfaceC19606011gV.class);
            if (interfaceC19606011gV != null) {
                zCanAutoIntro = interfaceC19606011gV.canAutoIntro(String.valueOf(this.b), this.c, this.d);
            }
            this.h = zCanAutoIntro;
        } else {
            if (room != null && (toolbarData = room.getToolbarData()) != null && (toolbarDataList = toolbarData.getToolbarDataList()) != null) {
                Iterator<T> it = toolbarDataList.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (((ToolbarComponentData) next).getId() == 5) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                ToolbarComponentData toolbarComponentData = (ToolbarComponentData) next;
                if (toolbarComponentData != null) {
                    AiIntroStatus statusList = ((GamePromotionExtra) GsonProtectorUtils.fromJson(GsonHelper.get(), toolbarComponentData.getExtraData(), GamePromotionExtra.class)).getStatusList();
                    if (statusList != null && statusList.getGameStatus() == Status.ENABLE.getCode()) {
                        zCanAutoIntro = true;
                    }
                    this.h = zCanAutoIntro;
                }
            }
            zCanAutoIntro = this.h;
        }
        this.h = zCanAutoIntro;
        if (zCanAutoIntro) {
            JSONObject jSONObject = new JSONObject();
            if (room == null || (ownerUserId = room.getOwnerUserId()) == null) {
                ownerUserId = "";
            }
            jSONObject.put("anchor_id", ownerUserId);
            if (room != null && (roomId = room.getRoomId()) != null) {
                string = roomId.toString();
            }
            jSONObject.put("room_id", string);
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            GameCPLogger.LIZJ("explain_card_anchor_enable_auto", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        }
        return this.h;
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.11gb] */
    public AiDownloadPredictor(Context context, long j, String uniqueKey, String source) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(source, "source");
        this.a = context;
        this.b = j;
        this.c = uniqueKey;
        this.d = source;
        this.e = new CompositeDisposable();
        this.i = true;
        this.j = true;
        WeakHandler weakHandler = new WeakHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this);
        QmiHandler.setName2(weakHandler, "AiDownloadPredictor_<init>_mHandler");
        this.f5393m = weakHandler;
        this.n = new Runnable() { // from class: X.11gb
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (C19607811gn.LIZ.getValue().LJIIJJI()) {
                    if (this.a.LIZLLL()) {
                        this.a.LJIIIIZZ();
                    }
                } else {
                    AiDownloadPredictor aiDownloadPredictor = this.a;
                    if (!aiDownloadPredictor.i) {
                        return;
                    }
                    aiDownloadPredictor.LJIIIIZZ();
                }
            }
        };
        this.o = new ArrayList();
        this.p = new ArrayList();
    }
}
