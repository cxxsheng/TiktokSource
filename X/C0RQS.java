package X;

import android.app.Activity;
import android.content.Context;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import io.reactivex.Observable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0RQS, reason: invalid class name */
/* loaded from: classes9.dex */
public interface C0RQS {
    String LIZ(UrlModel urlModel, String str);

    void LIZLLL();

    String LJFF(String str);

    String LJII();

    void LJIIIIZZ(String str, InterfaceC1347030l34 interfaceC1347030l34, Integer num);

    MusicModel LJIIL(AVMusic aVMusic);

    void LJIILLIIL();

    void LJIJ(boolean z);

    String LJIJJLI(AVMusic aVMusic);

    boolean LJIL();

    AVMusic LJJII(MusicModel musicModel);

    void LJJIIZ(Activity activity, boolean z, Function0<Unit> function0);

    void LJJIIZI(boolean z);

    int LJJJI(String str);

    long LJJJIL();

    boolean LJJJJJ(AVMusic aVMusic, Context context);

    boolean LJJJJLI(AVMusic aVMusic);

    void LJJJJLL(Context context, String str, UrlModel urlModel, C0RQL c0rql);

    int LJJJJZI(AVMusic aVMusic, String str);

    void LJJJLIIL(Context context, AVMusic aVMusic, int i, boolean z, C1DR4 c1dr4);

    boolean LJJJLL();

    void LJJJLZIJ(Activity activity, String str, String str2, Function0<Unit> function0);

    void LJJJZ(Context context, MusicModel musicModel, C0RQN c0rqn);

    Observable queryMusicById(String str);
}
