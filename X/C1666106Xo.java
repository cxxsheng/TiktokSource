package X;

import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayDataContext;
import com.bytedance.android.livesdk.chatroom.vs_base.util.DataCenterExtensionsKt;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;

/* renamed from: X.06Xo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1666106Xo {
    public static final /* synthetic */ int LIZIZ = 0;
    public final DataCenter LIZ;

    public final int LIZ() {
        if (this.LIZ == null) {
            return 0;
        }
        if (PadConfigUtils.LIZLLL()) {
            return 4;
        }
        PadConfigUtils.LIZJ();
        if (DataCenterExtensionsKt.LIZLLL(this.LIZ, true)) {
            return 1;
        }
        if (DataCenterExtensionsKt.LIZLLL(this.LIZ, true)) {
            return 0;
        }
        return 2;
    }

    public final float LIZIZ() {
        InterfaceC1702406ep<Float> interfaceC1702406epFl1;
        Float value;
        InterfaceC1702406ep<Float> interfaceC1702406epFl12;
        Float value2;
        InterfaceC1702406ep<Float> interfaceC1702406epFl13;
        Float value3;
        int iLIZ = LIZ();
        float fFloatValue = 74.0f;
        if (iLIZ != 3) {
            if (iLIZ != 5) {
                if (iLIZ != 7) {
                    return 15.0f;
                }
                C1704406f9 c1704406f9 = ReplayDataContext.Q;
                DataCenter dataCenter = this.LIZ;
                c1704406f9.getClass();
                ReplayDataContext replayDataContextLIZIZ = C1704406f9.LIZIZ(dataCenter);
                if (replayDataContextLIZIZ != null && (interfaceC1702406epFl13 = replayDataContextLIZIZ.fl1()) != null && (value3 = interfaceC1702406epFl13.getValue()) != null) {
                    fFloatValue = value3.floatValue();
                }
                fFloatValue += 15.0f;
            } else {
                C1704406f9 c1704406f92 = ReplayDataContext.Q;
                DataCenter dataCenter2 = this.LIZ;
                c1704406f92.getClass();
                ReplayDataContext replayDataContextLIZIZ2 = C1704406f9.LIZIZ(dataCenter2);
                if (replayDataContextLIZIZ2 != null && (interfaceC1702406epFl12 = replayDataContextLIZIZ2.fl1()) != null && (value2 = interfaceC1702406epFl12.getValue()) != null) {
                    fFloatValue = value2.floatValue();
                }
            }
            return (fFloatValue + 20.0f) - 8.0f;
        }
        C1704406f9 c1704406f93 = ReplayDataContext.Q;
        DataCenter dataCenter3 = this.LIZ;
        c1704406f93.getClass();
        ReplayDataContext replayDataContextLIZIZ3 = C1704406f9.LIZIZ(dataCenter3);
        if (replayDataContextLIZIZ3 != null && (interfaceC1702406epFl1 = replayDataContextLIZIZ3.fl1()) != null && (value = interfaceC1702406epFl1.getValue()) != null) {
            fFloatValue = value.floatValue();
        }
        return 15.0f + fFloatValue;
    }

    public C1666106Xo(DataCenter dataCenter) {
        this.LIZ = dataCenter;
    }
}
