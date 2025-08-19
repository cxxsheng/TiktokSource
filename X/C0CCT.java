package X;

import android.graphics.Bitmap;
import com.bytedance.android.live.liveinteract.api.data.sei.VideoStateSeiData;
import com.bytedance.android.live.liveinteract.plantform.model.LinkerHeadRenderInfo;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme;
import com.bytedance.android.livesdkapi.view.IRenderView;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0CCT, reason: invalid class name */
/* loaded from: classes52.dex */
public interface C0CCT {
    void LJLL(VideoStateSeiData videoStateSeiData);

    void LJLLILLLL(int i);

    void LJLLJ();

    void LJLLL(boolean z);

    void LJLLLL(Bitmap bitmap);

    int LJLLLLLL(String str);

    void LJLZ(IVoiceLiveTheme iVoiceLiveTheme);

    void LJZ(boolean z);

    void LJZI(Function0<? extends IRenderView> function0);

    int LJZL();

    void LL(Map<String, Integer> map);

    void LLD();

    void LLF(boolean z);

    void LLFF(boolean z);

    void LLFFF();

    void LLFII(String str, Object obj);

    void LLFZ();

    void clear();

    void end();

    List<LinkerHeadRenderInfo> getHeadPointList();

    void onResume();
}
