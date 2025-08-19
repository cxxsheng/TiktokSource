package X;

import X.C0UIZ;
import X.C1134430fWA;
import X.C1178104cS;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.GoldBoosterKtxKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.goldbooster_api.large_font.IUgLargeFontService;
import com.ss.android.ugc.aweme.goldbooster_api.large_font.UgLargeFontServiceDefaultImpl;
import com.ss.android.ugc.aweme.model.pendant_template.DylitePendantIcon;
import com.ss.android.ugc.aweme.ug_common.flip.FlipNumberView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.pendant.IPendantFactory;
import com.ss.android.ugc.pendant.IVideoPendant;
import com.ss.android.ugc.pendant.pendant_optimize.block.BlockType;
import com.ss.android.ugc.pendant.pendant_optimize.component.AbsBlockComponent;
import com.ss.android.ugc.pendant_base.enhance_pendant.EnhanceMainSwitch;
import com.ss.android.ugc.pendant_base.enhance_pendant.EnhancePendantExperiment;
import com.ss.android.ugc.pendant_base.enhance_pendant.EnhanceVideoInfoManager;
import com.ss.android.ugc.pendant_base.enhance_pendant.EnhanceViewBlock;
import com.ss.android.ugc.pendant_base.enhance_pendant.VideoPendantAwardManager;
import com.ss.android.ugc.pendant_base.enhance_pendant.VideoPendantCircleStyle;
import com.ss.android.ugc.pendant_base.enhance_pendant.VideoPendantReceiveStyle;
import com.ss.android.ugc.pendant_base.impl.PendantFactoryImpl;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS111S0201000_19;
import kotlin.jvm.internal.ALambdaS132S0110000_19;
import kotlin.jvm.internal.ALambdaS138S0110000_25;
import kotlin.jvm.internal.ALambdaS18S0120000_19;
import kotlin.jvm.internal.ALambdaS201S1100000_25;
import kotlin.jvm.internal.ALambdaS82S0210000_19;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0fTI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1132650fTI extends AbsBlockComponent<EnhanceViewBlock> implements InterfaceC1132130fSS {
    public boolean c;
    public boolean d;
    public boolean e;
    public int f;
    public VideoPendantCircleStyle g;
    public C1132990fTq h;
    public String i;
    public boolean j;
    public C319640CYd k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public final C1132660fTJ f2950m;

    @Override // X.AbstractC1133610fUq
    public final String LJJLIIJ() {
        return "enhance";
    }

    @Override // com.ss.android.ugc.pendant.pendant_optimize.component.AbsBlockComponent
    public final BlockType LJJLJ() {
        return BlockType.LOADING_ICON;
    }

    @Override // X.InterfaceC1132130fSS
    public final boolean LLJJI() {
        return this.e;
    }

    @Override // X.InterfaceC1132130fSS
    public final int LLLZL() {
        return this.l;
    }

    @Override // X.InterfaceC1132130fSS
    public final boolean LL() {
        if (LLIIIZ() && this.d) {
            return true;
        }
        return false;
    }

    public final boolean LLLLLL() {
        if (this.j && LLIIIZ()) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1132130fSS
    public final boolean LLZILL() {
        C319640CYd c319640CYd;
        if (!LLIIIZ() || (c319640CYd = this.k) == null || !Intrinsics.areEqual(c319640CYd.LIZIZ(), Boolean.TRUE)) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1132130fSS
    public final void LJJLIIIJJI() {
        EnhanceViewBlock enhanceViewBlockLLLLL;
        C1135420fXl.LIZ("updatePlayetInsidePendant");
        if (EnhanceVideoInfoManager.LJFF()) {
            C1134430fWA.LIZ.getClass();
            if (!C1134430fWA.LJI && (enhanceViewBlockLLLLL = LLLLL(true)) != null) {
                enhanceViewBlockLLLLL.LLLFF(LLIIIZ());
            }
        }
    }

    @Override // X.InterfaceC1132130fSS
    public final boolean LLIIIZ() {
        if (this.c && EnhanceMainSwitch.LIZ()) {
            IUgLargeFontService.LIZ.getClass();
            IUgLargeFontService iUgLargeFontServiceLIZ = UgLargeFontServiceDefaultImpl.LIZ();
            if (iUgLargeFontServiceLIZ == null || iUgLargeFontServiceLIZ.pendantScale() <= 1.0f) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.InterfaceC1132130fSS
    public final void LJJLIIIJLJLI() {
        InterfaceC1132560fT9 interfaceC1132560fT9;
        C1135420fXl.LIZ("playEnhanceCoinDropAnim");
        if (AccountProxyService.userService().isLogin() && LLIIIZ()) {
            if (LLLLLL() && (interfaceC1132560fT9 = (InterfaceC1132560fT9) this.a.LJJ(InterfaceC1132560fT9.class)) != null) {
                interfaceC1132560fT9.LJJIIJ();
            }
            EnhanceViewBlock enhanceViewBlockLLLLL = LLLLL(true);
            if (enhanceViewBlockLLLLL != null) {
                GoldBoosterKtxKt.LIZ(new ALambdaS132S0110000_19(LLLLLL(), enhanceViewBlockLLLLL, 2));
            }
        }
    }

    @Override // X.InterfaceC1132130fSS
    public final void LJLJI() {
        EnhanceViewBlock enhanceViewBlockLLLLL;
        if (LLZILL()) {
            EnhanceViewBlock enhanceViewBlockLLLLL2 = LLLLL(true);
            if (enhanceViewBlockLLLLL2 != null) {
                VideoPendantCircleStyle videoPendantCircleStyle = this.g;
                float f = this.f;
                enhanceViewBlockLLLLL2.LJJLIIJ(videoPendantCircleStyle, f, f, false, true);
                return;
            }
            return;
        }
        if (LL() && EnhanceVideoInfoManager.LJ()) {
            EnhanceViewBlock enhanceViewBlockLLLLL3 = LLLLL(true);
            if (enhanceViewBlockLLLLL3 == null) {
                return;
            }
            GoldBoosterKtxKt.LIZ(new ALambdaS138S0110000_25(enhanceViewBlockLLLLL3, true, 4));
            return;
        }
        if (!LLIIIZ() || (enhanceViewBlockLLLLL = LLLLL(true)) == null) {
            return;
        }
        GoldBoosterKtxKt.LIZ(new ALambdaS138S0110000_25(enhanceViewBlockLLLLL, false, 4));
    }

    @Override // X.InterfaceC1132130fSS
    public final void LLLLZIL() {
        InterfaceC1132560fT9 interfaceC1132560fT9;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updatePlayEnhanceAnim, ");
        sb.append(false);
        C1135420fXl.LIZ(StringBuilderCache.release(sb));
        if (AccountProxyService.userService().isLogin() && LLIIIZ()) {
            EnhanceViewBlock enhanceViewBlockLLLLL = LLLLL(true);
            if (enhanceViewBlockLLLLL != null) {
                GoldBoosterKtxKt.LIZ(new ALambdaS18S0120000_19(enhanceViewBlockLLLLL, false, LLLLLL(), 2));
            }
            if (LLLLLL() && (interfaceC1132560fT9 = (InterfaceC1132560fT9) this.a.LJJ(InterfaceC1132560fT9.class)) != null) {
                interfaceC1132560fT9.LJJIIZ();
            }
        }
    }

    public final void LLZ() {
        String strLIZLLL;
        C1133000fTr c1133000fTrLJ;
        C1133000fTr c1133000fTrLJ2;
        C1133100fU1 c1133100fU1LIZ;
        DylitePendantIcon dylitePendantIconLIZJ;
        String strLJFF;
        if (this.h != null && LLIIIZ()) {
            String str = "";
            if (LL()) {
                EnhanceViewBlock enhanceViewBlockLLLLL = LLLLL(true);
                if (enhanceViewBlockLLLLL != null) {
                    C1132990fTq c1132990fTq = this.h;
                    if (c1132990fTq != null && (c1133000fTrLJ2 = c1132990fTq.LJ()) != null && (c1133100fU1LIZ = c1133000fTrLJ2.LIZ()) != null && (dylitePendantIconLIZJ = c1133100fU1LIZ.LIZJ()) != null && (strLJFF = dylitePendantIconLIZJ.LJFF()) != null) {
                        str = strLJFF;
                    }
                    GoldBoosterKtxKt.LIZ(new ALambdaS201S1100000_25(str, enhanceViewBlockLLLLL, 22));
                    return;
                }
                return;
            }
            try {
                C1132990fTq c1132990fTq2 = this.h;
                if (c1132990fTq2 != null && (c1133000fTrLJ = c1132990fTq2.LJ()) != null) {
                    strLIZLLL = c1133000fTrLJ.LIZLLL();
                } else {
                    strLIZLLL = null;
                }
                this.i = new JSONObject(strLIZLLL).optString("enhance_icon_for_stop");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.pen.enhance_pendant.EnhancePendantComponent", "updateBigCoinPendantImageUrl", "java/lang/Exception", ProfileManager.VERSION);
            }
            EnhanceViewBlock enhanceViewBlockLLLLL2 = LLLLL(true);
            if (enhanceViewBlockLLLLL2 == null) {
                return;
            }
            String str2 = this.i;
            if (str2 != null) {
                str = str2;
            }
            GoldBoosterKtxKt.LIZ(new ALambdaS201S1100000_25(str, enhanceViewBlockLLLLL2, 22));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0075  */
    @Override // X.AbstractC1133610fUq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLJJJIL() {
        /*
            Method dump skipped, instructions count: 592
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1132650fTI.LLJJJIL():void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0fTJ] */
    public C1132650fTI(C1126400fJD pContext_) {
        super(pContext_);
        Intrinsics.checkNotNullParameter(pContext_, "pContext_");
        this.c = EnhancePendantExperiment.LIZ();
        this.g = VideoPendantCircleStyle.NORMAL;
        this.f2950m = new InterfaceC1102320egN() { // from class: X.0fTJ
            @Override // X.InterfaceC1102320egN
            public final void fX0() {
            }

            @Override // X.InterfaceC1102320egN
            public final void uT() {
                Integer numLIZ;
                int iIntValue = 0;
                if (this.a.LLZILL()) {
                    C1134430fWA.LIZ.getClass();
                    if (!C1134430fWA.LJIILLIIL.get()) {
                        C319640CYd c319640CYd = this.a.k;
                        if (c319640CYd != null && (numLIZ = c319640CYd.LIZ()) != null) {
                            iIntValue = numLIZ.intValue();
                        }
                        C1132650fTI c1132650fTI = this.a;
                        int i = c1132650fTI.l;
                        if (iIntValue > i) {
                            int i2 = iIntValue - i;
                            c1132650fTI.l = iIntValue;
                            Lazy lazy = VideoPendantAwardManager.LIZ;
                            VideoPendantAwardManager.LIZ(VideoPendantAwardManager.LIZIZ + i2, true);
                            return;
                        }
                        return;
                    }
                }
                this.a.l = 0;
            }

            @Override // X.InterfaceC1102320egN
            public final void onProgressUpdate(float f) {
                long totalCount;
                int i;
                IVideoPendant iVideoPendantLIZIZ;
                C1129430fO6 pendantPipelineConfig;
                InterfaceC1129440fO7 interfaceC1129440fO7;
                Integer numLIZ;
                int iIntValue = 0;
                if (this.a.LLZILL()) {
                    C1134430fWA.LIZ.getClass();
                    if (!C1134430fWA.LJIILLIIL.get()) {
                        C319640CYd c319640CYd = this.a.k;
                        if (c319640CYd != null && (numLIZ = c319640CYd.LIZ()) != null) {
                            iIntValue = numLIZ.intValue();
                        }
                        IPendantFactory iPendantFactoryLJII = PendantFactoryImpl.LJII();
                        if (iPendantFactoryLJII != null && (iVideoPendantLIZIZ = iPendantFactoryLJII.LIZIZ()) != null && (pendantPipelineConfig = iVideoPendantLIZIZ.getPendantPipelineConfig()) != null && (interfaceC1129440fO7 = pendantPipelineConfig.LIZJ) != null) {
                            totalCount = interfaceC1129440fO7.getTotalCount();
                        } else {
                            totalCount = 0;
                        }
                        long j = totalCount / 1000;
                        if (j > 0) {
                            float f2 = iIntValue;
                            float f3 = f2 / j;
                            C1132650fTI c1132650fTI = this.a;
                            int i2 = c1132650fTI.l;
                            float f4 = (f2 * f) - i2;
                            if (f4 >= f3 && (i = (int) f4) > 0) {
                                c1132650fTI.l = i2 + i;
                                Lazy lazy = VideoPendantAwardManager.LIZ;
                                VideoPendantAwardManager.LIZ(VideoPendantAwardManager.LIZIZ + i, true);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                }
                this.a.l = 0;
            }
        };
        C537801wT.LIZIZ(new Runnable() { // from class: com.ss.android.ugc.pendant_base.enhance_pendant.EnhancePendantComponent$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1134430fWA.LIZ.getClass();
                C1134430fWA.LJIJ.observeForever(new C1178104cS(new ALambdaS909S0100000_25(this.a, 290)));
            }
        });
    }

    @Override // X.InterfaceC1132130fSS
    public final void LLJZ(VideoPendantCircleStyle style) {
        Intrinsics.checkNotNullParameter(style, "style");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updatePendantEnhanceVisibleStatus, ");
        sb.append(style);
        C1135420fXl.LIZ(StringBuilderCache.release(sb));
        EnhanceViewBlock enhanceViewBlockLLLLL = LLLLL(true);
        if (enhanceViewBlockLLLLL != null) {
            enhanceViewBlockLLLLL.LLJZ(style);
        }
    }

    @Override // X.InterfaceC1132130fSS
    public final void LJJZ(int i) {
        EnhanceViewBlock enhanceViewBlockLLLLL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateAutoAwardUI, ");
        sb.append(i);
        C1135420fXl.LIZ(StringBuilderCache.release(sb));
        if (AccountProxyService.userService().isLogin() && LLIIIZ()) {
            if ((!LL() || !EnhanceVideoInfoManager.LJ()) && (enhanceViewBlockLLLLL = LLLLL(true)) != null) {
                VideoPendantCircleStyle style = this.g;
                Intrinsics.checkNotNullParameter(style, "style");
                GoldBoosterKtxKt.LIZ(new ALambdaS111S0201000_19(enhanceViewBlockLLLLL, style, i, 8));
            }
        }
    }

    @Override // X.InterfaceC1132130fSS
    public final void LJLIIL(VideoPendantReceiveStyle style) {
        Intrinsics.checkNotNullParameter(style, "style");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updatePendantReceiveStyle, ");
        sb.append(style);
        C1135420fXl.LIZ(StringBuilderCache.release(sb));
        if (!AccountProxyService.userService().isLogin() || !LLIIIZ()) {
            return;
        }
        VideoPendantReceiveStyle videoPendantReceiveStyle = VideoPendantReceiveStyle.HAND;
        if (style == videoPendantReceiveStyle) {
            Lazy lazy = VideoPendantAwardManager.LIZ;
            if ((VideoPendantAwardManager.LIZIZ > 0 || ((Keva) VideoPendantAwardManager.LIZ.getValue()).getInt("enhance_hand_award_num", 0) > 0) && EnhanceVideoInfoManager.LJ()) {
                EnhanceViewBlock enhanceViewBlockLLLLL = LLLLL(true);
                if (enhanceViewBlockLLLLL != null) {
                    enhanceViewBlockLLLLL.LJLIIL(videoPendantReceiveStyle);
                    return;
                }
                return;
            }
            EnhanceViewBlock enhanceViewBlockLLLLL2 = LLLLL(true);
            if (enhanceViewBlockLLLLL2 == null) {
                return;
            }
            enhanceViewBlockLLLLL2.LJLIIL(VideoPendantReceiveStyle.AUTO);
            return;
        }
        EnhanceViewBlock enhanceViewBlockLLLLL3 = LLLLL(true);
        if (enhanceViewBlockLLLLL3 == null) {
            return;
        }
        enhanceViewBlockLLLLL3.LJLIIL(style);
    }

    @Override // X.AbstractC1133610fUq
    public final void LJJJZ(C1133640fUt c1133640fUt) {
        C1132990fTq c1132990fTqLJ;
        boolean zAreEqual;
        boolean zAreEqual2;
        boolean zAreEqual3;
        C319640CYd c319640CYdLJFF;
        IVideoPendant iVideoPendantLIZIZ;
        IVideoPendant iVideoPendantLIZIZ2;
        C1132670fTK c1132670fTKLJII;
        C1132670fTK c1132670fTKLJII2;
        C1132670fTK c1132670fTKLJII3;
        C1132670fTK c1132670fTKLJII4;
        C1132670fTK c1132670fTKLJII5;
        IVideoPendant iVideoPendantLIZIZ3;
        C1129430fO6 pendantPipelineConfig;
        InterfaceC1129440fO7 interfaceC1129440fO7;
        IPendantFactory iPendantFactoryLJII = PendantFactoryImpl.LJII();
        if (iPendantFactoryLJII != null && (iVideoPendantLIZIZ3 = iPendantFactoryLJII.LIZIZ()) != null && (pendantPipelineConfig = iVideoPendantLIZIZ3.getPendantPipelineConfig()) != null && (interfaceC1129440fO7 = pendantPipelineConfig.LIZJ) != null) {
            interfaceC1129440fO7.LJIILJJIL(this.f2950m);
        }
        C1132670fTK c1132670fTKLJII6 = null;
        if (c1133640fUt != null && (c1132670fTKLJII5 = c1133640fUt.LJII()) != null) {
            c1132990fTqLJ = c1132670fTKLJII5.LJ();
        } else {
            c1132990fTqLJ = null;
        }
        this.h = c1132990fTqLJ;
        if (c1133640fUt != null && (c1132670fTKLJII4 = c1133640fUt.LJII()) != null) {
            zAreEqual = Intrinsics.areEqual(c1132670fTKLJII4.LIZLLL(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        this.c = zAreEqual;
        if (c1133640fUt != null && (c1132670fTKLJII3 = c1133640fUt.LJII()) != null) {
            zAreEqual2 = Intrinsics.areEqual(c1132670fTKLJII3.LIZ(), Boolean.TRUE);
        } else {
            zAreEqual2 = false;
        }
        this.d = zAreEqual2;
        if (c1133640fUt != null && (c1132670fTKLJII2 = c1133640fUt.LJII()) != null) {
            zAreEqual3 = Intrinsics.areEqual(c1132670fTKLJII2.LIZJ(), Boolean.TRUE);
        } else {
            zAreEqual3 = false;
        }
        this.e = zAreEqual3;
        if (c1133640fUt != null && (c1132670fTKLJII = c1133640fUt.LJII()) != null) {
            c319640CYdLJFF = c1132670fTKLJII.LJFF();
        } else {
            c319640CYdLJFF = null;
        }
        this.k = c319640CYdLJFF;
        this.l = 0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onTaskDone:\nenhancePendantCanShow=");
        sb.append(this.c);
        sb.append("\nenhanceManual=");
        sb.append(this.d);
        sb.append("\nisReachManualMax=");
        sb.append(this.e);
        sb.append("\nfullEnhanceConfig=");
        sb.append(this.k);
        C1135420fXl.LIZ(StringBuilderCache.release(sb));
        LLZ();
        if (this.e) {
            boolean z = C1134510fWI.LIZ;
            C1134510fWI.LIZ = false;
            IPendantFactory iPendantFactoryLJII2 = PendantFactoryImpl.LJII();
            if (iPendantFactoryLJII2 != null && (iVideoPendantLIZIZ2 = iPendantFactoryLJII2.LIZIZ()) != null) {
                iVideoPendantLIZIZ2.stopPendantCount();
            }
            IPendantFactory iPendantFactoryLJII3 = PendantFactoryImpl.LJII();
            if (iPendantFactoryLJII3 != null && (iVideoPendantLIZIZ = iPendantFactoryLJII3.LIZIZ()) != null) {
                iVideoPendantLIZIZ.startPendantCount();
            }
        }
        if (c1133640fUt != null) {
            c1132670fTKLJII6 = c1133640fUt.LJII();
        }
        LLZLLLL(c1132670fTKLJII6);
    }

    @Override // X.InterfaceC1132130fSS
    public final void LJJZZI(VideoPendantCircleStyle style) {
        InterfaceC1132560fT9 interfaceC1132560fT9;
        String str;
        Intrinsics.checkNotNullParameter(style, "style");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updatePendantStyle, ");
        sb.append(style);
        C1135420fXl.LIZ(StringBuilderCache.release(sb));
        if (!LLIIIZ()) {
            return;
        }
        if (this.g != style) {
            if (style == VideoPendantCircleStyle.NORMAL) {
                str = "speed_to_normal";
            } else {
                str = "normal_to_speed";
            }
            HashMap map = new HashMap();
            map.put("report_time", str);
            TrackerAttributionWrapper.LIZJ("read_progress_bar_show_mode_change", "com.ss.android.ugc.pendant_base.util.VideoEventUtils", "com.ss.android.ugc.pendant_base.util.VideoEventUtils", "mobPendantStyleChange", "(Ljava/lang/String;)V", "0", map);
        }
        this.g = style;
        if (style == VideoPendantCircleStyle.NORMAL && LLLLLL() && (interfaceC1132560fT9 = (InterfaceC1132560fT9) this.a.LJJ(InterfaceC1132560fT9.class)) != null) {
            interfaceC1132560fT9.LJJIIZ();
        }
        EnhanceViewBlock enhanceViewBlockLLLLL = LLLLL(true);
        if (enhanceViewBlockLLLLL != null) {
            GoldBoosterKtxKt.LIZ(new ALambdaS82S0210000_19(enhanceViewBlockLLLLL, style, LLLLLL(), 2));
        }
        if (LL()) {
            LJLLLL(this.f, false);
        }
    }

    public final void LLZLLLL(C1132670fTK c1132670fTK) {
        boolean z;
        boolean z2;
        Integer numLIZIZ;
        Integer numLIZIZ2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updatePendantSize, ");
        sb.append(EnhanceVideoInfoManager.LJ());
        C1135420fXl.LIZ(StringBuilderCache.release(sb));
        IUgLargeFontService.LIZ.getClass();
        IUgLargeFontService iUgLargeFontServiceLIZ = UgLargeFontServiceDefaultImpl.LIZ();
        if (iUgLargeFontServiceLIZ != null && iUgLargeFontServiceLIZ.pendantScale() > 1.0f) {
            return;
        }
        if (LL() && EnhanceVideoInfoManager.LJ() && c1132670fTK != null && (numLIZIZ2 = c1132670fTK.LIZIZ()) != null && numLIZIZ2.intValue() > 0) {
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("updatePendantInsideSize isEnhanceManual=");
        sb2.append(LL());
        sb2.append(", $");
        sb2.append(EnhanceVideoInfoManager.LJ());
        sb2.append(", ");
        if (c1132670fTK != null && (numLIZIZ = c1132670fTK.LIZIZ()) != null && numLIZIZ.intValue() > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        sb2.append(z2);
        C1135420fXl.LIZ(StringBuilderCache.release(sb2));
        if (LLIIIZ()) {
            EnhanceViewBlock enhanceViewBlockLLLLL = LLLLL(true);
            if (enhanceViewBlockLLLLL != null) {
                EnhanceViewBlock.LLIFFJFJJ(enhanceViewBlockLLLLL, true, z, LLLLLL());
            }
        } else {
            EnhanceViewBlock enhanceViewBlockLLLLL2 = LLLLL(true);
            if (enhanceViewBlockLLLLL2 != null) {
                EnhanceViewBlock.LLIFFJFJJ(enhanceViewBlockLLLLL2, false, z, LLLLLL());
            }
            LJJZZI(VideoPendantCircleStyle.NORMAL);
        }
        if (LLZILL()) {
            EnhanceViewBlock enhanceViewBlockLLLLL3 = LLLLL(true);
            if (enhanceViewBlockLLLLL3 != null) {
                enhanceViewBlockLLLLL3.LJLIIL(VideoPendantReceiveStyle.FULL_ENHANCE);
                return;
            }
            return;
        }
        if (z) {
            LJLIIL(VideoPendantReceiveStyle.HAND);
            return;
        }
        if (LLIIIZ()) {
            LJLIIL(VideoPendantReceiveStyle.AUTO);
            return;
        }
        EnhanceViewBlock enhanceViewBlockLLLLL4 = LLLLL(true);
        if (enhanceViewBlockLLLLL4 == null) {
            return;
        }
        enhanceViewBlockLLLLL4.LJLIIL(VideoPendantReceiveStyle.NORMAL);
    }

    @Override // X.AbstractC1133610fUq
    public final void LJJIJL(C1133650fUu c1133650fUu) {
        C1132990fTq c1132990fTqLJ;
        boolean zAreEqual;
        boolean zAreEqual2;
        boolean zAreEqual3;
        C319640CYd c319640CYdLJFF;
        C1132670fTK c1132670fTKLJIIIIZZ;
        C1132990fTq c1132990fTqLJIJI;
        C1133000fTr c1133000fTrLJ;
        IVideoPendant iVideoPendantLIZIZ;
        IVideoPendant iVideoPendantLIZIZ2;
        C1132670fTK c1132670fTKLJIIIIZZ2;
        C1132670fTK c1132670fTKLJIIIIZZ3;
        C1132670fTK c1132670fTKLJIIIIZZ4;
        C1132670fTK c1132670fTKLJIIIIZZ5;
        C1132670fTK c1132670fTKLJIIIIZZ6;
        IVideoPendant iVideoPendantLIZIZ3;
        C1129430fO6 pendantPipelineConfig;
        InterfaceC1129440fO7 interfaceC1129440fO7;
        IPendantFactory iPendantFactoryLJII = PendantFactoryImpl.LJII();
        if (iPendantFactoryLJII != null && (iVideoPendantLIZIZ3 = iPendantFactoryLJII.LIZIZ()) != null && (pendantPipelineConfig = iVideoPendantLIZIZ3.getPendantPipelineConfig()) != null && (interfaceC1129440fO7 = pendantPipelineConfig.LIZJ) != null) {
            interfaceC1129440fO7.LJIILJJIL(this.f2950m);
        }
        Map<String, String> mapLJ = null;
        if (c1133650fUu != null && (c1132670fTKLJIIIIZZ6 = c1133650fUu.LJIIIIZZ()) != null) {
            c1132990fTqLJ = c1132670fTKLJIIIIZZ6.LJ();
        } else {
            c1132990fTqLJ = null;
        }
        this.h = c1132990fTqLJ;
        if (c1133650fUu != null && (c1132670fTKLJIIIIZZ5 = c1133650fUu.LJIIIIZZ()) != null) {
            zAreEqual = Intrinsics.areEqual(c1132670fTKLJIIIIZZ5.LIZLLL(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        this.c = zAreEqual;
        if (c1133650fUu != null && (c1132670fTKLJIIIIZZ4 = c1133650fUu.LJIIIIZZ()) != null) {
            zAreEqual2 = Intrinsics.areEqual(c1132670fTKLJIIIIZZ4.LIZ(), Boolean.TRUE);
        } else {
            zAreEqual2 = false;
        }
        this.d = zAreEqual2;
        if (c1133650fUu != null && (c1132670fTKLJIIIIZZ3 = c1133650fUu.LJIIIIZZ()) != null) {
            zAreEqual3 = Intrinsics.areEqual(c1132670fTKLJIIIIZZ3.LIZJ(), Boolean.TRUE);
        } else {
            zAreEqual3 = false;
        }
        this.e = zAreEqual3;
        if (c1133650fUu != null && (c1132670fTKLJIIIIZZ2 = c1133650fUu.LJIIIIZZ()) != null) {
            c319640CYdLJFF = c1132670fTKLJIIIIZZ2.LJFF();
        } else {
            c319640CYdLJFF = null;
        }
        this.k = c319640CYdLJFF;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPreProcessBar:\nenhancePendantCanShow=");
        sb.append(this.c);
        sb.append("\nenhanceManual=");
        sb.append(this.d);
        sb.append("\nisReachManualMax=");
        sb.append(this.e);
        sb.append("\nfullEnhanceConfig=");
        sb.append(this.k);
        C1135420fXl.LIZ(StringBuilderCache.release(sb));
        this.j = true;
        LLZ();
        if (this.e) {
            boolean z = C1134510fWI.LIZ;
            C1134510fWI.LIZ = false;
            IPendantFactory iPendantFactoryLJII2 = PendantFactoryImpl.LJII();
            if (iPendantFactoryLJII2 != null && (iVideoPendantLIZIZ2 = iPendantFactoryLJII2.LIZIZ()) != null) {
                iVideoPendantLIZIZ2.stopPendantCount();
            }
            IPendantFactory iPendantFactoryLJII3 = PendantFactoryImpl.LJII();
            if (iPendantFactoryLJII3 != null && (iVideoPendantLIZIZ = iPendantFactoryLJII3.LIZIZ()) != null) {
                iVideoPendantLIZIZ.startPendantCount();
            }
        }
        if (c1133650fUu != null) {
            c1132670fTKLJIIIIZZ = c1133650fUu.LJIIIIZZ();
        } else {
            c1132670fTKLJIIIIZZ = null;
        }
        LLZLLLL(c1132670fTKLJIIIIZZ);
        if (LLZILL()) {
            Lazy lazy = VideoPendantAwardManager.LIZ;
            LJLLLL(VideoPendantAwardManager.LIZIZ, false);
            if (c1133650fUu != null && (c1132990fTqLJIJI = c1133650fUu.LJIJI()) != null && (c1133000fTrLJ = c1132990fTqLJIJI.LJ()) != null) {
                mapLJ = c1133000fTrLJ.LJ();
            }
            C1132100fSP.LJIIIZ(mapLJ);
        }
        if (LL()) {
            Lazy lazy2 = VideoPendantAwardManager.LIZ;
            LJLLLL(VideoPendantAwardManager.LIZIZ, false);
        }
    }

    @Override // com.ss.android.ugc.pendant.pendant_optimize.component.AbsBlockComponent
    public final AbstractC1130440fPj LLLFF(ViewGroup pendant, InterfaceC1136760fZv bContext) {
        Intrinsics.checkNotNullParameter(pendant, "pendant");
        Intrinsics.checkNotNullParameter(bContext, "bContext");
        return new EnhanceViewBlock(pendant, bContext);
    }

    @Override // X.InterfaceC1132130fSS
    public final void LJLLLL(int i, boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updatePendantReceiveStyle, ");
        sb.append(i);
        C1135420fXl.LIZ(StringBuilderCache.release(sb));
        if (AccountProxyService.userService().isLogin() && LL()) {
            boolean z2 = true;
            if (LLZILL()) {
                EnhanceViewBlock enhanceViewBlockLLLLL = LLLLL(true);
                if (enhanceViewBlockLLLLL != null) {
                    VideoPendantCircleStyle videoPendantCircleStyle = this.g;
                    int i2 = this.f;
                    float f = i2;
                    float f2 = i;
                    if (i <= i2 || !z) {
                        z2 = false;
                    }
                    enhanceViewBlockLLLLL.LJJLIIJ(videoPendantCircleStyle, f, f2, z2, false);
                }
            } else {
                if (i > 0 && EnhanceVideoInfoManager.LJ()) {
                    LJLIIL(VideoPendantReceiveStyle.HAND);
                } else {
                    LJLIIL(VideoPendantReceiveStyle.AUTO);
                }
                final EnhanceViewBlock enhanceViewBlockLLLLL2 = LLLLL(true);
                if (enhanceViewBlockLLLLL2 != null) {
                    final VideoPendantCircleStyle style = this.g;
                    final float f3 = this.f;
                    final float f4 = i;
                    Intrinsics.checkNotNullParameter(style, "style");
                    GoldBoosterKtxKt.LIZ(new Function0<Unit>() { // from class: com.ss.android.ugc.pendant_base.enhance_pendant.EnhanceViewBlock$updateHandAwardUI$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            FlipNumberView flipNumberView;
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(enhanceViewBlockLLLLL2.c, R.id.jas);
                            FlipNumberView flipNumberView2 = null;
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof FlipNumberView) {
                                flipNumberView = (FlipNumberView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                            } else {
                                flipNumberView = null;
                            }
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(enhanceViewBlockLLLLL2.c, R.id.jat);
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 instanceof FlipNumberView) {
                                flipNumberView2 = (FlipNumberView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                            }
                            int i3 = C0UIZ.LIZ[style.ordinal()];
                            if (i3 != 1) {
                                if (i3 == 2) {
                                    if (flipNumberView != null) {
                                        float f5 = f3;
                                        float f6 = f4;
                                        List<String> list = FlipNumberView.j;
                                        flipNumberView.LJ(f5, f6, 0);
                                    }
                                } else {
                                    throw new NoWhenBranchMatchedException();
                                }
                            } else if (flipNumberView2 != null) {
                                float f7 = f3;
                                float f8 = f4;
                                List<String> list2 = FlipNumberView.j;
                                flipNumberView2.LJ(f7, f8, 0);
                            }
                            return Unit.INSTANCE;
                        }
                    });
                }
            }
            this.f = i;
        }
    }
}
