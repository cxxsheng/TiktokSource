package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.constrant.BtnExemption;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.strategy.FeedBottomBtnStrategy;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.utils.FeedBottomBtnLog;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19L9, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19L9 {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(FeedBottomBtnStrategy feedBottomBtnStrategy, VideoItemParams videoItemParams, C20351114dO c20351114dO, String btnName) {
        List<BtnExemption> list;
        String str;
        C19LC c19lc;
        C19LC c19lc2;
        C19LC c19lc3;
        if (feedBottomBtnStrategy != null) {
            String str2 = null;
            if (c20351114dO != null) {
                Intrinsics.checkNotNullParameter(btnName, "btnName");
                C20351014dN c20351014dN = c20351114dO.LIZ.get(btnName);
                if (c20351014dN != null && (c19lc3 = c20351014dN.LIZIZ) != null) {
                    list = c19lc3.LIZJ;
                } else {
                    list = null;
                }
                Intrinsics.checkNotNullParameter(btnName, "btnName");
                C20351014dN c20351014dN2 = c20351114dO.LIZ.get(btnName);
                if (c20351014dN2 != null && (c19lc2 = c20351014dN2.LIZIZ) != null) {
                    str = c19lc2.LIZLLL;
                } else {
                    str = null;
                }
                Intrinsics.checkNotNullParameter(btnName, "btnName");
                C20351014dN c20351014dN3 = c20351114dO.LIZ.get(btnName);
                if (c20351014dN3 != null && (c19lc = c20351014dN3.LIZIZ) != null) {
                    str2 = c19lc.LJ;
                }
            } else {
                list = null;
                str = null;
            }
            C19LD c19ld = new C19LD(btnName, videoItemParams, list, str, str2);
            for (Map.Entry entry : ((Map) feedBottomBtnStrategy.b.getValue()).entrySet()) {
                boolean zLIZ = ((C19LE) entry.getValue()).LIZ(c19ld);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("verifyStrategy: ");
                sb.append(((BtnExemption) entry.getKey()).name());
                sb.append(", ans = ");
                sb.append(zLIZ);
                String strRelease = StringBuilderCache.release(sb);
                FeedBottomBtnLog.StageTag stageTag = FeedBottomBtnLog.StageTag.STRATEGY;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(c19ld.LIZ);
                sb2.append(", aid = ");
                sb2.append(c19ld.LIZIZ.getAweme().getAid());
                sb2.append(", ");
                sb2.append(strRelease);
                FeedBottomBtnLog.LIZ(stageTag, StringBuilderCache.release(sb2));
                if (!zLIZ) {
                }
            }
            return true;
        }
        return false;
    }
}
