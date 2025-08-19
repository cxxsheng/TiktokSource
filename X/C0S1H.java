package X;

import android.graphics.Bitmap;
import android.view.Surface;
import android.view.SurfaceView;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.ss.android.ttve.model.MVInfoBean;
import com.ss.android.vesdk.LoudnessDetectResult;
import com.ss.android.vesdk.ROTATE_DEGREE;
import com.ss.android.vesdk.VECommonCallback;
import com.ss.android.vesdk.VEEditor;
import com.ss.android.vesdk.VEGestureType;
import com.ss.android.vesdk.VEListener;
import com.ss.android.vesdk.VEMVAudioInfo;
import com.ss.android.vesdk.VERecordData;
import com.ss.android.vesdk.VESize;
import com.ss.android.vesdk.VETimelineParams;
import com.ss.android.vesdk.VEVideoEncodeSettings;
import com.ss.android.vesdk.clipparam.VEAlgorithmPath;
import com.ss.android.vesdk.clipparam.VEClipAlgorithmParam;
import com.ss.android.vesdk.clipparam.VEClipTimelineParam;
import com.ss.android.vesdk.filterparam.VEBaseFilterParam;
import com.ss.android.vesdk.runtime.VEEditorResManager;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0S1H, reason: invalid class name */
/* loaded from: classes10.dex */
public interface C0S1H {
    float LIZ(String str);

    int LIZIZ(int i, int i2);

    int LIZJ();

    int LIZLLL();

    int LJ(int i, float f);

    int LJFF();

    List<VEClipAlgorithmParam> LJI();

    VESize LJII();

    int LJIIIIZZ();

    int LJIIIZ();

    String LJIIJ(String str);

    int LJIIJJI();

    void LJIIL(boolean z);

    int LJIILIIL(int i);

    boolean LJIILJJIL();

    int LJIILL();

    int LJIILLIIL();

    int LJIIZILJ();

    int LJIJ(String str, String str2);

    int LJIJI();

    int LJIJJ();

    void LJIJJLI(int i);

    int LJIL(int i, float f, float f2);

    VESize LJJ();

    Bitmap LJJI();

    Bitmap LJJIFFI(int i);

    int LJJII(int i);

    boolean LJJIII();

    int LJJIIJ(int i, float f);

    int LJJIIJZLJL();

    void LJJIIZ(float f, float f2, float f3, int i, int i2);

    int LJJIIZI(int i, int i2);

    int LJJIJ(int i, int i2, int i3);

    int LJJIJIIJI();

    int LJJIJIIJIL(int i, String str, String str2);

    int LJJIJIL(String str, int i, VEAlgorithmPath vEAlgorithmPath);

    int LJJIJL(int i);

    LoudnessDetectResult[] LJJIJLIJ(String[] strArr, int[] iArr, int[] iArr2);

    void LJJIL(InterfaceC730870Sew interfaceC730870Sew);

    int LJJIZ(int i);

    int LJJJ(VETimelineParams vETimelineParams, int i, int i2);

    void LJJJI(VECommonCallback vECommonCallback);

    int LJJJIL(String str, String str2);

    int LJJJJ(int i, ROTATE_DEGREE rotate_degree);

    int LJJJJI();

    int LJJJJIZL(int i, int i2, C1AQA c1aqa);

    int LJJJJJ(VEVideoEncodeSettings vEVideoEncodeSettings);

    int LJJJJJL();

    void LJJJJL(NLEModel nLEModel);

    int LJJJJLI(int i);

    VESize LJJJJLL(int i, int i2);

    int LJJJJZ(int i, VEEditor.SEEK_MODE seek_mode);

    int LJJJJZI();

    void LJJJLIIL(int i);

    VEMVAudioInfo LJJJLL();

    void LJJJLZIJ(InterfaceC1114790f0U interfaceC1114790f0U);

    int LJJJZ(int i, int i2);

    InterfaceC715270Rus LJJL();

    int LJJLI(int i, boolean z, String str, int i2);

    int LJJLIIIIJ(int i, int i2);

    void LJJLIIIJ(C1FH7 c1fh7);

    int LJJLIIIJILLIZJL(int i, String str);

    String LJJLIIIJJI();

    List<VECommonCallback> LJJLIIIJJIZ();

    void LJJLIIIJL(int i, int i2, int i3, int i4);

    int LJJLIIIJLJLI(String str);

    int LJJLIIIJLLLLLLLZ(String str, int i, int i2, int i3);

    boolean LJJLIIJ(String str, VEVideoEncodeSettings vEVideoEncodeSettings);

    int LJJLIL(int i, InterfaceC1114780f0T interfaceC1114780f0T);

    void LJJLJ(float f);

    int LJJLJLI(C1114550f06 c1114550f06);

    boolean LJJLL(VEVideoEncodeSettings vEVideoEncodeSettings);

    int LJJZ(float f, float f2, VEGestureType vEGestureType);

    void LJJZZI();

    int LJJZZIII(int i, ROTATE_DEGREE rotate_degree);

    float LJL();

    void LJLI();

    int LJLIIIL(int i);

    int LJLIIL(int i, ArrayList arrayList, ArrayList arrayList2);

    int LJLIL(int[] iArr);

    int LJLILLLLZI();

    void LJLJI();

    int LJLJJI();

    int LJLJJL(int[] iArr, int i, int i2, VEEditor.GET_FRAMES_FLAGS get_frames_flags, InterfaceC730850Seu interfaceC730850Seu);

    int LJLJJLL(String str);

    void LJLJL(Bitmap bitmap);

    int LJLJLJ(float f);

    void LJLJLLL(C1096720eXL c1096720eXL);

    void LJLL();

    @Deprecated(message = "unused")
    int LJLLI(int i, int[] iArr, VEClipTimelineParam[] vEClipTimelineParamArr);

    boolean LJLLILLLL(String str, String str2, VEVideoEncodeSettings vEVideoEncodeSettings, VEListener.VEEditorCompileListener vEEditorCompileListener);

    @Deprecated(message = "{@link #setDisplayState(Float, Float, Float, Int, Int)}")
    void LJLLJ(int i, int i2, int i3, int i4);

    int LJLLL(float f, float f2, float f3, float f4);

    void LJLLLL();

    NLEModel LJLLLLLL();

    int LJLZ(int i, ByteBuffer byteBuffer);

    int LJZ(VERecordData vERecordData, boolean z);

    int LJZI(boolean[] zArr, C1114550f06 c1114550f06);

    int LJZL(AbstractC717190Rxy abstractC717190Rxy);

    void LL(VECommonCallback vECommonCallback);

    int LLD(String str, String[] strArr);

    int LLF(int i, String str);

    int LLFF(VETimelineParams vETimelineParams);

    int LLFFF(VEBaseFilterParam vEBaseFilterParam);

    void LLFII(String str);

    void LLFZ(boolean z);

    int LLI(String str);

    int LLIFFJFJJ(VEEditor.SCALE_MODE scale_mode);

    int LLII(String str, String str2);

    int LLIIII();

    int LLIIIILZ(boolean z);

    VEEditorResManager LLIIIJ();

    void LLIIIL(Function1<? super Surface, Unit> function1);

    void LLIIIZ(VECommonCallback vECommonCallback);

    int LLIIJI(String str, float f, float f2);

    boolean LLIIJLIL();

    int LLIIL(int i);

    boolean LLIILII(int i, int i2, float f);

    void LLIILZL();

    int LLIIZ(String str, int i);

    int LLIL();

    int LLILII();

    void LLILIL(int i, int i2);

    void LLILL(C1FH7 c1fh7);

    void LLILLIZIL(SurfaceView surfaceView);

    int[] LLILLJJLI(int[] iArr, int[] iArr2, String[] strArr, int[] iArr3, int[] iArr4, String[] strArr2);

    void LLILLL(int i, int i2);

    int LLILZ(VEBaseFilterParam vEBaseFilterParam, int i, int i2);

    int LLILZIL();

    int LLILZLL(int i);

    int LLIZ(String str);

    int LLIZLLLIL(int i, VEEditor.SEEK_MODE seek_mode, InterfaceC730860Sev interfaceC730860Sev);

    int LLJ(float f, float f2, VEGestureType vEGestureType);

    int LLJI(int[] iArr);

    int LLJIJIL(int i, String str);

    int LLJILJIL(int i);

    int LLJILJILJ(int i, int i2, int i3, int i4, boolean z);

    int LLJILLL(float f);

    int addImageSticker(String str, float f, float f2, float f3, float f4);

    int[] checkComposerNodeExclusion(String str, String str2);

    void destroy();

    int getCurPosition();

    int getDuration();

    MVInfoBean getMvInfo();

    VEEditor.VEState getState();

    SurfaceView getSurfaceView();

    String[] getVideoPaths();

    String getWorkspace();

    int pause();

    int play();

    int prepare();

    void setAutoPrepare(boolean z);

    void setBackgroundColor(int i);

    void stop();

    int updateTrackFilterParam(int i, VEBaseFilterParam vEBaseFilterParam);

    int updateTrackFilterTime(int i, int i2, int i3);
}
