package X;

import android.content.ComponentName;
import android.media.AudioManager;
import java.util.HashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.074D, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C074D {
    public static final AudioManager LIZ;
    public static final ComponentName LIZIZ;
    public static final Set<AudioManager.OnAudioFocusChangeListener> LIZJ;
    public static final C074E LIZLLL;

    static {
        Object systemService = C1621630sBy.LJI().getSystemService("audio");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        LIZ = (AudioManager) systemService;
        LIZIZ = new ComponentName(C1621630sBy.LJI().getPackageName(), C1CA8.class.getName());
        LIZJ = new HashSet();
        LIZLLL = C074E.a;
    }
}
