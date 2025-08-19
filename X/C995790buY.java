package X;

import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.base.utils.KitType;
import com.bytedance.locallife.aweme.groupon.api.NearbyHalfType;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.mob.NearbyHalfDialogMobHelper;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.mob.NearbyHalfScreenFmpManager;
import com.bytedance.locallife.aweme.groupon.struct.NearbyBottomDialogStruct;
import com.bytedance.locallife.aweme.groupon.struct.NearbyHalfScreenStruct;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.util.NumberOperationKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS496S0200000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0buY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C995790buY extends AbstractC995820bub {
    public final C994220bs1 LIZ;
    public final NearbyPageType LIZIZ;
    public long LIZJ;
    public int LIZLLL;

    public final void LJIIJJI() {
        String contentUrl;
        NearbyHalfScreenStruct halfScreen;
        NearbyBottomDialogStruct nearbyBottomDialogStruct = this.LIZ.LJFF;
        if (nearbyBottomDialogStruct != null && (halfScreen = nearbyBottomDialogStruct.getHalfScreen()) != null) {
            contentUrl = halfScreen.getContentUrl();
        } else {
            contentUrl = null;
        }
        if (contentUrl == null) {
            contentUrl = "";
        }
        try {
            Uri uri = Uri.parse(contentUrl);
            Intrinsics.checkNotNull(uri);
            if (C1534960pwB.LIZIZ(uri) == KitType.WEB) {
                C972830bJW<NearbyHalfScreenFmpManager> c972830bJW = NearbyHalfScreenFmpManager.LJIIJ;
                NearbyHalfScreenFmpManager nearbyHalfScreenFmpManagerLIZ = C983220baH.LIZ(this.LIZIZ);
                if (nearbyHalfScreenFmpManagerLIZ != null) {
                    nearbyHalfScreenFmpManagerLIZ.LIZIZ(0, System.currentTimeMillis());
                }
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bi.hal.ann1.HalfAnniexContainerLoadLifeCycle", "olosu", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final void LJIIIZ() {
        long jCurrentTimeMillis;
        NearbyHalfDialogMobHelper nearbyHalfDialogMobHelperLIZ;
        Integer style;
        NearbyHalfScreenStruct halfScreen;
        NearbyHalfScreenStruct halfScreen2;
        String contentUrl;
        NearbyHalfScreenStruct halfScreen3;
        NearbyBottomDialogStruct nearbyBottomDialogStructLJIIIZ = this.LIZ.LJFF;
        if (nearbyBottomDialogStructLJIIIZ == null) {
            nearbyBottomDialogStructLJIIIZ = C989900bl3.LJIIIZ(this.LIZIZ);
        }
        if (this.LIZJ > 0) {
            jCurrentTimeMillis = System.currentTimeMillis() - this.LIZJ;
        } else {
            jCurrentTimeMillis = 0;
        }
        C995440btz c995440btzLIZ = C995480bu3.LIZ(this.LIZ.LIZJ, new ALambdaS496S0200000_23(nearbyBottomDialogStructLJIIIZ, this, 11));
        C972830bJW<NearbyHalfDialogMobHelper> c972830bJW = NearbyHalfDialogMobHelper.LIZJ;
        NearbyHalfDialogMobHelper nearbyHalfDialogMobHelperLIZ2 = C987810bhg.LIZ(this.LIZIZ);
        String id = null;
        if (nearbyHalfDialogMobHelperLIZ2 != null) {
            NearbyBottomDialogStruct nearbyBottomDialogStruct = this.LIZ.LJFF;
            if (nearbyBottomDialogStruct != null && (halfScreen3 = nearbyBottomDialogStruct.getHalfScreen()) != null) {
                contentUrl = halfScreen3.getContentUrl();
            } else {
                contentUrl = null;
            }
            nearbyHalfDialogMobHelperLIZ2.LIZLLL(c995440btzLIZ, jCurrentTimeMillis, contentUrl, null, Integer.valueOf(this.LIZLLL));
        }
        this.LIZJ = 0L;
        if (this.LIZLLL == 1 && (nearbyHalfDialogMobHelperLIZ = C987810bhg.LIZ(this.LIZIZ)) != null) {
            if (nearbyBottomDialogStructLJIIIZ != null && (halfScreen2 = nearbyBottomDialogStructLJIIIZ.getHalfScreen()) != null) {
                style = halfScreen2.getStyle();
            } else {
                style = null;
            }
            int iLIZIZ = C547560LSt.LIZIZ(0, style);
            if (nearbyBottomDialogStructLJIIIZ != null && (halfScreen = nearbyBottomDialogStructLJIIIZ.getHalfScreen()) != null) {
                id = halfScreen.getId();
            }
            String str = "";
            if (id != null) {
                str = id;
            }
            NearbyHalfDialogMobHelper.LJIIIIZZ(nearbyHalfDialogMobHelperLIZ, 1, iLIZIZ, str, "redirect", null, null, 48);
        }
    }

    @Override // X.InterfaceC995600buF
    public final /* bridge */ /* synthetic */ void LIZIZ(AnnieXLynxView annieXLynxView) {
        LJIIJJI();
    }

    @Override // X.InterfaceC995600buF
    public final /* bridge */ /* synthetic */ void LJII(AnnieXLynxView annieXLynxView) {
        LJIIIZ();
    }

    @Override // X.AbstractC995820bub
    public final C995790buY LJIIIIZZ(int i) {
        this.LIZLLL = i;
        return this;
    }

    @Override // X.InterfaceC995600buF
    public final void LIZ(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        C972830bJW<NearbyHalfScreenFmpManager> c972830bJW = NearbyHalfScreenFmpManager.LJIIJ;
        NearbyHalfScreenFmpManager nearbyHalfScreenFmpManagerLIZ = C983220baH.LIZ(this.LIZIZ);
        if (nearbyHalfScreenFmpManagerLIZ != null) {
            nearbyHalfScreenFmpManagerLIZ.LJFF(NearbyHalfType.COMMON_HALF);
        }
        this.LIZJ = System.currentTimeMillis();
    }

    @Override // X.InterfaceC995600buF
    public final void LJFF(Map map) {
        Integer num;
        Object obj = null;
        if (map != null) {
            obj = map.get("__lynx_timing_actual_fmp");
        }
        if (obj instanceof HashMap) {
            HashMap map2 = (HashMap) obj;
            int iIntValue = 0;
            if (map2 != null && (!map2.isEmpty())) {
                Object obj2 = map2.get("draw_end");
                if (obj2 != null && (num = NumberOperationKt.toInt(obj2)) != null) {
                    iIntValue = num.intValue();
                }
                C972830bJW<NearbyHalfScreenFmpManager> c972830bJW = NearbyHalfScreenFmpManager.LJIIJ;
                NearbyHalfScreenFmpManager nearbyHalfScreenFmpManagerLIZ = C983220baH.LIZ(this.LIZIZ);
                if (nearbyHalfScreenFmpManagerLIZ != null) {
                    nearbyHalfScreenFmpManagerLIZ.LIZIZ(2, iIntValue);
                }
            }
        }
    }

    @Override // X.InterfaceC995600buF
    public final void onTimingSetup(final Map<String, Object> map) {
        final Ref.LongRef longRef = new Ref.LongRef();
        longRef.element = System.currentTimeMillis();
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "HalfAnniexContainerLoadLifeCycle_onTimingSetup");
        transmitHandler.postDelayed(new Runnable() { // from class: X.0bua
            public CallbackRunnable _d_p;

            /* JADX WARN: Removed duplicated region for block: B:22:0x0042  */
            /* JADX WARN: Removed duplicated region for block: B:25:0x0052  */
            /* JADX WARN: Removed duplicated region for block: B:30:0x0060 A[PHI: r2
              0x0060: PHI (r2v1 long) = (r2v0 long), (r2v3 long), (r2v3 long) binds: [B:28:0x005d, B:16:0x002e, B:18:0x0034] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() {
                /*
                    r7 = this;
                    java.util.Map<java.lang.String, java.lang.Object> r1 = r1
                    r6 = 0
                    if (r1 == 0) goto L63
                    java.lang.String r0 = "setup_timing"
                    java.lang.Object r1 = r1.get(r0)
                Lb:
                    boolean r0 = r1 instanceof java.util.HashMap
                    if (r0 == 0) goto L12
                    r6 = r1
                    java.util.HashMap r6 = (java.util.HashMap) r6
                L12:
                    r4 = 0
                    if (r6 == 0) goto L5b
                    java.lang.String r0 = "load_app_end"
                    java.lang.Object r0 = r6.get(r0)
                    if (r0 == 0) goto L5b
                    java.lang.Number r0 = com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.util.NumberOperationKt.LIZ(r0)
                    if (r0 == 0) goto L5b
                    long r2 = r0.longValue()
                L28:
                    java.lang.String r0 = "draw_end"
                    java.lang.Object r0 = r6.get(r0)
                    if (r0 == 0) goto L60
                    java.lang.Number r0 = com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.util.NumberOperationKt.LIZ(r0)
                    if (r0 == 0) goto L60
                    long r0 = r0.longValue()
                L3a:
                    long r1 = java.lang.Math.max(r2, r0)
                    int r0 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
                    if (r0 <= 0) goto L46
                    kotlin.jvm.internal.Ref$LongRef r0 = r2
                    r0.element = r1
                L46:
                    X.0bJW<com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.mob.NearbyHalfScreenFmpManager> r0 = com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.mob.NearbyHalfScreenFmpManager.LJIIJ
                    X.0buY r0 = r3
                    com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r0 = r0.LIZIZ
                    com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.mob.NearbyHalfScreenFmpManager r3 = X.C983220baH.LIZ(r0)
                    if (r3 == 0) goto L5a
                    kotlin.jvm.internal.Ref$LongRef r0 = r2
                    long r1 = r0.element
                    r0 = 1
                    r3.LIZIZ(r0, r1)
                L5a:
                    return
                L5b:
                    r2 = 0
                    if (r6 == 0) goto L60
                    goto L28
                L60:
                    r0 = 0
                    goto L3a
                L63:
                    r1 = r6
                    goto Lb
                */
                throw new UnsupportedOperationException("Method not decompiled: X.RunnableC995810bua.run():void");
            }
        }, 5000L);
    }

    public final void LJIIJ(String str) {
        NearbyHalfDialogMobHelper nearbyHalfDialogMobHelperLIZ;
        Integer style;
        NearbyHalfScreenStruct halfScreen;
        NearbyHalfScreenStruct halfScreen2;
        String contentUrl;
        NearbyHalfScreenStruct halfScreen3;
        NearbyBottomDialogStruct nearbyBottomDialogStructLJIIIZ = this.LIZ.LJFF;
        if (nearbyBottomDialogStructLJIIIZ == null) {
            nearbyBottomDialogStructLJIIIZ = C989900bl3.LJIIIZ(this.LIZIZ);
        }
        C995440btz c995440btzLIZ = C995480bu3.LIZ(this.LIZ.LIZJ, new ALambdaS496S0200000_23(nearbyBottomDialogStructLJIIIZ, this, 12));
        C972830bJW<NearbyHalfDialogMobHelper> c972830bJW = NearbyHalfDialogMobHelper.LIZJ;
        NearbyHalfDialogMobHelper nearbyHalfDialogMobHelperLIZ2 = C987810bhg.LIZ(this.LIZIZ);
        String id = null;
        if (nearbyHalfDialogMobHelperLIZ2 != null) {
            if (nearbyBottomDialogStructLJIIIZ != null && (halfScreen3 = nearbyBottomDialogStructLJIIIZ.getHalfScreen()) != null) {
                contentUrl = halfScreen3.getContentUrl();
            } else {
                contentUrl = null;
            }
            String str2 = "";
            if (contentUrl != null) {
                str2 = contentUrl;
            }
            nearbyHalfDialogMobHelperLIZ2.LIZLLL(c995440btzLIZ, 0L, str2, str, Integer.valueOf(this.LIZLLL));
        }
        if (this.LIZLLL == 1 && (nearbyHalfDialogMobHelperLIZ = C987810bhg.LIZ(this.LIZIZ)) != null) {
            if (nearbyBottomDialogStructLJIIIZ != null && (halfScreen2 = nearbyBottomDialogStructLJIIIZ.getHalfScreen()) != null) {
                style = halfScreen2.getStyle();
            } else {
                style = null;
            }
            int iLIZIZ = C547560LSt.LIZIZ(0, style);
            if (nearbyBottomDialogStructLJIIIZ != null && (halfScreen = nearbyBottomDialogStructLJIIIZ.getHalfScreen()) != null) {
                id = halfScreen.getId();
            }
            NearbyHalfDialogMobHelper.LJIIIIZZ(nearbyHalfDialogMobHelperLIZ, 0, iLIZIZ, C547560LSt.LJFF(id), "redirect", str, null, 32);
        }
        C972830bJW<NearbyHalfScreenFmpManager> c972830bJW2 = NearbyHalfScreenFmpManager.LJIIJ;
        NearbyHalfScreenFmpManager nearbyHalfScreenFmpManagerLIZ = C983220baH.LIZ(this.LIZIZ);
        if (nearbyHalfScreenFmpManagerLIZ != null) {
            nearbyHalfScreenFmpManagerLIZ.LJI();
        }
    }

    @Override // X.InterfaceC995600buF
    public final /* bridge */ /* synthetic */ void LIZJ(AnnieXLynxView annieXLynxView, String str) {
        LJIIJ(str);
    }

    public C995790buY(C994220bs1 openBuilder, NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(openBuilder, "openBuilder");
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.LIZ = openBuilder;
        this.LIZIZ = pageType;
    }
}
