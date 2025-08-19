package X;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.ies.ugc.aweme.classroom.bean.LessonTrialType;
import com.bytedance.ies.ugc.aweme.classroom.bean.VideoInfo;
import com.bytedance.ies.ugc.aweme.classroom.model.LessonState;
import com.bytedance.ies.ugc.aweme.classroom.model.LessonStatus;
import com.bytedance.ies.ugc.aweme.classroom.model.LessonVideoPlayState;
import kotlin.reflect.KProperty1;

/* renamed from: X.0WzI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public interface InterfaceC845410WzI extends InterfaceC845290Wz6<LessonState, InterfaceC845500WzR> {
    void LIZ(KProperty1<LessonState, ? extends LessonVideoPlayState> kProperty1);

    void LIZJ(KProperty1<LessonState, ? extends Number> kProperty1);

    void LJ(KProperty1<InterfaceC845500WzR, ? extends View> kProperty1, KProperty1<LessonState, ? extends LessonStatus> kProperty12);

    void LJI(KProperty1<InterfaceC845500WzR, ? extends TextView> kProperty1, KProperty1<LessonState, ? extends LessonVideoPlayState> kProperty12, KProperty1<LessonState, ? extends Number> kProperty13, KProperty1<LessonState, ? extends LessonStatus> kProperty14);

    void LJII(KProperty1<InterfaceC845500WzR, ? extends TextView> kProperty1, KProperty1<LessonState, ? extends LessonVideoPlayState> kProperty12, KProperty1<LessonState, ? extends Number> kProperty13);

    void LJIIIIZZ(KProperty1<InterfaceC845500WzR, ? extends View> kProperty1, KProperty1<LessonState, ? extends LessonTrialType> kProperty12, KProperty1<LessonState, ? extends LessonStatus> kProperty13);

    void LJIIJ(KProperty1<InterfaceC845500WzR, ? extends LottieAnimationView> kProperty1, KProperty1<LessonState, ? extends LessonVideoPlayState> kProperty12);

    void LJIILIIL(KProperty1<InterfaceC845500WzR, ? extends ImageView> kProperty1, KProperty1<LessonState, ? extends LessonVideoPlayState> kProperty12, KProperty1<LessonState, ? extends LessonStatus> kProperty13);

    void LJIILJJIL(KProperty1<LessonState, ? extends LessonStatus> kProperty1);

    void LJIILL(KProperty1<InterfaceC845500WzR, ? extends TextView> kProperty1, KProperty1<LessonState, ? extends LessonVideoPlayState> kProperty12, KProperty1<LessonState, ? extends LessonStatus> kProperty13, KProperty1<LessonState, Integer> kProperty14, KProperty1<LessonState, VideoInfo> kProperty15, KProperty1<LessonState, ? extends LessonTrialType> kProperty16);
}
