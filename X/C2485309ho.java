package X;

import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomGameData;
import com.bytedance.android.livesdkapi.depend.model.live.SandwichBorderInfo;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09ho, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2485309ho {
    public final float LIZ;
    public final float LIZIZ;
    public final float LIZJ;
    public final float LIZLLL;

    public final Object[] LIZJ() {
        return new Object[]{Float.valueOf(this.LIZ), Float.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ), Float.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2485309ho) {
            return CheckNpe.checkEqual(((C2485309ho) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SandwichBorderInfo:%s,%s,%s,%s", LIZJ());
    }

    @JvmStatic
    public static final C2485309ho LIZ(C09WR message) {
        Intrinsics.checkNotNullParameter(message, "message");
        C2452809cZ c2452809cZ = message.a;
        if (c2452809cZ != null) {
            return new C2485309ho((float) c2452809cZ.b, (float) c2452809cZ.c, (float) c2452809cZ.d, (float) c2452809cZ.e);
        }
        return null;
    }

    @JvmStatic
    public static final C2485309ho LIZIZ(Room room) {
        RoomGameData roomGameData;
        SandwichBorderInfo sandwichBorderInfo;
        if (room != null && (roomGameData = room.roomGameData) != null && (sandwichBorderInfo = roomGameData.getSandwichBorderInfo()) != null) {
            return new C2485309ho((float) sandwichBorderInfo.getTop(), (float) sandwichBorderInfo.getBottom(), (float) sandwichBorderInfo.getLeft(), (float) sandwichBorderInfo.getRight());
        }
        return null;
    }

    public C2485309ho(float f, float f2, float f3, float f4) {
        this.LIZ = f;
        this.LIZIZ = f2;
        this.LIZJ = f3;
        this.LIZLLL = f4;
    }
}
