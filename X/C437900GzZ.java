package X;

import android.content.Context;
import android.media.AudioManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GzZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C437900GzZ {
    public final Context LIZ;
    public InterfaceC437890GzY LIZIZ;
    public C437880GzX LIZJ;
    public final AudioManager LIZLLL;

    public C437900GzZ(Context mContext) {
        AudioManager audioManager;
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        this.LIZ = mContext;
        Object systemService = mContext.getSystemService("audio");
        if (systemService instanceof AudioManager) {
            audioManager = (AudioManager) systemService;
        } else {
            audioManager = null;
        }
        this.LIZLLL = audioManager;
    }
}
