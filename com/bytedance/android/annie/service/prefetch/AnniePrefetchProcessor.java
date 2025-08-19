package com.bytedance.android.annie.service.prefetch;

import X.C1484260ocP;
import X.C712902jc;
import X.InterfaceC707002if;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.Annie;
import com.bytedance.android.annie.service.setting.AnnieConfigSettingKeys;
import com.bytedance.android.anniex.assemble.AnnieX;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.tools.prefetch.IConfigProvider;
import com.bytedance.ies.tools.prefetch.INetworkExecutor;
import com.bytedance.ies.tools.prefetch.ies.IESPrefetchProcessor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.Observable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.functions.Predicate;
import io.reactivex.schedulers.Schedulers;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes.dex */
public final class AnniePrefetchProcessor {
    public Map<String, IESPrefetchProcessor> LIZ = MapsKt__MapsKt.emptyMap();
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((AnniePrefetchProcessor$providers$2) new Function0<Set<? extends InterfaceC707002if>>() { // from class: com.bytedance.android.annie.service.prefetch.AnniePrefetchProcessor$providers$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Set<? extends InterfaceC707002if> invoke() {
            return SetsKt__SetsKt.setOf((Object[]) new InterfaceC707002if[]{new InterfaceC707002if() { // from class: X.02iZ
                @Override // X.InterfaceC707002if
                public final Observable<C705902iU> getConfig() {
                    Observable<C705902iU> observableFilter = Observable.fromIterable(((InterfaceC712802jb) Annie.LJIIIZ(InterfaceC712802jb.class, "host")).LJIIL()).flatMap(new Function() { // from class: X.02ie
                        @Override // io.reactivex.functions.Function
                        public final Object apply(Object obj) {
                            InterfaceC705002iL loader = (InterfaceC705002iL) obj;
                            Intrinsics.checkNotNullParameter(loader, "loader");
                            return Observable.fromIterable(((InterfaceC1537190pzm) Annie.LJIIIZ(InterfaceC1537190pzm.class, "host")).LJIIZILJ()).map(new Function(this.a, loader) { // from class: X.02id
                                public final /* synthetic */ InterfaceC705002iL a;

                                {
                                    this.a = loader;
                                }

                                @Override // io.reactivex.functions.Function
                                public final Object apply(Object obj2) {
                                    String node = (String) obj2;
                                    Intrinsics.checkNotNullParameter(node, "node");
                                    InterfaceC705002iL loader2 = this.a;
                                    Intrinsics.checkNotNullExpressionValue(loader2, "loader");
                                    return new C706702ic(loader2, node);
                                }
                            });
                        }
                    }).subscribeOn(Schedulers.io()).map(new Function() { // from class: X.02iY
                        @Override // io.reactivex.functions.Function
                        public final Object apply(Object obj) {
                            C706702ic channelLoader = (C706702ic) obj;
                            Intrinsics.checkNotNullParameter(channelLoader, "channelLoader");
                            InterfaceC705002iL interfaceC705002iL = channelLoader.LIZ;
                            String str = channelLoader.LIZIZ;
                            getClass();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("prefetch.");
                            sb.append(str);
                            sb.append(".json");
                            InputStream inputStreamLIZ = interfaceC705002iL.LIZ(StringBuilderCache.release(sb), str);
                            if (inputStreamLIZ != null) {
                                Reader inputStreamReader = new InputStreamReader(inputStreamLIZ, Charsets.UTF_8);
                                if (!(inputStreamReader instanceof BufferedReader)) {
                                    inputStreamReader = new BufferedReader(inputStreamReader, 8192);
                                }
                                Throwable th = null;
                                try {
                                    String text = TextStreamsKt.readText(inputStreamReader);
                                    CloseableKt.closeFinally(inputStreamReader, null);
                                    if (text != null) {
                                        return new C705902iU(str, text);
                                    }
                                } finally {
                                }
                            }
                            return C705902iU.LIZJ;
                        }
                    }).onErrorReturn(new Function() { // from class: X.02ia
                        @Override // io.reactivex.functions.Function
                        public final Object apply(Object it) {
                            Intrinsics.checkNotNullParameter(it, "it");
                            return C705902iU.LIZJ;
                        }
                    }).filter(new Predicate() { // from class: X.02ib
                        @Override // io.reactivex.functions.Predicate
                        public final boolean test(Object it) {
                            Intrinsics.checkNotNullParameter(it, "it");
                            if (it != C705902iU.LIZJ) {
                                return true;
                            }
                            return false;
                        }
                    });
                    Intrinsics.checkNotNullExpressionValue(observableFilter, "get() {\n            val …onfig.INVALID }\n        }");
                    return observableFilter;
                }
            }, new InterfaceC707002if() { // from class: X.02ig
                @Override // X.InterfaceC707002if
                public final Observable<C705902iU> getConfig() {
                    Observable<C705902iU> map;
                    File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(C1482800oa3.LIZ());
                    if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir == null || !C1482800oa3.LIZIZ().LIZ.LIZ || (map = Observable.just(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir).subscribeOn(Schedulers.io()).map(new Function() { // from class: X.02MJ
                        @Override // io.reactivex.functions.Function
                        public final Object apply(Object obj) {
                            File it = (File) obj;
                            Intrinsics.checkNotNullParameter(it, "it");
                            return new File(it, "test.prefetch.json");
                        }
                    }).filter(new Predicate() { // from class: X.02Xq
                        @Override // io.reactivex.functions.Predicate
                        public final boolean test(Object obj) {
                            File it = (File) obj;
                            Intrinsics.checkNotNullParameter(it, "it");
                            return it.exists();
                        }
                    }).map(new Function() { // from class: X.02iT
                        @Override // io.reactivex.functions.Function
                        public final Object apply(Object obj) {
                            File file = (File) obj;
                            Intrinsics.checkNotNullParameter(file, "file");
                            Reader inputStreamReader = new InputStreamReader(new FileInputStream(file), Charsets.UTF_8);
                            if (!(inputStreamReader instanceof BufferedReader)) {
                                inputStreamReader = new BufferedReader(inputStreamReader, 8192);
                            }
                            Throwable th = null;
                            try {
                                String text = TextStreamsKt.readText(inputStreamReader);
                                CloseableKt.closeFinally(inputStreamReader, null);
                                return new C705902iU(null, text);
                            } finally {
                            }
                        }
                    })) == null) {
                        Observable<C705902iU> observableEmpty = Observable.empty();
                        Intrinsics.checkNotNullExpressionValue(observableEmpty, "empty()");
                        return observableEmpty;
                    }
                    return map;
                }
            }});
        }
    });
    public C712902jc LIZJ;

    public final IESPrefetchProcessor LIZLLL(String str) {
        if (str == null) {
            return null;
        }
        IESPrefetchProcessor iESPrefetchProcessor = this.LIZ.get(LIZ(str));
        if (iESPrefetchProcessor == null) {
            return this.LIZ.get(null);
        }
        return iESPrefetchProcessor;
    }

    public final String LIZ(final String url) {
        Object objCreateFailure;
        final String string;
        boolean z;
        Object objCreateFailure2;
        Intrinsics.checkNotNullParameter(url, "url");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getChannelFrom(url=");
        sb.append(url);
        sb.append(')');
        C1484260ocP.LIZLLL("AnniePrefetchProcessor", StringBuilderCache.release(sb), false);
        Boolean boolLIZ = AnnieConfigSettingKeys.ANNIE_TRY_FIX_PREFETCH_OUT_OF_INDEX.LIZ();
        Intrinsics.checkNotNullExpressionValue(boolLIZ, "ANNIE_TRY_FIX_PREFETCH_OUT_OF_INDEX.value");
        Object obj = null;
        if (boolLIZ.booleanValue()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("getChannelFromFixed(url=");
            sb2.append(url);
            sb2.append(')');
            C1484260ocP.LIZLLL("AnniePrefetchProcessor", StringBuilderCache.release(sb2), false);
            Uri uri = Uri.parse(url);
            if (uri.isHierarchical()) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(uri.getHost());
                sb3.append(uri.getPath());
                string = StringBuilderCache.release(sb3);
            } else {
                string = toString();
            }
            if (string.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("getChannelFromFixed, invalid url=");
                sb4.append(url);
                C1484260ocP.LIZIZ("AnniePrefetchProcessor", StringBuilderCache.release(sb4), false);
                return null;
            }
            try {
                ArrayList arrayList = new ArrayList();
                List<String> listLIZ = AnnieConfigSettingKeys.LIVE_OFFLINE_PATTERNS.LIZ();
                Intrinsics.checkNotNullExpressionValue(listLIZ, "LIVE_OFFLINE_PATTERNS.value");
                Iterator<T> it = listLIZ.iterator();
                while (it.hasNext()) {
                    Pattern patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile((String) it.next());
                    Intrinsics.checkNotNullExpressionValue(patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile, "compile(it)");
                    arrayList.add(patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile);
                }
                Matcher matcher = (Matcher) SequencesKt___SequencesKt.firstOrNull(SequencesKt___SequencesKt.filter(SequencesKt___SequencesKt.map(CollectionsKt___CollectionsKt.asSequence(arrayList), new Function1<Pattern, Matcher>() { // from class: com.bytedance.android.annie.service.prefetch.AnniePrefetchProcessor$getChannelFromFixed$1$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Matcher invoke(Pattern pattern) {
                        Pattern it2 = pattern;
                        Intrinsics.checkNotNullParameter(it2, "it");
                        return it2.matcher(string);
                    }
                }), (AnniePrefetchProcessor$getChannelFromFixed$1$3) new Function1<Matcher, Boolean>() { // from class: com.bytedance.android.annie.service.prefetch.AnniePrefetchProcessor$getChannelFromFixed$1$3
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Boolean invoke(Matcher matcher2) {
                        return Boolean.valueOf(matcher2.find());
                    }
                }));
                if (matcher != null) {
                    objCreateFailure2 = StringsKt__StringsKt.substringBefore$default(LIZIZ(string, matcher), '/', (String) null, 2, (Object) null);
                } else {
                    objCreateFailure2 = null;
                }
                Result.m1866constructorimpl(objCreateFailure2);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.ann.se.pre3.ann42", "gcha2ffix2", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure2 = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure2);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure2);
            if (thM1869exceptionOrNullimpl != null) {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("getChannelFromFixed Failure, exception=");
                sb5.append(thM1869exceptionOrNullimpl.getMessage());
                C1484260ocP.LIZIZ("AnniePrefetchProcessor", StringBuilderCache.release(sb5), false);
            }
            if (!Result.m1872isFailureimpl(objCreateFailure2)) {
                obj = objCreateFailure2;
            }
            return (String) obj;
        }
        try {
            ArrayList arrayList2 = new ArrayList();
            List<String> listLIZ2 = AnnieConfigSettingKeys.LIVE_OFFLINE_PATTERNS.LIZ();
            Intrinsics.checkNotNullExpressionValue(listLIZ2, "LIVE_OFFLINE_PATTERNS.value");
            Iterator<T> it2 = listLIZ2.iterator();
            while (it2.hasNext()) {
                Pattern patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile((String) it2.next());
                Intrinsics.checkNotNullExpressionValue(patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile2, "compile(it)");
                arrayList2.add(patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile2);
            }
            Matcher matcher2 = (Matcher) SequencesKt___SequencesKt.firstOrNull(SequencesKt___SequencesKt.filter(SequencesKt___SequencesKt.map(CollectionsKt___CollectionsKt.asSequence(arrayList2), new Function1<Pattern, Matcher>() { // from class: com.bytedance.android.annie.service.prefetch.AnniePrefetchProcessor$getChannelFrom$1$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Matcher invoke(Pattern pattern) {
                    Pattern it3 = pattern;
                    Intrinsics.checkNotNullParameter(it3, "it");
                    return it3.matcher(url);
                }
            }), (AnniePrefetchProcessor$getChannelFrom$1$3) new Function1<Matcher, Boolean>() { // from class: com.bytedance.android.annie.service.prefetch.AnniePrefetchProcessor$getChannelFrom$1$3
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Boolean invoke(Matcher matcher3) {
                    return Boolean.valueOf(matcher3.find());
                }
            }));
            if (matcher2 != null) {
                objCreateFailure = StringsKt__StringsKt.substringBefore$default(LIZIZ(url, matcher2), '/', (String) null, 2, (Object) null);
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.ann.se.pre3.ann42", "gcha2f", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th2);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl2 = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl2 != null) {
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("getChannelFrom Failure, exception=");
            sb6.append(thM1869exceptionOrNullimpl2.getMessage());
            C1484260ocP.LIZIZ("AnniePrefetchProcessor", StringBuilderCache.release(sb6), false);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (String) obj;
    }

    public static final IESPrefetchProcessor LIZJ(AnniePrefetchProcessor anniePrefetchProcessor, final List<String> list) {
        C712902jc c712902jc = anniePrefetchProcessor.LIZJ;
        if (c712902jc == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
            c712902jc = null;
        }
        c712902jc.getClass();
        IESPrefetchProcessor.EnvConfigurator envConfigurator = new IESPrefetchProcessor.EnvConfigurator("live");
        AnnieX.LJII();
        envConfigurator.setDebug(false);
        envConfigurator.setWorkerExecutor((Executor) new Executor() { // from class: X.022g
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                Observable.just(runnable).subscribeOn(Schedulers.io()).subscribe(new Consumer() { // from class: X.01c3
                    @Override // io.reactivex.functions.Consumer
                    public final void accept(Object obj) {
                        ((Runnable) obj).run();
                    }
                }, new Consumer() { // from class: X.022h
                    @Override // io.reactivex.functions.Consumer
                    public final /* bridge */ /* synthetic */ void accept(Object obj) {
                    }
                });
            }
        });
        envConfigurator.setConfigProvider(new IConfigProvider() { // from class: X.02jQ
            @Override // com.bytedance.ies.tools.prefetch.IConfigProvider
            public final List<String> getConfigString() {
                return list;
            }
        });
        envConfigurator.setNetworkExecutor((INetworkExecutor) new PrefetchNetworkExecutorImpl());
        return envConfigurator.apply();
    }

    public static String LIZIZ(String str, Matcher matcher) {
        int iCoerceAtLeast;
        String strSubstring;
        int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) str, "?", 0, false, 6, (Object) null);
        int iIndexOf$default2 = StringsKt__StringsKt.indexOf$default((CharSequence) str, "#", 0, false, 6, (Object) null);
        Integer numValueOf = Integer.valueOf(RangesKt___RangesKt.coerceAtMost(iIndexOf$default, iIndexOf$default2));
        if (numValueOf.intValue() >= 0) {
            iCoerceAtLeast = numValueOf.intValue();
        } else {
            iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(iIndexOf$default, iIndexOf$default2);
        }
        if (iCoerceAtLeast != -1) {
            strSubstring = str.substring(matcher.end(), iCoerceAtLeast);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        } else {
            strSubstring = str.substring(matcher.end());
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        }
        return StringsKt__StringsKt.trim(strSubstring, '/');
    }
}
