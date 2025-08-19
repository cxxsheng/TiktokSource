package X;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import com.aweme.im.platform.host.business.friends.wrapper.TransitionSceneStub;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.ugc.aweme.MateRelationStructData;
import com.ss.ugc.aweme.RecommendReasonData;
import com.ss.ugc.aweme.RecommendTemplateStruct;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0yAl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public interface InterfaceC1851520yAl {
    boolean LIZ();

    int LIZIZ();

    int LIZJ();

    boolean LIZLLL();

    String LJ();

    C1726340uur LJFF(String str);

    void LJI(LifecycleOwner lifecycleOwner, Function1<? super List<String>, Unit> function1);

    void LJII(int i, String str);

    boolean LJIIIIZZ();

    boolean LJIIIZ(Integer num);

    boolean LJIIJ();

    boolean LJIIJJI();

    void LJIIL();

    void LJIILIIL();

    void LJIILJJIL();

    String LJIILL(RecommendTemplateStruct recommendTemplateStruct, String str, RecommendReasonData recommendReasonData, User user);

    void LJIILLIIL();

    boolean LJIIZILJ(String str);

    void LJIJ();

    void LJIJI(String str, int i, String str2, String str3, Function0<Unit> function0, Function1<? super Throwable, Unit> function1, Map<String, String> map);

    TransitionSceneStub LJIJJ();

    Disposable LJIJJLI(String str, LifecycleOwner lifecycleOwner, Observer<C1726340uur> observer);

    void LJIL(String str, Function0 function0);

    void LJJ();

    void LJJI();

    Observable<C397640Fbj> LJJIFFI();

    void LJJII(Context context, int i, String str, String str2, String str3, Map<String, String> map);

    void LJJIII();

    int LJJIIJ(String str);

    void LJJIIJZLJL(Activity activity, C1857870yL0 c1857870yL0, C1857880yL1 c1857880yL1, C1857920yL5 c1857920yL5, C1857890yL2 c1857890yL2);

    boolean LJJIIZ();

    void LJJIIZI();

    void LJJIJ(C1I31 c1i31);

    void LJJIJIIJI();

    boolean LJJIJIIJIL(String str);

    boolean LJJIJIL();

    void LJJIJL();

    void LJJIJLIJ();

    void LJJIL(FragmentActivity fragmentActivity, boolean z);

    void LJJIZ();

    int LJJJ(MateRelationStructData mateRelationStructData);

    boolean LJJJI(String str);

    void LJJJIL(C1857900yL3 c1857900yL3);

    Observable LJJJJ();

    void LJJJJI(C1I31 c1i31);

    DialogFragment LJJJJIZL(FragmentManager fragmentManager, Function0 function0);

    void LJJJJJ();

    long getOnboardingTimeStamp();

    boolean isExperimentOn();
}
