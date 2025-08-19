package X;

import android.text.TextUtils;
import android.util.Log;
import com.dragon.reader.lib.ReaderClient;
import com.dragon.reader.lib.model.ChapterChangedArgs;
import com.dragon.reader.lib.pager.AbsFrameController;
import com.dragon.reader.lib.parserlevel.model.page.EmptyPage;
import com.dragon.reader.lib.support.framechange.ChapterChange;
import com.dragon.reader.lib.support.framechange.IChapterChange;
import com.dragon.reader.lib.support.handler.IChangeChapterHandler;
import com.dragon.reader.lib.util.ReaderLog;
import com.ss.android.ugc.aweme.bullet.novel.SearchNovelHelper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Bhf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2216121Bhf implements IChangeChapterHandler {
    public final SearchNovelHelper LIZ;
    public ReaderClient LIZIZ;

    public C2216121Bhf(SearchNovelHelper novelHelper) {
        Intrinsics.checkNotNullParameter(novelHelper, "novelHelper");
        this.LIZ = novelHelper;
    }

    @Override // com.dragon.reader.lib.support.handler.IChangeChapterHandler
    public final void onHandleChapterChange(ChapterChangedArgs args) {
        AbsFrameController frameController;
        Intrinsics.checkNotNullParameter(args, "args");
        if (args.getChapterItem() == null) {
            ReaderLog.error("NormalChangeChapterHandler", "章节切换时，index data = null，error = %s", Log.getStackTraceString(new NullPointerException()));
            return;
        }
        String chapterId = args.getChapterItem().getChapterId();
        int pageIndex = args.getPageIndex();
        if (TextUtils.isEmpty(chapterId)) {
            return;
        }
        IChapterChange source = args.getSource();
        Intrinsics.checkNotNullExpressionValue(source, "getSource(...)");
        ChapterChange chapterChange = new ChapterChange(source, false, 2, null);
        EmptyPage emptyPage = new EmptyPage(chapterId, pageIndex);
        emptyPage.setTag("reader_lib_source", args.getSource());
        this.LIZ.LJIIL = "chapter_not_init";
        ReaderClient readerClient = this.LIZIZ;
        if (readerClient != null && (frameController = readerClient.getFrameController()) != null) {
            frameController.setCurrentData(emptyPage, chapterChange);
        }
    }
}
