package X;

import com.bytedance.ies.nle.editor_jni.NLELivePhotoType;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.ss.android.ugc.aweme.tools.biz.render.RenderBuz;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.INLEDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.canvas.CanvasBackgroundDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipCropDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipEndTransitionDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipGenericTemplateDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipPreMvpDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipSpeedDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipTransformDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.ClipTrimDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.clip.IClipDecoration;
import java.util.List;
import java.util.Map;
import kotlin.Pair;

/* renamed from: X.0Sgu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public interface InterfaceC732090Sgu {
    void LIZ(float f, float f2);

    void LIZIZ();

    void LIZJ(float f, float f2);

    void LIZLLL(boolean z, boolean z2);

    String LJ();

    Pair<Integer, Integer> LJFF(boolean z);

    void LJI(String str, String str2);

    ClipPreMvpDecoration LJII();

    void LJIIIIZZ(Pair<Float, Float> pair, Pair<Float, Float> pair2);

    void LJIIIZ(float f, float f2, float f3, float f4);

    CanvasBackgroundDecoration LJIIJ();

    void LJIIJJI(float f, long j, long j2, long j3, long j4, String str);

    Map<String, INLEDecoration> LJIIL();

    ClipGenericTemplateDecoration LJIILIIL();

    void LJIILJJIL(float f, float f2, float f3, float f4, float f5);

    ClipEndTransitionDecoration LJIILL();

    ClipSpeedDecoration LJIILLIIL();

    float[] LJIIZILJ();

    float LJIJ();

    void LJIJI(String str, String str2);

    String LJIJJ();

    void LJIJJLI(String str);

    ClipTransformDecoration LJIL();

    void LJJ(int i, Integer num);

    void LJJI(String str, RenderBuz renderBuz);

    float[] LJJIFFI();

    void LJJII(NLEModel nLEModel, Pair<Float, Float> pair, Pair<Float, Float> pair2);

    void LJJIII(NLELivePhotoType nLELivePhotoType, String str);

    void LJJIIJ(NLEModel nLEModel, float f);

    void LJJIIJZLJL(float f, Float f2);

    void LJJIIZ(IClipDecoration iClipDecoration);

    void LJJIIZI(NLEModel nLEModel, float f, float f2);

    ClipTrimDecoration LJJIJ();

    String LJJIJIIJI();

    void LJJIJIIJIL(long j, String str);

    String LJJIJIL();

    void LJJIJL(float f);

    void LJJIJLIJ(NLEModel nLEModel, List<? extends Class<? extends INLEDecoration>> list);

    long LJJIL();

    void LJJIZ(NLEModel nLEModel, boolean z, boolean z2);

    ClipCropDecoration LJJJ();

    void LLLFZ();

    boolean getEnable();

    long getPlayDuration();

    Pair<String, Integer> getResourceInfo();

    void setEnable(boolean z);
}
