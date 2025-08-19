package X;

import com.ss.android.ugc.aweme.music.uipack.panel.list.adapter.MusicPanelCollectAdapter;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.1AO8, reason: invalid class name */
/* loaded from: classes42.dex */
public interface C1AO8 {
    void LJJJJJL(boolean z);

    void LJJJJL();

    void LJJJJLI();

    void LJJJJLL(int i);

    AVMusic LJJJJZ(int i);

    void LJJJJZI();

    void LJJJLIIL(int i);

    MusicPanelCollectAdapter LJJJLL();

    void LJJJLZIJ();

    void LJJJZ(int i, Function1<? super AVMusic, Unit> function1);

    int LJJL();

    void LJJLI();

    void setData(List<? extends AVMusic> list);

    void showLoadMoreLoading();
}
