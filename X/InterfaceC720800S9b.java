package X;

import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.music.event.MusicEditMobParams;
import com.ss.android.ugc.aweme.music.model.RecommendForChooseMusic;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import com.ss.android.ugc.aweme.music.uipack.panel.list.MusicPanelContentView;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;

/* renamed from: X.0S9b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public interface InterfaceC720800S9b {
    void LIZ(int i);

    void LIZIZ(float f);

    void LIZJ(float f);

    void LIZLLL(String str);

    void LJ(boolean z);

    View LJFF();

    void LJI(InterfaceC2260691DTs interfaceC2260691DTs);

    void LJII(Function0<Unit> function0);

    void LJIIIIZZ();

    void LJIIIZ(InterfaceC2260771DUa interfaceC2260771DUa);

    void LJIIJ(AppCompatActivity appCompatActivity, FrameLayout frameLayout, LifecycleOwner lifecycleOwner, InterfaceC2259871DQo interfaceC2259871DQo, MusicEditMobParams musicEditMobParams);

    void LJIIJJI(List<String> list);

    void LJIIL(C720940S9p c720940S9p);

    void LJIILIIL(Pair<MusicBuzModel, MusicBuzModel> pair);

    void LJIILJJIL(List<MusicBuzModel> list);

    void LJIILL(boolean z);

    void LJIILLIIL(boolean z);

    void LJIIZILJ(boolean z);

    void LJIJ(List<MusicBuzModel> list);

    void LJIJI(RecommendForChooseMusic recommendForChooseMusic);

    void LJIJJ(Function3<? super String, ? super Boolean, ? super String, Unit> function3);

    void LJIJJLI(boolean z);

    void LJIL(String str);

    void LJJ(boolean z);

    void LJJI(boolean z);

    void LJJIFFI(String str);

    void LJJII(C1DUZ c1duz);

    void LJJIII();

    void LJJIIJ();

    void LJJIIJZLJL(Function0<Unit> function0);

    void LJJIIZ(int i);

    void LJJIIZI(MusicBuzModel musicBuzModel);

    void LJJIJ(C1DU3 c1du3);

    void LJJIJIIJI(String str);

    void LJJIJIIJIL(boolean z);

    void LJJIJIL(boolean z);

    void LJJIJL();

    void LJJIJLIJ(boolean z);

    int LJJIL();

    void LJJIZ(C1DU6 c1du6);

    MusicPanelContentView LJJJ();

    void LJJJI(InterfaceC2260621DTl interfaceC2260621DTl);

    int LJJJIL();

    void LJJJJ();

    MusicBuzModel LJJJJI();

    boolean LJJJJIZL();

    int getRecommendType();

    void hide();

    boolean isShowing();

    void onDestroy();

    void setBgColor(int i);

    void setVideoDuration(long j);

    void show();
}
