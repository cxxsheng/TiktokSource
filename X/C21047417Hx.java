package X;

import android.content.Context;
import com.bytedance.android.live.link.ILinkServiceExternal;
import com.bytedance.android.live.link.player.DeviceType;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.interactivity.medialink.ui.player.utils.LiveType;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Hx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21047417Hx {
    public final boolean LIZ;
    public final LiveMode LIZIZ;
    public final DataCenter LIZJ;
    public Boolean LIZLLL;
    public C21047717Ia LJ;
    public C17I0 LJFF;

    public final C21047717Ia LIZ() {
        LiveType liveType;
        LiveType live;
        LiveType liveType2;
        InterfaceC903340ZPd interfaceC903340ZPd;
        Boolean bool = this.LIZLLL;
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            boolean z = this.LIZ;
            LiveMode liveMode = this.LIZIZ;
            Intrinsics.checkNotNullParameter(liveMode, "<this>");
            if (liveMode == LiveMode.THIRD_PARTY) {
                liveType = LiveType.PC_LIVE;
            } else if (liveMode == LiveMode.VIDEO || liveMode == LiveMode.MEDIA) {
                liveType = LiveType.VIDEO;
            } else {
                liveType = LiveType.OTHERS;
            }
            C21047517Hy c21047517Hy = new C21047517Hy(z, zBooleanValue, liveType, ((ILinkServiceExternal) ServiceManager.LJIIJ(ILinkServiceExternal.class)).getMultiAnchorServiceExternal().LJ().getDeviceType(), this.LIZJ);
            if (!c21047517Hy.LIZ && ((live = c21047517Hy.LIZJ) == (liveType2 = LiveType.PC_LIVE) || live == LiveType.VIDEO)) {
                DeviceType device = c21047517Hy.LIZLLL;
                Intrinsics.checkNotNullParameter(live, "live");
                Intrinsics.checkNotNullParameter(device, "device");
                if ((!C17DP.LIZ(device) || PadConfigUtils.LIZJ()) && (live == liveType2 || live == LiveType.VIDEO)) {
                    DeviceType deviceType = c21047517Hy.LIZLLL;
                    if (deviceType == DeviceType.NORMAL_MOBILE) {
                        interfaceC903340ZPd = new InterfaceC903340ZPd() { // from class: X.0ZPZ
                            public final Float LIZ;

                            {
                                new C903350ZPe();
                                this.LIZ = C0ZMW.LIZ.getValue();
                            }

                            /* JADX WARN: Removed duplicated region for block: B:11:0x0037  */
                            /* JADX WARN: Removed duplicated region for block: B:14:0x0040  */
                            @Override // X.InterfaceC903340ZPd
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public final X.C17D8 LIZ(X.C0ZPT r8) {
                                /*
                                    r7 = this;
                                    java.lang.String r0 = "param"
                                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                                    int r6 = r8.LIZ
                                    java.lang.Float r0 = r8.LIZ()
                                    java.lang.Integer r0 = X.C903330ZPc.LIZ(r6, r0)
                                    if (r0 == 0) goto L47
                                    int r5 = r0.intValue()
                                    X.17D8 r4 = new X.17D8
                                    java.lang.Float r0 = r7.LIZ
                                    float r2 = r0.floatValue()
                                    float r1 = (float) r6
                                    r0 = 1058013184(0x3f100000, float:0.5625)
                                    float r1 = r1 / r0
                                    int r0 = (int) r1
                                    float r0 = (float) r0
                                    float r2 = r2 * r0
                                    int r3 = (int) r2
                                    X.0ZPX r2 = r8.LJ
                                    boolean r0 = r8.LIZJ
                                    r1 = 0
                                    if (r0 == 0) goto L42
                                    boolean r0 = r2.LIZ
                                    if (r0 == 0) goto L45
                                    int r0 = r2.LIZIZ
                                L32:
                                    int r3 = r3 + r0
                                    X.0ZPU r0 = r8.LJFF
                                    if (r0 == 0) goto L40
                                    int r0 = X.C0ZPU.LIZ()
                                L3b:
                                    int r3 = r3 + r0
                                    r4.<init>(r6, r5, r3, r1)
                                    return r4
                                L40:
                                    r0 = 0
                                    goto L3b
                                L42:
                                    r2.getClass()
                                L45:
                                    r0 = 0
                                    goto L32
                                L47:
                                    r0 = 0
                                    return r0
                                */
                                throw new UnsupportedOperationException("Method not decompiled: X.C0ZPZ.LIZ(X.0ZPT):X.17D8");
                            }
                        };
                    } else if (deviceType == DeviceType.FOLD_FULL) {
                        interfaceC903340ZPd = new InterfaceC903340ZPd() { // from class: X.0ZPY
                            public final Float LIZ;

                            {
                                new C903350ZPe();
                                this.LIZ = C0ZMW.LIZ.getValue();
                            }

                            /* JADX WARN: Removed duplicated region for block: B:11:0x003f  */
                            @Override // X.InterfaceC903340ZPd
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public final X.C17D8 LIZ(X.C0ZPT r8) {
                                /*
                                    r7 = this;
                                    java.lang.String r0 = "param"
                                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                                    int r0 = r8.LIZIZ
                                    float r1 = (float) r0
                                    r0 = 1091567616(0x41100000, float:9.0)
                                    float r1 = r1 * r0
                                    r0 = 1098907648(0x41800000, float:16.0)
                                    float r1 = r1 / r0
                                    int r6 = (int) r1
                                    java.lang.Float r0 = r8.LIZ()
                                    java.lang.Integer r0 = X.C903330ZPc.LIZ(r6, r0)
                                    if (r0 == 0) goto L55
                                    int r5 = r0.intValue()
                                    X.17D8 r4 = new X.17D8
                                    java.lang.Float r0 = r7.LIZ
                                    float r2 = r0.floatValue()
                                    float r1 = (float) r6
                                    r0 = 1058013184(0x3f100000, float:0.5625)
                                    float r1 = r1 / r0
                                    int r0 = (int) r1
                                    float r0 = (float) r0
                                    float r2 = r2 * r0
                                    int r3 = (int) r2
                                    X.0ZPX r2 = r8.LJ
                                    boolean r0 = r8.LIZJ
                                    r1 = 0
                                    if (r0 == 0) goto L50
                                    boolean r0 = r2.LIZ
                                    if (r0 == 0) goto L53
                                    int r0 = r2.LIZIZ
                                L3a:
                                    int r3 = r3 + r0
                                    X.0ZPU r0 = r8.LJFF
                                    if (r0 == 0) goto L43
                                    int r1 = X.C0ZPU.LIZ()
                                L43:
                                    int r3 = r3 + r1
                                    int r0 = r8.LIZ
                                    int r0 = r0 - r6
                                    float r1 = (float) r0
                                    r0 = 1073741824(0x40000000, float:2.0)
                                    float r1 = r1 / r0
                                    int r0 = (int) r1
                                    r4.<init>(r6, r5, r3, r0)
                                    return r4
                                L50:
                                    r2.getClass()
                                L53:
                                    r0 = 0
                                    goto L3a
                                L55:
                                    r4 = 0
                                    return r4
                                */
                                throw new UnsupportedOperationException("Method not decompiled: X.C0ZPY.LIZ(X.0ZPT):X.17D8");
                            }
                        };
                    } else if (deviceType == DeviceType.PAD_V) {
                        interfaceC903340ZPd = new InterfaceC903340ZPd() { // from class: X.0ZPa
                            public final int LIZ;

                            {
                                new C903350ZPe();
                                this.LIZ = C1621630sBy.LIZJ(134.0f);
                            }

                            /* JADX WARN: Removed duplicated region for block: B:11:0x0029  */
                            /* JADX WARN: Removed duplicated region for block: B:14:0x0034  */
                            @Override // X.InterfaceC903340ZPd
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public final X.C17D8 LIZ(X.C0ZPT r7) {
                                /*
                                    r6 = this;
                                    java.lang.String r0 = "param"
                                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                                    int r5 = r7.LIZ
                                    java.lang.Float r0 = r7.LIZ()
                                    java.lang.Integer r0 = X.C903330ZPc.LIZ(r5, r0)
                                    if (r0 == 0) goto L3b
                                    int r4 = r0.intValue()
                                    int r3 = r6.LIZ
                                    X.0ZPX r2 = r7.LJ
                                    boolean r0 = r7.LIZJ
                                    r1 = 0
                                    if (r0 == 0) goto L36
                                    boolean r0 = r2.LIZ
                                    if (r0 == 0) goto L39
                                    int r0 = r2.LIZIZ
                                L24:
                                    int r3 = r3 + r0
                                    X.0ZPU r0 = r7.LJFF
                                    if (r0 == 0) goto L34
                                    int r0 = X.C0ZPU.LIZ()
                                L2d:
                                    int r3 = r3 + r0
                                    X.17D8 r0 = new X.17D8
                                    r0.<init>(r5, r4, r3, r1)
                                    return r0
                                L34:
                                    r0 = 0
                                    goto L2d
                                L36:
                                    r2.getClass()
                                L39:
                                    r0 = 0
                                    goto L24
                                L3b:
                                    r0 = 0
                                    return r0
                                */
                                throw new UnsupportedOperationException("Method not decompiled: X.C903310ZPa.LIZ(X.0ZPT):X.17D8");
                            }
                        };
                    } else if (deviceType == DeviceType.PAD_H) {
                        interfaceC903340ZPd = new InterfaceC903340ZPd() { // from class: X.0ZPb
                            {
                                new C903350ZPe();
                            }

                            /* JADX WARN: Removed duplicated region for block: B:11:0x0026  */
                            @Override // X.InterfaceC903340ZPd
                            /*
                                Code decompiled incorrectly, please refer to instructions dump.
                                To view partially-correct add '--show-bad-code' argument
                            */
                            public final X.C17D8 LIZ(X.C0ZPT r7) {
                                /*
                                    r6 = this;
                                    java.lang.String r0 = "param"
                                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                                    int r5 = r7.LIZIZ
                                    java.lang.Float r0 = r7.LIZ()
                                    java.lang.Integer r0 = X.C903330ZPc.LIZIZ(r5, r0)
                                    if (r0 == 0) goto L3e
                                    int r4 = r0.intValue()
                                    X.0ZPX r2 = r7.LJ
                                    boolean r0 = r7.LIZJ
                                    r1 = 0
                                    if (r0 == 0) goto L39
                                    boolean r0 = r2.LIZ
                                    if (r0 == 0) goto L3c
                                    int r3 = r2.LIZIZ
                                L22:
                                    X.0ZPU r0 = r7.LJFF
                                    if (r0 == 0) goto L2a
                                    int r1 = X.C0ZPU.LIZ()
                                L2a:
                                    int r3 = r3 + r1
                                    X.17D8 r2 = new X.17D8
                                    int r0 = r7.LIZ
                                    int r0 = r0 - r4
                                    float r1 = (float) r0
                                    r0 = 1073741824(0x40000000, float:2.0)
                                    float r1 = r1 / r0
                                    int r0 = (int) r1
                                    r2.<init>(r4, r5, r3, r0)
                                    return r2
                                L39:
                                    r2.getClass()
                                L3c:
                                    r3 = 0
                                    goto L22
                                L3e:
                                    r0 = 0
                                    return r0
                                */
                                throw new UnsupportedOperationException("Method not decompiled: X.C903320ZPb.LIZ(X.0ZPT):X.17D8");
                            }
                        };
                    }
                    return new C21047717Ia(c21047517Hy.LJ, interfaceC903340ZPd);
                }
            }
        }
        return null;
    }

    public final void LIZIZ(boolean z) {
        if (Intrinsics.areEqual(Boolean.valueOf(z), this.LIZLLL)) {
            return;
        }
        this.LIZLLL = Boolean.valueOf(z);
        C21047717Ia c21047717IaLIZ = LIZ();
        this.LJ = c21047717IaLIZ;
        C17I0 c17i0 = this.LJFF;
        if (c17i0 != null) {
            c17i0.LJI(c21047717IaLIZ);
        }
    }

    public C21047417Hx(Context context, LiveMode liveMode, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(liveMode, "liveMode");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.LIZ = false;
        this.LIZIZ = liveMode;
        this.LIZJ = dataCenter;
    }
}
