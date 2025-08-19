package X;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.discover.model.NationalTask;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import org.json.JSONObject;

/* renamed from: X.0kQh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public interface InterfaceC1323240kQh {
    void LIZ();

    void LIZIZ();

    void LIZJ(List<? extends Aweme> list);

    void LIZLLL(List<? extends Aweme> list);

    void LJ(View view);

    FrameLayout LJFF(Activity activity);

    void LJI(NationalTask nationalTask);

    void LJII(Aweme aweme, FragmentActivity fragmentActivity, String str, String str2, String str3, Challenge challenge, JSONObject jSONObject);

    void LJIIIIZZ(NationalTask nationalTask);

    void LJIIIZ(Context context, String str, String str2, Challenge challenge, NationalTask nationalTask, JSONObject jSONObject);

    FrameLayout LJIIJ(Activity activity);

    void LJIIJJI(NationalTask nationalTask);

    void LJIIL(Challenge challenge);

    void LJIILIIL(Activity activity, String str, String str2, String str3, NationalTask nationalTask);

    void LJIILJJIL(Activity activity, Aweme aweme, String str);

    void LJIILL(Activity activity, List<? extends Aweme> list, Aweme aweme);

    boolean LJIILLIIL(String str);

    void LJIIZILJ(Activity activity, List list, Aweme aweme, int i, Challenge challenge, C1328930kZs c1328930kZs);

    void addChallenge(Challenge challenge);

    String getSecUid();

    boolean openMiniApp(Context context, String str);

    void removeAVNationalTaskTips();

    void removeVideoBindMaterial();
}
