package X;

import android.content.Context;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Gqt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2349241Gqt {
    public final AudioManager LIZ;
    public AudioFocusRequest LIZIZ;

    public C2349241Gqt(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("audio");
        if (systemService != null) {
            this.LIZ = (AudioManager) systemService;
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.media.AudioManager");
    }
}
