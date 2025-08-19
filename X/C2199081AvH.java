package X;

import android.content.Context;
import com.ss.android.ugc.aweme.player.player.ttvideoengine.TTMediaPlayer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AvH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2199081AvH {
    public final TTMediaPlayer LIZ(Context context, InterfaceC2199061AvF listener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(listener, "listener");
        return new TTMediaPlayer(context, listener);
    }
}
