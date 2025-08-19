package X;

import android.content.Context;
import android.database.ContentObserver;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0HDX, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HDX extends ContentObserver {
    public static final String[] LJ = {"screenshot", "screen_shot", "screen-shot", "screen shot", "screencapture", "screen_capture", "screen-capture", "screen capture", "screencap", "screen_cap", "screen-cap", "screen cap"};
    public final Function0<Unit> LIZ;
    public final Context LIZIZ;
    public int LIZJ;
    public long LIZLLL;
    public AsyncContext _async_context;

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            LIZ(z);
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0HDX(Function0<Unit> onScreenshot) {
        super(null);
        Intrinsics.checkNotNullParameter(onScreenshot, "onScreenshot");
        this.LIZ = onScreenshot;
        this.LIZIZ = AppContextManager.INSTANCE.getApplicationContext();
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00fb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(boolean r25) {
        /*
            Method dump skipped, instructions count: 259
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0HDX.LIZ(boolean):void");
    }
}
