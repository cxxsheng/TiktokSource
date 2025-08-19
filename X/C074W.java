package X;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.room.state.IRoomState;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.functions.Function0;

/* renamed from: X.074W, reason: invalid class name */
/* loaded from: classes34.dex */
public interface C074W {
    int LIZ();

    int LIZIZ();

    String LIZJ();

    String LIZLLL();

    HashMap<String, String> LJFF(Episode episode, Map<String, String> map);

    C071S LJII(Bundle bundle, Fragment fragment, String str, String str2, C18365071c c18365071c, DataCenter dataCenter);

    int LJIIIIZZ();

    int LJIIIZ();

    C074U LJIIJ(Bundle bundle);

    int LJIIJJI();

    int LJIILIIL();

    int LJIILJJIL();

    void LJIILL(FragmentActivity fragmentActivity, String str);

    String LJIILLIIL();

    int LJIIZILJ();

    String LJIJ();

    int LJIJI();

    void LJIJJ(int i, int i2, String str);

    int LJIL();

    String LJJ();

    int LJJI();

    InterfaceC18441074a LJJIFFI();

    InterfaceC18451074k LJJII();

    int LJJIIJ();

    int LJJIIJZLJL();

    String LJJIIZ();

    int LJJIIZI();

    String LJJIJIIJI();

    void LJJIJIIJIL();

    C074Z LJJIJIL();

    String LJJIJL();

    IRoomState LJJIJLIJ(boolean z, Bundle bundle, Episode episode, Map map, Map map2, Function0 function0);

    String LJJIL();

    int LJJIZ();

    String getPlaying();
}
