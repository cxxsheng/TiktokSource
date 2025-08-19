package X;

import X.C0O4L;
import X.C0O4N;
import Y.AObjectS23S0000000_14;
import android.content.Context;
import android.content.MutableContextWrapper;
import android.net.Uri;
import com.bytedance.android.anniex.api.AnnieXApiKt;
import com.bytedance.android.anniex.assemble.AnnieX;
import com.bytedance.android.anniex.model.AnnieXLynxModel;
import com.bytedance.android.anniex.model.LynxViewBuilderParams;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.blender.base.core.util.Logger;
import com.bytedance.android.ec.hybrid.ECHybridExtensionsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.LynxViewClient;
import com.lynx.tasm.TemplateBundle;
import com.lynx.tasm.TemplateData;
import com.lynx.tasm.ThreadStrategyForRendering;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS20S2300000_14;
import kotlin.jvm.internal.ALambdaS539S0200000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0O4L, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0O4L {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZLLL(AnnieXLynxView annieXLynxView, String cardUrl) {
        Intrinsics.checkNotNullParameter(cardUrl, "cardUrl");
        List<Pair> list = (List) ((LinkedHashMap) C3306019x.LIZ).get(cardUrl);
        Logger.LIZLLL("[framework] register dynamic component");
        if (list != null) {
            for (Pair pair : list) {
                String str = (String) pair.getFirst();
                Object second = pair.getSecond();
                Intrinsics.checkNotNull(second, "null cannot be cast to non-null type com.lynx.tasm.TemplateBundle");
                TemplateBundle templateBundle = (TemplateBundle) second;
                if (templateBundle != null) {
                    annieXLynxView.registerDynamicComponent(str, templateBundle);
                }
            }
        }
    }

    public static void LIZJ(final Function0 function0, final Function0 function02, final ScheduledExecutorService scheduledExecutorService, final int i) {
        if (i == 3) {
            return;
        }
        if (((Boolean) function02.invoke()).booleanValue()) {
            function0.invoke();
        } else {
            scheduledExecutorService.schedule(new Runnable() { // from class: X.0O4M
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C0O4L.LIZJ(function0, function02, scheduledExecutorService, i + 1);
                }
            }, 500L, TimeUnit.MILLISECONDS);
        }
    }

    public static Pair LIZ(String str, final String schema, Context context, C0O4N templatePrepareCallback) {
        Uri uri;
        boolean z;
        int i;
        LynxViewBuilderParams lynxViewBuilderParams;
        ThreadStrategyForRendering threadStrategyForRendering;
        StringBuilder sb;
        String str2 = str;
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(templatePrepareCallback, "templatePrepareCallback");
        try {
            AnnieX.INSTANCE.ensureLynxInitialized(context);
            templatePrepareCallback.onPrepareTemplateStart();
            uri = Uri.parse(schema);
            Intrinsics.checkNotNull(uri);
            String queryParameter = uri.getQueryParameter("enable_js_runtime");
            if (queryParameter != null) {
                z = Boolean.parseBoolean(queryParameter);
            } else {
                z = true;
            }
            boolean zAreEqual = Intrinsics.areEqual(uri.getQueryParameter("enable_lynx_strict_mode"), ProfileManager.VERSION);
            String queryParameter2 = uri.getQueryParameter("thread_strategy");
            if (queryParameter2 != null) {
                i = Integer.parseInt(queryParameter2);
            } else {
                i = 0;
            }
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        threadStrategyForRendering = ThreadStrategyForRendering.MULTI_THREADS;
                    } else {
                        threadStrategyForRendering = ThreadStrategyForRendering.ALL_ON_UI;
                    }
                } else {
                    threadStrategyForRendering = ThreadStrategyForRendering.PART_ON_LAYOUT;
                }
            } else {
                threadStrategyForRendering = ThreadStrategyForRendering.MOST_ON_TASM;
            }
            lynxViewBuilderParams = new LynxViewBuilderParams(false, threadStrategyForRendering, null, null, 0, 0, 1.0f, false, false, null, true, -1, -1, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), MapsKt__MapsKt.emptyMap(), null, false, z, zAreEqual, false, null, false, 1.0f);
            sb = StringBuilderCache.get();
            if (str2 == null) {
                str2 = "";
            }
            sb.append(str2);
            sb.append(schema);
        } catch (Throwable th) {
            th = th;
        }
        try {
            AnnieXLynxModel annieXLynxModel = new AnnieXLynxModel(schema, uri, "annie_ecommerce", (TemplateData) null, (Object) null, lynxViewBuilderParams, String.valueOf(StringBuilderCache.release(sb).hashCode()), (TemplateData) null, (AnnieXLynxModel.ComparableByteArray) null, false, false, (AnnieXLynxModel.SSRHydrateConfig) null, (String) null, new AnnieXLynxModel.CompactConfig(false, null, 111), 16152);
            AnnieXLynxView annieXLynxViewCreateLynxView = AnnieXApiKt.createLynxView(AnnieX.INSTANCE, context, annieXLynxModel);
            annieXLynxViewCreateLynxView.addLynxViewClient(new LynxViewClient() { // from class: X.0O4O
                @Override // com.lynx.tasm.LynxViewClient
                public final void onDestroy() {
                    super.onDestroy();
                    String str3 = Logger.LIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("lynx view onDestroy: ");
                    sb2.append(System.currentTimeMillis());
                    sb2.append(", schema: ");
                    sb2.append(schema);
                    Logger.LJ(StringBuilderCache.release(sb2), "onLynxViewDestroy");
                }
            });
            templatePrepareCallback.onPrepareTemplateEnd();
            LIZLLL(annieXLynxViewCreateLynxView, schema);
            return new Pair(annieXLynxModel, annieXLynxViewCreateLynxView);
        } catch (Throwable th2) {
            th = th2;
            CatcherTrace.reportThrowable(th, "c.b.a.bl.ba.co.hy.pe.pre103", "clyv", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                Logger.LIZIZ("[engine][block] createLynxView error", thM1869exceptionOrNullimpl);
            }
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [T, android.content.MutableContextWrapper] */
    public static void LIZIZ(Context context, final String schema, final boolean z, final Function1 callback, final String str, final C1EGX templatePrepareLifecycleCallback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(templatePrepareLifecycleCallback, "templatePrepareLifecycleCallback");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = context;
        objectRef.element = new MutableContextWrapper(context);
        Function0<Unit> function0 = new Function0<Unit>() { // from class: com.bytedance.android.blender.base.core.hybrid.performance.PreCreateAnnieXLynxViewUtil$preCreateAnnieXLynxView$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                if (z) {
                    ECHybridExtensionsKt.LIZIZ(new ALambdaS20S2300000_14(str, schema, (String) objectRef, (Ref.ObjectRef<Context>) templatePrepareLifecycleCallback, (C0O4N) callback, (Function1<? super Pair<AnnieXLynxModel, AnnieXLynxView>, Unit>) 0));
                } else {
                    ScheduledExecutorService scheduledExecutor = ThreadPoolHelper.getScheduledExecutor();
                    final String str2 = str;
                    final String str3 = schema;
                    final Ref.ObjectRef<Context> objectRef2 = objectRef;
                    final C0O4N c0o4n = templatePrepareLifecycleCallback;
                    final Function1<Pair<AnnieXLynxModel, AnnieXLynxView>, Unit> function1 = callback;
                    scheduledExecutor.execute(new Runnable() { // from class: com.bytedance.android.blender.base.core.hybrid.performance.PreCreateAnnieXLynxViewUtil$preCreateAnnieXLynxView$1.2
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            Pair pairLIZ = C0O4L.LIZ(str2, str3, objectRef2.element, c0o4n);
                            if (pairLIZ != null) {
                                ECHybridExtensionsKt.LIZIZ(new ALambdaS539S0200000_14(function1, (Function1<? super Pair<AnnieXLynxModel, AnnieXLynxView>, Unit>) pairLIZ, (Pair<AnnieXLynxModel, AnnieXLynxView>) 0));
                            }
                        }
                    });
                }
                return Unit.INSTANCE;
            }
        };
        AObjectS23S0000000_14 aObjectS23S0000000_14 = new AObjectS23S0000000_14(0);
        ScheduledExecutorService scheduledExecutor = ThreadPoolHelper.getScheduledExecutor();
        Intrinsics.checkNotNullExpressionValue(scheduledExecutor, "getScheduledExecutor(...)");
        LIZJ(function0, aObjectS23S0000000_14, scheduledExecutor, 0);
    }
}
