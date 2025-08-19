package X;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zWC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1903250zWC {
    public final Function0<String> LIZ;
    public final Function0<String> LIZIZ;
    public final Function0<String> LIZJ;
    public final Function0<String> LIZLLL;
    public final Function0<String> LJ;
    public final Function0<Boolean> LJFF;

    public C1903250zWC(Function0<String> groupName, Function0<String> channelName, Function0<String> bundleName, Function0<String> cdnSchema, Function0<String> backupScript, Function0<Boolean> forceBackup) {
        Intrinsics.checkNotNullParameter(groupName, "groupName");
        Intrinsics.checkNotNullParameter(channelName, "channelName");
        Intrinsics.checkNotNullParameter(bundleName, "bundleName");
        Intrinsics.checkNotNullParameter(cdnSchema, "cdnSchema");
        Intrinsics.checkNotNullParameter(backupScript, "backupScript");
        Intrinsics.checkNotNullParameter(forceBackup, "forceBackup");
        this.LIZ = groupName;
        this.LIZIZ = channelName;
        this.LIZJ = bundleName;
        this.LIZLLL = cdnSchema;
        this.LJ = backupScript;
        this.LJFF = forceBackup;
    }
}
