package X;

import android.view.SurfaceView;
import com.ss.avframework.livestreamv2.core.ILayerControl;
import com.ss.avframework.livestreamv2.core.LiveCore;
import com.ss.avframework.opengl.RenderVideoSink;
import java.util.HashMap;

/* renamed from: X.0CFM, reason: invalid class name */
/* loaded from: classes52.dex */
public interface C0CFM {
    void D2(String str, String str2);

    String G7();

    ILayerControl.ILayer L(String str);

    void LIZLLL();

    void LJIIIZ(String str, boolean z, String str2);

    void LJJLIIIJJI(String str, boolean z);

    void LJLLL(C0CAT c0cat, Object obj);

    void LLFFF(boolean z);

    SurfaceView LLLLLL();

    void LLLLLLZZ(String str, boolean z, String str2, boolean z2);

    int Q6(String str);

    C0C8C c2();

    int c6();

    LiveCore getLiveCore();

    void j9(String str, String str2);

    RenderVideoSink l(String str, boolean z);

    int ma();

    HashMap<String, Boolean> q8();

    int t9(SurfaceView surfaceView);
}
