package X;

import android.util.LruCache;
import com.bytedance.memoryx.StringBuilderCache;
import com.dragon.reader.lib.ReaderClient;
import com.dragon.reader.lib.dispatcher.IReceiver;
import com.dragon.reader.lib.interfaces.IClient;
import com.dragon.reader.lib.interfaces.IReaderConfig;
import com.dragon.reader.lib.model.ChapterCacheRemovedArgs;
import com.dragon.reader.lib.model.ClearArgs;
import com.dragon.reader.lib.parserlevel.model.RawData;
import com.dragon.reader.lib.util.ReaderLog;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Bh8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2215791Bh8 implements IClient {
    public C2215761Bh5 a;

    @Override // com.dragon.reader.lib.interfaces.IObjectDestroy
    public final void onDestroy() {
        C2215761Bh5 c2215761Bh5 = this.a;
        if (c2215761Bh5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rawDataCache");
        }
        c2215761Bh5.evictAll();
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.1Bh5] */
    @Override // com.dragon.reader.lib.interfaces.IClient
    public final void onClientAttach(ReaderClient readerClient) {
        IReaderConfig readerConfig = readerClient.getReaderConfig();
        Intrinsics.checkExpressionValueIsNotNull(readerConfig, "readerClient.readerConfig");
        final int memoryCacheMaxCount = readerConfig.getMemoryCacheMaxCount();
        this.a = new LruCache<String, List<? extends RawData>>(memoryCacheMaxCount) { // from class: X.1Bh5
            @Override // android.util.LruCache
            public final void entryRemoved(boolean z, String str, List<? extends RawData> list, List<? extends RawData> list2) {
                ReaderLog.i("DragonCacheManager#移除章节缓存: %s", str);
            }
        };
        readerClient.getRawDataObservable().register(new IReceiver<ChapterCacheRemovedArgs>() { // from class: X.1Bh9
            @Override // com.dragon.reader.lib.dispatcher.IReceiver
            public final void onReceive(ChapterCacheRemovedArgs chapterCacheRemovedArgs) {
                ChapterCacheRemovedArgs chapterCacheRemovedArgs2 = chapterCacheRemovedArgs;
                ReaderLog.i("DragonCacheManager#章节被清理，回收缓存, chapterId = %s", chapterCacheRemovedArgs2.chapterId);
                C2215761Bh5 c2215761Bh5 = this.a.a;
                if (c2215761Bh5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rawDataCache");
                }
                c2215761Bh5.remove(chapterCacheRemovedArgs2.chapterId);
            }
        });
        readerClient.getRawDataObservable().register(new IReceiver<C2216551BiM>() { // from class: X.1BhA
            @Override // com.dragon.reader.lib.dispatcher.IReceiver
            public final void onReceive(C2216551BiM c2216551BiM) {
                boolean z;
                C2215791Bh8 c2215791Bh8 = this.a;
                ClearArgs clearArgs = new ClearArgs();
                c2215791Bh8.getClass();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("clear chapter cache: ");
                sb.append(clearArgs);
                ReaderLog.i(StringBuilderCache.release(sb), new Object[0]);
                String[] strArr = clearArgs.LIZ;
                Intrinsics.checkExpressionValueIsNotNull(strArr, "args.excludeIds");
                if (strArr.length == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    C2215761Bh5 c2215761Bh5 = c2215791Bh8.a;
                    if (c2215761Bh5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("rawDataCache");
                    }
                    c2215761Bh5.evictAll();
                    return;
                }
                HashSet hashSet = new HashSet(clearArgs.LIZ.length);
                String[] strArr2 = clearArgs.LIZ;
                Intrinsics.checkExpressionValueIsNotNull(strArr2, "args.excludeIds");
                for (String str : strArr2) {
                    hashSet.add(str);
                }
                C2215761Bh5 c2215761Bh52 = c2215791Bh8.a;
                if (c2215761Bh52 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rawDataCache");
                }
                Map<String, List<? extends RawData>> mapSnapshot = c2215761Bh52.snapshot();
                Intrinsics.checkExpressionValueIsNotNull(mapSnapshot, "rawDataCache.snapshot()");
                Iterator<Map.Entry<String, List<? extends RawData>>> it = mapSnapshot.entrySet().iterator();
                while (it.hasNext()) {
                    String key = it.next().getKey();
                    String[] strArr3 = clearArgs.LIZ;
                    Intrinsics.checkExpressionValueIsNotNull(strArr3, "args.excludeIds");
                    if (!ArraysKt___ArraysKt.contains(strArr3, key)) {
                        C2215761Bh5 c2215761Bh53 = c2215791Bh8.a;
                        if (c2215761Bh53 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("rawDataCache");
                        }
                        c2215761Bh53.remove(key);
                    }
                }
            }
        });
    }
}
