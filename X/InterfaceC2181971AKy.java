package X;

import androidx.core.util.Pair;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.shortvideo.cut.CutMultiVideoViewModel;
import com.ss.android.ugc.aweme.shortvideo.cut.model.VideoSegment;
import java.util.List;

/* renamed from: X.1AKy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public interface InterfaceC2181971AKy {
    boolean LJJIJIIJI();

    void LJJIJIIJIL();

    void LJJIJIL(List<VideoSegment> list);

    void LJJIJL();

    void LJJIJLIJ(FragmentActivity fragmentActivity, CutMultiVideoViewModel cutMultiVideoViewModel, List list);

    void LJJIL();

    boolean LJJIZ(FragmentActivity fragmentActivity, CutMultiVideoViewModel cutMultiVideoViewModel, String str);

    void LJJJ(boolean z);

    void LJJJI();

    int getCurrentRotate();

    float getCurrentSpeed();

    long getMaxCutDuration();

    Pair<Long, Long> getPlayBoundary();

    float getSelectedTime();
}
