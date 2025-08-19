package X;

import android.content.Context;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0FPi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public interface InterfaceC393790FPi {
    void LIZ(String str, boolean z, boolean z2, boolean z3, IRequestListener<String> iRequestListener);

    boolean LIZIZ(Conversation conversation);

    void LIZJ(String str, IRequestListener<String> iRequestListener);

    void LIZLLL(Context context, String str, String str2, Function0<Unit> function0);

    void LJ(Context context, String str, Conversation conversation, Function0 function0, Function0 function02);

    void LJFF(Context context, boolean z, String str, Function0 function0);
}
