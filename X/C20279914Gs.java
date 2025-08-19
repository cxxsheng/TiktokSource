package X;

import Y.AObjectS343S0200000_40;
import Y.AObjectS828S0100000_40;
import android.app.Activity;
import android.content.Context;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.Display;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.adaptation.AdaptationOptimizeVnExperiment;
import com.ss.android.ugc.aweme.adaptation.AdaptationVnStickerStrategyExp;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.feed.helper.FeedAdaptionAB;
import com.ss.android.ugc.aweme.feed.helper.FeedScreenAdaptVn;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.OcrLocation;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.jingxuan.core.api.DefaultJxAdaptation;
import com.ss.android.ugc.aweme.jingxuan.core.experiment.JXPadCleanModeExp;
import com.ss.android.ugc.aweme.jingxuan.core.experiment.JxLandscapeMoveUpOptExp;
import com.ss.android.ugc.aweme.jingxuan.core.experiment.JxPadVideoSizeOpt;
import com.ss.android.ugc.aweme.longervideo.utils.LongerVideoSizeUtils;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.pad_impl.feed.PadBusinessFeedServiceImpl;
import com.ss.android.ugc.aweme.playlet.service.PlayletServiceProvider;
import java.lang.ref.WeakReference;
import java.util.Objects;

/* renamed from: X.14Gs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public class C20279914Gs {
    public static int LIZLLL;
    public static int LJ;
    public static int LJFF;
    public static int LJI;
    public int LIZ = -1;
    public int LIZIZ = -1;
    public WeakReference<View> LIZJ = new WeakReference<>(null);

    public static void LJIIIIZZ(Context context) {
        try {
            LJFF = UIUtils.getStatusBarHeight(context);
            ScreenUtils.getNavigationBarHeight();
            LJII(context);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.h.fee107", "inscrmet2", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static int LJI(Context context) {
        if (context == null) {
            return 3;
        }
        if (LJ == 0 || LIZLLL == 0) {
            LJII(context);
        }
        double d = LIZLLL / LJ;
        if (d <= 0.5d) {
            return 1;
        }
        if (d < 0.6666666666666666d) {
            return 3;
        }
        return 2;
    }

    public static void LJII(Context context) {
        if (C860380XiL.LIZ()) {
            Display defaultDisplay = ((Activity) context).getWindowManager().getDefaultDisplay();
            DisplayMetrics displayMetrics = new DisplayMetrics();
            defaultDisplay.getRealMetrics(displayMetrics);
            LJI = displayMetrics.heightPixels;
            LJ = C860380XiL.LIZIZ();
            LIZLLL = C860380XiL.LIZJ();
            return;
        }
        Display defaultDisplay2 = ((Activity) context).getWindowManager().getDefaultDisplay();
        DisplayMetrics displayMetrics2 = new DisplayMetrics();
        PadCommonServiceImpl.LIZJ().executeOperationInDifferentMode(new AObjectS343S0200000_40(defaultDisplay2, displayMetrics2, 1), new AObjectS343S0200000_40(defaultDisplay2, displayMetrics2, 2));
        LJI = displayMetrics2.heightPixels;
        LIZLLL = displayMetrics2.widthPixels;
    }

    public static boolean LJIIIZ(Context context, Aweme aweme) {
        FeedScreenAdaptVn.LJII.getClass();
        if (FeedScreenAdaptVn.LJII(aweme) && AdaptationVnStickerStrategyExp.LIZ() == 2 && AdaptationOptimizeVnExperiment.LIZ()) {
            if (!ABManager.getInstance().getBooleanValue(true, "tag_opt_slides_detail_opt", 31744, true) || !PhotosService.LIZIZ.LJJJLL(context)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static void LJIJI(View view, int i, int i2) {
        if (view.getLayoutParams() == null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new ViewGroup.LayoutParams(0, 0));
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            if (layoutParams.width != i || layoutParams.height != i2) {
                view.getLayoutParams().width = i;
                view.getLayoutParams().height = i2;
                view.requestLayout();
            }
        }
    }

    public final void LJIIL(Context context, Aweme aweme, View view, int i, String str) {
        if (aweme != null && aweme.getVideo() != null && view != null) {
            Video video = aweme.getVideo();
            if (LJ == 0 || LIZLLL == 0) {
                LJII(context);
            }
            int width = video.getWidth();
            int height = video.getHeight();
            int i2 = C14HE.LJIIL;
            LIZIZ(context, aweme, view, width, height, C920003bv.LIZ.LIZJ + C14HE.LJIJ, i, str);
        }
    }

    public static void LJIIJJI(View view, int i, int i2, int i3, int i4, C1665370tKW c1665370tKW) {
        int i5;
        if (i / i3 > i2 / i4) {
            if (i > 0 && i2 > 0) {
                i5 = (i2 * i3) / i;
            } else {
                i5 = i3;
                i3 = i5;
            }
        } else if (i > 0 && i2 > 0) {
            i3 = (i * i4) / i2;
            i5 = i4;
        } else {
            i5 = i4;
            i3 = i5;
        }
        if (c1665370tKW != null) {
            c1665370tKW.LIZ = i3;
            c1665370tKW.LIZIZ = i5;
        }
        LJIJ(i5, view, null, null, i3, 0);
    }

    public final void LJIJJLI(Context context, Aweme aweme, View view, int i, int i2, String str) {
        if (context != null && aweme != null && view != null) {
            if (C1093580eSH.LIZIZ.LIZIZ().LJI(aweme) || aweme.isVr() || (aweme.isMultiImage() && !aweme.isItemRoundedCorner && !Objects.equals(str, "record_inspire_detail"))) {
                LJIJI(view, -1, -1);
            } else {
                if (aweme.getVideo() == null) {
                    return;
                }
                LJIILLIIL(context, view, aweme, null, aweme.getVideo().getWidth(), aweme.getVideo().getHeight(), aweme.getOcrLocation(), i, i2, str);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIJ(int r7, android.view.View r8, java.lang.String r9, com.ss.android.ugc.aweme.feed.model.Aweme r10, int r11, int r12) {
        /*
            if (r8 != 0) goto L3
            return
        L3:
            android.view.ViewGroup$LayoutParams r2 = r8.getLayoutParams()
            android.view.ViewGroup$MarginLayoutParams r2 = (android.view.ViewGroup.MarginLayoutParams) r2
            if (r2 != 0) goto Lc
            return
        Lc:
            boolean r0 = com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.landscape.experiment.LandscapeVideoCalcOptExp.LIZ()
            if (r0 != 0) goto L1b
            int r0 = r2.width
            if (r0 != r11) goto L1b
            int r0 = r2.height
            if (r0 != r7) goto L1b
            return
        L1b:
            boolean r0 = com.ss.android.ugc.playerkit.exp.PlayerSettingCenter.isOddSurfaceViewSizeCheckAndChange()
            if (r0 == 0) goto L31
            boolean r0 = r8 instanceof android.view.SurfaceView
            if (r0 == 0) goto L31
            int r0 = r11 % 2
            if (r0 == 0) goto L2b
            int r11 = r11 + 1
        L2b:
            int r0 = r7 % 2
            if (r0 == 0) goto L31
            int r7 = r7 + (-1)
        L31:
            boolean r0 = com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.landscape.experiment.LandscapeVideoCalcOptExp.LIZ()
            if (r0 == 0) goto L8d
            boolean r0 = r2 instanceof android.widget.FrameLayout.LayoutParams
            if (r0 == 0) goto L7f
            r6 = r2
            android.widget.FrameLayout$LayoutParams r6 = (android.widget.FrameLayout.LayoutParams) r6
            X.0tT0 r0 = X.C1670630tT0.LIZ
            r0.getClass()
            boolean r0 = X.C1670630tT0.LIZJ(r10)
            if (r0 == 0) goto L7b
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.jingxuan.core.experiment.JxLandscapeMoveUpOptExp.LIZIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L76
            boolean r0 = com.ss.android.ugc.aweme.longervideo.utils.LongerVideoSizeUtils.LIZ(r10)
            if (r0 != 0) goto L76
            int r5 = X.C2266381DgX.LJ(r7, r12, r8, r10, r9)
        L61:
            if (r5 <= 0) goto L7b
            r4 = 80
        L65:
            int r3 = r6.gravity
            int r1 = r6.bottomMargin
            int r0 = r6.width
            if (r0 != r11) goto L92
            int r0 = r6.height
            if (r0 != r7) goto L92
            if (r1 != r5) goto L92
            if (r3 != r4) goto L92
            return
        L76:
            int r5 = X.C2266381DgX.LIZ(r9, r7, r12, r10)
            goto L61
        L7b:
            r4 = 17
            r5 = 0
            goto L65
        L7f:
            int r0 = r2.width
            if (r0 != r11) goto L88
            int r0 = r2.height
            if (r0 != r7) goto L88
            return
        L88:
            r2.width = r11
            r2.height = r7
            goto L9a
        L8d:
            r2.width = r11
            r2.height = r7
            goto L9a
        L92:
            r6.gravity = r4
            r6.bottomMargin = r5
            r6.width = r11
            r6.height = r7
        L9a:
            boolean r0 = r8 instanceof X.InterfaceC1670780tTF
            if (r0 == 0) goto Ld6
            r1 = r8
            X.0tTF r1 = (X.InterfaceC1670780tTF) r1
            java.lang.Boolean r0 = com.ss.android.ugc.playerkit.exp.PlayerSettingCenter.isFixSetLayoutParamsANR()
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto Ld3
            java.lang.String r0 = "FeedAllScreenHelper.resizeView"
        Lad:
            r1.Od(r2, r0)
        Lb0:
            r0 = 0
            r8.setRotation(r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "resizeView: "
            r1.append(r0)
            r1.append(r11)
            java.lang.String r0 = "X"
            r1.append(r0)
            r1.append(r7)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r1 = 4
            java.lang.String r0 = "FeedAllScreenHelper"
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r1, r0, r2)
            return
        Ld3:
            java.lang.String r0 = "UNKNOWN"
            goto Lad
        Ld6:
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(r8, r2)
            goto Lb0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20279914Gs.LJIJ(int, android.view.View, java.lang.String, com.ss.android.ugc.aweme.feed.model.Aweme, int, int):void");
    }

    public final void LIZLLL(View view, Aweme aweme, int i, int i2, int i3, int i4, String str) {
        if (LIZLLL / LJ >= 0.6666666666666666d) {
            LJIIJJI(view, i, i2, i3, i4, null);
        } else {
            LJIIJ(view, aweme, i, i2, i4, i3, i4, null, str);
        }
    }

    public final void LJIILL(Aweme aweme, Video video, View view, View view2, int i, int i2, String str) {
        if (aweme != null && aweme.getVideo() != null && video != null) {
            LIZLLL(view, aweme, video.getWidth(), video.getHeight(), i2, i, str);
            if (view2 != null) {
                LIZLLL(view2, aweme, video.getWidth(), video.getHeight(), i2, i, str);
            }
        }
    }

    public final void LJIJJ(Context context, Aweme aweme, View view, View view2, int i, int i2, String str) {
        if (aweme != null) {
            if (aweme.isVr()) {
                LJIJI(view, -1, -1);
                if (view2 != null) {
                    LJIJI(view2, -1, -1);
                    return;
                }
                return;
            }
            if (aweme.getVideo() == null) {
                return;
            }
            LJIILIIL(context, aweme, view, view2, aweme.getOcrLocation(), i, i2, str);
            return;
        }
        CrashlyticsWrapper.catchException(new NullPointerException("aweme is null"));
    }

    public final void LJIILIIL(Context context, Aweme aweme, View view, View view2, OcrLocation ocrLocation, int i, int i2, String str) {
        if (aweme != null && aweme.getVideo() != null) {
            Video video = aweme.getVideo();
            LJIILLIIL(context, view, aweme, null, video.getWidth(), video.getHeight(), ocrLocation, i, i2, str);
            if (view2 != null) {
                LJIILLIIL(context, view2, aweme, null, video.getWidth(), video.getHeight(), ocrLocation, i, i2, str);
            }
        }
    }

    public void LIZIZ(Context context, Aweme aweme, View view, int i, int i2, int i3, int i4, String str) {
        if (PadBusinessFeedServiceImpl.LJIIZILJ().LJII()) {
            LJIIJJI(view, i, i2, LIZLLL, LJ, null);
            return;
        }
        int i5 = LIZLLL;
        int i6 = LJ;
        double d = i5 / i6;
        if (d <= 0.5d) {
            LJ(view, aweme, i, i2, i3, i5, i4, null, str);
        } else if (d >= 0.6666666666666666d) {
            LJIIJJI(view, i, i2, i5, i6, null);
        } else {
            LJIIJ(view, aweme, i, i2, i3, i5, i4, null, str);
        }
    }

    public final void LJIIJ(View view, Aweme aweme, int i, int i2, int i3, int i4, int i5, C1665370tKW c1665370tKW, String str) {
        int i6;
        int i7;
        double d = i / i2;
        double d2 = i4 / i3;
        if (d <= 0.5625d && d2 <= 0.5625d && d >= 0.4699999988079071d) {
            if (i > 0 && i2 > 0) {
                i7 = (i * i3) / i2;
            } else {
                i7 = i3;
            }
            C20058913Ts.LIZ(4, aweme.getAid());
            i6 = i3;
        } else {
            if (i > 0 && i2 > 0) {
                i6 = (i2 * i4) / i;
            } else {
                i6 = i4;
            }
            C20058913Ts.LIZ(3, aweme.getAid());
            i7 = i4;
        }
        LIZ(view, aweme, i7, i6, i3, i4, i5, c1665370tKW, str);
    }

    public final void LJIILJJIL(Context context, Aweme aweme, Video video, View view, View view2, OcrLocation ocrLocation, int i, int i2, String str) {
        if (aweme != null && aweme.getVideo() != null && video != null) {
            LJIILLIIL(context, view, aweme, video, video.getWidth(), video.getHeight(), ocrLocation, i, i2, str);
            if (view2 != null) {
                LJIILLIIL(context, view2, aweme, video, video.getWidth(), video.getHeight(), ocrLocation, i, i2, str);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(android.view.View r10, com.ss.android.ugc.aweme.feed.model.Aweme r11, int r12, int r13, int r14, int r15, int r16, X.C1665370tKW r17, java.lang.String r18) {
        /*
            r9 = this;
            double r4 = (double) r12
            double r0 = (double) r13
            double r4 = r4 / r0
            double r2 = (double) r15
            double r0 = (double) r14
            double r2 = r2 / r0
            r7 = 4603804719079489536(0x3fe4000000000000, double:0.625)
            int r0 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
            r6 = 1
            if (r0 > 0) goto L37
            int r0 = (r2 > r7 ? 1 : (r2 == r7 ? 0 : -1))
            if (r0 > 0) goto L37
            r1 = 4602138387195887616(0x3fde147ae0000000, double:0.4699999988079071)
            int r0 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r0 < 0) goto L37
            java.lang.String r0 = "aweme"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.search.FeedShouldChangeVideoAdaptExp.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L4b
            java.lang.String r1 = r11.shootWay
            java.lang.String r0 = "ai_chat_result_publish"
            boolean r0 = android.text.TextUtils.equals(r0, r1)
            if (r0 == 0) goto L4b
        L37:
            if (r12 <= 0) goto L49
            if (r13 <= 0) goto L49
            int r13 = r13 * r15
            int r13 = r13 / r12
        L3d:
            java.lang.String r0 = r11.getAid()
            X.C20058913Ts.LIZ(r6, r0)
            r12 = r15
        L45:
            r9.LIZ(r10, r11, r12, r13, r14, r15, r16, r17, r18)
            return
        L49:
            r13 = r15
            goto L3d
        L4b:
            com.ss.android.ugc.aweme.im.service.IIMService r0 = com.ss.android.ugc.aweme.im.IMProxy.get()
            X.0yF0 r0 = r0.getFeedService()
            boolean r0 = r0.LIZ()
            if (r0 != 0) goto L62
            com.ss.ugc.aweme.ImMsgPost r0 = r11.imMsgPost
            if (r0 == 0) goto L62
            int r0 = r0.actionType
            if (r0 != r6) goto L62
            goto L37
        L62:
            if (r12 <= 0) goto L72
            if (r13 <= 0) goto L72
            int r12 = r12 * r14
            int r12 = r12 / r13
        L68:
            java.lang.String r1 = r11.getAid()
            r0 = 2
            X.C20058913Ts.LIZ(r0, r1)
            r13 = r14
            goto L45
        L72:
            r12 = r14
            goto L68
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20279914Gs.LJ(android.view.View, com.ss.android.ugc.aweme.feed.model.Aweme, int, int, int, int, int, X.0tKW, java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x02ed  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0321  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0339  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x03ce  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x03d2  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x03d6  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x03da  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x026b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(android.view.View r54, com.ss.android.ugc.aweme.feed.model.Aweme r55, int r56, int r57, int r58, int r59, int r60, X.C1665370tKW r61, java.lang.String r62) {
        /*
            Method dump skipped, instructions count: 1310
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20279914Gs.LIZ(android.view.View, com.ss.android.ugc.aweme.feed.model.Aweme, int, int, int, int, int, X.0tKW, java.lang.String):void");
    }

    public final void LJIILLIIL(Context context, View view, Aweme aweme, Video video, int i, int i2, OcrLocation ocrLocation, int i3, int i4, String str) {
        boolean z;
        if (C21629519e6.LJJLIIIJLLLLLLLZ(aweme)) {
            if (i3 != 0) {
                if (aweme != null && aweme.getAwemeType() == 135) {
                    if (LJI == 0) {
                        LJII(context);
                    }
                    int i5 = LJ - LJI;
                    if (view.getLayoutParams() instanceof FrameLayout.LayoutParams) {
                        ((FrameLayout.LayoutParams) view.getLayoutParams()).gravity = 17;
                    }
                    LJIJI(view, LIZLLL, LJI);
                    int i6 = C14HE.LJIIL;
                    C920003bv.LIZ.getClass();
                    if (C14HE.LJIIZILJ == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    int i7 = LJI - i3;
                    float f = (i7 - (i5 * 2)) / 2.0f;
                    if (z) {
                        f = i7 / 2.0f;
                    }
                    view.setTranslationY(f);
                    return;
                }
                CrashlyticsWrapper.catchException(new NullPointerException("aweme is not VR Video"));
                return;
            }
            return;
        }
        LJIIZILJ(context, view, aweme, video, i, i2, null, ocrLocation, i3, i4, str);
    }

    public final void LJFF(View view, Aweme aweme, int i, int i2, int i3, int i4, int i5, C1665370tKW c1665370tKW, OcrLocation ocrLocation, String str) {
        int i6;
        int i7;
        double d = i;
        double d2 = i2;
        double d3 = d / d2;
        double d4 = i4;
        double d5 = i3;
        double d6 = d4 / d5;
        if (d3 <= 0.625d && d6 <= 0.625d && d3 >= 0.4699999988079071d) {
            if (i > 0 && i2 > 0) {
                double d7 = d5 / d2;
                if (ocrLocation != null) {
                    double d8 = ocrLocation.xMin;
                    double d9 = ocrLocation.xMax;
                    FeedAdaptionAB feedAdaptionAB = FeedAdaptionAB.LIZ;
                    double doubleValue = SettingsManager.getInstance().getDoubleValue("full_screen_cut_buffer", 0.05d);
                    if (doubleValue <= 0.0d && doubleValue >= 1.0d) {
                        doubleValue = 0.0d;
                    }
                    if (d8 != 0.0d && d9 != 1.0d) {
                        if (d8 > 0.0d && d9 < 1.0d) {
                            double d10 = 1.0d - d9;
                            if (d10 < d8) {
                                d8 = d10;
                            }
                            double d11 = d4 / d;
                            if (i > i4) {
                                double d12 = (i - i4) / d;
                                double d13 = d8 * 2.0d;
                                if (d12 > d13) {
                                    double d14 = 1.0d - (d12 - d13);
                                    if (d7 >= d14 && d7 - d14 > doubleValue) {
                                        i6 = (int) (d * d14);
                                        i7 = (int) (d2 * d14);
                                        C20058913Ts.LIZ(5, aweme.getAid());
                                    } else {
                                        i6 = (int) (d * d7);
                                        C20058913Ts.LIZ(6, aweme.getAid());
                                    }
                                } else {
                                    double d15 = ((d13 - d12) + 1.0d) * d11;
                                    if (d7 >= d15 && d7 - d15 > doubleValue) {
                                        i7 = (int) (d2 * d15);
                                        i6 = (int) (d * d15);
                                        C20058913Ts.LIZ(5, aweme.getAid());
                                    } else {
                                        i6 = (int) (d * d7);
                                        C20058913Ts.LIZ(6, aweme.getAid());
                                    }
                                }
                            } else {
                                double d16 = ((d8 * 2.0d) + 1.0d) * d11;
                                if (d7 >= d16 && d7 - d16 > doubleValue) {
                                    i6 = (int) (d * d16);
                                    i7 = (int) (d2 * d16);
                                    C20058913Ts.LIZ(5, aweme.getAid());
                                } else {
                                    i6 = (int) (d * d7);
                                    C20058913Ts.LIZ(6, aweme.getAid());
                                }
                            }
                        } else {
                            i6 = (int) (d * d7);
                            C20058913Ts.LIZ(6, aweme.getAid());
                        }
                    } else {
                        if (i > i4) {
                            i7 = (int) (d2 * (d4 / d));
                            C20058913Ts.LIZ(5, aweme.getAid());
                        } else {
                            double d17 = d4 / d;
                            if (d7 >= d17 && d7 - d17 > doubleValue) {
                                i7 = (int) (d2 * d17);
                                C20058913Ts.LIZ(5, aweme.getAid());
                            } else {
                                i6 = (int) (d * d7);
                                C20058913Ts.LIZ(6, aweme.getAid());
                            }
                        }
                        i6 = i4;
                    }
                } else {
                    i6 = (int) (d * d7);
                    C20058913Ts.LIZ(6, aweme.getAid());
                }
                i7 = i3;
            } else {
                C20058913Ts.LIZ(6, aweme.getAid());
                i6 = i3;
                i7 = i3;
            }
        } else if (i > 0 && i2 > 0) {
            double d18 = d4 / d;
            if (ocrLocation != null) {
                double d19 = ocrLocation.yMin;
                double d20 = ocrLocation.yMax;
                FeedAdaptionAB feedAdaptionAB2 = FeedAdaptionAB.LIZ;
                double doubleValue2 = SettingsManager.getInstance().getDoubleValue("full_screen_cut_buffer", 0.05d);
                if (doubleValue2 <= 0.0d && doubleValue2 >= 1.0d) {
                    doubleValue2 = 0.0d;
                }
                if (d19 != 0.0d && d20 != 1.0d) {
                    if (d19 > 0.0d && d20 < 1.0d) {
                        double d21 = 1.0d - d20;
                        if (d21 >= d19) {
                            d21 = d19;
                        }
                        double d22 = d5 / d2;
                        if (i2 > i3) {
                            double d23 = (i2 - i3) / d2;
                            double d24 = d21 * 2.0d;
                            if (d23 > d24) {
                                double d25 = 1.0d - (d23 - d24);
                                if (d18 >= d25 && d18 - d25 > doubleValue2) {
                                    i7 = (int) (d2 * d25);
                                    i6 = (int) (d * d25);
                                    C20058913Ts.LIZ(6, aweme.getAid());
                                } else {
                                    i7 = (int) (d2 * d18);
                                    C20058913Ts.LIZ(5, aweme.getAid());
                                }
                            } else {
                                double d26 = ((d24 - d23) + 1.0d) * d22;
                                if (d18 >= d26 && doubleValue2 - d26 > doubleValue2) {
                                    i6 = (int) (d * d26);
                                    i7 = (int) (d26 * d2);
                                    C20058913Ts.LIZ(6, aweme.getAid());
                                } else {
                                    i7 = (int) (d2 * d18);
                                    C20058913Ts.LIZ(5, aweme.getAid());
                                }
                            }
                        } else {
                            double d27 = ((d21 * 2.0d) + 1.0d) * d22;
                            if (d18 >= d27 && d18 - d27 > doubleValue2) {
                                i6 = (int) (d * d27);
                                i7 = (int) (d27 * d2);
                                C20058913Ts.LIZ(6, aweme.getAid());
                            } else {
                                i7 = (int) (d2 * d18);
                                C20058913Ts.LIZ(5, aweme.getAid());
                            }
                        }
                    } else {
                        i7 = (int) (d2 * d18);
                        C20058913Ts.LIZ(5, aweme.getAid());
                    }
                } else {
                    if (i2 > i3) {
                        i6 = (int) (d * (d5 / d2));
                        C20058913Ts.LIZ(6, aweme.getAid());
                    } else {
                        double d28 = d5 / d2;
                        if (d18 >= d28 && d18 - d28 > doubleValue2) {
                            i6 = (int) (d * d28);
                            C20058913Ts.LIZ(6, aweme.getAid());
                        } else {
                            i7 = (int) (d2 * d18);
                            C20058913Ts.LIZ(5, aweme.getAid());
                        }
                    }
                    i7 = i3;
                }
            } else {
                i7 = (int) (d2 * d18);
                C20058913Ts.LIZ(5, aweme.getAid());
            }
            i6 = i4;
        } else {
            C20058913Ts.LIZ(5, aweme.getAid());
            i6 = i4;
            i7 = i4;
        }
        LIZ(view, aweme, i6, i7, i3, i4, i5, c1665370tKW, str);
    }

    public final void LJIIZILJ(Context context, View view, Aweme aweme, Video video, int i, int i2, C1665370tKW c1665370tKW, OcrLocation ocrLocation, int i3, int i4, String str) {
        Object surface;
        int i5 = i3;
        if (C2248551Css.LIZIZ.LJI(context, view, aweme, video, i, i2, c1665370tKW, ocrLocation, i5, i4, str, new AObjectS828S0100000_40(this, 1))) {
            return;
        }
        if (IPadCommonServiceDelegate.INSTANCE.isInPadLandscapeMode()) {
            DefaultJxAdaptation.LJ().LIZJ();
            if (!JXPadCleanModeExp.LIZJ) {
                ((Number) JxPadVideoSizeOpt.LIZ.getValue()).intValue();
            }
            LJIIJJI(view, i, i2, i4, i5, c1665370tKW);
            return;
        }
        if (LJ == 0 || LIZLLL == 0) {
            LJII(context);
        }
        int i6 = C14HE.LJIIL;
        int i7 = C920003bv.LIZ.LIZJ;
        if (i7 == 0) {
            i7 = i5;
        }
        if (i5 > 0) {
            i7 = i5;
        }
        if (!((Boolean) JxLandscapeMoveUpOptExp.LIZIZ.getValue()).booleanValue() || !LongerVideoSizeUtils.isHorizontal(aweme)) {
            DefaultJxAdaptation.LJ().LIZJ();
        }
        if (Objects.equals(str, "playlet") && PlayletServiceProvider.INSTANCE.getPlayletHelper().LJJIIZI(aweme, str)) {
            int iApplyDimension = (int) TypedValue.applyDimension(1, C14HE.LJIIJ(context), context.getResources().getDisplayMetrics());
            i5 -= iApplyDimension;
            i7 -= iApplyDimension;
        }
        Object surface2 = " Not SurfaceView";
        if (((view instanceof TextureView) || (view instanceof SurfaceView)) && new AbstractC392601Xt() { // from class: X.01Bc
            @Override // com.ss.android.ugc.aweme.player.ab.LaunchOpt
            public final String kevaKey() {
                return "feed_screen_log_anr_opt";
            }

            @Override // com.ss.android.ugc.aweme.player.ab.LaunchOpt
            public final Integer abValue() {
                return Integer.valueOf(ABManager.getInstance().getIntValue(true, "feed_screen_log_anr_opt", 31744, 0));
            }
        }.getValue().intValue() != 1) {
            StringBuilder sb = new StringBuilder("resizeVideoV2 called with: view  = ");
            sb.append(view);
            sb.append(", surface = ");
            if (!(view instanceof SurfaceView)) {
                surface = " Not SurfaceView";
            } else {
                surface = ((SurfaceView) view).getHolder().getSurface();
            }
            sb.append(surface);
            sb.append(", width = ");
            sb.append(i);
            sb.append(", height = ");
            sb.append(i2);
            sb.append(", isFullScreen = true ocrLocation = ");
            sb.append(ocrLocation);
            sb.append(", mScreenHeight=");
            sb.append(LJ);
            sb.append(" mScreenWidth");
            sb.append(LIZLLL);
            sb.append(" screenHeight=");
            sb.append(i7);
            sb.append(" isOpenFeedAdaptionThree");
            sb.append(FeedAdaptionAB.LIZ());
            sb.append(", viewPagerHeight=");
            sb.append(i5);
            sb.append(", viewPagerWidth=");
            sb.append(i4);
            CrashlyticsWrapper.log(4, "FeedAllScreenHelper", sb.toString());
        }
        if (LIZLLL >= LJ) {
            LJII(context);
            CrashlyticsWrapper.log(4, "FeedAllScreenHelper", "resizeVideoV2 called with: mScreenHeight = " + LJ + " mScreenWidth" + LIZLLL);
        }
        if (new AbstractC392601Xt() { // from class: X.01Bc
            @Override // com.ss.android.ugc.aweme.player.ab.LaunchOpt
            public final String kevaKey() {
                return "feed_screen_log_anr_opt";
            }

            @Override // com.ss.android.ugc.aweme.player.ab.LaunchOpt
            public final Integer abValue() {
                return Integer.valueOf(ABManager.getInstance().getIntValue(true, "feed_screen_log_anr_opt", 31744, 0));
            }
        }.getValue().intValue() != 1) {
            Objects.toString(view);
            if (view instanceof SurfaceView) {
                surface2 = ((SurfaceView) view).getHolder().getSurface();
            }
            Objects.toString(surface2);
            Objects.toString(ocrLocation);
            FeedAdaptionAB.LIZ();
        }
        LIZJ(context, view, aweme, video, i, i2, c1665370tKW, ocrLocation, i7, i4, i5, str);
    }

    public void LIZJ(Context context, View view, Aweme aweme, Video video, int i, int i2, C1665370tKW c1665370tKW, OcrLocation ocrLocation, int i3, int i4, int i5, String str) {
        int i6 = i3;
        if (PadBusinessFeedServiceImpl.LJIIZILJ().LJII()) {
            LJIIJJI(view, i, i2, i4, i5, c1665370tKW);
            return;
        }
        if (video == null) {
            aweme.getVideo();
        }
        if (LJIIIZ(context, aweme)) {
            i6 -= LJFF;
            FeedScreenAdaptVn feedScreenAdaptVn = FeedScreenAdaptVn.LJII;
            int i7 = LJFF;
            feedScreenAdaptVn.getClass();
            FeedScreenAdaptVn.LJIIIIZZ(i7, view);
        } else {
            FeedScreenAdaptVn.LJII.getClass();
            FeedScreenAdaptVn.LJIIIIZZ(0, view);
        }
        int i8 = LIZLLL;
        double d = i8 / LJ;
        if (d <= 0.5d) {
            if (FeedAdaptionAB.LIZ() && ocrLocation != null) {
                LJFF(view, aweme, i, i2, i6, LIZLLL, i5, c1665370tKW, ocrLocation, str);
                return;
            } else {
                LJ(view, aweme, i, i2, i6, LIZLLL, i5, c1665370tKW, str);
                return;
            }
        }
        if (d >= 0.6666666666666666d) {
            LJIIJJI(view, i, i2, i4, i5, c1665370tKW);
        } else {
            LJIIJ(view, aweme, i, i2, i6, i8, i5, c1665370tKW, str);
        }
    }
}
