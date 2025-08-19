package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CHd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C315220CHd {
    public static final /* synthetic */ int LJ = 0;
    public final IBaseUser LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final C315290CHk LIZLLL;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C315220CHd) {
            return CheckNpe.checkEqual(((C315220CHd) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LinkCurrentUserMergeData:%s,%s,%s,%s", LIZIZ());
    }

    public C315220CHd(IBaseUser user, int i, int i2, C315290CHk rtcLocalUserInfo) {
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(rtcLocalUserInfo, "rtcLocalUserInfo");
        this.LIZ = user;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = rtcLocalUserInfo;
    }

    public static C315220CHd LIZ(C315220CHd c315220CHd, int i, int i2, C315290CHk rtcLocalUserInfo, int i3) {
        IBaseUser user;
        if ((i3 & 1) != 0) {
            user = c315220CHd.LIZ;
        } else {
            user = null;
        }
        if ((i3 & 2) != 0) {
            i = c315220CHd.LIZIZ;
        }
        if ((i3 & 4) != 0) {
            i2 = c315220CHd.LIZJ;
        }
        if ((i3 & 8) != 0) {
            rtcLocalUserInfo = c315220CHd.LIZLLL;
        }
        c315220CHd.getClass();
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(rtcLocalUserInfo, "rtcLocalUserInfo");
        return new C315220CHd(user, i, i2, rtcLocalUserInfo);
    }
}
