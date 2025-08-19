package X;

import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarBubble;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;

/* renamed from: X.06gO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public interface InterfaceC1712106gO {
    void LIZ(LifecycleOwner lifecycleOwner, Function0<Unit> function0);

    C1863207Bj LIZIZ(int i, int i2, Context context, List list, Function1 function1);

    boolean LIZJ(String str);

    boolean LIZLLL(String str);

    boolean LJFF(boolean z);

    void LJII();

    C1806206vZ LJIIIIZZ(ExtendedToolbarButton extendedToolbarButton, List list);

    void LJIIIZ(LifecycleOwner lifecycleOwner, Function3<? super Uri, ? super Integer, ? super DialogInterface.OnDismissListener, Unit> function3);

    void LJIIJ(String str);

    void LJIIJJI(List<String> list);

    ToolbarBubble M4(Context context, View view);
}
