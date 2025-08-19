package X;

import android.os.Bundle;
import com.tt.miniapphost.process.helper.AsyncIpcHandler;

/* renamed from: X.0HvQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C460810HvQ {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(AsyncIpcHandler asyncIpcHandler, int i) {
        Bundle bundle = new Bundle();
        bundle.putString("result", "fail");
        bundle.putInt("error_code", i);
        if (asyncIpcHandler != null) {
            asyncIpcHandler.callback(bundle);
        }
    }
}
