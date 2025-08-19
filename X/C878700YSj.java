package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.o.oplayer.client.player.DPlayerState;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0YSj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C878700YSj {
    public static volatile int LIZ = -1;

    public static final boolean LIZ(DPlayerState dPlayerState) {
        if (dPlayerState != DPlayerState.STATE_PREPARE && dPlayerState != DPlayerState.STATE_PLAYING && dPlayerState != DPlayerState.STATE_BUFFERING) {
            return false;
        }
        return true;
    }

    public static final String LIZIZ(Class<? extends Object> cls) {
        Intrinsics.checkNotNullParameter(cls, "<this>");
        try {
            String name = cls.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            return StringsKt__StringsKt.substringAfterLast$default(name, ".", (String) null, 2, (Object) null);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.o.opl.uti.opl2", "sim1na", "java/lang/Throwable", ProfileManager.VERSION);
            String name2 = cls.getName();
            Intrinsics.checkNotNull(name2);
            return name2;
        }
    }
}
