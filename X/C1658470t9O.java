package X;

import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;

/* renamed from: X.0t9O, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1658470t9O {
    public static final C1658480t9P LIZ = new InterfaceC1668180tP3() { // from class: X.0t9P
        public static final /* synthetic */ int LIZJ = 0;
        public boolean LIZ;
        public final Keva LIZIZ = Keva.getRepo("pinch_background_play_record");

        @Override // X.InterfaceC1668180tP3
        public final boolean LIZLLL() {
            return this.LIZ;
        }

        @Override // X.InterfaceC1668180tP3
        public final void LJ() {
            TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_pinch_background_mode", EventMapBuilder.newBuilder().builder(), "com.ss.android.ugc.aweme.pinch.MobPinchBgHelperImpl", "com.ss.android.ugc.aweme.pinch.MobPinchBgHelperImpl", "mobEnterPinchBgMode", "()V", "0");
        }

        @Override // X.InterfaceC1668180tP3
        public final void LJFF(boolean z) {
            this.LIZ = z;
        }

        @Override // X.InterfaceC1668180tP3
        public final void LIZ(long j) {
            this.LIZIZ.storeLong("pinch_background_play_exit_time", j);
        }

        @Override // X.InterfaceC1668180tP3
        public final void LIZJ(long j) {
            this.LIZIZ.storeLong("pinch_background_play_enter_time", j);
        }

        @Override // X.InterfaceC1668180tP3
        public final void LIZIZ(boolean z) {
            long j = this.LIZIZ.getLong("pinch_background_play_exit_time", 0L) - this.LIZIZ.getLong("pinch_background_play_enter_time", 0L);
            if (j <= 0) {
                return;
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("dutation", j);
            eventMapBuilderNewBuilder.appendParam("is_small_window", z ? 1 : 0);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("pinch_background_mode_duration", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.pinch.MobPinchBgHelperImpl", "com.ss.android.ugc.aweme.pinch.MobPinchBgHelperImpl", "mobPinchBgModeLastTime", "(Z)V", "0");
            LIZJ(0L);
            LIZ(0L);
        }
    };
}
