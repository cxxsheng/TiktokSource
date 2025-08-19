package X;

import android.content.Context;
import android.net.Uri;
import android.webkit.WebView;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.anniex.web.AnnieXWebKit;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.sdk.xbridge.cn.protocol.MethodFinder;
import io.reactivex.Observable;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* renamed from: X.0nfl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public interface InterfaceC1447900nfl {
    C657570Pk0 LIZ();

    void LIZIZ(boolean z);

    InterfaceC659480Pn5 LIZJ();

    boolean LIZLLL(int i);

    void LJFF(Context context, boolean z);

    InterfaceC1433380nIL LJII();

    C1449060nhd LJIIIIZZ();

    void LJIIIZ(C1445180nbN c1445180nbN);

    C657550Pjy LJIIJ();

    void LJIIJJI(Context context, String str, Error error);

    Observable<Integer> LJIILIIL();

    InterfaceC1438010nPo LJIILJJIL();

    void LJIILL(Context context, InterfaceC639450Ovs interfaceC639450Ovs, boolean z, Function0<Unit> function0, Function0<Unit> function02);

    int LJIILLIIL(InterfaceC639450Ovs interfaceC639450Ovs);

    InterfaceC314930CGa createDigitAvatarPreView(Context context);

    InterfaceC314190CDe createLinkInRoomView(InterfaceC639450Ovs interfaceC639450Ovs, Context context, int i);

    C0C78 createLinkVideoView(Context context, C312720C7n c312720C7n, String str, boolean z);

    InterfaceC313390CAc createVideoTalkView(Context context, String str, boolean z, boolean z2, boolean z3, C0PL2 c0pl2);

    C0CDJ createVoiceRoomVideoView(Context context, String str);

    String getLiveCoreVersion();

    <T> Class<T> getWidgetClass(int i);

    void init();

    InterfaceC670560QBv linkEffectHelper();

    AnnieXWebKit loadAnnieXWebKit(Context context, Uri uri, String str, MethodFinder methodFinder, Map<String, ? extends Object> map, Function2<? super String, ? super WebView, Void> function2, Function2<? super String, ? super Throwable, Void> function22);

    void markEnterSceneFromJsb(int i);

    void markPopupShown(int i);

    void openPosterGenerateDialog(Context context, C1410530mhU c1410530mhU);

    void openRoomChoosePVCountDialog(FragmentActivity fragmentActivity, Room room, LiveMode liveMode);

    void openRoomIntroDialog(FragmentActivity fragmentActivity, Room room, LiveMode liveMode, Long l, C1442240nWd c1442240nWd, Function1<? super C1442240nWd, Unit> function1, Function1<? super Boolean, Unit> function12);

    void openRoomIntroMediaDialog(FragmentActivity fragmentActivity, Room room, LiveMode liveMode);

    Object provideToolbarBehavior(int i, List<? extends Object> list);

    void showAddAnchorShowDialog(Context context, int i, int i2, InterfaceC1369305Hk interfaceC1369305Hk);
}
