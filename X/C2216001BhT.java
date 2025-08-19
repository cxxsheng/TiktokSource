package X;

import com.dragon.reader.lib.ReaderClient;
import com.dragon.reader.lib.parserlevel.ChapterParserProxy;
import java.util.HashMap;

/* renamed from: X.1BhT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2216001BhT {
    public final synchronized ChapterParserProxy LIZ(ReaderClient readerClient) {
        if (!readerClient.l && !readerClient.f8156m) {
            HashMap<ReaderClient, ChapterParserProxy> map = ChapterParserProxy.LJ;
            ChapterParserProxy chapterParserProxy = map.get(readerClient);
            if (chapterParserProxy == null) {
                chapterParserProxy = new ChapterParserProxy(readerClient);
                map.put(readerClient, chapterParserProxy);
            }
            return chapterParserProxy;
        }
        return null;
    }
}
