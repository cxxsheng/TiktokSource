package X;

import com.ss.android.ugc.aweme.usercenter.internal.model.SyncRequestType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EnT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C379440EnT {
    public boolean LIZ;
    public boolean LIZIZ;
    public boolean LIZLLL;
    public SyncRequestType LIZJ = SyncRequestType.Single;
    public int LJ = 10000;

    public final void LIZ(SyncRequestType syncRequestType) {
        Intrinsics.checkNotNullParameter(syncRequestType, "<set-?>");
        this.LIZJ = syncRequestType;
    }
}
