package X;

import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.layer.dynamicelement.MultiLinkMicSeatGiftIconElement;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.videotalk.quickinteract.interactView.LinkMicQuickInteractView;
import com.bytedance.android.live.liveinteract.videotalk.quickinteract.interactView.ThemedCompetitionQuickInteractView;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0PwM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C665230PwM {
    public final ViewGroup LIZ;
    public final InterfaceC665060Pw5 LIZIZ;
    public final InterfaceC664060PuT LIZJ;
    public final HSImageView LIZLLL;
    public final ViewGroup LJ;
    public boolean LJFF;
    public Integer LJI;
    public LinkMicQuickInteractView LJII;
    public MultiLinkMicSeatGiftIconElement LJIIIIZZ;
    public ThemedCompetitionQuickInteractView LJIIIZ;
    public String LJIIJ;

    public final void LIZIZ(String str) {
        if (((Boolean) C0Q6W.LLLZLZ.getValue(null, C0Q6W.LIZ[216])).booleanValue()) {
            this.LJIIJ = null;
        }
        LJFF(str);
        HSImageView hSImageView = this.LIZLLL;
        if (hSImageView != null) {
            UtilityKotlinExtentionsKt.LJIJJ(hSImageView);
        }
        HSImageView hSImageView2 = this.LIZLLL;
        if (hSImageView2 != null) {
            hSImageView2.setController(null);
        }
    }

    public final void LJFF(String str) {
        C663160Pt1 c663160Pt1D;
        if (this.LJFF && str != null) {
            C665310PwU c665310PwU = new C665310PwU(str, 1, null);
            c665310PwU.LJII = true;
            InterfaceC665060Pw5 interfaceC665060Pw5 = this.LIZIZ;
            if (interfaceC665060Pw5 != null) {
                interfaceC665060Pw5.LJ(c665310PwU);
            }
            Integer num = this.LJI;
            if (num != null) {
                int iIntValue = num.intValue();
                InterfaceC664060PuT interfaceC664060PuT = this.LIZJ;
                if (interfaceC664060PuT != null && (c663160Pt1D = interfaceC664060PuT.d(iIntValue)) != null) {
                    c663160Pt1D.LJ(c665310PwU);
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0027, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r1, X.C309430Bxq.LJJJJZI()) != false) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(boolean r6, X.C0CI6 r7) {
        /*
            r5 = this;
            r1 = 0
            if (r7 == 0) goto L4a
            com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge r4 = r7.LIZ
        L5:
            java.lang.String r3 = ", guestInfo="
            java.lang.String r2 = "CommonMicWidgetManager"
            if (r6 == 0) goto L4c
            if (r4 == 0) goto L29
            boolean r0 = r4.isBackground()
            r0 = r0 ^ 1
            if (r0 != 0) goto L29
            com.bytedance.android.live.base.model.user.IBaseUser r0 = r4.getUser()
            if (r0 == 0) goto L1f
            java.lang.String r1 = r0.getIdString()
        L1f:
            java.lang.String r0 = X.C309430Bxq.LJJJJZI()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L4c
        L29:
            com.bytedance.android.live.core.widget.HSImageView r0 = r5.LIZLLL
            if (r0 == 0) goto L30
            com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt.LJIJJ(r0)
        L30:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "#onMediaTypeChanged# set fight seat effect gone. isVideoOrAvatar="
            r1.append(r0)
            r1.append(r6)
            r1.append(r3)
            r1.append(r4)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.bytedance.android.live.core.log.ALogger.w(r2, r0)
            return
        L4a:
            r4 = r1
            goto L5
        L4c:
            com.bytedance.android.live.core.widget.HSImageView r1 = r5.LIZLLL
            if (r1 == 0) goto L58
            boolean r0 = r5.LJFF
            if (r0 != 0) goto L58
            r0 = 0
            com.bytedance.common.utility.UIUtils.setViewVisibility(r1, r0)
        L58:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "#onMediaTypeChanged# set fight seat effect visible. isVideoOrAvatar="
            r1.append(r0)
            r1.append(r6)
            r1.append(r3)
            r1.append(r4)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.bytedance.android.live.core.log.ALogger.w(r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C665230PwM.LIZLLL(boolean, X.0CI6):void");
    }

    public final void LJI(boolean z, C0CI6 c0ci6) {
        ILinkPlayerInfoBridge iLinkPlayerInfoBridge;
        String idString = null;
        if (c0ci6 != null) {
            iLinkPlayerInfoBridge = c0ci6.LIZ;
        } else {
            iLinkPlayerInfoBridge = null;
        }
        boolean z2 = false;
        if (z) {
            if (iLinkPlayerInfoBridge != null) {
                if (iLinkPlayerInfoBridge.getSilenceStatus() != 0) {
                    IBaseUser user = iLinkPlayerInfoBridge.getUser();
                    if (user != null) {
                        idString = user.getIdString();
                    }
                } else {
                    return;
                }
            }
            if (!Intrinsics.areEqual(idString, C309430Bxq.LJJJJZI())) {
                HSImageView hSImageView = this.LIZLLL;
                if (hSImageView != null && !this.LJFF) {
                    UIUtils.setViewVisibility(hSImageView, 0);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("#updateBackgroundStatus# set fight seat effect visible. isBackground=");
                sb.append(z);
                sb.append(", totalBackground=");
                sb.append(false);
                sb.append(", guestInfo=");
                sb.append(iLinkPlayerInfoBridge);
                ALogger.w("CommonMicWidgetManager", StringBuilderCache.release(sb));
                return;
            }
            return;
        }
        if (c0ci6 != null && C0CI5.LIZIZ(c0ci6)) {
            z2 = true;
        }
        LIZLLL(z2, c0ci6);
    }

    public static void LJ(LinkMicQuickInteractView linkMicQuickInteractView, MultiLinkMicSeatGiftIconElement multiLinkMicSeatGiftIconElement, C665260PwP c665260PwP) throws NumberFormatException {
        int iIntValue;
        String strLJII;
        long jLJIILIIL;
        Integer numLJIIL;
        if (c665260PwP != null && (numLJIIL = c665260PwP.LJIIL()) != null) {
            iIntValue = numLJIIL.intValue();
        } else {
            iIntValue = 0;
        }
        String strLJII2 = null;
        if (linkMicQuickInteractView != null) {
            if (c665260PwP != null) {
                strLJII = c665260PwP.LJII();
            } else {
                strLJII = null;
            }
            linkMicQuickInteractView.LJIIJJI(iIntValue, strLJII);
            linkMicQuickInteractView.LJII(null);
            linkMicQuickInteractView.LJI("#33000000");
            linkMicQuickInteractView.setAnimationBackground("#57FE2C55");
            linkMicQuickInteractView.LJIIIIZZ(null);
            if (c665260PwP != null) {
                jLJIILIIL = c665260PwP.LJIILIIL();
                strLJII2 = c665260PwP.LJII();
            } else {
                jLJIILIIL = 0;
            }
            linkMicQuickInteractView.s = jLJIILIIL;
            linkMicQuickInteractView.f5967t = strLJII2;
            linkMicQuickInteractView.LJIIJ(false);
        }
        if (multiLinkMicSeatGiftIconElement != null && multiLinkMicSeatGiftIconElement.LIZJ) {
            if (iIntValue != 0) {
                if (iIntValue == 2 && linkMicQuickInteractView != null) {
                    linkMicQuickInteractView.setVisibility(0);
                    return;
                }
                return;
            }
            if (multiLinkMicSeatGiftIconElement == null) {
                return;
            }
            multiLinkMicSeatGiftIconElement.LJ(multiLinkMicSeatGiftIconElement.LIZLLL);
        }
    }

    public static void LJII(LinkMicQuickInteractView linkMicQuickInteractView, MultiLinkMicSeatGiftIconElement multiLinkMicSeatGiftIconElement, C665260PwP c665260PwP) throws NumberFormatException {
        int iIntValue;
        String strLJII;
        String strLIZIZ;
        String strLJII2;
        long jLJIILIIL;
        String strLJII3;
        String strLJI;
        String strLJII4;
        String string;
        String strLJII5;
        Integer numLJIIL;
        if (c665260PwP != null && (numLJIIL = c665260PwP.LJIIL()) != null) {
            iIntValue = numLJIIL.intValue();
        } else {
            iIntValue = 0;
        }
        String strLJII6 = null;
        if (linkMicQuickInteractView != null) {
            if (c665260PwP != null) {
                strLJII5 = c665260PwP.LJII();
            } else {
                strLJII5 = null;
            }
            linkMicQuickInteractView.LJIIJJI(iIntValue, strLJII5);
        }
        String str = "";
        if (linkMicQuickInteractView != null) {
            if (c665260PwP == null || (strLJII4 = c665260PwP.LJII()) == null) {
                strLJII4 = "";
            }
            Uri uriLIZLLL = C665490Pwm.LIZLLL(strLJII4);
            if (uriLIZLLL != null) {
                string = uriLIZLLL.toString();
            } else {
                string = null;
            }
            linkMicQuickInteractView.LJII(string);
        }
        if (c665260PwP != null && (strLJI = c665260PwP.LJI()) != null && strLJI.length() > 0) {
            strLIZIZ = c665260PwP.LJI();
        } else {
            if (c665260PwP == null || (strLJII = c665260PwP.LJII()) == null) {
                strLJII = "";
            }
            strLIZIZ = C665490Pwm.LIZIZ(strLJII);
        }
        if (linkMicQuickInteractView != null) {
            linkMicQuickInteractView.LJI(strLIZIZ);
            if (c665260PwP == null || (strLJII2 = c665260PwP.LJII()) == null) {
                strLJII2 = "";
            }
            linkMicQuickInteractView.setAnimationBackground(C665490Pwm.LIZIZ(strLJII2));
            if (c665260PwP != null && (strLJII3 = c665260PwP.LJII()) != null) {
                str = strLJII3;
            }
            linkMicQuickInteractView.LJIIIIZZ(C665490Pwm.LIZJ(str));
            if (c665260PwP != null) {
                jLJIILIIL = c665260PwP.LJIILIIL();
                strLJII6 = c665260PwP.LJII();
            } else {
                jLJIILIIL = 0;
            }
            linkMicQuickInteractView.s = jLJIILIIL;
            linkMicQuickInteractView.f5967t = strLJII6;
            linkMicQuickInteractView.LJIIJ(false);
        }
        if (multiLinkMicSeatGiftIconElement != null && multiLinkMicSeatGiftIconElement.LIZJ) {
            if (iIntValue != 0) {
                if (iIntValue == 2 && linkMicQuickInteractView != null) {
                    linkMicQuickInteractView.setVisibility(0);
                    return;
                }
                return;
            }
            multiLinkMicSeatGiftIconElement.LJ(multiLinkMicSeatGiftIconElement.LIZLLL);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(java.lang.String r11, java.lang.String r12, boolean r13) {
        /*
            r10 = this;
            if (r12 == 0) goto L2b
            r2 = r12
        L3:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "animateRightTopIcon  hatUrl : "
            r1.append(r0)
            r1.append(r12)
            java.lang.String r0 = " animationUri : "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = "  isVideoOrAvatar : "
            r1.append(r0)
            r1.append(r13)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "CommonMicWidgetManager"
            X.C0AT0.LIZ(r0, r1)
            if (r2 != 0) goto L7d
            return
        L2b:
            java.lang.String r0 = "dressId"
            r4 = r11
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "#DressResourceDebug# [getCrownSettingIcon] dressId "
            r1.append(r0)
            r1.append(r4)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "CommonWidgetResouce"
            com.bytedance.android.live.core.log.ALogger.i(r0, r1)
            int r0 = r4.length()
            if (r0 != 0) goto L7b
            r0 = 1
        L4d:
            r2 = 0
            if (r0 != 0) goto L79
            X.0QBh r3 = X.C1635900sYz.LIZ()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            r5 = 33
            long r6 = X.C665490Pwm.LIZ()
            java.lang.String r8 = "CommonWidgetResouce asyncCrownBeautyEffectId"
            X.0Pwc r9 = new X.0Pwc
            r9.<init>()
            X.0PWU r0 = r3.getDressData(r4, r5, r6, r8, r9)
            X.0Pwn r0 = (X.C665500Pwn) r0
            if (r0 == 0) goto L79
            java.lang.String r1 = r0.LJ
        L6e:
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto L3
            android.net.Uri r2 = android.net.Uri.parse(r1)
            goto L3
        L79:
            r1 = r2
            goto L6e
        L7b:
            r0 = 0
            goto L4d
        L7d:
            com.bytedance.android.live.core.widget.HSImageView r3 = r10.LIZLLL
            if (r3 == 0) goto L8e
            java.lang.String r0 = r2.toString()
            com.bytedance.android.live.api.IImageModel r2 = com.bytedance.android.live.api.IImageModel.CC.genBy(r0)
            r1 = 0
            r0 = 0
            com.bytedance.android.live.ui.FrescoCustomCacheUtilKt.showImage(r3, r2, r1, r0)
        L8e:
            com.bytedance.android.live.core.widget.HSImageView r1 = r10.LIZLLL
            if (r1 == 0) goto L96
            r0 = 0
            r1.setAlpha(r0)
        L96:
            com.bytedance.android.live.core.widget.HSImageView r2 = r10.LIZLLL
            if (r2 == 0) goto L9f
            r0 = 500(0x1f4, double:2.47E-321)
            com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt.LJ(r0, r2)
        L9f:
            if (r13 == 0) goto La9
            com.bytedance.android.live.core.widget.HSImageView r0 = r10.LIZLLL
            if (r0 == 0) goto La8
            com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt.LJIJJ(r0)
        La8:
            return
        La9:
            com.bytedance.android.live.core.widget.HSImageView r0 = r10.LIZLLL
            if (r0 == 0) goto La8
            com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt.LJIL(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C665230PwM.LIZ(java.lang.String, java.lang.String, boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:147:0x025f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(X.C665260PwP r26, boolean r27, boolean r28) {
        /*
            Method dump skipped, instructions count: 723
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C665230PwM.LIZJ(X.0PwP, boolean, boolean):void");
    }

    public C665230PwM(ViewGroup root, InterfaceC665060Pw5 interfaceC665060Pw5, boolean z, InterfaceC664060PuT interfaceC664060PuT) {
        Intrinsics.checkNotNullParameter(root, "root");
        this.LIZ = root;
        this.LIZIZ = interfaceC665060Pw5;
        this.LIZJ = interfaceC664060PuT;
        this.LIZLLL = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id._08__res_0x7f0ab102);
        this.LJ = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id._08__res_0x7f0ab103);
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.kc1);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            TimonTransmit.android_view_View_post(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new Runnable() { // from class: X.0PwX
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int width = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getWidth();
                    UIUtils.updateLayout(this.LIZLLL, width, width);
                    HSImageView hSImageView = this.LIZLLL;
                    if (hSImageView != null) {
                        hSImageView.setTranslationX(width / 2);
                    }
                    HSImageView hSImageView2 = this.LIZLLL;
                    if (hSImageView2 != null) {
                        hSImageView2.setTranslationY(-(width / 2));
                    }
                }
            });
        }
    }
}
