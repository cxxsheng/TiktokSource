package X;

import android.graphics.Bitmap;
import android.view.SurfaceView;
import com.bytedance.ies.nleimage.jni.NLEImage;
import com.ss.ugc.aweme.creative.CoverClipParams;
import com.ss.ugc.aweme.creative.NleCoverEditDraftModel;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0U0m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public interface InterfaceC769530U0m {
    void LIZ(SurfaceView surfaceView);

    void LIZIZ(NLEImage nLEImage, String str, String str2, boolean z, List<C1IGX> list);

    void LIZJ(CoverClipParams coverClipParams, NleCoverEditDraftModel nleCoverEditDraftModel);

    void LIZLLL(Function1<? super Boolean, Unit> function1);

    void LJ(int i, int i2, String str, boolean z, boolean z2);

    void LJFF(C1H2L c1h2l);

    void LJI(Bitmap bitmap, boolean z, boolean z2);

    void LJII(InterfaceC1371250lg8 interfaceC1371250lg8);

    void LJIIIIZZ(NleCoverEditDraftModel nleCoverEditDraftModel, String str, int i, int i2);

    void LJIIIZ(String str);

    void LJIIJ();

    Map<String, Object> LJIIJJI();

    void LJIIL();

    void LJIILIIL(SurfaceView surfaceView);

    void LJIILJJIL(CoverClipParams coverClipParams, boolean z, boolean z2);

    void LJIILL(String str, InterfaceC766050Tua interfaceC766050Tua);

    void LJIILLIIL(C0U1B c0u1b);

    void LJIIZILJ(C1H2L c1h2l);

    boolean LJIJ();

    C0U1U LJIJI();

    void LJIJJ();

    void release();
}
