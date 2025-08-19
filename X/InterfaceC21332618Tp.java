package X;

import android.content.Context;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import java.util.List;
import kotlin.Pair;
import org.json.JSONObject;

/* renamed from: X.18Tp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public interface InterfaceC21332618Tp {
    boolean LIZ(String str);

    Long LIZIZ(String str);

    String LIZJ(VideoUrlModel videoUrlModel);

    void LIZLLL();

    void LJ();

    C18TA LJFF(String str);

    void LJI();

    void LJII(String str);

    boolean LJIIIIZZ(String str, List<String> list);

    Pair LJIIIZ(String str);

    String LJIIJ(JSONObject jSONObject);

    String LJIIJJI(String str, String str2, String str3, boolean z);

    InterfaceC1569450qpo LJIIL();

    Aweme LJIILIIL(String str, boolean z);

    boolean LJIILJJIL(String str);

    void LJIILL(InterfaceC1569450qpo interfaceC1569450qpo);

    List<String> LJIILLIIL(List<String> list);

    void LJIIZILJ(Context context, List<String> list);

    void preload(List<? extends Aweme> list);
}
