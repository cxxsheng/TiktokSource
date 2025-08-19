package X;

import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;

/* renamed from: X.0t03, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public interface InterfaceC1652680t03 {
    void LIZ();

    void LIZIZ(VideoItemParams videoItemParams);

    void LIZJ(Fragment fragment);

    boolean LIZLLL();

    void LJ(C1318760kJT c1318760kJT);

    void bind(Aweme aweme);

    int getViewHolderType();

    Aweme getWrappedOriginalAweme();

    void onDestroyView();

    void onPageSelected();

    void onPlayCompleted(String str);

    void onViewHolderSelected(int i);

    boolean stopSamplePlayProgressWhenPlayCompleted();

    void unBind();
}
