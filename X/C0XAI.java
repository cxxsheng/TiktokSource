package X;

import Y.AObjectS148S0100000_8;
import Y.AObjectS149S0100000_9;
import Y.AObjectS158S0100000_20;
import android.graphics.Rect;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.DanmakuParam;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import java.util.Map;
import kotlin.Deprecated;

/* renamed from: X.0XAI, reason: invalid class name */
/* loaded from: classes14.dex */
public interface C0XAI extends QModel {
    Boolean CU();

    void DG0(Fragment fragment, C01WW c01ww);

    void LJIIIZ();

    Fragment LJJLIL();

    ISimPlayer LLIIJLIL();

    QModel Lk1();

    void Me1(Fragment fragment, AObjectS158S0100000_20 aObjectS158S0100000_20);

    int RM0();

    void Sw0(LifecycleOwner lifecycleOwner, View.OnLayoutChangeListener onLayoutChangeListener);

    void TL0(LifecycleOwner lifecycleOwner, AObjectS148S0100000_8 aObjectS148S0100000_8);

    void Wb1(LifecycleOwner lifecycleOwner, AObjectS158S0100000_20 aObjectS158S0100000_20);

    void XM0(LifecycleOwner lifecycleOwner, AObjectS158S0100000_20 aObjectS158S0100000_20);

    void Z10(Rect rect);

    String cy0();

    boolean eW0();

    FragmentActivity getActivity();

    Aweme getAweme();

    String getEventType();

    Fragment getFragment();

    Map<String, String> getMobExtra();

    int getPageType();

    String getPreviousPage();

    String getSourceId();

    String ha1();

    boolean isLandScape();

    boolean isPlaying();

    boolean isValid();

    void jc1(Rect rect);

    boolean lb1();

    @Override // com.ss.android.ugc.aweme.kiwi.model.QModel
    int modelType();

    void nY0(Fragment fragment, AObjectS149S0100000_9 aObjectS149S0100000_9);

    boolean rK();

    void tryResumePlay();

    @Deprecated(message = "Only for danmaku alphaPlayer activity. Use subscribePagePauseEvent instead.")
    void vR(LifecycleOwner lifecycleOwner, AObjectS158S0100000_20 aObjectS158S0100000_20);

    void wA0(LifecycleOwner lifecycleOwner, Observer<Boolean> observer);

    DanmakuParam x71();
}
