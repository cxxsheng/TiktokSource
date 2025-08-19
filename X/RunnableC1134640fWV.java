package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.utils.PolarisKevaHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.luckybird.pendant.core.IncentivePendantPresenter;

/* renamed from: X.0fWV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class RunnableC1134640fWV implements Runnable {
    public static final RunnableC1134640fWV a = new RunnableC1134640fWV();
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        IncentivePendantPresenter.LIZ.getClass();
        IncentivePendantPresenter.LJIILLIIL("limit_video_duration", false);
        String str = C1134650fWW.LJIIIZ;
        if (str != null) {
            C1134650fWW.LJFF.add(str);
        }
        int iLIZ = PolarisKevaHelper.LIZ("key_show_scene_video_tips_times", 0);
        if (iLIZ < 3 && IncentivePendantPresenter.LJFF && !IncentivePendantPresenter.LJI) {
            PolarisKevaHelper.LIZJ("key_show_scene_video_tips_times", iLIZ + 1);
            C1134650fWW.LIZ.getClass();
            C1134650fWW.LJI("本视频已达到奖励上限", "long_video_limit");
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("触发计时暂停runnable, 已触达展示次数上限 ");
            sb.append(iLIZ);
            C1137170faa.LIZ(4, "LuckyPlayStateServiceImpl", StringBuilderCache.release(sb));
        }
    }
}
