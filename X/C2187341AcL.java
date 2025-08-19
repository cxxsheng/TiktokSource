package X;

import Y.AConsumerS131S0100000_44;
import android.content.Context;
import android.util.LruCache;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.logic.model.api.request.ProfileNaviUserConfigAcquirerRequest;
import com.bytedance.ies.logic.model.api.response.ProfileNaviUserConfigAcquirerResponse;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.EffectManager;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.ICheckChannelListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchCategoryEffectListener;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener;
import com.ss.android.ugc.effectmanager.effect.model.CategoryPageModel;
import com.ss.android.ugc.effectmanager.effect.model.EffectChannelResponse;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.schedulers.Schedulers;
import java.io.File;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.AFLambdaS405S0000000_46;
import kotlin.jvm.internal.ALambdaS95S1000000_44;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.1AcL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2187341AcL {
    public static C2187421AcT LIZIZ;
    public static Context LIZLLL;
    public static Executor LJI;
    public static long LIZ = 82800000;
    public static String LIZJ = "";
    public static final Keva LJ = Keva.getRepo("clonex_kv_store");
    public static final LruCache<String, Object> LJFF = new LruCache<>(10);
    public static final AtomicBoolean LJII = new AtomicBoolean(false);

    public static boolean LIZ(String str) {
        if (System.currentTimeMillis() - LJ.getLong(str, 0L) > LIZ) {
            return true;
        }
        return false;
    }

    public static void LJFF(String str) {
        if (str != null) {
            try {
                final String strConcat = "user_config_dress_".concat(str);
                Executor executor = LJI;
                if (executor != null) {
                    executor.execute(new Runnable() { // from class: X.1AcP
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C2187421AcT c2187421AcT = C2187341AcL.LIZIZ;
                            C2187341AcL.LJFF.remove(strConcat);
                            C2187341AcL.LJ.storeLong(strConcat, 0L);
                            C2187421AcT c2187421AcT2 = C2187341AcL.LIZIZ;
                            if (c2187421AcT2 != null) {
                                c2187421AcT2.remove(strConcat);
                            }
                        }
                    });
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.log1.mo.ca.req26", "remuscon", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.1AcS] */
    public static void LJI(final String panel, final IFetchEffectChannelListener iFetchEffectChannelListener) {
        boolean z = C2317381Fgb.LIZ;
        final ?? r2 = new IFetchEffectChannelListener() { // from class: X.1AcS
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener
            public final void onFail(ExceptionResult exceptionResult) {
                IFetchEffectChannelListener iFetchEffectChannelListener2 = iFetchEffectChannelListener;
                if (iFetchEffectChannelListener2 != null) {
                    iFetchEffectChannelListener2.onFail(exceptionResult);
                }
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(EffectChannelResponse effectChannelResponse) {
                if (effectChannelResponse != null) {
                    C2187341AcL.LJII(effectChannelResponse, panel);
                }
                IFetchEffectChannelListener iFetchEffectChannelListener2 = iFetchEffectChannelListener;
                if (iFetchEffectChannelListener2 != null) {
                    iFetchEffectChannelListener2.onSuccess(effectChannelResponse);
                }
            }
        };
        Intrinsics.checkNotNullParameter(panel, "panel");
        EffectManager effectManager = C2317381Fgb.LJI;
        if (effectManager != null) {
            effectManager.checkedEffectListUpdate(panel, new ICheckChannelListener() { // from class: X.1AcM
                @Override // com.ss.android.ugc.effectmanager.effect.listener.ICheckChannelListener
                public final void checkChannelFailed(ExceptionResult exceptionResult) {
                    Exception exception;
                    if (exceptionResult != null && (exception = exceptionResult.getException()) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(exception);
                    }
                    EffectManager effectManager2 = C2317381Fgb.LJI;
                    if (effectManager2 != null) {
                        boolean z2 = C2317381Fgb.LIZ;
                        effectManager2.fetchEffectList(C2317381Fgb.LIZIZ, false, r2);
                    }
                    boolean z3 = C2317381Fgb.LIZ;
                    InterfaceC2186971Abk interfaceC2186971Abk = C2317381Fgb.LJIIIIZZ;
                    if (interfaceC2186971Abk != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("updateEffectListIfNeed ");
                        sb.append(C2317381Fgb.LIZIZ);
                        sb.append("}_default_dress");
                        interfaceC2186971Abk.LIZ(exceptionResult, StringBuilderCache.release(sb));
                    }
                }

                @Override // com.ss.android.ugc.effectmanager.effect.listener.ICheckChannelListener
                public final void checkChannelSuccess(boolean z2) {
                    if (z2) {
                        EffectManager effectManager2 = C2317381Fgb.LJI;
                        if (effectManager2 != null) {
                            boolean z3 = C2317381Fgb.LIZ;
                            effectManager2.fetchEffectList(C2317381Fgb.LIZIZ, false, r2);
                            return;
                        }
                        return;
                    }
                    EffectManager effectManager3 = C2317381Fgb.LJI;
                    if (effectManager3 == null) {
                        return;
                    }
                    boolean z4 = C2317381Fgb.LIZ;
                    String str = C2317381Fgb.LIZIZ;
                    final IFetchEffectChannelListener iFetchEffectChannelListener2 = r2;
                    effectManager3.fetchEffectListFromCache(str, new IFetchEffectChannelListener() { // from class: X.1AcQ
                        @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                        public final void onSuccess(EffectChannelResponse effectChannelResponse) {
                            IFetchEffectChannelListener iFetchEffectChannelListener3 = iFetchEffectChannelListener2;
                            if (iFetchEffectChannelListener3 != null) {
                                iFetchEffectChannelListener3.onSuccess(effectChannelResponse);
                            }
                        }

                        @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener
                        public final void onFail(ExceptionResult exceptionResult) {
                            EffectManager effectManager4 = C2317381Fgb.LJI;
                            if (effectManager4 != null) {
                                boolean z5 = C2317381Fgb.LIZ;
                                effectManager4.fetchEffectList(C2317381Fgb.LIZIZ, false, iFetchEffectChannelListener2);
                            }
                        }
                    });
                }
            });
        }
    }

    public static void LJII(final Object obj, final String str) {
        LJFF.put(str, obj);
        Executor executor = LJI;
        if (executor != null) {
            executor.execute(new Runnable() { // from class: X.18SA
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        C2187421AcT c2187421AcT = C2187341AcL.LIZIZ;
                        C2187341AcL.LJ.storeLong(str, System.currentTimeMillis());
                        C18S9 c18s9LIZ = C18S8.LIZ();
                        Object obj2 = obj;
                        c18s9LIZ.getClass();
                        Gson gson = C18S9.LIZ;
                        if (gson == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("gson");
                            gson = null;
                        }
                        String json = GsonProtectorUtils.toJson(gson, obj2);
                        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
                        String str2 = str;
                        C2187421AcT c2187421AcT2 = C2187341AcL.LIZIZ;
                        if (c2187421AcT2 != null) {
                            c2187421AcT2.save(str2, json);
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.ie.log1.mo.ca.RequestCacheManager$saveDataCache$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [X.1AcT] */
    public static void LIZLLL(Context context, Executor ioExecutor) {
        String absolutePath;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(ioExecutor, "ioExecutor");
        if (!LJII.get()) {
            LIZLLL = context.getApplicationContext();
            LJI = ioExecutor;
            StringBuilder sb = StringBuilderCache.get();
            File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context);
            if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir != null) {
                absolutePath = fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir.getAbsolutePath();
            } else {
                absolutePath = null;
            }
            sb.append(absolutePath);
            sb.append("/clonex/_cache");
            LIZJ = StringBuilderCache.release(sb);
            final String str = LIZJ;
            LIZIZ = new C2315241Fd9(str) { // from class: X.1AcT
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(str, 0, 838860800L, null, false, false, false, false, 502);
                    Intrinsics.checkNotNullParameter(str, "cacheDir");
                }
            };
        }
    }

    public static void LIZIZ(final String panel, final String category, final IFetchCategoryEffectListener iFetchCategoryEffectListener) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(category, "category");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(panel);
        sb.append('_');
        sb.append(category);
        sb.append('_');
        sb.append("0");
        String strRelease = StringBuilderCache.release(sb);
        if (LIZ(strRelease)) {
            Context context = LIZLLL;
            if (context != null) {
                LJ(context, panel, category, 0, 0, 0, "0", iFetchCategoryEffectListener);
                return;
            }
            return;
        }
        Object obj = LJFF.get(strRelease);
        if (obj != null) {
            iFetchCategoryEffectListener.onSuccess(obj);
            if (Unit.INSTANCE != null) {
                return;
            }
        }
        C18SC c18sc = new C18SC(strRelease, CategoryPageModel.class, new C11IQ<CategoryPageModel>() { // from class: X.1AcO
            public final /* synthetic */ int LIZLLL = 0;
            public final /* synthetic */ int LJ = 0;
            public final /* synthetic */ int LJFF = 0;
            public final /* synthetic */ String LJI = "0";

            @Override // X.C11IQ
            public final void onSuccess(CategoryPageModel response) {
                Intrinsics.checkNotNullParameter(response, "response");
                IFetchCategoryEffectListener iFetchCategoryEffectListener2 = iFetchCategoryEffectListener;
                if (iFetchCategoryEffectListener2 != null) {
                    iFetchCategoryEffectListener2.onSuccess(response);
                }
            }

            @Override // X.C11IQ
            public final void onFail(Exception exc) {
                Context context2 = C2187341AcL.LIZLLL;
                if (context2 != null) {
                    C2187341AcL.LJ(context2, panel, category, this.LIZLLL, this.LJ, this.LJFF, this.LJI, iFetchCategoryEffectListener);
                }
            }
        });
        Executor executor = LJI;
        if (executor != null) {
            executor.execute(c18sc);
        }
        Context context2 = LIZLLL;
        if (context2 == null) {
            return;
        }
        LJ(context2, panel, category, 0, 0, 0, "0", null);
    }

    public static Single LIZJ(String selfUId, String otherUidList, String otherSecUidList) {
        boolean z;
        Intrinsics.checkNotNullParameter(selfUId, "selfUId");
        Intrinsics.checkNotNullParameter(otherUidList, "otherUidList");
        Intrinsics.checkNotNullParameter(otherSecUidList, "otherSecUidList");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("user_config_dress_");
        sb.append(selfUId);
        final String strRelease = StringBuilderCache.release(sb);
        if (StringsKt__StringsKt.isBlank(otherUidList) && StringsKt__StringsKt.isBlank(otherSecUidList)) {
            z = true;
        } else {
            z = false;
        }
        if (!LIZ(strRelease) && z && selfUId.length() > 0) {
            ProfileNaviUserConfigAcquirerRequest.Api api = ProfileNaviUserConfigAcquirerRequest.LIZ;
            Single singleDoOnSuccess = C2187401AcR.LIZ(otherUidList, otherSecUidList).doOnSuccess(new AConsumerS131S0100000_44((Function1) new ALambdaS95S1000000_44(strRelease, 0), 6));
            Intrinsics.checkNotNullExpressionValue(singleDoOnSuccess, "doOnSuccess(...)");
            singleDoOnSuccess.subscribeOn(Schedulers.io()).subscribe(new AConsumerS131S0100000_44((Function1) AFLambdaS405S0000000_46.get$arr$(13), 6), new AConsumerS131S0100000_44((Function1) AFLambdaS383S0000000_25.get$arr$(206), 6));
            Object obj = LJFF.get(strRelease);
            if ((obj instanceof ProfileNaviUserConfigAcquirerResponse) && obj != null) {
                Single singleJust = Single.just(obj);
                Intrinsics.checkNotNullExpressionValue(singleJust, "just(...)");
                return singleJust;
            }
            C2187421AcT c2187421AcT = LIZIZ;
            if (c2187421AcT != null && c2187421AcT.has(strRelease)) {
                Single singleCreate = Single.create(new SingleOnSubscribe() { // from class: X.18oe
                    @Override // io.reactivex.SingleOnSubscribe
                    public final void subscribe(final SingleEmitter<ProfileNaviUserConfigAcquirerResponse> it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        C18SC c18sc = new C18SC(strRelease, ProfileNaviUserConfigAcquirerResponse.class, new C11IQ<ProfileNaviUserConfigAcquirerResponse>() { // from class: X.18od
                            @Override // X.C11IQ
                            public final void onFail(Exception exc) {
                                it.onError(new Exception(exc));
                            }

                            @Override // X.C11IQ
                            public final void onSuccess(ProfileNaviUserConfigAcquirerResponse response) {
                                Intrinsics.checkNotNullParameter(response, "response");
                                C2187421AcT c2187421AcT2 = C2187341AcL.LIZIZ;
                                it.onSuccess(response);
                            }
                        });
                        C2187421AcT c2187421AcT2 = C2187341AcL.LIZIZ;
                        Executor executor = C2187341AcL.LJI;
                        if (executor != null) {
                            executor.execute(c18sc);
                        }
                    }
                });
                Intrinsics.checkNotNullExpressionValue(singleCreate, "create(...)");
                return singleCreate;
            }
        }
        ProfileNaviUserConfigAcquirerRequest.Api api2 = ProfileNaviUserConfigAcquirerRequest.LIZ;
        Single singleDoOnSuccess2 = C2187401AcR.LIZ(otherUidList, otherSecUidList).doOnSuccess(new AConsumerS131S0100000_44((Function1) new ALambdaS95S1000000_44(strRelease, 0), 6));
        Intrinsics.checkNotNullExpressionValue(singleDoOnSuccess2, "doOnSuccess(...)");
        return singleDoOnSuccess2;
    }

    public static void LJ(Context context, final String str, final String str2, int i, int i2, int i3, String str3, final IFetchCategoryEffectListener iFetchCategoryEffectListener) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('_');
        sb.append(str2);
        sb.append('_');
        sb.append(str3);
        final String strRelease = StringBuilderCache.release(sb);
        boolean z = C2317381Fgb.LIZ;
        C2317381Fgb.LIZJ(context).fetchCategoryEffect(str, str2, i, i2, i3, str3, new IFetchCategoryEffectListener() { // from class: X.1AcN
            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(CategoryPageModel categoryPageModel) {
                IFetchCategoryEffectListener iFetchCategoryEffectListener2 = iFetchCategoryEffectListener;
                if (iFetchCategoryEffectListener2 != null) {
                    iFetchCategoryEffectListener2.onSuccess(categoryPageModel);
                }
                if (categoryPageModel != null) {
                    C2187341AcL.LJII(categoryPageModel, strRelease);
                }
            }

            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchCategoryEffectListener
            public final void onFail(ExceptionResult exceptionResult) {
                IFetchCategoryEffectListener iFetchCategoryEffectListener2 = iFetchCategoryEffectListener;
                if (iFetchCategoryEffectListener2 != null) {
                    iFetchCategoryEffectListener2.onFail(exceptionResult);
                }
                boolean z2 = C2317381Fgb.LIZ;
                InterfaceC2186971Abk interfaceC2186971Abk = C2317381Fgb.LJIIIIZZ;
                if (interfaceC2186971Abk != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("CategoryEffect_");
                    sb2.append(str);
                    sb2.append('_');
                    sb2.append(str2);
                    interfaceC2186971Abk.LIZ(exceptionResult, StringBuilderCache.release(sb2));
                }
            }
        });
    }
}
