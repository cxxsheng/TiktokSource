package X;

import android.os.Message;
import com.bytedance.common.utility.collection.WeakHandler;
import com.ss.android.ugc.aweme.lynx.LongVideoPlayerCore;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tuG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1687530tuG implements WeakHandler.IHandler {
    public static final /* synthetic */ int c = 0;
    public final LongVideoPlayerCore a;
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 536));

    public C1687530tuG(LongVideoPlayerCore longVideoPlayerCore) {
        this.a = longVideoPlayerCore;
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message msg) {
        LongVideoPlayerCore longVideoPlayerCore;
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (msg.what == 16 && (longVideoPlayerCore = this.a) != null) {
            longVideoPlayerCore.LIZIZ();
        }
    }
}
