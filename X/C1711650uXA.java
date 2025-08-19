package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.commonresource.CommonResourceManager;
import com.ss.android.ugc.aweme.im.sdk.chat.model.DiggAnimatorInfo;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.io.File;

/* renamed from: X.0uXA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1711650uXA {
    public long LIZ;
    public int LIZIZ;
    public boolean LIZJ;

    public static DiggAnimatorInfo LIZ() {
        C1736990vC2 c1736990vC2 = CommonResourceManager.LIZ;
        String strLIZ = CommonResourceManager.LIZ("digg_first", CommonResourceManager.SceneFrom.SCENE_STRATEGY.getValue());
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strLIZ);
        sb.append("/data.json");
        String strRelease = StringBuilderCache.release(sb);
        if (new File(strRelease).exists()) {
            C531270Klm.LJ("digg_first", true);
            return new DiggAnimatorInfo(strRelease);
        }
        C531270Klm.LJ("digg_first", false);
        IMLog.i("默认点赞动画--放大 未下载完毕");
        return null;
    }
}
