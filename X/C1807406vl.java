package X;

import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06vl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1807406vl extends ExtendedToolbarButton.NetworkIcon {

    /* renamed from: t, reason: collision with root package name */
    public final boolean f1226t;
    public final List<String> u;
    public final String v;
    public final boolean w;
    public final String x;

    public final Object[] LJII() {
        return new Object[]{Boolean.valueOf(this.f1226t), this.u, this.v, Boolean.valueOf(this.w), this.x};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1807406vl) {
            return CheckNpe.checkEqual(((C1807406vl) obj).LJII(), LJII());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJII());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ExtendedToolbarButton$NetworkIconWithSwitch:%s,%s,%s,%s,%s", LJII());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1807406vl(String switchTitle, String switchId, List switchUrl, boolean z) {
        super(switchTitle, switchId, switchUrl, false);
        Intrinsics.checkNotNullParameter(switchUrl, "switchUrl");
        Intrinsics.checkNotNullParameter(switchTitle, "switchTitle");
        Intrinsics.checkNotNullParameter(switchId, "switchId");
        this.f1226t = z;
        this.u = switchUrl;
        this.v = switchTitle;
        this.w = false;
        this.x = switchId;
    }
}
