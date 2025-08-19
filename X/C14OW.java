package X;

import android.content.Context;
import com.bytedance.android.livesdkapi.game_ws.ILiveWsListener;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14OW, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C14OW {
    public static C2229161C6l LIZ(Context context, String url, ILiveWsListener listener, Long l, int i) {
        Boolean bool;
        boolean zBooleanValue;
        long jLongValue = 10;
        if ((i & 8) != 0) {
            l = 10L;
        }
        Integer num = null;
        if ((i & 16) != 0) {
            bool = Boolean.TRUE;
        } else {
            bool = null;
        }
        int iIntValue = 3;
        if ((i & 32) != 0) {
            num = 3;
        }
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (l != null) {
            jLongValue = l.longValue();
        }
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = true;
        }
        if (num != null) {
            iIntValue = num.intValue();
        }
        return new C2229161C6l(new C14OV(url, context, listener, jLongValue, zBooleanValue, iIntValue));
    }
}
