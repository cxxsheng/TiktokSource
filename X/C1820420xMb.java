package X;

import android.app.PendingIntent;
import android.content.Intent;
import android.net.Uri;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xMb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1820420xMb {
    public final int LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final Uri LIZLLL;
    public final int LJ;
    public final ArrayList<Long> LJFF;
    public final boolean LJI;
    public final PendingIntent LJII;
    public final Intent LJIIIIZZ;
    public final Intent LJIIIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, this.LIZJ, this.LIZLLL, Integer.valueOf(this.LJ), this.LJFF, Boolean.valueOf(this.LJI), this.LJII, this.LJIIIIZZ, this.LJIIIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1820420xMb) {
            return CheckNpe.checkEqual(((C1820420xMb) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("XrNotificationUtils$NotificationParams:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1820420xMb(int i, String title, String content, Uri sound, int i2, ArrayList vibrateArray, PendingIntent pendingIntent, Intent acceptIntent, Intent fullScreenIntent) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(sound, "sound");
        Intrinsics.checkNotNullParameter(vibrateArray, "vibrateArray");
        Intrinsics.checkNotNullParameter(pendingIntent, "pendingIntent");
        Intrinsics.checkNotNullParameter(acceptIntent, "acceptIntent");
        Intrinsics.checkNotNullParameter(fullScreenIntent, "fullScreenIntent");
        this.LIZ = i;
        this.LIZIZ = title;
        this.LIZJ = content;
        this.LIZLLL = sound;
        this.LJ = i2;
        this.LJFF = vibrateArray;
        this.LJI = false;
        this.LJII = pendingIntent;
        this.LJIIIIZZ = acceptIntent;
        this.LJIIIZ = fullScreenIntent;
    }
}
