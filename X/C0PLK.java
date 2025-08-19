package X;

import android.content.Context;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.broadcast.liveexternalcast.LiveExternalByteSinkManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0PLK, reason: invalid class name */
/* loaded from: classes8.dex */
public interface C0PLK extends IService {
    C0PLR LJJJLIIL();

    void LJLIL(Context context, Function0 function0, Function0 function02, Function0 function03);

    void LLJ(C0PLR c0plr);

    void LLLIIIL(Context context, String str, String str2, Function1<? super Boolean, Unit> function1);

    void M0(Context context, Function0 function0, Function0 function02);

    C06K6 Q0();

    LiveExternalByteSinkManager W();
}
