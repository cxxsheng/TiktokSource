package X;

import com.ss.android.ugc.aweme.search.ai.data.AiStatusRecordInfo;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.monitor.AiCardRenderInfo;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0hMw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1205590hMw {
    public AiStatusRecordInfo LIZ;
    public boolean LIZIZ;
    public final ConcurrentHashMap<String, AiCardRenderInfo> LIZJ;
    public String LIZLLL;
    public String LJ;
    public String LJFF;
    public String LJI;
    public Long LJII;
    public Long LJIIIIZZ;
    public String LJIIIZ;
    public AiCardRenderInfo LJIIJ;
    public volatile boolean LJIIJJI;
    public final ConcurrentHashSet<AiCardRenderInfo> LJIIL;

    public C1205590hMw() {
        this(null);
    }

    public final AiCardRenderInfo LIZ(FeedStructModel feedStructModel) {
        String id;
        if (feedStructModel != null && (id = feedStructModel.getId()) != null) {
            return LIZIZ(id);
        }
        return null;
    }

    public final AiCardRenderInfo LIZIZ(String str) {
        if (str != null && str.length() != 0) {
            return this.LIZJ.get(StringsKt__StringsJVMKt.replace$default(str, "_replace", "", false, 4, (Object) null));
        }
        return null;
    }

    public C1205590hMw(Object obj) {
        AiStatusRecordInfo aiStatusRecordInfo = new AiStatusRecordInfo(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, 0, null, null, 0, null, null, null, null, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, null, 0L, 0L, 0L, 0L, 0L, 0L, null, null, null, null, null, null, null, null, 0L, 0L, null, null, null, null, null, 0L, 0L, 0L, 0, "", 0L, 0L, 0L, 0, "", 0L, 0L, 0, 0, 0, 0, 0, 0, null, "", 0, null, 1, 0, false, 0L, 0L, 0L, 0L, 0L, new HashMap(), new HashMap(), new HashMap(), null, null, null);
        ConcurrentHashMap<String, AiCardRenderInfo> concurrentHashMap = new ConcurrentHashMap<>();
        this.LIZ = aiStatusRecordInfo;
        this.LIZIZ = false;
        this.LIZJ = concurrentHashMap;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = null;
        this.LJII = null;
        this.LJIIIIZZ = null;
        this.LJIIIZ = null;
        this.LJIIL = new ConcurrentHashSet<>();
    }
}
