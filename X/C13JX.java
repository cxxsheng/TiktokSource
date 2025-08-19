package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.ml.llm.download.LangModelDownloadImpl;
import com.ss.android.ugc.aweme.ml.llm.download.LangResourceDownloadSpi;

/* renamed from: X.13JX, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13JX {
    public static final /* synthetic */ C13JX LIZ = new C13JX();
    public static final LangResourceDownloadSpi LIZIZ;

    static {
        LangResourceDownloadSpi langResourceDownloadSpiLJFF;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(LangResourceDownloadSpi.class, false);
        if (serviceFromMap != null) {
            langResourceDownloadSpiLJFF = (LangResourceDownloadSpi) serviceFromMap;
        } else {
            langResourceDownloadSpiLJFF = LangModelDownloadImpl.LJFF();
        }
        LIZIZ = langResourceDownloadSpiLJFF;
    }
}
