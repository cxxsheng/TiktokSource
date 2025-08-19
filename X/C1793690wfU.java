package X;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.minigame.business.social.share.record.util.ClipUtils;
import java.util.List;

/* renamed from: X.0wfU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1793690wfU {
    public static void LIZ(List<ClipUtils.ClipParams> list) {
        StringBuilder sb = new StringBuilder();
        float f = 0.0f;
        for (int i = 0; i < list.size(); i++) {
            ClipUtils.ClipParams clipParams = list.get(i);
            sb.append("i: ");
            sb.append(i);
            sb.append(", startTime: ");
            sb.append(clipParams.startTime);
            sb.append(", endTime: ");
            sb.append(clipParams.endTime);
            sb.append(", duration: ");
            sb.append(clipParams.endTime - clipParams.startTime);
            sb.append(" s\n");
            f = (float) (f + (clipParams.endTime - clipParams.startTime));
        }
        sb.append("total clip time: ");
        sb.append(f);
        sb.append(" s\n");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("clip params:\n");
        sb2.append(sb.toString());
        BdpLogger.d("VideoClipUtils", StringBuilderCache.release(sb2));
    }
}
