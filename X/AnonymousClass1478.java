package X;

import android.app.DialogFragment;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.xrtc.api.proxy.TogetherFeedActivityCallback;
import com.bytedance.android.xrtc.api.proxy.TogetherFeedActivityInfo;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* renamed from: X.1478, reason: invalid class name */
/* loaded from: classes36.dex */
public interface AnonymousClass1478 {
    DialogFragment LIZ(Long l, String str, String str2, Boolean bool);

    boolean LIZIZ();

    C1ISE LIZJ();

    void LIZLLL();

    boolean LJ();

    void LJFF(String str, String str2, TogetherFeedActivityCallback togetherFeedActivityCallback);

    void LJI(TogetherFeedActivityInfo togetherFeedActivityInfo, AnonymousClass1488 anonymousClass1488);

    int LJII();

    void LJIIIIZZ(ViewGroup viewGroup, FragmentActivity fragmentActivity, String str);

    void LJIIL(String str, Integer num, Boolean bool, HashMap<String, String> map);

    ArrayList<Integer> LJIILIIL();

    long LJIILJJIL();

    List<String> LJIILL();

    void LJIILLIIL(int i, int i2);

    boolean LJIIZILJ();

    void LJIJ();

    boolean LJIJI();

    boolean LJIJJ();

    void LJIJJLI(Fragment fragment);

    boolean LJIL();

    void LJJ(boolean z, int i, Observer<Long> observer);

    String LJJI();

    boolean LJJIFFI();

    String LJJII();

    long LJJIII();

    boolean LJJIIJ();

    View getMicrophoneViewExternal();

    String getRoomId();

    void onEnterCleanModeEvent(boolean z);

    void onRequestLandscape();

    void updatePinchMode(boolean z);

    void updateTextureViewVisible(boolean z);
}
