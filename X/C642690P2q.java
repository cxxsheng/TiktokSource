package X;

import com.bytedance.live.livelink.kmp.impl.extend.ExtendContext;
import com.bytedance.live.livelink.kmp.impl.extend.subroom.RtcBusinessType;
import com.ss.bytertc.engine.type.RoomProfile;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0P2q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C642690P2q implements C0P5T, C0P4R {
    public final ExtendContext LIZ;

    @Override // X.C0P4R
    public final ExtendContext LIZJ() {
        return this.LIZ;
    }

    public C642690P2q(ExtendContext extendContext) {
        Intrinsics.checkNotNullParameter(extendContext, "extendContext");
        this.LIZ = extendContext;
    }

    @Override // X.C0P5T
    public final void LIZ(String str, String str2) {
        String str3 = str;
        String str4 = "";
        if (str3 == null) {
            str3 = "";
        }
        if (str2 != null) {
            str4 = str2;
        }
        C642490P1w.LIZ(new C0P28(str3, str4, RoomProfile.CLOUD_GAME, false, false, false, false, false, RtcBusinessType.PK_CLOUD_GAME), this, null);
    }
}
