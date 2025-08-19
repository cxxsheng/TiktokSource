package X;

import com.bytedance.android.livesdkapi.room.handler.toolbar.ResKeyEnum;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07B7, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07B7 {
    public static final C07B8 LIZIZ(ResKeyEnum resKeyEnum) {
        Intrinsics.checkNotNullParameter(resKeyEnum, "<this>");
        return new C07B8(resKeyEnum, null);
    }

    public static final C07B8 LIZ(ResKeyEnum resKeyEnum, Object obj) {
        Intrinsics.checkNotNullParameter(resKeyEnum, "<this>");
        if (obj != null) {
            return new C07B8(resKeyEnum, new C07BE(obj));
        }
        return new C07B8(resKeyEnum, null);
    }
}
