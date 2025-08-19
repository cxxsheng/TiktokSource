package X;

import com.bytedance.android.livesdk.config.LIVE_CHANNEL_AUDIO_DOWNGRADE_SWITCH;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.ChannelLinkState;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.ChannelLinkStateEvent;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r80, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1580730r80 {
    public final long LIZ;
    public final InterfaceC1580760r83 LIZIZ;
    public final InterfaceC1580770r84 LIZJ;
    public ChannelLinkState LIZLLL;

    public final void onEvent(ChannelLinkStateEvent event) {
        Integer value;
        boolean z;
        Intrinsics.checkNotNullParameter(event, "event");
        int i = C1580740r81.LIZIZ[this.LIZLLL.ordinal()];
        boolean z2 = false;
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    int i2 = C1580740r81.LIZ[event.ordinal()];
                    if (i2 != 1 && i2 != 2 && i2 != 3) {
                        if (i2 != 9) {
                            switch (i2) {
                                case 11:
                                case 12:
                                case 13:
                                case 14:
                                case 15:
                                    Boolean.TRUE.booleanValue();
                                    this.LIZLLL = ChannelLinkState.Idle;
                                    this.LIZJ.x31(this.LIZ, event);
                                    return;
                                default:
                                    return;
                            }
                        }
                        this.LIZJ.Kt(this.LIZ, event);
                        return;
                    }
                    boolean zGL = this.LIZIZ.GL(this.LIZ);
                    boolean z3 = !this.LIZIZ.isBackground();
                    if (zGL && z3) {
                        z2 = true;
                    }
                    Boolean boolValueOf = Boolean.valueOf(z2);
                    if (!boolValueOf.booleanValue()) {
                        return;
                    }
                    boolValueOf.booleanValue();
                    this.LIZLLL = ChannelLinkState.Resumed;
                    this.LIZJ.sW(this.LIZ, event);
                    return;
                }
                throw new NoWhenBranchMatchedException();
            }
            switch (C1580740r81.LIZ[event.ordinal()]) {
                case 7:
                case 8:
                case 9:
                    Boolean.TRUE.booleanValue();
                    this.LIZLLL = ChannelLinkState.Started;
                    this.LIZJ.Kt(this.LIZ, event);
                    return;
                case 10:
                case 11:
                case 12:
                case 13:
                case 14:
                case 15:
                    Boolean.TRUE.booleanValue();
                    this.LIZLLL = ChannelLinkState.Idle;
                    this.LIZJ.Kt(this.LIZ, event);
                    this.LIZJ.x31(this.LIZ, event);
                    return;
                default:
                    return;
            }
        }
        switch (C1580740r81.LIZ[event.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                boolean zGL2 = this.LIZIZ.GL(this.LIZ);
                boolean zK91 = this.LIZIZ.K91(this.LIZ);
                boolean z4 = !this.LIZIZ.isBackground();
                boolean zYP0 = this.LIZIZ.YP0();
                boolean zEF0 = this.LIZIZ.eF0(this.LIZ);
                boolean zYW0 = this.LIZIZ.yW0();
                LIVE_CHANNEL_AUDIO_DOWNGRADE_SWITCH live_channel_audio_downgrade_switch = LIVE_CHANNEL_AUDIO_DOWNGRADE_SWITCH.INSTANCE;
                Integer value2 = live_channel_audio_downgrade_switch.getValue();
                if ((value2 != null && value2.intValue() == 0) || ((value = live_channel_audio_downgrade_switch.getValue()) != null && value.intValue() == 1)) {
                    z = true;
                } else {
                    z = false;
                }
                if (zGL2 && zK91 && z4 && zEF0 && zYP0 && !zYW0 && z) {
                    z2 = true;
                }
                Boolean boolValueOf2 = Boolean.valueOf(z2);
                if (!boolValueOf2.booleanValue()) {
                    return;
                }
                boolValueOf2.booleanValue();
                this.LIZLLL = ChannelLinkState.Resumed;
                this.LIZJ.Dd0(this.LIZ, event);
                this.LIZJ.sW(this.LIZ, event);
                return;
            default:
                return;
        }
    }

    public C1580730r80(long j, InterfaceC1580760r83 bridge, InterfaceC1580770r84 callback) {
        Intrinsics.checkNotNullParameter(bridge, "bridge");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = j;
        this.LIZIZ = bridge;
        this.LIZJ = callback;
        this.LIZLLL = ChannelLinkState.Idle;
    }
}
