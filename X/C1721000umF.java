package X;

import android.app.Activity;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0umF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1721000umF implements InterfaceC1709380uTV {
    public final InterfaceC1728110uxi a;
    public final Function4<SessionInfo, String, Activity, Boolean, Unit> b;

    public final Object[] LIZ() {
        return new Object[]{this.a, this.b};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1721000umF) {
            return CheckNpe.checkEqual(((C1721000umF) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ChatProfileConfig:%s,%s", LIZ());
    }

    @Override // com.ss.android.ugc.aweme.rips.DI
    public final InjectionAware getInjectionAware() {
        return this.a.LJI();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1721000umF(InterfaceC1728110uxi ripsContext, Function4<? super SessionInfo, ? super String, ? super Activity, ? super Boolean, Unit> goChatDetail) {
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        Intrinsics.checkNotNullParameter(goChatDetail, "goChatDetail");
        this.a = ripsContext;
        this.b = goChatDetail;
    }
}
