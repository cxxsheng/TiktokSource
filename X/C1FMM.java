package X;

import android.os.Looper;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.effect.EffectModel;
import com.ss.android.ugc.aweme.effect.download.MobEventFetchEffectListener;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.common.model.UrlModel;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.CukaieManifest;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

@Deprecated(message = "这个后续不再维护了", replaceWith = @ReplaceWith(expression = "建议使用 PrioritySerialTaskScheduler", imports = {}))
/* renamed from: X.1FMM, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FMM implements InterfaceC741310Svm {
    public final C1AQG LIZ;
    public C0GDR LIZIZ;
    public final Queue<Effect> LIZJ = new ConcurrentLinkedQueue();
    public final Queue<Effect> LIZLLL = new ConcurrentLinkedQueue();
    public final Queue<Effect> LJ = new ConcurrentLinkedQueue();
    public final List<C1FMT> LJFF = Collections.synchronizedList(new ArrayList());
    public final AtomicBoolean LJI = new AtomicBoolean(false);
    public final AtomicBoolean LJII = new AtomicBoolean(false);
    public final AtomicInteger LJIIIIZZ;
    public final TransmitHandler LJIIIZ;

    @Override // X.InterfaceC741310Svm
    public final C0GDR getEffectPlatform() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC741310Svm
    public final void onDestroy() {
        C0GDR c0gdr = this.LIZIZ;
        if (c0gdr != null) {
            c0gdr.destroy();
        }
        this.LIZIZ = null;
        ((ConcurrentLinkedQueue) this.LIZJ).clear();
        ((ConcurrentLinkedQueue) this.LIZLLL).clear();
        this.LJFF.clear();
        this.LJII.set(false);
    }

    /* JADX WARN: Type inference failed for: r2v5, types: [X.1FMN] */
    public final void LJII() {
        final Effect effectLIZIZ;
        boolean z = true;
        while (this.LJII.get() && this.LJIIIIZZ.get() > 0 && z) {
            if (!((ConcurrentLinkedQueue) this.LIZLLL).isEmpty()) {
                effectLIZIZ = (Effect) ((ConcurrentLinkedQueue) this.LIZLLL).poll();
            } else if (!((ConcurrentLinkedQueue) this.LJ).isEmpty()) {
                if (this.LIZ.LIZ()) {
                    effectLIZIZ = this.LIZ.LIZIZ(this.LIZJ);
                } else {
                    effectLIZIZ = (Effect) ((ConcurrentLinkedQueue) this.LJ).poll();
                }
            } else {
                if (this.LIZ.LIZ()) {
                    effectLIZIZ = this.LIZ.LIZIZ(this.LIZJ);
                }
                z = false;
                this.LJII.set(!((ConcurrentLinkedQueue) this.LIZJ).isEmpty());
            }
            if (effectLIZIZ != null) {
                if (!((ConcurrentLinkedQueue) this.LIZJ).contains(effectLIZIZ)) {
                    ((ConcurrentLinkedQueue) this.LIZJ).add(effectLIZIZ);
                    this.LJIIIIZZ.decrementAndGet();
                    LJI(effectLIZIZ);
                    C0GDR c0gdr = this.LIZIZ;
                    if (c0gdr != null) {
                        final MobEventFetchEffectListener mobEventFetchEffectListener = new MobEventFetchEffectListener(new IFetchEffectListener() { // from class: X.1FMN
                            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                            public final void onStart(Effect effect) {
                            }

                            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                            public final void onSuccess(Effect effect) {
                                ((ConcurrentLinkedQueue) this.LIZ.LIZJ).remove(effectLIZIZ);
                                this.LIZ.LJIIIIZZ.incrementAndGet();
                                this.LIZ.LIZ(effectLIZIZ, effect, true);
                                this.LIZ.LJII.set(true);
                                final C1FMM c1fmm = this.LIZ;
                                c1fmm.LJIIIZ.post(new Runnable() { // from class: X.1FMS
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        c1fmm.LJII();
                                    }
                                });
                            }

                            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                            public final void onFail(final Effect effect, final ExceptionResult e) {
                                String name;
                                Intrinsics.checkNotNullParameter(e, "e");
                                ((ConcurrentLinkedQueue) this.LIZ.LIZJ).remove(effectLIZIZ);
                                this.LIZ.LJIIIIZZ.incrementAndGet();
                                final C1FMM c1fmm = this.LIZ;
                                c1fmm.LIZ.LIZJ();
                                if (!Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                                    c1fmm.LJIIIZ.post(new Runnable() { // from class: X.1FMO
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            List<C1FMT> list = c1fmm.LJFF;
                                            Intrinsics.checkNotNullExpressionValue(list, "access$getMCallbacks$p(...)");
                                            Effect effect2 = effect;
                                            ExceptionResult exceptionResult = e;
                                            Iterator<T> it = list.iterator();
                                            while (it.hasNext()) {
                                                ((C1FMT) it.next()).cm(effect2, exceptionResult);
                                            }
                                        }
                                    });
                                } else {
                                    List<C1FMT> mCallbacks = c1fmm.LJFF;
                                    Intrinsics.checkNotNullExpressionValue(mCallbacks, "mCallbacks");
                                    Iterator<T> it = mCallbacks.iterator();
                                    while (it.hasNext()) {
                                        ((C1FMT) it.next()).cm(effect, e);
                                    }
                                }
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(Intrinsics.areEqual(effectLIZIZ, effect));
                                sb.append(", name: ");
                                if (effect != null) {
                                    name = effect.getName();
                                } else {
                                    name = null;
                                }
                                sb.append(name);
                                sb.append(", download failed, reason: ");
                                sb.append(e.getMsg());
                                sb.append(", ");
                                sb.append(Log.getStackTraceString(e.getException()));
                                StringBuilderCache.release(sb);
                                this.LIZ.LJII.set(!((ConcurrentLinkedQueue) r0.LIZJ).isEmpty());
                            }
                        });
                        c0gdr.fetchEffect(effectLIZIZ, new IFetchEffectListener(mobEventFetchEffectListener) { // from class: X.0Gix
                            public static final /* synthetic */ int LIZLLL = 0;
                            public final String LIZ = "edit_effect_download_error_rate";
                            public final IFetchEffectListener LIZIZ;
                            public long LIZJ;

                            {
                                this.LIZIZ = mobEventFetchEffectListener;
                            }

                            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                            public final void onStart(Effect effect) {
                                this.LIZJ = System.currentTimeMillis();
                                IFetchEffectListener iFetchEffectListener = this.LIZIZ;
                                if (iFetchEffectListener != null) {
                                    iFetchEffectListener.onStart(effect);
                                }
                            }

                            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                            public final void onSuccess(Effect effect) {
                                UrlModel fileUrl;
                                String effectId;
                                String name;
                                Effect effect2 = effect;
                                long jCurrentTimeMillis = System.currentTimeMillis() - this.LIZJ;
                                String str = this.LIZ;
                                if (str != null) {
                                    try {
                                        JSONObject jSONObject = new JSONObject();
                                        Gson gsonLJ = CukaieManifest.LJ();
                                        Integer numValueOf = null;
                                        if (effect2 != null) {
                                            fileUrl = effect2.getFileUrl();
                                        } else {
                                            fileUrl = null;
                                        }
                                        String json = gsonLJ.toJson(fileUrl);
                                        String str2 = "";
                                        if (json == null) {
                                            json = "";
                                        }
                                        jSONObject.put("url", json);
                                        jSONObject.put("duration", String.valueOf(jCurrentTimeMillis));
                                        if (effect2 == null || (effectId = effect2.getEffectId()) == null) {
                                            effectId = "";
                                        }
                                        jSONObject.put("effect_id", effectId);
                                        if (effect2 != null && (name = effect2.getName()) != null) {
                                            str2 = name;
                                        }
                                        jSONObject.put("effect_name", str2);
                                        if (effect2 != null) {
                                            numValueOf = Integer.valueOf(effect2.getEffectType());
                                        }
                                        jSONObject.put("effect_type", numValueOf);
                                        TerminalMonitor.monitorStatusRate(str, 0, jSONObject);
                                        Result.m1866constructorimpl(Unit.INSTANCE);
                                    } catch (Throwable th) {
                                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ef.do.mon14", "osu", "java/lang/Throwable", ProfileManager.VERSION);
                                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                                    }
                                }
                                IFetchEffectListener iFetchEffectListener = this.LIZIZ;
                                if (iFetchEffectListener != null) {
                                    iFetchEffectListener.onSuccess(effect2);
                                }
                            }

                            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
                            public final void onFail(Effect effect, ExceptionResult e) {
                                String effectId;
                                String name;
                                int effectType;
                                UrlModel fileUrl;
                                Intrinsics.checkNotNullParameter(e, "e");
                                String str = this.LIZ;
                                if (str != null) {
                                    try {
                                        JSONObject jSONObject = new JSONObject();
                                        String str2 = "";
                                        if (effect == null || (effectId = effect.getEffectId()) == null) {
                                            effectId = "";
                                        }
                                        jSONObject.put("effect_id", effectId);
                                        if (effect == null || (name = effect.getName()) == null) {
                                            name = "";
                                        }
                                        jSONObject.put("effect_name", name);
                                        if (effect != null) {
                                            effectType = effect.getEffectType();
                                        } else {
                                            effectType = -1;
                                        }
                                        jSONObject.put("effect_type", effectType);
                                        Gson gsonLJ = CukaieManifest.LJ();
                                        if (effect != null) {
                                            fileUrl = effect.getFileUrl();
                                        } else {
                                            fileUrl = null;
                                        }
                                        String json = gsonLJ.toJson(fileUrl);
                                        if (json != null) {
                                            str2 = json;
                                        }
                                        jSONObject.put("url", str2);
                                        jSONObject.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, Log.getStackTraceString(e.getException()));
                                        jSONObject.put("errorCode", e.getErrorCode());
                                        jSONObject.put("errorMsg", e.getMsg());
                                        TerminalMonitor.monitorStatusRate(str, 1, jSONObject);
                                        Result.m1866constructorimpl(Unit.INSTANCE);
                                    } catch (Throwable th) {
                                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ef.do.mon14", "ofa", "java/lang/Throwable", ProfileManager.VERSION);
                                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                                    }
                                }
                                IFetchEffectListener iFetchEffectListener = this.LIZIZ;
                                if (iFetchEffectListener != null) {
                                    iFetchEffectListener.onFail(effect, e);
                                }
                            }
                        });
                    }
                }
                z = true;
            } else {
                z = false;
            }
            this.LJII.set(!((ConcurrentLinkedQueue) this.LIZJ).isEmpty());
        }
    }

    @Override // X.InterfaceC741310Svm
    public final void LIZIZ(C1FMT c1fmt) {
        this.LJFF.remove(c1fmt);
    }

    @Override // X.InterfaceC741310Svm
    public final void LIZJ(C1FMT c1fmt) {
        if (c1fmt == null) {
            return;
        }
        this.LJFF.add(c1fmt);
    }

    @Override // X.InterfaceC741310Svm
    public final boolean LIZLLL(EffectModel effectModel) {
        String name;
        Iterator it = ((ConcurrentLinkedQueue) this.LIZLLL).iterator();
        while (it.hasNext()) {
            Effect effect = (Effect) it.next();
            if (effect != null) {
                name = effect.getName();
            } else {
                name = null;
            }
            if (Intrinsics.areEqual(name, effectModel.name)) {
                return true;
            }
        }
        return false;
    }

    @Override // X.InterfaceC741310Svm
    public final void LJ(Effect effect) {
        if (effect == null) {
            return;
        }
        if (!((ConcurrentLinkedQueue) this.LIZLLL).contains(effect) && !((ConcurrentLinkedQueue) this.LIZJ).contains(effect)) {
            ((ConcurrentLinkedQueue) this.LIZLLL).add(effect);
        }
        LJI(effect);
        if (!this.LJII.get()) {
            this.LJIIIZ.post(new Runnable() { // from class: X.1FMR
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJII.set(true);
                    this.a.LJII();
                }
            });
        }
    }

    @Override // X.InterfaceC741310Svm
    public final boolean LJFF(EffectModel effectModel) {
        String name;
        Iterator it = ((ConcurrentLinkedQueue) this.LIZJ).iterator();
        while (it.hasNext()) {
            Effect effect = (Effect) it.next();
            if (effect != null) {
                name = effect.getName();
            } else {
                name = null;
            }
            if (Intrinsics.areEqual(name, effectModel.name)) {
                return true;
            }
        }
        return false;
    }

    public final void LJI(final Effect effect) {
        this.LIZ.LIZJ();
        if (!Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            this.LJIIIZ.post(new Runnable() { // from class: X.1FMQ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    List<C1FMT> list = this.a.LJFF;
                    Intrinsics.checkNotNullExpressionValue(list, "access$getMCallbacks$p(...)");
                    Effect effect2 = effect;
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        ((C1FMT) it.next()).Qb(effect2);
                    }
                }
            });
            return;
        }
        List<C1FMT> mCallbacks = this.LJFF;
        Intrinsics.checkNotNullExpressionValue(mCallbacks, "mCallbacks");
        Iterator<T> it = mCallbacks.iterator();
        while (it.hasNext()) {
            ((C1FMT) it.next()).Qb(effect);
        }
    }

    @Override // X.InterfaceC741310Svm
    public final void start(List<? extends Effect> effects) {
        Intrinsics.checkNotNullParameter(effects, "effects");
        for (Object obj : effects) {
            if (!((ConcurrentLinkedQueue) this.LJ).contains(obj)) {
                ((ConcurrentLinkedQueue) this.LJ).add(obj);
            }
        }
        this.LJII.set(true);
        this.LJI.set(true);
        LJII();
    }

    @Override // X.InterfaceC741310Svm
    public final void LIZ(final Effect rawEffect, final Effect effect, final boolean z) {
        Intrinsics.checkNotNullParameter(rawEffect, "rawEffect");
        this.LIZ.LIZJ();
        if (!Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            this.LJIIIZ.post(new Runnable() { // from class: X.1FMP
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    List<C1FMT> list = this.a.LJFF;
                    Intrinsics.checkNotNullExpressionValue(list, "access$getMCallbacks$p(...)");
                    Effect effect2 = rawEffect;
                    Effect effect3 = effect;
                    boolean z2 = z;
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        ((C1FMT) it.next()).cH(effect2, effect3, z2);
                    }
                }
            });
            return;
        }
        List<C1FMT> mCallbacks = this.LJFF;
        Intrinsics.checkNotNullExpressionValue(mCallbacks, "mCallbacks");
        Iterator<T> it = mCallbacks.iterator();
        while (it.hasNext()) {
            ((C1FMT) it.next()).cH(rawEffect, effect, z);
        }
    }

    public C1FMM(int i, C1AQG c1aqg, C0GDR c0gdr) {
        this.LIZ = c1aqg;
        this.LIZIZ = c0gdr;
        this.LJIIIIZZ = new AtomicInteger(i);
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "EffectDownloadController_<init>_mMainHandler");
        this.LJIIIZ = transmitHandler;
    }
}
