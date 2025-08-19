package X;

import android.text.TextUtils;
import com.dragon.reader.lib.dispatcher.IReceiver;
import com.dragon.reader.lib.marking.MarkingHelper;
import com.dragon.reader.lib.model.ChapterCacheRemovedArgs;
import com.dragon.reader.lib.util.ReaderLog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.1Bhx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2216301Bhx implements IReceiver<ChapterCacheRemovedArgs> {
    public final /* synthetic */ MarkingHelper a;

    public C2216301Bhx(MarkingHelper markingHelper) {
        this.a = markingHelper;
    }

    @Override // com.dragon.reader.lib.dispatcher.IReceiver
    public final void onReceive(ChapterCacheRemovedArgs chapterCacheRemovedArgs) {
        ChapterCacheRemovedArgs chapterCacheRemovedArgs2 = chapterCacheRemovedArgs;
        if (!this.a.LJIIL() && TextUtils.equals(this.a.LJIILLIIL.LIZ, chapterCacheRemovedArgs2.chapterId)) {
            ReaderLog.info("MarkingHelper", "章节内容缓存被移除，当前的划线也需要重置: %s", this.a.LJIILLIIL.LIZ);
            post(new Runnable() { // from class: X.1Bi2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.a.LJIIZILJ();
                }
            });
        }
    }
}
