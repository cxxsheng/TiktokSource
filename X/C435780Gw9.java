package X;

import android.os.Handler;
import android.os.Looper;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;

/* renamed from: X.0Gw9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C435780Gw9 {
    public static Handler LIZ(Looper looper) {
        return AsyncStackHandler.createAsync(looper);
    }
}
