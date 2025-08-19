package X;

import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.preload.PreloadScene;
import com.ss.android.ugc.aweme.im.business.chat.root.preload.ImPreloadHelper;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.service.model.ChatEarlyPreloadParam;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uYu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public abstract class AbstractC1712730uYu {
    public final ConcurrentHashMap<String, PreloadScene> LIZ = new ConcurrentHashMap<>();

    public boolean LIZ(String cid, PreloadScene preloadScene) {
        Intrinsics.checkNotNullParameter(cid, "cid");
        Intrinsics.checkNotNullParameter(preloadScene, "preloadScene");
        return false;
    }

    public void LIZLLL(ChatEarlyPreloadParam p, PreloadScene preloadScene) {
        Intrinsics.checkNotNullParameter(p, "p");
        Intrinsics.checkNotNullParameter(preloadScene, "preloadScene");
    }

    public void LJ(SessionInfo sessionInfo, List<Message> list) {
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
    }

    public void LJFF(SessionInfo sessionInfo, PreloadScene preloadScene) {
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        Intrinsics.checkNotNullParameter(preloadScene, "preloadScene");
    }

    public boolean LJIIIIZZ() {
        return false;
    }

    public void LIZJ() {
        this.LIZ.clear();
    }

    public final boolean LIZIZ(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        return this.LIZ.containsKey(str);
    }

    public final void LJII(String cid) {
        Intrinsics.checkNotNullParameter(cid, "cid");
        IMModuleTag iMModuleTag = ImPreloadHelper.LIZ;
        if (C01G3.LIZ(2) && ImPreloadHelper.LJFF == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("preload end check success, cur class is ");
            sb.append(getClass().getSimpleName());
            IMLog.i("PRELOAD", StringBuilderCache.release(sb));
            LJI(0, cid);
        }
    }

    public void LJI(int i, String cid) {
        Intrinsics.checkNotNullParameter(cid, "cid");
        this.LIZ.remove(cid);
    }
}
