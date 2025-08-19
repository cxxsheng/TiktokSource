package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.room.data.EndReason;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Avs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C282730Avs {
    public static void LIZ(WeakReference controllerRef) {
        Intrinsics.checkNotNullParameter(controllerRef, "controllerRef");
        C282680Avn c282680Avn = (C282680Avn) controllerRef.get();
        if (c282680Avn != null) {
            C282700Avp c282700Avp = c282680Avn.LIZIZ;
            if (c282700Avp != null) {
                c282700Avp.LIZLLL();
            }
            C282700Avp c282700Avp2 = c282680Avn.LIZJ;
            if (c282700Avp2 != null) {
                String str = c282700Avp2.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("VirtualContainer---forceExitRoom, roomId = ");
                String str2 = c282700Avp2.LIZIZ;
                String str3 = "";
                if (str2 == null) {
                    str2 = "";
                }
                sb.append(str2);
                sb.append(", uniqueKey = ");
                String str4 = c282700Avp2.LJI;
                if (str4 != null) {
                    str3 = str4;
                }
                sb.append(str3);
                sb.append(",hashcode = ");
                sb.append(c282700Avp2.hashCode());
                ALogger.i(str, StringBuilderCache.release(sb));
                c282700Avp2.LJFF.LIZJ(new C282930AwC(true, c282700Avp2.LIZIZ, EndReason.NEW_ROOM_CREATE.INSTANCE));
            }
            C282700Avp c282700Avp3 = c282680Avn.LIZJ;
            if (c282700Avp3 != null) {
                c282700Avp3.LIZLLL();
            }
            c282680Avn.release();
            Disposable disposable = c282680Avn.LIZLLL;
            if (disposable != null) {
                disposable.dispose();
            }
            c282680Avn.LIZLLL = null;
        }
    }
}
