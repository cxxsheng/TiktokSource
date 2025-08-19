package X;

import android.content.Context;
import android.graphics.PointF;
import android.graphics.Rect;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ad.splash.core.ui.compliance.button.normal.SplashAdWaveButton;
import com.ss.android.ad.splash.core.ui.delegate.SplashAdButtonTouchDelegate;
import com.ss.android.ad.splash.utils.ScreenUtils;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18cK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21363718cK {
    public final Context LIZ;
    public final C21347418Zh LIZIZ;
    public int LIZJ;
    public int LIZLLL;

    public static void LJII(AbstractC21360818br abstractC21360818br) {
        if (abstractC21360818br != null) {
            HashMap<String, Object> map = new HashMap<>();
            map.put("fail_reason", 2);
            abstractC21360818br.LJ("show_failed", null, map);
        }
    }

    public final C21359518be LJ(AbstractC21360818br abstractC21360818br, InterfaceC21346718Za interfaceC21346718Za) {
        int i = this.LIZJ;
        C21347418Zh c21347418Zh = this.LIZIZ;
        return new C21359518be(i, c21347418Zh.LIZ, c21347418Zh, abstractC21360818br, interfaceC21346718Za);
    }

    public C21363718cK(Context mContext, C21347418Zh mComplianceStyleService) {
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(mComplianceStyleService, "mComplianceStyleService");
        this.LIZ = mContext;
        this.LIZIZ = mComplianceStyleService;
        this.LIZLLL = -1;
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.18bv] */
    public final C21361318bw LIZ(C21351818aP c21351818aP, AbstractC21360818br abstractC21360818br) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        final C21361318bw c21361318bw = null;
        if (c21351818aP != null && c21351818aP.LIZ().length() > 0) {
            c21361318bw = new C21361318bw(this.LIZ, LJ(abstractC21360818br, null));
            Context context = c21361318bw.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "context");
            final SplashAdWaveButton splashAdWaveButton = new SplashAdWaveButton(context);
            splashAdWaveButton.LIZ(c21351818aP);
            c21361318bw.c = splashAdWaveButton;
            c21361318bw.d = c21351818aP;
            splashAdWaveButton.setId(R.id.yss);
            SceneContextHookUtil.setViewInvokePoint(splashAdWaveButton, "com.ss.android.ad.splash.core.ui.compliance.button.normal.ComplianceButtonContainerView.attachButtonStyleView()");
            C0X7D.LJFF(C0X7D.LJIIJJI(c21361318bw.b.LJ, c21361318bw, splashAdWaveButton), splashAdWaveButton.getAnchorView());
            ViewGroup.LayoutParams layoutParams = splashAdWaveButton.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                if (c21351818aP.LJIILIIL > 0.0f) {
                    String str = ScreenUtils.LIZ;
                    marginLayoutParams.bottomMargin = (int) (ScreenUtils.LIZIZ(c21361318bw.getContext(), true) * c21351818aP.LJIILIIL);
                }
                marginLayoutParams.bottomMargin += c21361318bw.b.LJII;
            }
            final Rect rect = c21351818aP.LIZ;
            final C21355518b0 c21355518b0 = c21351818aP.LJIIZILJ;
            c21361318bw.e = new SplashAdButtonTouchDelegate(c21361318bw, rect, c21355518b0) { // from class: X.18bv
                public final /* synthetic */ C21361318bw i;

                @Override // com.ss.android.ad.splash.core.ui.delegate.SplashAdButtonTouchDelegate
                public final void LIZIZ(float f, float f2) {
                    C0X77 c0x77;
                    AbstractC21360818br abstractC21360818br2 = this.i.a;
                    if (abstractC21360818br2 != null) {
                        abstractC21360818br2.LJFF(new PointF(f, f2), null, null);
                    }
                    SplashAdWaveButton splashAdWaveButton2 = this.h;
                    if (splashAdWaveButton2.a && !splashAdWaveButton2.j && splashAdWaveButton2.b == 1) {
                        ViewParent mAdButton$SplashAd_release = splashAdWaveButton2.getMAdButton$SplashAd_release();
                        if ((mAdButton$SplashAd_release instanceof C0X77) && (c0x77 = (C0X77) mAdButton$SplashAd_release) != null) {
                            c0x77.LIZ(0L);
                        }
                    }
                }

                @Override // com.ss.android.ad.splash.core.ui.delegate.SplashAdButtonTouchDelegate
                public final void LIZ(float f, float f2) {
                    SplashAdWaveButton splashAdWaveButton2;
                    this.h.getClass();
                    HashMap<String, Object> map = new HashMap<>();
                    C21361318bw c21361318bw2 = this.i;
                    C21351818aP c21351818aP2 = c21361318bw2.d;
                    if (c21351818aP2 != null && (splashAdWaveButton2 = c21361318bw2.c) != null) {
                        Rect rectLIZ = C847440X6d.LIZ(new Rect(), splashAdWaveButton2);
                        Rect rectLIZ2 = C847440X6d.LIZ(c21351818aP2.LIZIZ, splashAdWaveButton2);
                        if (rectLIZ2 != null && rectLIZ != null) {
                            int i = (int) f;
                            int i2 = (int) f2;
                            if (rectLIZ2.contains(i, i2) && !rectLIZ.contains(i, i2)) {
                                map.put("refer", "button");
                                map.put("click_area", "button_hot_area");
                            }
                        }
                    }
                    AbstractC21360818br abstractC21360818br2 = this.i.a;
                    if (abstractC21360818br2 != null) {
                        abstractC21360818br2.LJI(null, new PointF(f, f2), null, map, 0);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(this.h, rect, c21355518b0);
                    this.i = c21361318bw;
                }
            };
        }
        return c21361318bw;
    }

    public final InterfaceC21346718Za LIZLLL(InterfaceC21372518dk interfaceC21372518dk, AbstractC21360818br abstractC21360818br, InterfaceC21346718Za interfaceC21346718Za) {
        List<InterfaceC21357518bK> list = C18WZ.LJJIJLIJ;
        C21359518be c21359518beLJ = LJ(abstractC21360818br, interfaceC21346718Za);
        Iterator it = ((CopyOnWriteArrayList) list).iterator();
        InterfaceC21346718Za interfaceC21346718ZaLIZ = null;
        while (it.hasNext() && (interfaceC21346718ZaLIZ = ((InterfaceC21357518bK) it.next()).LIZ(this.LIZ, interfaceC21372518dk, c21359518beLJ)) == null) {
        }
        return interfaceC21346718ZaLIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v0, types: [X.18cK] */
    public final InterfaceC21346718Za LIZIZ(C21363818cL c21363818cL, AbstractC21360818br abstractC21360818br, boolean z) {
        ArrayList arrayListEmptyList;
        C21364318cQ c21364318cQ = c21363818cL.LJIILIIL;
        if (c21364318cQ == null) {
            return null;
        }
        c21364318cQ.LIZJ = z;
        if (!c21364318cQ.LJ()) {
            LJII(abstractC21360818br);
            return null;
        }
        ArrayList arrayList = new ArrayList();
        C21366818cp c21366818cp = c21364318cQ.LIZ;
        if (c21366818cp == null) {
            arrayListEmptyList = CollectionsKt__CollectionsKt.emptyList();
        } else if (c21366818cp.LJIILJJIL) {
            arrayList.add(c21366818cp.LJIILIIL.LJFF);
            arrayListEmptyList = arrayList;
        } else {
            arrayList.add(c21366818cp.LIZ);
            arrayListEmptyList = arrayList;
        }
        Iterator it = arrayListEmptyList.iterator();
        while (it.hasNext()) {
            if (!C21342318Xi.LJJ((C21342218Xh) it.next())) {
                LJII(abstractC21360818br);
                return null;
            }
        }
        return LIZLLL(c21364318cQ, abstractC21360818br, null);
    }

    public final C21364818cV LIZJ(C21364118cO c21364118cO, C21351818aP c21351818aP, AbstractC21360818br abstractC21360818br, C18ZN c18zn) {
        if (c21364118cO == null) {
            return null;
        }
        C21364818cV c21364818cV = new C21364818cV(this.LIZ, LJ(abstractC21360818br, null));
        c21364818cV.LJIIJJI(c21364118cO, c21351818aP, c18zn.LJ);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c21364818cV, new RelativeLayout.LayoutParams(-1, -1));
        return c21364818cV;
    }

    public final InterfaceC21346718Za LJFF(C21352418aV c21352418aV, C21363818cL c21363818cL, AbstractC21360818br abstractC21360818br, C18ZN c18zn) {
        InterfaceC21346718Za interfaceC21346718ZaLIZLLL;
        C21351818aP c21351818aP = c21352418aV.LIZIZ;
        if (c21351818aP != null) {
            c21351818aP.LJIILLIIL = c21352418aV.LIZLLL;
        }
        C21364118cO c21364118cO = c21352418aV.LIZJ;
        if (c21364118cO != null) {
            c21364118cO.LIZLLL(c21352418aV.LIZLLL);
        }
        int i = c21363818cL.LIZ;
        boolean z = false;
        if (i == 17 || i == 18 || i == 19 || i == 20 || i == 23 || i == 22 || i == 25 || i == 24 || i == 27 || i == 13 || i == 30 || i == 32 || i == 34 || i == 9999) {
            z = true;
        }
        if (z && c21352418aV.LIZ == 2) {
            C21364818cV c21364818cVLIZJ = LIZJ(c21352418aV.LIZJ, c21352418aV.LIZIZ, abstractC21360818br, c18zn);
            if (c21364818cVLIZJ != null) {
                this.LIZLLL = 201;
                return c21364818cVLIZJ;
            }
        } else if (c21352418aV.LIZ == 31 && (interfaceC21346718ZaLIZLLL = LIZLLL(c21352418aV.LJ, abstractC21360818br, null)) != null) {
            this.LIZLLL = 31;
            return interfaceC21346718ZaLIZLLL;
        }
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:100:0x0187, code lost:
    
        r7.add(r10.LIZIZ);
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x018d, code lost:
    
        r10 = LIZLLL(r8, r21, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0119, code lost:
    
        if ((r6 = (r7 = r8.LIZ).LIZ) != 0) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x012d, code lost:
    
        if (r7.LJIIJ.length() == 0) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0133, code lost:
    
        if (r8.LIZ.LJIIJJI == null) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0136, code lost:
    
        r7 = new java.util.ArrayList();
        r10 = r8.LIZ;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x013d, code lost:
    
        if (r10 != null) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x013f, code lost:
    
        r7 = kotlin.collections.CollectionsKt__CollectionsKt.emptyList();
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0143, code lost:
    
        r7 = r7.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x014b, code lost:
    
        if (r7.hasNext() == false) goto L217;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0157, code lost:
    
        if (X.C21342318Xi.LJJ((X.C21342218Xh) r7.next()) != false) goto L219;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0159, code lost:
    
        LJII(r21);
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0160, code lost:
    
        if (r10.LJIILLIIL == false) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x0162, code lost:
    
        r7.add(r10.LJIILL.LJFF);
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0171, code lost:
    
        if (r8.LIZ.LJIIJ.length() != 0) goto L99;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0173, code lost:
    
        r7.add(r8.LIZ.LJIIJJI);
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x017a, code lost:
    
        r8.LIZ.getClass();
        r7.addAll(kotlin.collections.CollectionsKt__CollectionsKt.emptyList());
        r7 = r7;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:202:0x047c  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x04b6  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0061 A[PHI: r9
      0x0061: PHI (r9v15 X.18cW) = 
      (r9v0 X.18cW)
      (r9v9 X.18cW)
      (r9v0 X.18cW)
      (r9v0 X.18cW)
      (r9v0 X.18cW)
      (r9v0 X.18cW)
      (r9v0 X.18cW)
      (r9v0 X.18cW)
      (r9v0 X.18cW)
      (r9v0 X.18cW)
     binds: [B:25:0x005e, B:188:0x042a, B:104:0x019c, B:107:0x01a6, B:57:0x00ef, B:66:0x0107, B:92:0x0159, B:43:0x00c0, B:48:0x00ce, B:46:0x00c8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0064 A[PHI: r10
      0x0064: PHI (r10v9 ??) = (r10v7 ??), (r10v11 ??), (r10v22 ??), (r10v33 ??) binds: [B:175:0x03d2, B:27:0x0062, B:132:0x031b, B:50:0x00da] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0066  */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v10, types: [X.18Za] */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v17, types: [X.18Za] */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v21, types: [X.18cV, android.view.View] */
    /* JADX WARN: Type inference failed for: r10v22 */
    /* JADX WARN: Type inference failed for: r10v23, types: [X.18cV, android.view.View] */
    /* JADX WARN: Type inference failed for: r10v28, types: [X.18cW, X.18dh, android.view.View, android.view.ViewGroup] */
    /* JADX WARN: Type inference failed for: r10v3, types: [X.18bw] */
    /* JADX WARN: Type inference failed for: r10v33, types: [X.18Za] */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v43 */
    /* JADX WARN: Type inference failed for: r10v44 */
    /* JADX WARN: Type inference failed for: r10v45 */
    /* JADX WARN: Type inference failed for: r10v46 */
    /* JADX WARN: Type inference failed for: r10v47 */
    /* JADX WARN: Type inference failed for: r10v48 */
    /* JADX WARN: Type inference failed for: r10v49 */
    /* JADX WARN: Type inference failed for: r10v5, types: [X.18Za] */
    /* JADX WARN: Type inference failed for: r10v50 */
    /* JADX WARN: Type inference failed for: r10v51 */
    /* JADX WARN: Type inference failed for: r10v52 */
    /* JADX WARN: Type inference failed for: r10v53 */
    /* JADX WARN: Type inference failed for: r10v54 */
    /* JADX WARN: Type inference failed for: r10v55 */
    /* JADX WARN: Type inference failed for: r10v56 */
    /* JADX WARN: Type inference failed for: r10v57 */
    /* JADX WARN: Type inference failed for: r10v58 */
    /* JADX WARN: Type inference failed for: r10v59 */
    /* JADX WARN: Type inference failed for: r10v60 */
    /* JADX WARN: Type inference failed for: r10v61 */
    /* JADX WARN: Type inference failed for: r10v62 */
    /* JADX WARN: Type inference failed for: r10v63 */
    /* JADX WARN: Type inference failed for: r10v64 */
    /* JADX WARN: Type inference failed for: r10v65 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r17v0, types: [X.18cK] */
    /* JADX WARN: Type inference failed for: r4v36, types: [X.18cG] */
    /* JADX WARN: Type inference failed for: r7v22, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v16, types: [X.0X6w, android.view.View, android.view.ViewGroup] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C18ZZ LJI(X.C21363818cL r18, X.C21352418aV r19, X.C21351818aP r20, X.AbstractC21360818br r21) {
        /*
            Method dump skipped, instructions count: 1292
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21363718cK.LJI(X.18cL, X.18aV, X.18aP, X.18br):X.18ZZ");
    }
}
