package com.bytedance.android.gamecp.business.download.ai;

import X.AnonymousClass1208;
import X.C0AED;
import X.C19605911gU;
import X.RunnableC19606811gd;
import Y.AActionS207S0300000_39;
import Y.AConsumerS126S0100000_39;
import Y.AFunctionS471S0100000_39;
import Y.AOSubscribeS376S0200000_39;
import android.content.Context;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.business.download.ai.AiDownloadPreviewPredictor;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.model.Room;
import com.bytedance.android.gamecp.host_api.model.toolbar.ToolbarGameInfo;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Action;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS397S0000000_39;
import kotlin.jvm.internal.ALambdaS478S0200000_5;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class AiDownloadPreviewPredictor implements WeakHandler.IHandler {
    public final Context a;
    public final String b;
    public final String c;
    public final String d;
    public final CompositeDisposable e;
    public C19605911gU f;
    public boolean g;
    public boolean h;
    public boolean i;
    public final WeakHandler j;
    public final RunnableC19606811gd k;
    public final List<String> l;

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
    }

    public final Room LIZIZ() {
        return HostProxy.getHostService().getLiveService().LJJJJZ(Long.parseLong(this.b), this.c, this.d);
    }

    public final void LIZJ() {
        QmiHandler.removeCallbacks2(this.j, this.k);
        this.i = true;
        this.h = false;
        ((ArrayList) this.l).clear();
        HostProxy.getHostService().getAiService().stopGamePredict();
    }

    public final void LIZLLL() {
        Observable map;
        List<ToolbarGameInfo> gameInfoList;
        ArrayList arrayList = new ArrayList();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Room roomLIZIZ = LIZIZ();
        if (roomLIZIZ != null && (gameInfoList = roomLIZIZ.getGameInfoList()) != null) {
            map = Observable.just(gameInfoList).map(new AFunctionS471S0100000_39((Function1) new ALambdaS923S0100000_39(this, 39), 2));
        } else {
            map = null;
        }
        Observable observableSubscribeOn = Observable.create(new AOSubscribeS376S0200000_39(this.a, this, 1)).subscribeOn(Schedulers.io());
        if (map != null && observableSubscribeOn != null) {
            AnonymousClass1208.LIZ(Observable.concat(map, observableSubscribeOn).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).doOnNext(new AConsumerS126S0100000_39((Function1) new ALambdaS478S0200000_5(arrayList, (List<C0AED>) linkedHashMap, (Map<String, C0AED>) 1), 18)).doOnComplete(new AActionS207S0300000_39(this, arrayList, linkedHashMap, 1)).subscribe(new AConsumerS126S0100000_39((Function1) AFLambdaS397S0000000_39.get$arr$(90), 18), new AConsumerS126S0100000_39((Function1) new ALambdaS923S0100000_39(this, 41), 18), new Action() { // from class: X.11gj
                @Override // io.reactivex.functions.Action
                public final void run() {
                }
            }), this.e);
        }
    }

    public final JSONObject LIZ(List<? extends C0AED> list) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        for (C0AED c0aed : list) {
            JSONArray jSONArray2 = new JSONArray();
            List<String> list2 = c0aed.n;
            if (list2 != null) {
                Iterator<T> it = list2.iterator();
                while (it.hasNext()) {
                    jSONArray2.put(it.next());
                }
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.putOpt("id", c0aed.c);
            jSONObject2.putOpt("type", "preview");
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
        jSONObject.putOpt("type", "preview");
        return jSONObject;
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.11gd] */
    public AiDownloadPreviewPredictor(Context context, String roomId, String uniqueKey, String source) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(source, "source");
        this.a = context;
        this.b = roomId;
        this.c = uniqueKey;
        this.d = source;
        this.e = new CompositeDisposable();
        this.h = true;
        this.i = true;
        WeakHandler weakHandler = new WeakHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this);
        QmiHandler.setName2(weakHandler, "AiDownloadPreviewPredictor_<init>_mHandler");
        this.j = weakHandler;
        this.k = new Runnable() { // from class: X.11gd
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AiDownloadPreviewPredictor aiDownloadPreviewPredictor = this.a;
                if (aiDownloadPreviewPredictor.h) {
                    aiDownloadPreviewPredictor.LIZLLL();
                }
            }
        };
        this.l = new ArrayList();
    }
}
