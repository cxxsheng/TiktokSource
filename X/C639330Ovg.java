package X;

import android.graphics.Rect;
import com.bytedance.android.live.broadcastgame.api.xplay.LiveCoreUtilsKt;
import com.bytedance.android.live.broadcastgame.xplay.XplayLog;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.avframework.livestreamv2.core.LiveCore;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0Ovg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C639330Ovg implements C07VH, InterfaceC639380Ovl {
    public final InterfaceC639360Ovj a;
    public C639320Ovf b;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC639380Ovl
    public final void LIZ() {
        InterfaceC1702406ep<InterfaceC639450Ovs> liveStream;
        InterfaceC639450Ovs value;
        LiveCore liveCore;
        C639320Ovf c639320Ovf;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (liveStream = roomContextLIZLLL.getLiveStream()) != null && (value = liveStream.getValue()) != null && (liveCore = value.getLiveCore()) != null && (c639320Ovf = this.b) != null) {
            LiveCoreUtilsKt.LIZIZ(liveCore, c639320Ovf);
            this.b = null;
        }
    }

    @Override // X.InterfaceC639380Ovl
    public final void LIZJ() {
        RoomContext roomContextLIZLLL;
        InterfaceC1702406ep<InterfaceC639450Ovs> liveStream;
        InterfaceC639450Ovs value;
        LiveCore liveCore;
        if (this.b == null && (roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3)) != null && (liveStream = roomContextLIZLLL.getLiveStream()) != null && (value = liveStream.getValue()) != null && (liveCore = value.getLiveCore()) != null) {
            C639320Ovf c639320Ovf = new C639320Ovf();
            LiveCoreUtilsKt.LIZ(liveCore, c639320Ovf);
            this.b = c639320Ovf;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("backup old push params: ");
            sb.append(this.b);
            XplayLog.LIZ("XplayLittleWindowCastManager", StringBuilderCache.release(sb));
        }
    }

    public C639330Ovg(InterfaceC639360Ovj littleWindowService) {
        Intrinsics.checkNotNullParameter(littleWindowService, "littleWindowService");
        this.a = littleWindowService;
    }

    @Override // X.InterfaceC639380Ovl
    public final C639350Ovi LIZIZ(int i, int i2) {
        InterfaceC639450Ovs value;
        LiveCore liveCore;
        int iLIZIZ;
        int iLIZIZ2;
        float f;
        float f2;
        float f3;
        float f4;
        C639350Ovi c639350Ovi;
        int iIntValue;
        Integer numLIZLLL;
        Integer numLIZIZ;
        Integer numLIZJ;
        InterfaceC1702406ep<InterfaceC639450Ovs> liveStream;
        Integer numLIZ = null;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (liveStream = roomContextLIZLLL.getLiveStream()) != null) {
            value = liveStream.getValue();
        } else {
            value = null;
        }
        if (value != null && (liveCore = value.getLiveCore()) != null) {
            Rect rectLIZIZ = this.a.LIZIZ();
            if (rectLIZIZ == null) {
                c639350Ovi = new C639350Ovi(0);
                c639350Ovi.LJFF = 8L;
            } else {
                Integer numValueOf = Integer.valueOf(rectLIZIZ.width());
                if (numValueOf.intValue() > 0) {
                    iLIZIZ = numValueOf.intValue();
                } else {
                    iLIZIZ = (int) C1621630sBy.LIZIZ(90.0f);
                }
                Integer numValueOf2 = Integer.valueOf(rectLIZIZ.height());
                if (numValueOf2.intValue() > 0) {
                    iLIZIZ2 = numValueOf2.intValue();
                } else {
                    iLIZIZ2 = (int) C1621630sBy.LIZIZ(130.0f);
                }
                int width = this.a.LIZLLL().getWidth();
                int height = this.a.LIZLLL().getHeight();
                Integer value2 = new SSettingKey<Integer>() { // from class: X.04Tk
                }.getValue();
                if (value2 != null) {
                    if (value2.intValue() == -1) {
                        C639320Ovf c639320Ovf = new C639320Ovf();
                        C639320Ovf c639320Ovf2 = this.b;
                        if (c639320Ovf2 != null) {
                            numLIZIZ = c639320Ovf2.LIZIZ();
                        } else {
                            numLIZIZ = null;
                        }
                        c639320Ovf.LJFF(numLIZIZ);
                        C639320Ovf c639320Ovf3 = this.b;
                        if (c639320Ovf3 != null) {
                            numLIZJ = c639320Ovf3.LIZJ();
                        } else {
                            numLIZJ = null;
                        }
                        c639320Ovf.LJI(numLIZJ);
                        C639320Ovf c639320Ovf4 = this.b;
                        if (c639320Ovf4 != null) {
                            numLIZ = c639320Ovf4.LIZ();
                        }
                        c639320Ovf.LJ(numLIZ);
                        LiveCoreUtilsKt.LIZIZ(liveCore, c639320Ovf);
                    } else if (value2.intValue() == 1) {
                        C639320Ovf c639320Ovf5 = new C639320Ovf();
                        c639320Ovf5.LJFF(1);
                        c639320Ovf5.LJI(Integer.valueOf(iLIZIZ));
                        c639320Ovf5.LJ(Integer.valueOf(iLIZIZ2));
                        LiveCoreUtilsKt.LIZIZ(liveCore, c639320Ovf5);
                    } else if (value2.intValue() == 2) {
                        C639320Ovf c639320Ovf6 = this.b;
                        if (c639320Ovf6 != null && (numLIZLLL = c639320Ovf6.LIZLLL()) != null) {
                            iIntValue = numLIZLLL.intValue();
                        } else {
                            iIntValue = OpenOptimizeTakePhotoMaxW.OPTION_W;
                        }
                        float f5 = iIntValue / width;
                        float f6 = iLIZIZ * f5;
                        float f7 = iLIZIZ2 * f5;
                        C639320Ovf c639320Ovf7 = new C639320Ovf();
                        c639320Ovf7.LJFF(1);
                        c639320Ovf7.LJI(Integer.valueOf(MathKt__MathJVMKt.roundToInt(f6)));
                        c639320Ovf7.LJ(Integer.valueOf(MathKt__MathJVMKt.roundToInt(f7)));
                        LiveCoreUtilsKt.LIZIZ(liveCore, c639320Ovf7);
                    }
                }
                int i3 = rectLIZIZ.left;
                int i4 = rectLIZIZ.top;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("compute camera mixer desc: sw=");
                sb.append(width);
                sb.append(", sh=");
                sb.append(height);
                sb.append(", x=");
                sb.append(i3);
                sb.append(", y=");
                sb.append(i4);
                sb.append(", w=");
                sb.append(iLIZIZ);
                sb.append(", h=");
                sb.append(iLIZIZ2);
                XplayLog.LIZ("XplayStreamMixer", StringBuilderCache.release(sb));
                if (this.a.LJII()) {
                    int i5 = (height - i2) / 2;
                    int i6 = (width - i) / 2;
                    float f8 = i;
                    f = (i3 - i6) / f8;
                    float f9 = i2;
                    f2 = (i4 - i5) / f9;
                    f3 = ((iLIZIZ + i3) - i6) / f8;
                    f4 = ((iLIZIZ2 + i4) - i5) / f9;
                } else {
                    float f10 = width;
                    f = i3 / f10;
                    float f11 = height;
                    f2 = i4 / f11;
                    f3 = (iLIZIZ + i3) / f10;
                    f4 = (iLIZIZ2 + i4) / f11;
                }
                c639350Ovi = new C639350Ovi(f, f2, f3, f4, 2, 32L);
            }
            XplayLog.LIZ("XplayLittleWindowCastManager", "update camera mixer desc: " + c639350Ovi);
            return c639350Ovi;
        }
        return new C639350Ovi(0);
    }
}
