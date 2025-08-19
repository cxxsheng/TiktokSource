package X;

import android.content.Context;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.scene.navigation.NavigationScene;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.music.model.AVChooseMusicRequest;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.AVMusicWaveBean;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.aweme.shortvideo.model.MusicWaveBean;
import com.ss.android.ugc.aweme.tools.music.proxy.CollectMusicItemAdapterProxy;
import io.reactivex.Observable;
import java.io.File;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: X.1AOH, reason: invalid class name */
/* loaded from: classes42.dex */
public interface C1AOH extends C0RQS {
    UrlModel LIZIZ(Object obj);

    boolean LIZJ(int i);

    AVMusic LJ(String str);

    void LJI();

    void LJIIIZ();

    List<AVMusic> LJIIJ(int i, String str);

    String LJIIJJI();

    void LJIILIIL(String str);

    void LJIILJJIL(Context context, C2259961DQx c2259961DQx, C752420TWr c752420TWr);

    Observable<List<AVMusic>> LJIILL(HashMap<String, String> map, boolean z, Integer num);

    void LJIIZILJ(VideoPublishEditModel videoPublishEditModel, Function2<? super Boolean, ? super String, Unit> function2, Function1<? super String, Unit> function1);

    void LJIJI();

    C1369790ldm LJIJJ(List list, C2182291AMe c2182291AMe);

    C1DR3 LJJ(C701690RXo c701690RXo);

    Observable LJJI(String str);

    void LJJIFFI(FragmentActivity fragmentActivity, AVChooseMusicRequest aVChooseMusicRequest, Function1 function1, Function0 function0);

    void LJJIII(CreationData creationData, Function2<? super Boolean, ? super String, Unit> function2, Function0<Unit> function0, Function0<Unit> function02);

    void LJJIIJ(C1AOC c1aoc);

    AVMusic LJJIIJZLJL(MusicModel musicModel);

    String LJJIJ();

    void LJJIJIIJI(FragmentActivity fragmentActivity, FrameLayout frameLayout, NavigationScene navigationScene, C0GX3 c0gx3, Fragment fragment, AVChooseMusicRequest aVChooseMusicRequest, Function1 function1, Function0 function0);

    MusicWaveBean LJJIJIIJIL(AVMusicWaveBean aVMusicWaveBean);

    void LJJIJIL(Context context, String str, int i, boolean z, InterfaceC679930Qey interfaceC679930Qey, C1AQI c1aqi);

    void LJJIJL(VideoPublishEditModel videoPublishEditModel, Function0<Unit> function0, Function0<Unit> function02, Function2<? super AVMusic, ? super String, Unit> function2);

    void LJJIJLIJ(AVMusic aVMusic, Function2<? super Boolean, ? super String, Unit> function2, Function0<Unit> function0, Function1<? super List<String>, Unit> function1, Function0<Unit> function02);

    void LJJIL(FragmentActivity fragmentActivity, AVChooseMusicRequest aVChooseMusicRequest, Function1 function1, Function0 function0);

    void LJJIZ(String str);

    CollectMusicItemAdapterProxy LJJJ(C1AOE c1aoe);

    void LJJJJ(String str, int i, C1AOI c1aoi);

    AVMusicWaveBean LJJJJI(Serializable serializable);

    void LJJJJIZL(String str);

    C2199891Awa LJJJJJL();

    Observable<List<AVMusic>> LJJJJL(int i, HashMap<String, String> map, Integer num);

    void LJJJJZ();

    File getLrcExternalCacheDir();

    AVChallenge tranformMusicModelToChallenge(Challenge challenge);
}
