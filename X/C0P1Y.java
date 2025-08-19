package X;

import com.bytedance.live.livelink.kmp.api.core.video.VideoPipelineType;
import com.ss.bytertc.engine.data.RemoteVideoConfig;
import com.ss.bytertc.engine.data.StreamIndex;
import java.util.List;

/* renamed from: X.0P1Y, reason: invalid class name */
/* loaded from: classes8.dex */
public interface C0P1Y {
    boolean LIZ(VideoPipelineType videoPipelineType, String str);

    C0P3N LIZIZ();

    void LIZJ(String str, String str2, StreamIndex streamIndex, RemoteVideoConfig remoteVideoConfig);

    boolean LIZLLL(VideoPipelineType videoPipelineType, C0P1W c0p1w, List<String> list, List<String> list2);

    C0P1W LJ(VideoPipelineType videoPipelineType, String str);

    C0P1O LJFF();

    void LJI();

    void LJII(boolean z);

    int start(boolean z);

    void stop(boolean z);
}
