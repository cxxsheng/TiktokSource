package X;

import com.bytedance.android.livesdk.chatroom.event.LiveEvent;
import com.bytedance.android.livesdk.rxbus.RxBus;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06qQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1774306qQ extends C1904207Rd {
    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C1774306qQ() {
        /*
            r9 = this;
            java.lang.String r5 = "画面镜像"
            r6 = 0
            com.bytedance.android.livesdk.sharedpref.PluginProperty<java.lang.Boolean> r0 = com.bytedance.android.livesdk.sharedpref.LivePluginProperties.KEY_LIVE_CAMERA_MIRROR
            java.lang.Object r0 = r0.LIZ()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r1 = 1
            if (r0 != 0) goto L45
            com.bytedance.android.livesdk.sharedpref.PluginProperty<java.lang.Integer> r0 = com.bytedance.android.livesdk.sharedpref.LivePluginProperties.KEY_LIVE_CAMERA_TYPE
            r0.getClass()
            java.lang.Object r0 = X.C289870BHq.LIZIZ(r0)
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L45
            int r0 = r0.intValue()
            if (r0 != r1) goto L45
            r2 = 1
        L26:
            com.bytedance.android.livesdk.sharedpref.PluginProperty<java.lang.Integer> r0 = com.bytedance.android.livesdk.sharedpref.LivePluginProperties.KEY_LIVE_CAMERA_TYPE
            r0.getClass()
            java.lang.Object r0 = X.C289870BHq.LIZIZ(r0)
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L43
            int r0 = r0.intValue()
            if (r0 != r1) goto L43
            r4 = 1
        L3a:
            r8 = 106(0x6a, float:1.49E-43)
            r3 = 0
            r1 = r9
            r7 = r6
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            return
        L43:
            r4 = 0
            goto L3a
        L45:
            r2 = 0
            goto L26
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1774306qQ.<init>():void");
    }

    @Override // X.C1904207Rd
    public final void LIZLLL(C07RT holder, boolean z) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        this.n = z;
        RxBus.LIZJ().LIZ(new LiveEvent(22));
    }
}
