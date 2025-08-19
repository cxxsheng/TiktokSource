package X;

import Y.AConsumerS126S0100000_39;
import Y.AConsumerS191S0000000_39;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import com.bytedance.android.annie.util.NumberParserUtils;
import com.bytedance.android.gamecp.base.core.service.depend.CloudGameCloseReason;
import com.bytedance.android.gamecp.base.core.service.depend.CloudGameCloseStatus;
import com.bytedance.android.gamecp.common.monitor.LiveTracingMonitor;
import com.bytedance.android.gamecp.common.utils.UtilsKt;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecp.cloudgame_impl.model.CloudGameStartParam;
import com.bytedance.gamecp.cloudgame_impl.provider.CloudGameInternalDataProvider;
import com.bytedance.gamecp.cloudgame_impl.providerv2.CGRuntimeContextProvider;
import com.bytedance.gamecp.cloudgame_impl.providerv2.monitor.CGCoreMonitor;
import com.bytedance.gamecp.cloudgame_impl.providerv2.monitor.CGQueueMonitor;
import com.bytedance.gamecp.cloudgame_impl.track.RtcRemoteVideoState;
import com.bytedance.gamecp.cloudgame_impl.track.RtcRemoteVideoStateChangeReason;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.ttnet.TTNetInit;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt___MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS164S1100000_39;
import kotlin.jvm.internal.ALambdaS512S0200000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.125i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C197407125i extends C123Y implements C124M, C129P, C0X5S {

    /* renamed from: m, reason: collision with root package name */
    public static final LiveTracingMonitor.EventModule f4001m = LiveTracingMonitor.EventModule.CLOUD_GAME;
    public static final LiveTracingMonitor.EventType n = LiveTracingMonitor.EventType.BUSSINESS_API_CALL;
    public static final ArrayList<Pair<String, String>> o = CollectionsKt__CollectionsKt.arrayListOf(new Pair("game_id", "game_id"), new Pair("promote_game_id", "unified_game_id"), new Pair("game_name", "game_name"), new Pair("rtcRoomId", "rtc_room_id"), new Pair("core", "core"), new Pair("video_id", "video_id"), new Pair("init_logid", "log_id"));
    public final Map<String, Object> b = new LinkedHashMap();
    public final List<C127H> c = new ArrayList();
    public final CGCoreMonitor d = new CGCoreMonitor(this);
    public final C126Q e = new C126Q(this);
    public final C197508129f f = new C127H(this) { // from class: X.129f
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(this);
            Intrinsics.checkNotNullParameter(this, "monitorProvider");
        }
    };
    public final CGQueueMonitor g = new CGQueueMonitor(this);
    public final C197507129e h = new C127H(this) { // from class: X.129e
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(this);
            Intrinsics.checkNotNullParameter(this, "monitorProvider");
        }
    };
    public final C197506129d i = new C127H(this) { // from class: X.129d
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(this);
            Intrinsics.checkNotNullParameter(this, "monitorProvider");
        }
    };
    public final C197505129c j = new C127H(this) { // from class: X.129c
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(this);
            Intrinsics.checkNotNullParameter(this, "cgCoreMonitor");
        }
    };
    public final C197344122x k = new C127H(this) { // from class: X.122x
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        {
            super(this);
            Intrinsics.checkNotNullParameter(this, "cgCoreMonitor");
        }
    };
    public final C197341122u l = new C197341122u(this);

    @Override // X.C0X5S
    public final void LIZJ() {
    }

    @Override // X.C0X5S
    public final void LJIIL() {
    }

    @Override // X.C0X5S
    public final void LJJI(Bundle bundle) {
    }

    @Override // X.C0X5S
    public final void LJJIIZI() {
    }

    @Override // X.C0X5S
    public final void LJJJJLL() {
    }

    @Override // X.C0X5S
    public final void LJ() {
        Iterator<C127H> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().LIZIZ();
        }
    }

    @Override // X.C0X5S
    public final void LJJJJZ() {
        Iterator<C127H> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().LIZ();
        }
    }

    @Override // X.C124M
    public final void clear() {
        ((LinkedHashMap) this.b).clear();
        Iterator<C127H> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().LIZJ();
        }
    }

    @Override // X.C124M
    public final void LJIILL() {
        C197508129f c197508129f = this.f;
        c197508129f.getClass();
        LiveTracingMonitor.LIZ("ttlive_cg_plugin_install_start", f4001m, n, c197508129f.a.LJJJJZI(), new JSONObject(), new JSONObject());
        c197508129f.a.LJIILIIL("boot", "plugin_install_start", null, null, null, null);
    }

    @Override // X.C124M
    public final void LJJIIJZLJL() throws JSONException {
        C197505129c c197505129c = this.j;
        JSONObject jSONObjectLJJJJZI = c197505129c.a.LJJJJZI();
        jSONObjectLJJJJZI.put("time", System.currentTimeMillis());
        JSONObject jSONObject = new JSONObject();
        c197505129c.a.getClass();
        LJJLIL("dygame_tech_cg_receive_heart_beat", jSONObjectLJJJJZI, jSONObject);
    }

    @Override // X.C123Y, com.bytedance.gamecp.cloudgame_impl.providerv2.base.ICloudGameRuntimeProvider
    public final void onRemove() {
        this.a = null;
        Iterator<C127H> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().LJ();
        }
        ((ArrayList) this.c).clear();
        ((LinkedHashMap) this.b).clear();
    }

    public final JSONObject LJJJJZI() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        for (Pair pair : MapsKt___MapsKt.toList(this.b)) {
            jSONObject.put((String) pair.getFirst(), pair.getSecond());
        }
        jSONObject.put("network_level", TTNetInit.getEffectiveConnectionType());
        jSONObject.put("is_app_background", HostProxy.getHostService().getHostAppService().isAppBackground() ? 1 : 0);
        return jSONObject;
    }

    public final String LJJJLIIL() {
        String str;
        int i;
        try {
            Object obj = ((LinkedHashMap) this.b).get(Scene.SCENE_SERVICE);
            if (obj == null) {
                return null;
            }
            if (obj instanceof String) {
                str = (String) obj;
            } else {
                str = null;
            }
            int i2 = NumberParserUtils.parseInt(str, -1);
            if (i2 == -1) {
                return null;
            }
            if (i2 != 3) {
                if (i2 != 4 && i2 == 5) {
                    i = 0;
                } else {
                    i = 2;
                }
            } else {
                i = 1;
            }
            return String.valueOf(i);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.g.cl.pro6.mon.cgm1", "gpro6sce", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [T, io.reactivex.disposables.Disposable] */
    public final void LJJLIIIJLJLI() {
        CGCoreMonitor cGCoreMonitor = this.d;
        cGCoreMonitor.getClass();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Observable<Integer> observableTimeout = cGCoreMonitor.k.timeout(C197509129g.LIZ.getValue().LIZIZ(), TimeUnit.MILLISECONDS);
        AConsumerS191S0000000_39 aConsumerS191S0000000_39 = C19613911hm.LIZ;
        ?? Subscribe = observableTimeout.compose(new C1631580sS1()).subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS512S0200000_39(cGCoreMonitor, (CGCoreMonitor) objectRef, (Ref.ObjectRef<Disposable>) 154), 119), new AConsumerS126S0100000_39((Function1) new ALambdaS512S0200000_39(cGCoreMonitor, (CGCoreMonitor) objectRef, (Ref.ObjectRef<Disposable>) 155), 119));
        objectRef.element = Subscribe;
        if (Subscribe != 0) {
            cGCoreMonitor.autoDispose(Subscribe);
        }
    }

    @Override // X.C0X5S
    public final void LJIILLIIL(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
    }

    @Override // X.C129P
    public final void LJJJIL(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
    }

    @Override // X.C0X5S
    public final void LJJJJ(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
    }

    @Override // X.C0X5S
    public final void dg(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
    }

    @Override // X.C129P
    public final void onGameClose(CloudGameCloseReason reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
    }

    public final void LJJLIIIJLLLLLLLZ(CGCoreMonitor.LaunchStage stage) {
        Intrinsics.checkNotNullParameter(stage, "stage");
        this.d.LJIIIIZZ(stage);
    }

    public final void LJJLJ(boolean z) {
        this.d.c.onNext(Boolean.valueOf(z));
    }

    @Override // X.C124M
    public final void LJIL(String schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        C197506129d c197506129d = this.i;
        c197506129d.getClass();
        c197506129d.a.LJIILIIL("boot", "mapplay_end_page", null, null, null, null);
    }

    @Override // X.C129P
    public final void LJJIZ(String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        Iterator<C127H> it = this.c.iterator();
        while (it.hasNext()) {
            it.next().LIZLLL();
        }
    }

    @Override // X.C124M
    public final void LJIIJ(long j) throws JSONException {
        C197508129f c197508129f = this.f;
        c197508129f.getClass();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("install_duration", j);
        LiveTracingMonitor.LIZ("ttlive_cg_plugin_install_success", f4001m, n, c197508129f.a.LJJJJZI(), jSONObject, new JSONObject());
        c197508129f.a.LJIILIIL("boot", "plugin_install_success", null, null, jSONObject, null);
    }

    public final void LJJL(boolean z) {
        String str;
        C197407125i c197407125i = this.i.a;
        JSONObject jSONObject = new JSONObject();
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        try {
            Result.m1866constructorimpl(jSONObject.put("is_upload_album_media", str));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.g.cl.pro6.mon.cgm", "monitorCloudGameEndPageOpenEditor", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        c197407125i.LJIILIIL("share", "open_edit_page", null, null, null, jSONObject);
    }

    public final void LJJLI(String exceptionMsg) throws JSONException {
        Intrinsics.checkNotNullParameter(exceptionMsg, "exceptionMsg");
        JSONObject jSONObjectLJJJJZI = LJJJJZI();
        jSONObjectLJJJJZI.put("custom_exception_msg", exceptionMsg);
        LiveTracingMonitor.LIZ("ttlive_cg_exception", f4001m, n, jSONObjectLJJJJZI, new JSONObject(), new JSONObject());
    }

    @Override // X.C124M
    public final void LJJJJL(Map<String, String> params) {
        Intrinsics.checkNotNullParameter(params, "params");
        C197507129e c197507129e = this.h;
        c197507129e.getClass();
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        for (Map.Entry<String, String> entry : params.entrySet()) {
            try {
                Result.m1866constructorimpl(jSONObject2.put(entry.getKey(), entry.getValue()));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.g.cl.pro6.mon.cgp", "monitorFallbackEnjoyCardQuery", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        c197507129e.a.LJIILIIL("payment", "enjoy_card_fallback_query_result", null, null, jSONObject, jSONObject2);
    }

    public final void LJJJLL(CGQueueMonitor.QueueAction action) throws JSONException {
        Intrinsics.checkNotNullParameter(action, "action");
        CGQueueMonitor cGQueueMonitor = this.g;
        cGQueueMonitor.getClass();
        JSONObject jSONObjectLJJJJZI = cGQueueMonitor.a.LJJJJZI();
        jSONObjectLJJJJZI.put("action", action.name());
        JSONObject jSONObject = new JSONObject();
        int i = C197436126l.LIZ[action.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3 && i != 4 && i != 5) {
                    throw new NoWhenBranchMatchedException();
                }
                if (cGQueueMonitor.b > 0) {
                    jSONObject.put("duration", System.currentTimeMillis() - cGQueueMonitor.b);
                    cGQueueMonitor.b = 0L;
                }
            }
        } else {
            cGQueueMonitor.b = System.currentTimeMillis();
        }
        LiveTracingMonitor.LIZ("ttlive_cg_queue", f4001m, n, jSONObjectLJJJJZI, jSONObject, new JSONObject());
        C197407125i c197407125i = cGQueueMonitor.a;
        JSONObject jSONObject2 = new JSONObject();
        try {
            Result.m1866constructorimpl(jSONObject2.put("action", action.name()));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.g.cl.pro6.mon.cgq1", "moclou1gaqustacha", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        c197407125i.LJIILIIL("boot", "queue", null, null, jSONObject, jSONObject2);
    }

    public final void LJJLIIIIJ(String reason) throws JSONException {
        long j;
        Intrinsics.checkNotNullParameter(reason, "reason");
        CGCoreMonitor cGCoreMonitor = this.d;
        cGCoreMonitor.getClass();
        if (cGCoreMonitor.g != 0) {
            boolean zAreEqual = Intrinsics.areEqual(reason, "force_stop");
            long jCurrentTimeMillis = System.currentTimeMillis() - cGCoreMonitor.g;
            if (cGCoreMonitor.i) {
                j = cGCoreMonitor.j;
            } else {
                j = -1;
            }
            JSONObject jSONObjectLJJJJZI = cGCoreMonitor.a.LJJJJZI();
            jSONObjectLJJJJZI.put("status", zAreEqual ? 1 : 0);
            jSONObjectLJJJJZI.put("error_code", 0);
            jSONObjectLJJJJZI.put("error_msg", reason);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("duration", jCurrentTimeMillis);
            jSONObject.put("play_stream_duration", j);
            LiveTracingMonitor.LIZ("ttlive_cg_exit", f4001m, n, jSONObjectLJJJJZI, jSONObject, new JSONObject());
            C197407125i c197407125i = cGCoreMonitor.a;
            JSONObject jSONObject2 = new JSONObject();
            try {
                Result.m1866constructorimpl(jSONObject2.put("quit_reason", reason));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.g.cl.pro6.mon.cgc", "moclo2gaexi4", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            c197407125i.LJIILIIL("boot", "exit_game", null, reason, jSONObject, jSONObject2);
        }
    }

    public final void LJJLIIIJ(String launchType) throws JSONException {
        Intrinsics.checkNotNullParameter(launchType, "launchType");
        CGCoreMonitor cGCoreMonitor = this.d;
        cGCoreMonitor.getClass();
        if (Intrinsics.areEqual(launchType, "cold")) {
            cGCoreMonitor.i = true;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = cGCoreMonitor.g;
        cGCoreMonitor.j = jCurrentTimeMillis - j;
        if (j != 0) {
            if (Intrinsics.areEqual(launchType, "cold")) {
                cGCoreMonitor.LJIIJ();
            }
            cGCoreMonitor.LJIIIIZZ(CGCoreMonitor.LaunchStage.CLOUDGAME_PLAY);
            JSONObject jSONObjectLJJJJZI = cGCoreMonitor.a.LJJJJZI();
            jSONObjectLJJJJZI.put("status", 0);
            jSONObjectLJJJJZI.put("error_code", 0);
            jSONObjectLJJJJZI.put("error_msg", "");
            jSONObjectLJJJJZI.put("enter_queue", cGCoreMonitor.LJFF());
            jSONObjectLJJJJZI.put("launch_timeout", cGCoreMonitor.d ? 1 : 0);
            jSONObjectLJJJJZI.put("launch_back_count", cGCoreMonitor.n.LIZIZ);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("duration", cGCoreMonitor.j);
            jSONObject.put("launch_type", launchType);
            jSONObject.put("launch_back_duration", cGCoreMonitor.n.LIZ());
            LiveTracingMonitor.LIZ("ttlive_cg_launch_success", f4001m, n, jSONObjectLJJJJZI, jSONObject, new JSONObject());
            cGCoreMonitor.a.getClass();
            LJJLIL("dygame_tech_cg_launch_success", jSONObjectLJJJJZI, jSONObject);
            C197407125i c197407125i = cGCoreMonitor.a;
            JSONObject jSONObject2 = new JSONObject();
            try {
                Result.m1866constructorimpl(jSONObject2.put("enter_queue", cGCoreMonitor.LJFF()));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.g.cl.pro6.mon.cgc", "moclo2galausu", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            c197407125i.LJIILIIL("boot", "launch_success", null, null, jSONObject, jSONObject2);
            cGCoreMonitor.k.onNext(0);
        }
    }

    public final void LJJLIIIJJI(String reason) throws JSONException {
        Intrinsics.checkNotNullParameter(reason, "reason");
        CGCoreMonitor cGCoreMonitor = this.d;
        cGCoreMonitor.getClass();
        C1EWE.LIZIZ(4, "CGCoreMonitor", "monitorCloudGameRestart");
        cGCoreMonitor.g = System.currentTimeMillis();
        cGCoreMonitor.d = false;
        JSONObject jSONObjectLJJJJZI = cGCoreMonitor.a.LJJJJZI();
        jSONObjectLJJJJZI.put("status", 0);
        jSONObjectLJJJJZI.put("error_code", 0);
        jSONObjectLJJJJZI.put("error_msg", reason);
        jSONObjectLJJJJZI.put("relaunch_reason", reason);
        JSONObject jSONObject = new JSONObject();
        LiveTracingMonitor.LIZ("ttlive_cg_relaunch", f4001m, n, jSONObjectLJJJJZI, jSONObject, new JSONObject());
        cGCoreMonitor.a.getClass();
        LJJLIL("dygame_tech_cg_relaunch", jSONObjectLJJJJZI, jSONObject);
        cGCoreMonitor.LJIIIZ();
        C197407125i c197407125i = cGCoreMonitor.a;
        JSONObject jSONObject2 = new JSONObject();
        try {
            Result.m1866constructorimpl(jSONObject2.put("relaunch_reason", reason));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.g.cl.pro6.mon.cgc", "moclo2gares12", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        c197407125i.LJIILIIL("boot", "relaunch", null, reason, jSONObject, jSONObject2);
        cGCoreMonitor.LJIIIIZZ(CGCoreMonitor.LaunchStage.LAUNCH_START);
        if (C197509129g.LIZ.getValue().LIZ()) {
            cGCoreMonitor.LJIIJJI(new ALambdaS164S1100000_39(reason, cGCoreMonitor, 22));
        }
    }

    @Override // X.C124M
    public final void LJJJ(String key, Map<String, ? extends Object> map) throws JSONException {
        Intrinsics.checkNotNullParameter(key, "key");
        LJJLIIIJJIZ(this, key, map, 8);
    }

    @Override // X.C124M
    public final void LJJJJJL(Object value, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.b.put(key, value);
    }

    @Override // X.C124M
    public final void LJJIJ(int i, long j) throws JSONException {
        C197508129f c197508129f = this.f;
        JSONObject jSONObjectLJJJJZI = c197508129f.a.LJJJJZI();
        jSONObjectLJJJJZI.put("error_code", i);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("install_duration", j);
        LiveTracingMonitor.LIZ("ttlive_cg_plugin_install_fail", f4001m, n, jSONObjectLJJJJZI, jSONObject, new JSONObject());
        c197508129f.a.LJIILIIL("boot", "plugin_install_fail", Integer.valueOf(i), "install plugin fail", jSONObject, null);
    }

    @Override // X.C124M
    public final void LIZLLL(String str, Map<String, String> map) throws JSONException {
        C197507129e c197507129e = this.h;
        JSONObject jSONObjectLJJJJZI = c197507129e.a.LJJJJZI();
        jSONObjectLJJJJZI.put("action", str);
        jSONObjectLJJJJZI.put("status", 0);
        jSONObjectLJJJJZI.put("error_code", 0);
        jSONObjectLJJJJZI.put("error_msg", "");
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                if (key != null) {
                    jSONObjectLJJJJZI.put(key, value);
                }
            }
        }
        JSONObject jSONObject = new JSONObject();
        LiveTracingMonitor.LIZ("ttlive_cg_pay_event", f4001m, n, jSONObjectLJJJJZI, jSONObject, new JSONObject());
        c197507129e.a.LJIILIIL("payment", "pay_event", null, null, jSONObject, null);
    }

    @Override // X.C124M
    public final void LJIIJJI(int i, String errorMsg) throws JSONException {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        CGCoreMonitor cGCoreMonitor = this.d;
        cGCoreMonitor.getClass();
        JSONObject jSONObjectLJJJJZI = cGCoreMonitor.a.LJJJJZI();
        jSONObjectLJJJJZI.put("error_code", i);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("openCloudGame:fail ");
        sb.append(errorMsg);
        jSONObjectLJJJJZI.put("error_msg", StringBuilderCache.release(sb));
        LiveTracingMonitor.LIZ("ttlive_cg_bootconfig_fail", f4001m, n, jSONObjectLJJJJZI, new JSONObject(), new JSONObject());
        C197407125i c197407125i = cGCoreMonitor.a;
        if (i == CloudGameCloseStatus.FAIL.getStatus()) {
            i = -1;
        } else if (i == CloudGameCloseStatus.SUCCESS.getStatus()) {
            i = 0;
        }
        c197407125i.LJIILIIL("boot", "bootconfig_fail", Integer.valueOf(i), errorMsg, null, null);
    }

    @Override // X.C124M
    public final void LJJJI(String str, Map<String, String> map) throws JSONException {
        Unit unit;
        C197507129e c197507129e = this.h;
        JSONObject jSONObjectLJJJJZI = c197507129e.a.LJJJJZI();
        try {
            jSONObjectLJJJJZI.put("status", 0);
            jSONObjectLJJJJZI.put("error_code", 0);
            jSONObjectLJJJJZI.put("error_msg", "");
            if (map != null) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    String key = entry.getKey();
                    String value = entry.getValue();
                    if (key != null) {
                        jSONObjectLJJJJZI.put(key, value);
                    }
                }
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.g.cl.pro6.mon.cgp", "moclo2gapayst", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        JSONObject jSONObject = new JSONObject();
        LiveTracingMonitor.LIZ("ttlive_cg_pay_start", f4001m, n, jSONObjectLJJJJZI, jSONObject, new JSONObject());
        C197407125i c197407125i = c197507129e.a;
        JSONObject jSONObject2 = new JSONObject();
        try {
            Result.m1866constructorimpl(jSONObject2.put("order_id", str));
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.g.cl.pro6.mon.cgp", "moclo2gapayst", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th2));
        }
        c197407125i.LJIILIIL("payment", "pay_start", null, null, jSONObject, jSONObject2);
    }

    public final void LJJLIIJ(int i, String reason) throws JSONException {
        int i2;
        String str;
        Intrinsics.checkNotNullParameter(reason, "reason");
        C126Q c126q = this.e;
        c126q.getClass();
        JSONObject jSONObjectLJJJJZI = c126q.a.LJJJJZI();
        jSONObjectLJJJJZI.put("status", i);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(MiPushCommandMessage.KEY_REASON, reason);
        RtcRemoteVideoState rtcRemoteVideoState = RtcRemoteVideoState.REMOTE_VIDEO_STATE_FROZEN;
        if (i == rtcRemoteVideoState.code) {
            c126q.b = System.currentTimeMillis();
        } else if (i == RtcRemoteVideoState.REMOTE_VIDEO_STATE_DECODING.code && c126q.b > 0) {
            jSONObject.put("duration", System.currentTimeMillis() - c126q.b);
            c126q.b = 0L;
        }
        LiveTracingMonitor.LIZ("ttlive_cg_rtc_status_change", f4001m, n, jSONObjectLJJJJZI, jSONObject, new JSONObject());
        if (i != RtcRemoteVideoState.REMOTE_VIDEO_STATE_DECODING.code) {
            int i3 = rtcRemoteVideoState.code;
            if (i != i3 && i != (i3 = RtcRemoteVideoState.REMOTE_VIDEO_STATE_FAILED.code)) {
                if (i == RtcRemoteVideoState.REMOTE_VIDEO_STATE_STOPPED.code && (Intrinsics.areEqual(reason, String.valueOf(RtcRemoteVideoStateChangeReason.REMOTE_VIDEO_STATE_CHANGE_REASON_LOCAL_MUTED.ordinal())) || Intrinsics.areEqual(reason, String.valueOf(RtcRemoteVideoStateChangeReason.REMOTE_VIDEO_STATE_CHANGE_REASON_REMOTE_MUTED.ordinal())) || Intrinsics.areEqual(reason, String.valueOf(RtcRemoteVideoStateChangeReason.REMOTE_VIDEO_STATE_CHANGE_REASON_REMOTE_OFFLINE.ordinal())))) {
                    i2 = -1;
                } else {
                    i2 = 0;
                }
            } else {
                i2 = -i3;
            }
            String str2 = "";
            if (Intrinsics.areEqual(reason, String.valueOf(RtcRemoteVideoStateChangeReason.REMOTE_VIDEO_STATE_CHANGE_REASON_INTERNAL.ordinal()))) {
                str = "内部原因";
            } else if (Intrinsics.areEqual(reason, String.valueOf(RtcRemoteVideoStateChangeReason.REMOTE_VIDEO_STATE_CHANGE_REASON_NETWORK_CONGESTION.ordinal()))) {
                str = "网络阻塞";
            } else if (Intrinsics.areEqual(reason, String.valueOf(RtcRemoteVideoStateChangeReason.REMOTE_VIDEO_STATE_CHANGE_REASON_NETWORK_RECOVERY.ordinal()))) {
                str = "网络恢复";
            } else if (Intrinsics.areEqual(reason, String.valueOf(RtcRemoteVideoStateChangeReason.REMOTE_VIDEO_STATE_CHANGE_REASON_LOCAL_MUTED.ordinal()))) {
                str = "停止接收视频流";
            } else if (Intrinsics.areEqual(reason, String.valueOf(RtcRemoteVideoStateChangeReason.REMOTE_VIDEO_STATE_CHANGE_REASON_LOCAL_UNMUTED.ordinal()))) {
                str = "恢复接收视频流";
            } else if (Intrinsics.areEqual(reason, String.valueOf(RtcRemoteVideoStateChangeReason.REMOTE_VIDEO_STATE_CHANGE_REASON_REMOTE_MUTED.ordinal()))) {
                str = "远端停止发送视频流";
            } else if (Intrinsics.areEqual(reason, String.valueOf(RtcRemoteVideoStateChangeReason.REMOTE_VIDEO_STATE_CHANGE_REASON_REMOTE_UNMUTED.ordinal()))) {
                str = "远端恢复发送视频流";
            } else if (!Intrinsics.areEqual(reason, String.valueOf(RtcRemoteVideoStateChangeReason.REMOTE_VIDEO_STATE_CHANGE_REASON_REMOTE_OFFLINE.ordinal()))) {
                str = "";
            } else {
                str = "远端离开房间";
            }
            C197407125i c197407125i = c126q.a;
            Integer numValueOf = Integer.valueOf(i2);
            JSONObject jSONObject2 = new JSONObject();
            try {
                if (i == RtcRemoteVideoState.REMOTE_VIDEO_STATE_STOPPED.code) {
                    str2 = "远端视频流默认初始状态";
                } else if (i == RtcRemoteVideoState.REMOTE_VIDEO_STATE_STARTING.code) {
                    str2 = "接收到远端视频首包";
                } else if (i == rtcRemoteVideoState.code) {
                    str2 = "远端视频流卡顿";
                } else if (i == RtcRemoteVideoState.REMOTE_VIDEO_STATE_FAILED.code) {
                    str2 = "远端视频播放失败";
                }
                jSONObject2.put("state", str2);
                Result.m1866constructorimpl(jSONObject2.put(MiPushCommandMessage.KEY_REASON, str));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.g.cl.pro6.mon.cgs", "tra1rtstacha", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            c197407125i.LJIILIIL("network_channel", "rtc_status_change", numValueOf, str, null, jSONObject2);
        }
    }

    @Override // X.C124M
    public final void LJJII(int i, Boolean bool, String errorMsg) {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        this.d.LJI(i, bool, errorMsg);
    }

    public static void LJJLIL(String eventName, JSONObject jSONObject, JSONObject jSONObject2) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (jSONObject != null) {
            linkedHashMap.putAll(UtilsKt.LJ(jSONObject));
        }
        if (jSONObject2 != null) {
            linkedHashMap.putAll(UtilsKt.LJ(jSONObject2));
        }
        HostProxy.getHostService().getLogService().logV3(eventName, linkedHashMap);
    }

    public final void LJJJLZIJ(Integer num, String str, boolean z) {
        C197407125i c197407125i = this.i.a;
        JSONObject jSONObject = new JSONObject();
        try {
            Result.m1866constructorimpl(jSONObject.put("result", z));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.g.cl.pro6.mon.cgm", "moclo2gaendpaganci", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        c197407125i.LJIILIIL("share", "share_anchor_info_result", num, str, null, jSONObject);
    }

    @Override // X.C124M
    public final void LJJIL(int i, int i2, String requestId) throws JSONException {
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        C197505129c c197505129c = this.j;
        c197505129c.getClass();
        JSONObject jSONObjectLJJJJZI = c197505129c.a.LJJJJZI();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("task_times", i);
        jSONObject.put("free_time", i2);
        jSONObject.put("request_id", requestId);
        Iterator<String> itKeys = jSONObject.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            jSONObjectLJJJJZI.put(next, jSONObject.opt(next));
        }
        JSONObject jSONObject2 = new JSONObject();
        c197505129c.a.getClass();
        LJJLIL("dygame_tech_cg_ad_start_increase_time", jSONObjectLJJJJZI, jSONObject2);
        c197505129c.a.LJIILIIL("enjoy_card", "ad_start_increase_time", null, null, jSONObject2, jSONObject);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00fb A[PHI: r5
      0x00fb: PHI (r5v1 int) = (r5v0 int), (r5v3 int) binds: [B:23:0x00df, B:30:0x00f9] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.C124M
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIZILJ(java.lang.String r15, java.lang.String r16, java.util.Map<java.lang.String, java.lang.String> r17) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 267
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C197407125i.LJIIZILJ(java.lang.String, java.lang.String, java.util.Map):void");
    }

    public final void LJJJZ(String str, Integer num, String str2, boolean z) {
        C197407125i c197407125i = this.i.a;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("result", z);
            Result.m1866constructorimpl(jSONObject.put("file_path", str));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.g.cl.pro6.mon.cgm", "moclo2gaendpagdowvi", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        c197407125i.LJIILIIL("share", "download_record", num, str2, null, jSONObject);
    }

    public static void LJJLIIIJJIZ(C197407125i c197407125i, String key, Map map, int i) throws JSONException {
        c197407125i.getClass();
        Intrinsics.checkNotNullParameter(key, "key");
        LiveTracingMonitor.EventModule eventModule = f4001m;
        LiveTracingMonitor.EventType eventType = n;
        JSONObject jSONObjectLJJJJZI = c197407125i.LJJJJZI();
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                jSONObjectLJJJJZI.put((String) entry.getKey(), entry.getValue());
            }
        }
        LiveTracingMonitor.LIZ(key, eventModule, eventType, jSONObjectLJJJJZI, new JSONObject(), new JSONObject());
    }

    @Override // X.C124M
    public final void LJJ(Boolean bool, Integer num, String str, String str2) throws JSONException {
        String str3;
        C197505129c c197505129c = this.j;
        JSONObject jSONObjectLJJJJZI = c197505129c.a.LJJJJZI();
        JSONObject jSONObject = new JSONObject();
        if (bool != null) {
            if (bool.booleanValue()) {
                str3 = ProfileManager.VERSION;
            } else {
                str3 = "0";
            }
            jSONObject.put("api_call_suc", str3);
        }
        if (num != null) {
            jSONObject.put("error_code", num.intValue());
        }
        if (str != null) {
            jSONObject.put("error_msg", str);
        }
        if (str2 != null) {
            jSONObject.put("log_id", str2);
        }
        Iterator<String> itKeys = jSONObject.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            jSONObjectLJJJJZI.put(next, jSONObject.opt(next));
        }
        JSONObject jSONObject2 = new JSONObject();
        c197505129c.a.getClass();
        LJJLIL("dygame_tech_cg_ad_increase_time_res", jSONObjectLJJJJZI, jSONObject2);
        c197505129c.a.LJIILIIL("enjoy_card", "ad_increase_time_res", null, null, jSONObject2, jSONObject);
    }

    @Override // X.C124M
    public final void LJJIII(String step, Map map, String str, Integer num) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(step, "step");
        JSONObject jSONObject = new JSONObject();
        if (map != null) {
            try {
                arrayList = new ArrayList(map.size());
                for (Map.Entry entry : map.entrySet()) {
                    arrayList.add(jSONObject.put((String) entry.getKey(), entry.getValue()));
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.g.cl.pro6.mon.cgm1", "motxlog16tra1", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        } else {
            arrayList = null;
        }
        Result.m1866constructorimpl(arrayList);
        LJIILIIL("tx_login", step, num, str, null, jSONObject);
    }

    @Override // X.C124M
    public final void LJIJJLI(String str, int i, String errorMsg, Map map, boolean z) throws JSONException {
        int i2;
        Unit unit;
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        C197507129e c197507129e = this.h;
        c197507129e.getClass();
        JSONObject jSONObjectLJJJJZI = c197507129e.a.LJJJJZI();
        if (z) {
            i2 = 0;
        } else {
            i2 = 1;
        }
        try {
            jSONObjectLJJJJZI.put("status", i2);
        } catch (Throwable th) {
            th = th;
        }
        try {
            jSONObjectLJJJJZI.put("error_code", i);
            jSONObjectLJJJJZI.put("error_msg", errorMsg);
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    String str2 = (String) entry.getKey();
                    String str3 = (String) entry.getValue();
                    if (str2 != null) {
                        jSONObjectLJJJJZI.put(str2, str3);
                    }
                }
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th2) {
            th = th2;
            CatcherTrace.reportThrowable(th, "c.b.g.cl.pro6.mon.cgp", "moclo2gapayend", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            JSONObject jSONObject = new JSONObject();
            LiveTracingMonitor.LIZ("ttlive_cg_pay_end", f4001m, n, jSONObjectLJJJJZI, jSONObject, new JSONObject());
            C197407125i c197407125i = c197507129e.a;
            Integer numValueOf = Integer.valueOf(i);
            JSONObject jSONObject2 = new JSONObject();
            Result.m1866constructorimpl(jSONObject2.put("order_id", str));
            c197407125i.LJIILIIL("payment", "pay_end", numValueOf, errorMsg, jSONObject, jSONObject2);
        }
        JSONObject jSONObject3 = new JSONObject();
        LiveTracingMonitor.LIZ("ttlive_cg_pay_end", f4001m, n, jSONObjectLJJJJZI, jSONObject3, new JSONObject());
        C197407125i c197407125i2 = c197507129e.a;
        Integer numValueOf2 = Integer.valueOf(i);
        JSONObject jSONObject22 = new JSONObject();
        try {
            Result.m1866constructorimpl(jSONObject22.put("order_id", str));
        } catch (Throwable th3) {
            CatcherTrace.reportThrowable(th3, "c.b.g.cl.pro6.mon.cgp", "moclo2gapayend", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th3));
        }
        c197407125i2.LJIILIIL("payment", "pay_end", numValueOf2, errorMsg, jSONObject3, jSONObject22);
    }

    public final void LJJLIIIJILLIZJL(String str, boolean z, long j, long j2, Integer num, String str2) {
        C197407125i c197407125i = this.i.a;
        JSONObject jSONObject = new JSONObject();
        try {
            Result.m1866constructorimpl(jSONObject.put("duration", j));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.g.cl.pro6.mon.cgm", "moclo2garecres", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("url", str);
            jSONObject2.put("size", j2);
            Result.m1866constructorimpl(jSONObject2.put("result", z));
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.g.cl.pro6.mon.cgm", "moclo2garecres", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th2));
        }
        c197407125i.LJIILIIL("share", "record_result", num, str2, jSONObject, jSONObject2);
    }

    @Override // X.C124M
    public final void LJIILIIL(String eventType, String step, Integer num, String str, JSONObject jSONObject, JSONObject jSONObject2) {
        String str2;
        CGRuntimeContextProvider cGRuntimeContextProvider;
        CloudGameStartParam cloudGameStartParam;
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(step, "step");
        CloudGameInternalDataProvider.U.getClass();
        String strLJIILIIL = C19613511hi.LJIILIIL();
        C19758012Bz c19758012Bz = this.a;
        Object objPut = null;
        if (c19758012Bz != null && (cGRuntimeContextProvider = (CGRuntimeContextProvider) c19758012Bz.LIZIZ(Reflection.getOrCreateKotlinClass(CGRuntimeContextProvider.class))) != null && (cloudGameStartParam = cGRuntimeContextProvider.b) != null) {
            str2 = cloudGameStartParam.LJIILIIL;
        } else {
            str2 = null;
        }
        HashMap map = new HashMap();
        try {
            Map<String, Object> map2 = this.b;
            Iterator<Pair<String, String>> it = o.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                Pair<String, String> next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                Pair<String, String> pair = next;
                if (map2.containsKey(pair.getFirst())) {
                    map.put(pair.getSecond(), ((LinkedHashMap) map2).get(pair.getFirst()));
                }
            }
            String strLJJJLIIL = LJJJLIIL();
            if (strLJJJLIIL != null) {
                map.put(Scene.SCENE_SERVICE, strLJJJLIIL);
            }
            if (num != null) {
                map.put("error_code", Integer.valueOf(num.intValue()));
            }
            if (str != null) {
                objPut = map.put("error_msg", str);
            }
            Result.m1866constructorimpl(objPut);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.g.cl.pro6.mon.cgm1", "gcompfotra1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        C1681010tjk.LIZ("cloudgaming", eventType, step, strLJIILIIL, str2, map, LJJJJZI(), jSONObject, jSONObject2);
    }
}
