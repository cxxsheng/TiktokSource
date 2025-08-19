package X;

import com.bytedance.android.livesdk.interactivity.api.chatchannel.ContainerType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r5W, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1579190r5W {
    public final ContainerType LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;
    public final boolean LJI;
    public final List<String> LJII;
    public final boolean LJIIIIZZ;
    public final boolean LJIIIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ), Boolean.valueOf(this.LJFF), Boolean.valueOf(this.LJI), this.LJII, Boolean.valueOf(this.LJIIIIZZ), Boolean.valueOf(this.LJIIIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1579190r5W) {
            return CheckNpe.checkEqual(((C1579190r5W) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IChatChannelManager$Config:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1579190r5W(ContainerType containerType, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, List<String> greetingEmojiNames, boolean z7, boolean z8) {
        Intrinsics.checkNotNullParameter(containerType, "containerType");
        Intrinsics.checkNotNullParameter(greetingEmojiNames, "greetingEmojiNames");
        this.LIZ = containerType;
        this.LIZIZ = z;
        this.LIZJ = z2;
        this.LIZLLL = z3;
        this.LJ = z4;
        this.LJFF = z5;
        this.LJI = z6;
        this.LJII = greetingEmojiNames;
        this.LJIIIIZZ = z7;
        this.LJIIIZ = z8;
    }
}
