package X;

import android.graphics.Paint;
import android.view.View;
import com.bytedance.component.lyric.model.LyricsDisplayConfig;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0PYO, reason: invalid class name */
/* loaded from: classes8.dex */
public interface C0PYO {
    void addLyrics(List<C652880PcR> list, long j);

    void adjustAddLyricsLine(C652880PcR c652880PcR, boolean z);

    View asView();

    int getCurrentIndex();

    ArrayList<C652880PcR> getCurrentLyrics();

    LyricsDisplayConfig getDisplayConfig();

    Paint.Align getTextAlign();

    boolean isFinishDrawLastLine();

    void onConfigComplete();

    void release();

    void renderLyricsByPlayTime(long j);

    void resetCurrMusicProcess();

    void setLyricOneLineMaxWidth(float f);

    void setLyricVisible(int i);

    void updateCurrentState(C0PVZ c0pvz);

    void updateDynamicPaintColor();
}
