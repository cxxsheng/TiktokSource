package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.new_model.ChartItem;
import com.ss.android.ugc.aweme.music.uipack.view.ChartRankView;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.041v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C10740041v {
    public static final void LIZ(ChartRankView chartRankView, ChartItem chartItem, int i, int i2) {
        String musicName;
        Long chartRankingColor;
        List<Music> chartMusicList;
        Music music;
        Intrinsics.checkNotNullParameter(chartRankView, "<this>");
        int iLongValue = 0;
        if (i >= i2) {
            chartRankView.setRankNumber("");
            chartRankView.setTrackTitle("");
            chartRankView.setRankNumberColor(0);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(i + 1);
        sb.append('.');
        chartRankView.setRankNumber(StringBuilderCache.release(sb));
        if (chartItem == null || (chartMusicList = chartItem.getChartMusicList()) == null || (music = chartMusicList.get(i)) == null || (musicName = music.getMusicName()) == null) {
            musicName = " ";
        }
        chartRankView.setTrackTitle(musicName);
        if (chartItem != null && (chartRankingColor = chartItem.getChartRankingColor()) != null) {
            iLongValue = (int) (chartRankingColor.longValue() & 4294967295L);
        }
        chartRankView.setRankNumberColor(iLongValue);
    }
}
