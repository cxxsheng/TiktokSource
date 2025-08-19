package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CFe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C314710CFe {
    public static final List<ILinkPlayerInfoBridge> LIZIZ(List<C0CI6> list) {
        ArrayList arrayList = new ArrayList();
        if (list == null) {
            return arrayList;
        }
        Iterator<C0CI6> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().LIZ);
        }
        return arrayList;
    }

    public static final void LIZ(String tag, String content) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(content, "content");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SpatialAudio_");
        sb.append(tag);
        ALogger.i(StringBuilderCache.release(sb), content);
    }
}
