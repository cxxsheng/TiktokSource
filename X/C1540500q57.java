package X;

import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.livesdk.gecko.ILiveGeckoClient;
import com.bytedance.geckox.GeckoClient;
import com.bytedance.geckox.listener.GeckoUpdateListener;
import com.bytedance.geckox.model.UpdatePackage;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Emitter;
import io.reactivex.ObservableEmitter;
import java.io.File;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0q57, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1540500q57 {
    public static final Set<ILiveGeckoClient.Cache> LIZ = new LinkedHashSet();
    public static final Map<String, Set<WeakReference<ObservableEmitter<ILiveGeckoClient.DownloadEntry>>>> LIZIZ = new LinkedHashMap();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1, types: [X.0q56, com.bytedance.geckox.listener.GeckoUpdateListener] */
    /* JADX WARN: Type inference failed for: r11v1, types: [X.0q51] */
    public static void LIZ(GeckoClient client, String groupType, final ILiveGeckoClient.Cache cacheKey, Map customParam, Map targetChannels, final ObservableEmitter emitter, final ILiveGeckoClient.GeckoArgs args, final Function1 channelDir) {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(groupType, "groupType");
        Intrinsics.checkNotNullParameter(cacheKey, "cacheKey");
        Intrinsics.checkNotNullParameter(customParam, "customParam");
        Intrinsics.checkNotNullParameter(targetChannels, "targetChannels");
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(channelDir, "channelDir");
        InterfaceC1540510q58 interfaceC1540510q58 = (InterfaceC1540510q58) C1713006gX.LIZLLL().LIZIZ().LIZ(InterfaceC1540510q58.class);
        ?? r10 = new GeckoUpdateListener() { // from class: X.0q56
            public final void LJIIIZ(boolean z) {
                C1540500q57.LIZ.add(cacheKey);
                StringBuilder sb = StringBuilderCache.get();
                sb.append('[');
                sb.append(emitter.hashCode());
                sb.append("] update resource success[");
                sb.append(args.getChannel());
                sb.append("], cache: ");
                sb.append(z);
                sb.append(" version: ");
                sb.append(args.getVersion());
                ALogger.i("AAM.Source.GeckoHelper", StringBuilderCache.release(sb));
                Function1<String, String> function1 = channelDir;
                String channel = args.getChannel();
                if (channel == null) {
                    channel = "";
                }
                String strInvoke = function1.invoke(channel);
                if (strInvoke == null) {
                    if (!emitter.isDisposed()) {
                        ObservableEmitter<ILiveGeckoClient.DownloadEntry> observableEmitter = emitter;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("download channel success but not found: ");
                        sb2.append(args.getChannel());
                        observableEmitter.onError(new Throwable(StringBuilderCache.release(sb2)));
                    }
                } else {
                    File file = new File(strInvoke);
                    if (file.exists()) {
                        ObservableEmitter<ILiveGeckoClient.DownloadEntry> observableEmitter2 = emitter;
                        String absolutePath = file.getAbsolutePath();
                        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                        observableEmitter2.onNext(new ILiveGeckoClient.DownloadResultEntry(z, absolutePath));
                    } else if (!emitter.isDisposed()) {
                        ObservableEmitter<ILiveGeckoClient.DownloadEntry> observableEmitter3 = emitter;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("download channel success but not exist: ");
                        sb3.append(args.getChannel());
                        observableEmitter3.onError(new Throwable(StringBuilderCache.release(sb3)));
                    }
                }
                emitter.onComplete();
            }

            @Override // com.bytedance.geckox.listener.GeckoUpdateListener
            public final void onUpdateSuccess(String str, long j) {
                super.onUpdateSuccess(str, j);
                LJIIIZ(false);
            }

            @Override // com.bytedance.geckox.listener.GeckoUpdateListener
            public final void onCheckServerVersionFail(Map<String, List<Pair<String, Long>>> map, Throwable th) {
                super.onCheckServerVersionFail(map, th);
                StringBuilder sb = StringBuilderCache.get();
                sb.append('[');
                sb.append(emitter.hashCode());
                sb.append("] check version error");
                sb.append(args.getVersion());
                sb.append(": ");
                sb.append(th);
                ALogger.e("AAM.Source.GeckoHelper", StringBuilderCache.release(sb));
                if (!emitter.isDisposed()) {
                    ObservableEmitter<ILiveGeckoClient.DownloadEntry> observableEmitter = emitter;
                    if (th == null) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("update ");
                        sb2.append(args.getChannel());
                        sb2.append(" failed");
                        th = new Throwable(StringBuilderCache.release(sb2));
                    }
                    observableEmitter.onError(th);
                }
                emitter.onComplete();
            }

            @Override // com.bytedance.geckox.listener.GeckoUpdateListener
            public final void onCheckServerVersionSuccess(Map<String, List<Pair<String, Long>>> map, Map<String, List<UpdatePackage>> map2) {
                super.onCheckServerVersionSuccess(map, map2);
                if (map2 != null) {
                    for (Map.Entry<String, List<UpdatePackage>> entry : map2.entrySet()) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(entry.getKey());
                        sb.append(' ');
                        sb.append(CollectionsKt___CollectionsKt.joinToString$default(entry.getValue(), "|", null, null, 0, null, null, 62, null));
                        ALogger.i("AAM.Source.GeckoHelper", StringBuilderCache.release(sb));
                    }
                }
                if (map2 == null || map2.isEmpty()) {
                    LJIIIZ(true);
                }
            }

            @Override // com.bytedance.geckox.listener.GeckoUpdateListener
            public final void onUpdateFailed(String str, Throwable th) {
                super.onUpdateFailed(str, th);
                StringBuilder sb = StringBuilderCache.get();
                sb.append('[');
                sb.append(emitter.hashCode());
                sb.append("] update resource error[");
                sb.append(str);
                sb.append("] ");
                sb.append(args.getVersion());
                sb.append(": ");
                sb.append(th);
                ALogger.e("AAM.Source.GeckoHelper", StringBuilderCache.release(sb));
                if (!emitter.isDisposed()) {
                    ObservableEmitter<ILiveGeckoClient.DownloadEntry> observableEmitter = emitter;
                    if (th == null) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("update ");
                        sb2.append(args.getChannel());
                        sb2.append(" failed");
                        th = new Throwable(StringBuilderCache.release(sb2));
                    }
                    observableEmitter.onError(th);
                }
                emitter.onComplete();
            }
        };
        if (TextUtils.isEmpty(args.getChannel())) {
            if (!emitter.isDisposed()) {
                emitter.onError(new Throwable("channel is null"));
            }
            emitter.onComplete();
            return;
        }
        if (interfaceC1540510q58 != 0 && !LiveFlavorUtils.isDylite) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(cacheKey.getAccessKey());
            sb.append(cacheKey.getChannel());
            final String strRelease = StringBuilderCache.release(sb);
            Map<String, Set<WeakReference<ObservableEmitter<ILiveGeckoClient.DownloadEntry>>>> map = LIZIZ;
            Set<WeakReference<ObservableEmitter<ILiveGeckoClient.DownloadEntry>>> linkedHashSet = (Set) ((LinkedHashMap) map).get(strRelease);
            if (linkedHashSet == null) {
                linkedHashSet = new LinkedHashSet<>();
            }
            linkedHashSet.add(new WeakReference<>(emitter));
            map.put(strRelease, linkedHashSet);
            interfaceC1540510q58.LIZ(client, groupType, customParam, targetChannels, r10, new InterfaceC1540520q59() { // from class: X.0q51
                @Override // X.InterfaceC1540520q59
                public final void LIZ(UpdatePackage updatePackage, long j, long j2) {
                    if (j != 0) {
                        Set set = (Set) ((LinkedHashMap) C1540500q57.LIZIZ).get(strRelease);
                        if (set != null) {
                            Iterator it = set.iterator();
                            while (it.hasNext()) {
                                Emitter emitter2 = (Emitter) ((Reference) it.next()).get();
                                if (emitter2 != null) {
                                    emitter2.onNext(new ILiveGeckoClient.DownloadProgressEntry((100 * j2) / j));
                                }
                            }
                        }
                    }
                }
            });
            return;
        }
        client.checkUpdateMulti(groupType, customParam, targetChannels, r10);
    }
}
