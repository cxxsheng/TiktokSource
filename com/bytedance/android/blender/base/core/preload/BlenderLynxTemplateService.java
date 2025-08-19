package com.bytedance.android.blender.base.core.preload;

import X.AnonymousClass0292;
import X.C023N;
import X.C029E;
import X.C1AAG;
import X.C1EGO;
import X.C1EGP;
import X.C1EGU;
import X.C2282571EFw;
import X.C2282731EGm;
import X.C2282751EGo;
import X.C5808028d;
import X.C894320Yvz;
import X.InterfaceC2282811EGu;
import X.InterfaceC2282831EGw;
import X.InterfaceC2282841EGx;
import X.InterfaceC2282851EGy;
import Y.AConsumerS136S0100000_49;
import android.net.Uri;
import com.bytedance.android.anniex.model.AnnieXLynxModel;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.blender.base.core.preload.BlenderLynxTemplateService;
import com.bytedance.android.blender.base.core.render.BlenderBaseLynxViewType;
import com.bytedance.android.blender.base.core.render.BlenderLynxViewNotifier;
import com.bytedance.android.blender.base.core.util.BlenderPreloadUtil;
import com.bytedance.android.blender.base.core.util.Logger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.model.RequestParams;
import com.bytedance.forest.model.Response;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.TemplateBundle;
import com.lynx.tasm.TemplateData;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS32S2200000_49;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes46.dex */
public final class BlenderLynxTemplateService extends C029E implements InterfaceC2282811EGu {
    public final WeakReference<C1EGP> LIZIZ;
    public final ArrayList<InterfaceC2282851EGy> LIZJ;
    public final TransmitThreadPoolExecutor LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public final Lazy LJI;

    public final C1EGO LJJLIIIJILLIZJL() {
        return (C1EGO) this.LJ.getValue();
    }

    @Override // X.C029E, X.C0OLA
    public final void destory() {
        super.destory();
        this.LIZLLL.shutdown();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BlenderLynxTemplateService(WeakReference<C1EGP> blenderContext) {
        super(blenderContext);
        Intrinsics.checkNotNullParameter(blenderContext, "blenderContext");
        this.LIZIZ = blenderContext;
        ArrayList<InterfaceC2282851EGy> arrayList = new ArrayList<>();
        this.LIZJ = arrayList;
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        this.LIZLLL = new TransmitThreadPoolExecutor(RangesKt___RangesKt.coerceAtLeast(2, RangesKt___RangesKt.coerceAtMost(iAvailableProcessors - 1, 4)), (iAvailableProcessors * 2) + 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactory() { // from class: X.0GuT
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("blender_preload_");
                sb.append(runnable.hashCode());
                return new TransmitThread(runnable, StringBuilderCache.release(sb));
            }
        });
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 16));
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 17));
        this.LJI = LazyKt__LazyJVMKt.lazy(new Function0<AnonymousClass0292>() { // from class: com.bytedance.android.blender.base.core.preload.BlenderLynxTemplateService$blenderGlobalPropsService$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ AnonymousClass0292 invoke() {
                C1EGP c1egp = this.this$0.LIZIZ.get();
                if (c1egp != null) {
                    return (AnonymousClass0292) c1egp.getService(AnonymousClass0292.class);
                }
                return null;
            }
        });
        C1EGP c1egp = blenderContext.get();
        if (c1egp != null && c1egp.getService(InterfaceC2282831EGw.class) != null) {
            arrayList.add(new BlenderLynxViewNotifier(blenderContext));
        }
    }

    public final void LJJLIIIJLJLI(String str) throws JSONException {
        Object objCreateFailure;
        try {
            objCreateFailure = Uri.parse(str);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.bl.ba.co.pre1.ble21", "prelytem", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        String strLJ = null;
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        Uri uri = (Uri) objCreateFailure;
        if (uri == null) {
            Logger.LIZIZ("uri format is null", null);
            return;
        }
        final String queryParameter = uri.getQueryParameter("url");
        if (queryParameter == null) {
            queryParameter = "";
        }
        C1EGP c1egp = this.LIZ.get();
        if (c1egp != null) {
            strLJ = c1egp.LJ();
        }
        String strValueOf = String.valueOf(System.currentTimeMillis());
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("forest_load_template_start_time", strValueOf);
        jSONObject.put("session_id", strLJ);
        C1EGO c1egoLJJLIIIJILLIZJL = LJJLIIIJILLIZJL();
        if (c1egoLJJLIIIJILLIZJL != null) {
            c1egoLJJLIIIJILLIZJL.LJJJJIZL();
        }
        Observable.create(new ObservableOnSubscribe(this) { // from class: X.02Rs
            public final /* synthetic */ BlenderLynxTemplateService LIZIZ;

            {
                this.LIZIZ = this;
            }

            /* JADX WARN: Type inference failed for: r3v0, types: [X.02Rt] */
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(final ObservableEmitter<Pair<byte[], Response>> emitter) {
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                BlenderPreloadUtil blenderPreloadUtil = BlenderPreloadUtil.LIZ;
                final String url = queryParameter;
                final BlenderLynxTemplateService blenderLynxTemplateService = this.LIZIZ;
                final ?? r3 = new InterfaceC631502Rq() { // from class: X.02Rt
                    @Override // X.InterfaceC631502Rq
                    public final void LIZ(Response res) {
                        Intrinsics.checkNotNullParameter(res, "res");
                        byte[] bArrProvideBytes = res.provideBytes();
                        if (bArrProvideBytes == null) {
                            emitter.onError(new Throwable(res.getErrorInfo().toString()));
                        } else {
                            emitter.onNext(new Pair<>(bArrProvideBytes, res));
                        }
                    }

                    @Override // X.InterfaceC631502Rq
                    public final boolean LIZIZ(String sourceUrl, RequestParams params) {
                        ArrayList<String> arrayList;
                        C2282551EFu c2282551EFuLIZIZ;
                        Intrinsics.checkNotNullParameter(sourceUrl, "sourceUrl");
                        Intrinsics.checkNotNullParameter(params, "params");
                        BlenderPreloadUtil blenderPreloadUtil2 = BlenderPreloadUtil.LIZ;
                        String str2 = url;
                        C1EGP c1egp2 = blenderLynxTemplateService.LIZIZ.get();
                        if (c1egp2 == null || (c2282551EFuLIZIZ = c1egp2.LIZIZ()) == null || (arrayList = c2282551EFuLIZIZ.LJFF) == null) {
                            arrayList = new ArrayList<>();
                        }
                        blenderPreloadUtil2.getClass();
                        return BlenderPreloadUtil.LJ(str2, arrayList);
                    }
                };
                blenderPreloadUtil.getClass();
                Intrinsics.checkNotNullParameter(url, "url");
                BlenderPreloadUtil.LIZLLL(url, new RequestParams(null, 1, null), new InterfaceC631502Rq() { // from class: X.02Rr
                    @Override // X.InterfaceC631502Rq
                    public final void LIZ(Response res) {
                        Intrinsics.checkNotNullParameter(res, "res");
                        r3.LIZ(res);
                    }

                    @Override // X.InterfaceC631502Rq
                    public final boolean LIZIZ(String sourceUrl, RequestParams params) {
                        Intrinsics.checkNotNullParameter(sourceUrl, "sourceUrl");
                        Intrinsics.checkNotNullParameter(params, "params");
                        return r3.LIZIZ(sourceUrl, params);
                    }
                });
            }
        }).subscribe(new AConsumerS136S0100000_49((Function1) new ALambdaS32S2200000_49(this, jSONObject, strLJ, str, 0), 4), new AConsumerS136S0100000_49((Function1) new ALambdaS32S2200000_49(this, jSONObject, strLJ, str, 1), 4));
    }

    @Override // X.InterfaceC2282811EGu
    public final void LJJJLIIL(AnnieXLynxView lynxView, TemplateBundle templateBundle) {
        C1AAG c1aag;
        Map<String, Object> mapLJJIJL;
        Map<String, Object> mapEmptyMap;
        AnnieXLynxModel annieXLynxModelCopy$default;
        boolean z;
        C1AAG c1aag2;
        AnnieXLynxModel annieXLynxModel;
        Intrinsics.checkNotNullParameter(lynxView, "lynxView");
        Object tag = lynxView.getTag(R.id.b03);
        if (tag instanceof C1AAG) {
            c1aag = (C1AAG) tag;
        } else {
            c1aag = null;
        }
        boolean z2 = true;
        if (c1aag != null && c1aag.LIZJ) {
            Logger.LJ("[framework][main lynx] loadLynxViewWithTemplateBundle returned", "BlenderLoadLynxReturnByLoaded");
            return;
        }
        C1EGU c1egu = (C1EGU) this.LJFF.getValue();
        if (c1egu != null) {
            mapLJJIJL = c1egu.LJJIJL();
        } else {
            mapLJJIJL = null;
        }
        AnonymousClass0292 anonymousClass0292 = (AnonymousClass0292) this.LJI.getValue();
        if (anonymousClass0292 == null || (mapEmptyMap = anonymousClass0292.LJIILLIIL(new C5808028d(null, mapLJJIJL, 12))) == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        Object tag2 = lynxView.getTag(R.id.b03);
        if ((tag2 instanceof C1AAG) && (c1aag2 = (C1AAG) tag2) != null && (annieXLynxModel = c1aag2.LIZIZ) != null) {
            annieXLynxModelCopy$default = AnnieXLynxModel.copy$default(annieXLynxModel, null, null, null, TemplateData.fromMap(mapEmptyMap), null, null, null, null, null, false, false, null, null, false, null, 32759, null);
        } else {
            annieXLynxModelCopy$default = null;
        }
        if (templateBundle != null && annieXLynxModelCopy$default != null) {
            Logger.LJ("[framework][main lynx] load directly with templateBundle", "LoadDecodedTemplate");
            LJJLIIIJL(lynxView, annieXLynxModelCopy$default, templateBundle, null);
            return;
        }
        String str = Logger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[framework][main lynx] loadLynxViewWithTemplateBundle fail, reason: bundle ");
        if (templateBundle != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append(", model ");
        if (annieXLynxModelCopy$default == null) {
            z2 = false;
        }
        sb.append(z2);
        Logger.LIZLLL(StringBuilderCache.release(sb));
    }

    public final void LJJLIIIJJIZ(AnnieXLynxView annieXLynxView, AnnieXLynxModel annieXLynxModel, InterfaceC2282841EGx interfaceC2282841EGx) {
        C1EGO c1egoLJJLIIIJILLIZJL = LJJLIIIJILLIZJL();
        if (c1egoLJJLIIIJILLIZJL != null) {
            c1egoLJJLIIIJILLIZJL.LJJIJ(annieXLynxView);
        }
        if (interfaceC2282841EGx != null) {
            interfaceC2282841EGx.LIZ(annieXLynxView, annieXLynxModel, LynxViewLoadType.DEFAULT);
        }
        annieXLynxView.load(annieXLynxModel, null, new C894320Yvz() { // from class: X.1EGr
            @Override // X.C894320Yvz
            public final void LIZIZ(Response response) {
                Intrinsics.checkNotNullParameter(response, "response");
                C1EGO c1egoLJJLIIIJILLIZJL2 = this.a.LJJLIIIJILLIZJL();
                if (c1egoLJJLIIIJILLIZJL2 != null) {
                    String lowerCase = String.valueOf(response.getFrom()).toLowerCase();
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    c1egoLJJLIIIJILLIZJL2.LJIJI("main_lynx_resource_type", lowerCase);
                }
            }
        });
        annieXLynxView.setTag(R.id.b03, new C1AAG(BlenderBaseLynxViewType.LynxView, annieXLynxModel, true));
    }

    public final void LJJLIIIJL(AnnieXLynxView annieXLynxView, AnnieXLynxModel annieXLynxModel, TemplateBundle templateBundle, InterfaceC2282841EGx interfaceC2282841EGx) {
        C1EGO c1egoLJJLIIIJILLIZJL = LJJLIIIJILLIZJL();
        if (c1egoLJJLIIIJILLIZJL != null) {
            c1egoLJJLIIIJILLIZJL.LJJIJ(annieXLynxView);
        }
        if (interfaceC2282841EGx != null) {
            interfaceC2282841EGx.LIZ(annieXLynxView, annieXLynxModel, LynxViewLoadType.TEMPLATE_BUNDLE);
        }
        if (annieXLynxView != null) {
            ContextProviderFactory contextProviderFactory = new ContextProviderFactory();
            contextProviderFactory.registerHolder(TemplateBundle.class, templateBundle);
            annieXLynxView.load(annieXLynxModel, contextProviderFactory, null);
            annieXLynxView.setTag(R.id.b03, new C1AAG(BlenderBaseLynxViewType.LynxView, annieXLynxModel, true));
        }
    }

    @Override // X.InterfaceC2282811EGu
    public final void LJJJJJL(final AnnieXLynxView lynxView, final AnnieXLynxModel lynxModel, Long l, final C2282751EGo c2282751EGo) throws JSONException {
        C1AAG c1aag;
        Intrinsics.checkNotNullParameter(lynxView, "lynxView");
        Intrinsics.checkNotNullParameter(lynxModel, "lynxModel");
        Object tag = lynxView.getTag(R.id.b03);
        if (tag instanceof C1AAG) {
            c1aag = (C1AAG) tag;
        } else {
            c1aag = null;
        }
        if (c1aag != null && c1aag.LIZJ) {
            String str = Logger.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[framework][main lynx] retry path: loaded returned schema:");
            sb.append(lynxModel.getUrl());
            Logger.LJ(StringBuilderCache.release(sb), "BlenderLoadLynxReturnByLoaded");
            return;
        }
        String url = lynxModel.getUrl();
        String strLJJLIIIJ = LJJLIIIJ();
        if (strLJJLIIIJ == null) {
            strLJJLIIIJ = "";
        }
        C2282731EGm c2282731EGmLIZ = C2282571EFw.LIZ(strLJJLIIIJ, url);
        C1EGO c1egoLJJLIIIJILLIZJL = LJJLIIIJILLIZJL();
        if (c1egoLJJLIIIJILLIZJL != null) {
            c1egoLJJLIIIJILLIZJL.LJJJJI(0);
        }
        if (c2282731EGmLIZ != null) {
            if (c2282731EGmLIZ.LJ && c2282731EGmLIZ.LIZJ != null) {
                String str2 = Logger.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[framework][main lynx] load with templateBundle, decode Success, no retry , ");
                sb2.append(url);
                Logger.LJ(StringBuilderCache.release(sb2), "LoadPreloadDecodedTemplate");
                LJJLIIIJL(lynxView, lynxModel, c2282731EGmLIZ.LIZJ, c2282751EGo);
                return;
            }
            String str3 = Logger.LIZ;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("[framework][main lynx] load with Url, decode Error, no retry, ");
            sb3.append(url);
            Logger.LJ(StringBuilderCache.release(sb3), "LoadPreloadTemplate");
            LJJLIIIJJIZ(lynxView, lynxModel, c2282751EGo);
            return;
        }
        if (l != null) {
            Runnable runnable = new Runnable() { // from class: X.1EGt
                public CallbackRunnable _d_p;
                public final /* synthetic */ int e = 1;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    this.a.LJJLIIIJJI(lynxView, lynxModel, 1000L, c2282751EGo, this.e);
                }
            };
            String str4 = Logger.LIZ;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("[framework][main lynx] try to load with templateBundle but not ready,wait ");
            sb4.append(l);
            sb4.append(" ms, ");
            sb4.append(url);
            Logger.LJ(StringBuilderCache.release(sb4), "LoadTemplateDelay");
            C023N.LIZ(l.longValue(), runnable);
            return;
        }
        LJJLIIIJJI(lynxView, lynxModel, 1000L, c2282751EGo, 1);
    }

    public final void LJJLIIIJJI(final AnnieXLynxView annieXLynxView, final AnnieXLynxModel annieXLynxModel, final Long l, final InterfaceC2282841EGx interfaceC2282841EGx, final int i) throws JSONException {
        C1AAG c1aag;
        Object tag = annieXLynxView.getTag(R.id.b03);
        if ((tag instanceof C1AAG) && (c1aag = (C1AAG) tag) != null && c1aag.LIZJ) {
            String str = Logger.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[framework][main lynx] retry path: loaded returned schema:");
            sb.append(annieXLynxModel.getUrl());
            Logger.LJ(StringBuilderCache.release(sb), "BlenderLoadLynxReturnByLoaded");
            return;
        }
        String url = annieXLynxModel.getUrl();
        String strLJJLIIIJ = LJJLIIIJ();
        if (strLJJLIIIJ == null) {
            strLJJLIIIJ = "";
        }
        C2282731EGm c2282731EGmLIZ = C2282571EFw.LIZ(strLJJLIIIJ, url);
        if (c2282731EGmLIZ != null) {
            if (c2282731EGmLIZ.LJ && c2282731EGmLIZ.LIZJ != null) {
                String str2 = Logger.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[framework][main lynx] load with templateBundle, decode Success, retry , ");
                sb2.append(url);
                Logger.LJ(StringBuilderCache.release(sb2), "LoadPreloadDecodedTemplate");
                LJJLIIIJL(annieXLynxView, annieXLynxModel, c2282731EGmLIZ.LIZJ, interfaceC2282841EGx);
                return;
            }
            String str3 = Logger.LIZ;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("[framework][main lynx] load with Url, decode Error, retry, ");
            sb3.append(url);
            Logger.LJ(StringBuilderCache.release(sb3), "LoadPreloadTemplate");
            LJJLIIIJJIZ(annieXLynxView, annieXLynxModel, interfaceC2282841EGx);
            return;
        }
        if (i <= 0) {
            Logger.LJ("[framework][main lynx] try out of load templateBundle, still no ready", "OutOfRetryNotSuccess");
            return;
        }
        Logger.LJ("[framework][main lynx] try out of load templateBundle, start retry", "StartRetryTemplateBundle");
        C1EGO c1egoLJJLIIIJILLIZJL = LJJLIIIJILLIZJL();
        if (c1egoLJJLIIIJILLIZJL != null) {
            c1egoLJJLIIIJILLIZJL.LJJJJI(null);
        }
        LJJLIIIJLJLI(url);
        if (l != null) {
            Runnable runnable = new Runnable() { // from class: X.1EGv
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    this.a.LJJLIIIJJI(annieXLynxView, annieXLynxModel, l, interfaceC2282841EGx, i - 1);
                }
            };
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("[framework][main lynx] try to load with templateBundle but not ready,wait ");
            sb4.append(l);
            sb4.append(" ms, ");
            sb4.append(url);
            Logger.LJ(StringBuilderCache.release(sb4), "LoadTemplateDelay");
            C023N.LIZ(l.longValue(), runnable);
            return;
        }
        LJJLIIIJJI(annieXLynxView, annieXLynxModel, l, interfaceC2282841EGx, i - 1);
    }

    @Override // X.InterfaceC2282811EGu
    public final void LJJIJIL(final AnnieXLynxView lynxView, final AnnieXLynxModel lynxModel, Long l, TemplateBundle templateBundle, final InterfaceC2282841EGx interfaceC2282841EGx) {
        C1AAG c1aag;
        Intrinsics.checkNotNullParameter(lynxView, "lynxView");
        Intrinsics.checkNotNullParameter(lynxModel, "lynxModel");
        Object tag = lynxView.getTag(R.id.b03);
        if ((tag instanceof C1AAG) && (c1aag = (C1AAG) tag) != null && c1aag.LIZJ) {
            String str = Logger.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[framework][main lynx] loaded returned schema:");
            sb.append(lynxModel.getUrl());
            Logger.LJ(StringBuilderCache.release(sb), "BlenderLoadLynxReturnByLoaded");
            return;
        }
        String url = lynxModel.getUrl();
        String strLJJLIIIJ = LJJLIIIJ();
        if (strLJJLIIIJ == null) {
            strLJJLIIIJ = "";
        }
        C2282731EGm c2282731EGmLIZ = C2282571EFw.LIZ(strLJJLIIIJ, url);
        if (templateBundle != null) {
            String str2 = Logger.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[framework][main lynx] load directly with templateBundle, ");
            sb2.append(url);
            Logger.LJ(StringBuilderCache.release(sb2), "LoadDecodedTemplate");
            LJJLIIIJL(lynxView, lynxModel, templateBundle, interfaceC2282841EGx);
            return;
        }
        if (c2282731EGmLIZ != null) {
            if (c2282731EGmLIZ.LJ && c2282731EGmLIZ.LIZJ != null) {
                String str3 = Logger.LIZ;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("[framework][main lynx] load with templateBundle, decode Success, ");
                sb3.append(url);
                Logger.LJ(StringBuilderCache.release(sb3), "LoadPreloadDecodedTemplate");
                LJJLIIIJL(lynxView, lynxModel, c2282731EGmLIZ.LIZJ, interfaceC2282841EGx);
                return;
            }
            String str4 = Logger.LIZ;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("[framework][main lynx] load with Url, decode Error, ");
            sb4.append(url);
            Logger.LJ(StringBuilderCache.release(sb4), "LoadPreloadTemplate");
            LJJLIIIJJIZ(lynxView, lynxModel, interfaceC2282841EGx);
            return;
        }
        if (l != null) {
            C1EGO c1egoLJJLIIIJILLIZJL = LJJLIIIJILLIZJL();
            if (c1egoLJJLIIIJILLIZJL != null) {
                c1egoLJJLIIIJILLIZJL.LJIJI("wait_template_bundle_load_time", l.toString());
            }
            Runnable runnable = new Runnable() { // from class: X.1EGs
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJJIJIL(lynxView, lynxModel, null, null, interfaceC2282841EGx);
                }
            };
            String str5 = Logger.LIZ;
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("[framework][main lynx] try to load with templateBundle but not ready,wait ");
            sb5.append(l);
            sb5.append(" ms, ");
            sb5.append(url);
            Logger.LJ(StringBuilderCache.release(sb5), "LoadTemplateDelay");
            C023N.LIZ(l.longValue(), runnable);
            return;
        }
        String str6 = Logger.LIZ;
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("[framework][main lynx] load with Default Url, ");
        sb6.append(url);
        Logger.LJ(StringBuilderCache.release(sb6), "LoadTemplate");
        LJJLIIIJJIZ(lynxView, lynxModel, interfaceC2282841EGx);
    }
}
