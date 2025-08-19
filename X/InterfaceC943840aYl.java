package X;

import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.android.livesdkapi.xlive.XLivePlayerViewConfig;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0aYl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public interface InterfaceC943840aYl {
    LivePlayerView LIZ();

    void LIZIZ(String str);

    void LIZJ(String str, Map<String, ? extends Object> map);

    ILivePlayerClient LIZLLL();

    void LJ(String str);

    void LJFF(String str);

    LivePlayerView LJI();

    void LJII();

    void LJIIIIZZ(Function1<? super LifecycleOwner, Unit> function1);

    XLivePlayerViewConfig config();

    void destroy();

    void onAttach();

    void onDetach();

    void pause();

    void play();

    void stop();
}
