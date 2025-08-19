package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rH8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1586390rH8 {

    @SerializedName("link_waiting_panel_icon")
    public final String LIZ;

    @SerializedName("link_waiting_toolbar_icon")
    public final String LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1586390rH8) {
            return CheckNpe.checkEqual(((C1586390rH8) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ChannelLinkWebpResConfig:%s,%s", LIZIZ());
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public C1586390rH8() {
        this("https://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/ttlive_room_channel_link_waiting_panel_icon.webp", "https://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/ttlive_room_channel_link_waiting_toolbar_icon.webp");
    }

    public C1586390rH8(String linkWaitingPanelIcon, String linkWaitingToolbarIcon) {
        Intrinsics.checkNotNullParameter(linkWaitingPanelIcon, "linkWaitingPanelIcon");
        Intrinsics.checkNotNullParameter(linkWaitingToolbarIcon, "linkWaitingToolbarIcon");
        this.LIZ = linkWaitingPanelIcon;
        this.LIZIZ = linkWaitingToolbarIcon;
    }
}
