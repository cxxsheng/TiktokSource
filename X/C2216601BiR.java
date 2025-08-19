package X;

import Y.AConsumerS134S0100000_47;
import Y.AConsumerS94S0100000_6;
import android.util.LruCache;
import com.bytedance.memoryx.StringBuilderCache;
import com.dragon.reader.lib.ReaderClient;
import com.dragon.reader.lib.datalevel.model.Chapter;
import com.dragon.reader.lib.datalevel.model.ChapterInfo;
import com.dragon.reader.lib.datalevel.model.OriginalContentResult;
import com.dragon.reader.lib.model.LayoutType;
import com.dragon.reader.lib.parserlevel.ReaderCacheManager;
import com.dragon.reader.lib.parserlevel.model.page.IDragonPage;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.jvm.internal.ALambdaS48S2200000_47;

/* renamed from: X.1BiR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2216601BiR {
    public final LruCache<String, Single<OriginalContentResult>> LIZ = new LruCache<>(10);
    public final ReaderClient LIZIZ;

    public C2216601BiR(ReaderClient readerClient) {
        this.LIZIZ = readerClient;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZ(String str, LayoutType layoutType, SingleEmitter singleEmitter, boolean z) {
        Object objInvoke;
        Chapter chapter;
        List<IDragonPage> pageList;
        if (!z && (chapter = ReaderCacheManager.Companion.getInstance(this.LIZIZ).getChapter(str)) != null && (pageList = chapter.getPageList()) != null && !pageList.isEmpty()) {
            OriginalContentResult originalContentResult = new OriginalContentResult(new ChapterInfo(str, chapter.getChapterName()), "", pageList);
            if (singleEmitter != null && !singleEmitter.isDisposed()) {
                singleEmitter.onSuccess(originalContentResult);
                return;
            }
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('_');
        sb.append(layoutType);
        String strRelease = StringBuilderCache.release(sb);
        LruCache<String, Single<OriginalContentResult>> lruCache = this.LIZ;
        ALambdaS48S2200000_47 aLambdaS48S2200000_47 = new ALambdaS48S2200000_47(this, str, layoutType, strRelease, 2);
        synchronized (lruCache) {
            objInvoke = lruCache.get(strRelease);
            if (objInvoke == null) {
                objInvoke = aLambdaS48S2200000_47.invoke();
                lruCache.put(strRelease, objInvoke);
            }
        }
        ((Single) objInvoke).subscribeOn(Schedulers.io()).subscribe(new AConsumerS134S0100000_47(singleEmitter, 20), new AConsumerS94S0100000_6(singleEmitter, 412));
    }
}
