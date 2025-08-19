package X;

import android.net.Uri;
import com.bytedance.android.anniex.model.AnnieXLynxModel;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0c3C, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1001150c3C implements InterfaceC973870bLC {
    public final AnnieXLynxView a;
    public final AnnieXLynxModel b;
    public final Uri c;

    public final Object[] LIZ() {
        return new Object[]{this.a, this.b, this.c};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1001150c3C) {
            return CheckNpe.checkEqual(((C1001150c3C) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    @Override // X.InterfaceC973870bLC, X.InterfaceC995530bu8
    public final boolean isPreloadSuccess() {
        return true;
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AnniexContainer:%s,%s,%s", LIZ());
    }

    @Override // X.InterfaceC973870bLC
    public final void LJIILLIIL() {
        try {
            this.a.destroy();
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.gue.ly.AnniexContainer", "relasePreloadResource", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public C1001150c3C(AnnieXLynxView annieXLynxView, AnnieXLynxModel annieXLynxModel, Uri uri) {
        Intrinsics.checkNotNullParameter(annieXLynxView, "annieXLynxView");
        Intrinsics.checkNotNullParameter(annieXLynxModel, "annieXLynxModel");
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.a = annieXLynxView;
        this.b = annieXLynxModel;
        this.c = uri;
    }
}
