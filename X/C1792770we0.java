package X;

import com.lynx.tasm.LynxError;
import com.lynx.tasm.behavior.ui.canvas.LynxHelium;
import com.ss.android.agilelogger.ALog;

/* renamed from: X.0we0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1792770we0 implements LynxHelium.ErrorHandler {
    public static final C1792770we0 LIZ = new C1792770we0();

    @Override // com.lynx.tasm.behavior.ui.canvas.LynxHelium.ErrorHandler
    public final void onReceivedError(LynxError lynxError) {
        ALog.e("LynxCanvas", lynxError.toString());
    }
}
