package X;

import android.net.Uri;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.livesdk.chatroom.vs_inject_api.model.SendReplayTextEvent;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.disposables.Disposable;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;

/* renamed from: X.06jY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public interface InterfaceC1731706jY {
    void LIZ(Episode episode, Map<String, String> map);

    void LIZIZ(long j, String str, Bundle bundle);

    void LIZJ(long j, String str, String str2);

    Disposable LIZLLL(Function5<? super Integer, ? super Integer, ? super Integer, ? super String, Object, Unit> function5);

    void LJFF(String str, SendReplayTextEvent.Sender sender, Map<String, ? extends Object> map);

    Disposable LJII(Function1<? super String, Unit> function1);

    void LJIIIIZZ();

    void LJIIIZ(LifecycleOwner lifecycleOwner, Function3<? super Integer, ? super Integer, ? super KeyEvent, Unit> function3);

    void LJIIJ();

    void LJIIJJI(int i, KeyEvent keyEvent);

    Disposable LJIILIIL(Function1<Object, Unit> function1);

    void LJIILJJIL(LifecycleOwner lifecycleOwner, Function0<Unit> function0);

    void LJIILL();

    Disposable LJIILLIIL(Function1<? super C070G, Unit> function1);

    void LJIIZILJ(LifecycleOwner lifecycleOwner, Function1<? super Uri, Unit> function1);

    Disposable LJIJ(Function6<? super Long, ? super String, ? super Bundle, ? super String, ? super Boolean, ? super Boolean, Unit> function6);

    Disposable LJIJI(Function1<? super SendReplayTextEvent, Unit> function1);

    void LJIJJ(SendReplayTextEvent sendReplayTextEvent, boolean z);

    void LJIL(DataCenter dataCenter);

    void LJJ();

    void LJJI(boolean z);

    Disposable LJJIFFI(Function4<? super Boolean, ? super Integer, ? super String, ? super Boolean, Unit> function4);
}
