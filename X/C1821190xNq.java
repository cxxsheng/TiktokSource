package X;

import com.bytedance.ies.abmock.annotations.ConfigKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.google.gson.annotations.SerializedName;

@ConfigKey("rtv_stream_monitor_config")
/* renamed from: X.0xNq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1821190xNq {
    public static final C1821190xNq LIZ = new C1821190xNq();

    @Group(isDefault = true)
    public static final C1821230xNu LIZIZ = new InterfaceC1817460xHp() { // from class: X.0xNu

        @SerializedName("mute_before_accept_enable")
        public final boolean LIZ;

        @SerializedName("stream_exception_check_enable")
        public final boolean LIZIZ = true;

        @SerializedName("overtime_interval")
        public final long LIZJ = 1000;

        @SerializedName("first_frame_state_error_check_enable")
        public final boolean LIZLLL;

        @SerializedName("first_frame_state_error_hangup_enable")
        public final boolean LJ;

        @Override // X.InterfaceC1817460xHp
        public final boolean LIZ() {
            return this.LIZ;
        }

        @Override // X.InterfaceC1817460xHp
        public final boolean LIZIZ() {
            return this.LJ;
        }
    };
}
