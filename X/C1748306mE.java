package X;

import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.livesdk.action.ActionMethod;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import kotlin.jvm.internal.Intrinsics;

@ActionMethod("webcast_inroom_share")
/* renamed from: X.06mE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1748306mE extends AbstractC1429590nCE<Void> {
    public Room LIZJ;
    public IUser LIZLLL;
    public boolean LJ;

    public final Room LJ() {
        Room room = this.LIZJ;
        if (room != null) {
            return room;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mRoom");
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x005e  */
    @Override // X.AbstractC1429590nCE
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(final java.util.Map<java.lang.String, java.lang.Object> r11) {
        /*
            Method dump skipped, instructions count: 552
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1748306mE.LIZJ(java.util.Map):void");
    }
}
