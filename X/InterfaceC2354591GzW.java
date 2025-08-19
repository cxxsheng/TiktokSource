package X;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.live.alphaplayer.model.DataSource;
import com.ss.android.ugc.aweme.live.alphaplayer.model.MaskSrc;
import java.util.List;

/* renamed from: X.1GzW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public interface InterfaceC2354591GzW {
    boolean LIZ();

    boolean LIZIZ(ViewGroup viewGroup);

    void LIZJ(List<MaskSrc> list);

    void LIZLLL(float f, float f2);

    boolean LJ(ViewGroup viewGroup);

    void bringToFront();

    Context getContext();

    boolean getLastFrameHold();

    int getMeasuredHeight();

    int getMeasuredWidth();

    Resources getResources();

    DataSource.ScaleType getScaleType();

    View getView();

    void onCompletion();

    void onFirstFrame();

    void onPause();

    void release();

    void requestRender();

    void setConfigParams(DataSource.DataInfo dataInfo);

    void setConfiguration(C2339031GaQ c2339031GaQ);

    void setEnableElementEvent(boolean z);

    void setFirstGLFrameListener(InterfaceC21398518hw interfaceC21398518hw);

    void setLastFrameHold(boolean z);

    void setLayoutParams(ViewGroup.LayoutParams layoutParams);

    void setOnElementClickListener(InterfaceC21409018jd interfaceC21409018jd);

    void setPlayerController(InterfaceC21407218jL interfaceC21407218jL);

    void setVideoRenderer(C1H00 c1h00);

    void setVisibility(int i);
}
