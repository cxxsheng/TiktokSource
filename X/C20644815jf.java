package X;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.bd.im.model.font.IMFontType;
import com.ss.android.ugc.aweme.im.abtest.ImBigFontModeLockAndMemOpt;
import com.ss.android.ugc.aweme.im.zoom.IMViewZoomContextWrapper;
import com.ss.android.ugc.aweme.im.zoom.IMViewZoomHelper;
import com.ss.android.ugc.aweme.im.zoom.IMViewZoomProxyActivityWrapper;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.ugc.aweme.large_font_mode_api.enums.FontMode;
import com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.15jf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20644815jf implements InterfaceC1747010vSC {
    public static final C20644815jf LIZ = new C20644815jf();
    public static final List<FontMode> LIZIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new FontMode[]{FontMode.LargeFont115, FontMode.LargeFont130, FontMode.LargeFont130V2, FontMode.LargeFont115V2});
    public static final float LIZJ = 1.0f;
    public static final float LIZLLL = 1.15f;
    public static final float LJ = 1.3f;

    @Override // X.InterfaceC1747010vSC
    public final float LIZLLL() {
        return LIZLLL;
    }

    @Override // X.InterfaceC1747010vSC
    public final float LJ() {
        return LJ;
    }

    @Override // X.InterfaceC1747010vSC
    public final float LJIILLIIL() {
        return LIZJ;
    }

    @Override // X.InterfaceC1747010vSC
    public final boolean LIZ() {
        return C20647415k5.LIZIZ.LIZ();
    }

    @Override // X.InterfaceC1747010vSC
    public final float LJIILL() {
        FontMode fontMode;
        ILargeFontModeService iLargeFontModeServiceLIZ = LargeFontModeService.LIZ();
        if (iLargeFontModeServiceLIZ != null && (fontMode = iLargeFontModeServiceLIZ.getFontMode()) != null) {
            return RangesKt___RangesKt.coerceAtMost(fontMode.getFontScale(), 1.3f);
        }
        return 1.0f;
    }

    @Override // X.InterfaceC1747010vSC
    public final C1846730y32 getFontMode() {
        FontMode fontMode = LargeFontModeService.LIZ().getFontMode();
        return new C1846730y32(fontMode.getFontScale(), fontMode.getViewZoom());
    }

    @Override // X.InterfaceC1747010vSC
    public final boolean LJII() {
        FontMode fontMode = LargeFontModeService.LIZ().getFontMode();
        if (LIZIZ.contains(fontMode)) {
            return true;
        }
        float f = C1740710vI2.LIZJ().getResources().getDisplayMetrics().scaledDensity / C1740710vI2.LIZJ().getResources().getDisplayMetrics().density;
        if (fontMode == FontMode.FollowSystem) {
            if (fontMode.getFontScale() > 1.05f || f > 1.05f) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.InterfaceC1747010vSC
    public final C1846740y33 LJI() {
        IMFontType iMFontType;
        FontMode fontMode = LargeFontModeService.LIZ().getFontMode();
        int[] iArr = C19306710Yk.LIZ;
        int i = iArr[fontMode.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    fontMode = FontMode.LargeFont130V2;
                }
            } else {
                fontMode = FontMode.LargeFont115V2;
            }
        } else {
            if (fontMode.getFontScale() > 1.05f) {
                float fontScale = fontMode.getFontScale();
                if (1.05f <= fontScale && fontScale <= 1.225f) {
                    fontMode = FontMode.LargeFont115V2;
                } else {
                    fontMode = FontMode.LargeFont130V2;
                }
            }
            if (fontMode == FontMode.FollowSystem) {
                float f = C1740710vI2.LIZJ().getResources().getDisplayMetrics().scaledDensity / C1740710vI2.LIZJ().getResources().getDisplayMetrics().density;
                if (f != fontMode.getFontScale()) {
                    if (f <= 1.05f) {
                        fontMode = FontMode.StandardFont100;
                    } else if (1.05f <= f && f <= 1.225f) {
                        fontMode = FontMode.LargeFont115V2;
                    } else {
                        fontMode = FontMode.LargeFont130V2;
                    }
                }
            }
        }
        int i2 = iArr[fontMode.ordinal()];
        if (i2 != 4) {
            if (i2 != 5) {
                iMFontType = null;
            } else {
                iMFontType = IMFontType.LargeFont115V2;
            }
        } else {
            iMFontType = IMFontType.LargeFont130V2;
        }
        return new C1846740y33(fontMode.getFontScale(), fontMode.getViewZoom(), iMFontType);
    }

    @Override // X.InterfaceC1747010vSC
    public final Context LIZIZ(Context context) {
        if (context instanceof IMViewZoomProxyActivityWrapper) {
            return ((IMViewZoomProxyActivityWrapper) context).a;
        }
        if (ImBigFontModeLockAndMemOpt.LIZ() && !LJII() && (context instanceof ActivityC20710815uJ)) {
            return ((ActivityC20710815uJ) context).a;
        }
        return context;
    }

    @Override // X.InterfaceC1747010vSC
    public final float LIZJ(Context context) {
        if (context instanceof IMViewZoomContextWrapper) {
            return ((IMViewZoomContextWrapper) context).LIZLLL;
        }
        if (context instanceof IMViewZoomProxyActivityWrapper) {
            return ((IMViewZoomProxyActivityWrapper) context).d;
        }
        return 1.0f;
    }

    @Override // X.InterfaceC1747010vSC
    public final C1846730y32 LJIIJJI(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (context instanceof IMViewZoomProxyActivityWrapper) {
            return ((IMViewZoomProxyActivityWrapper) context).e;
        }
        if (context instanceof IMViewZoomContextWrapper) {
            return ((IMViewZoomContextWrapper) context).LJ;
        }
        return null;
    }

    @Override // X.InterfaceC1747010vSC
    public final boolean LJFF(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (context instanceof IMViewZoomProxyActivityWrapper) {
            if (((IMViewZoomProxyActivityWrapper) context).d > 1.0d) {
                return true;
            }
            return false;
        }
        if ((context instanceof IMViewZoomContextWrapper) && ((IMViewZoomContextWrapper) context).LIZLLL > 1.0d) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1747010vSC
    public final boolean LJIIIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (ImBigFontModeLockAndMemOpt.LIZ()) {
            if (!(context instanceof ActivityC20710815uJ) && !(context instanceof C20710715uI) && !(context instanceof IMViewZoomProxyActivityWrapper) && !(context instanceof IMViewZoomContextWrapper)) {
                return false;
            }
            return true;
        }
        if (!(context instanceof IMViewZoomProxyActivityWrapper) && !(context instanceof IMViewZoomContextWrapper)) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1747010vSC
    public final Activity LJIILJJIL(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (activity instanceof IMViewZoomProxyActivityWrapper) {
            return ((IMViewZoomProxyActivityWrapper) activity).a;
        }
        if (ImBigFontModeLockAndMemOpt.LIZ() && !LJII() && (activity instanceof ActivityC20710815uJ)) {
            return ((ActivityC20710815uJ) activity).a;
        }
        return activity;
    }

    @Override // X.InterfaceC1747010vSC
    public final Map<String, Float> LJIIJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!IMViewZoomHelper.LIZJ()) {
            return null;
        }
        if (context instanceof IMViewZoomProxyActivityWrapper) {
            C1846730y32 c1846730y32 = ((IMViewZoomProxyActivityWrapper) context).e;
            return MapsKt__MapsKt.mutableMapOf(TuplesKt.to("font_size", Float.valueOf(c1846730y32.LIZ)), TuplesKt.to("view_size", Float.valueOf(c1846730y32.LIZIZ)));
        }
        return MapsKt__MapsKt.mutableMapOf(TuplesKt.to("font_size", Float.valueOf(1.0f)), TuplesKt.to("view_size", Float.valueOf(1.0f)));
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0041, code lost:
    
        if (r0 != false) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x004f, code lost:
    
        r0 = com.ss.android.ugc.aweme.im.zoom.ZoomUtils.LIZ;
        com.ss.android.ugc.aweme.im.zoom.ZoomUtils.LJIILIIL(false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0056, code lost:
    
        return null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x001d, code lost:
    
        if (r0 != false) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x001f, code lost:
    
        com.ss.android.ugc.aweme.im.zoom.IMViewZoomHelper.LIZIZ(r1);
        r0 = com.ss.android.ugc.aweme.im.zoom.ZoomUtils.LIZ;
        com.ss.android.ugc.aweme.im.zoom.ZoomUtils.LJIILIIL(true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0028, code lost:
    
        return r1;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [com.ss.android.ugc.aweme.im.zoom.IMViewZoomContextWrapper] */
    /* JADX WARN: Type inference failed for: r1v2, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r1v3, types: [com.ss.android.ugc.aweme.im.zoom.IMViewZoomProxyActivityWrapper] */
    @Override // X.InterfaceC1747010vSC
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.content.Context LJIILIIL(android.content.Context r3, X.AbstractC1846960y3P r4) {
        /*
            r2 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.String r0 = "scene"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            boolean r0 = r3 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto L34
            com.ss.android.ugc.aweme.im.zoom.IMViewZoomProxyActivityWrapper r1 = new com.ss.android.ugc.aweme.im.zoom.IMViewZoomProxyActivityWrapper
            androidx.fragment.app.FragmentActivity r3 = (androidx.fragment.app.FragmentActivity) r3
            r1.<init>(r3, r4)
            java.lang.Boolean r0 = r1.f
            if (r0 == 0) goto L29
            boolean r0 = r0.booleanValue()
        L1d:
            if (r0 == 0) goto L4f
        L1f:
            com.ss.android.ugc.aweme.im.zoom.IMViewZoomHelper.LIZIZ(r1)
            java.util.List<java.lang.Integer> r0 = com.ss.android.ugc.aweme.im.zoom.ZoomUtils.LIZ
            r0 = 1
            com.ss.android.ugc.aweme.im.zoom.ZoomUtils.LJIILIIL(r0)
            return r1
        L29:
            kotlin.Lazy r0 = r1.g
            java.lang.Object r0 = r0.getValue()
            X.15uJ r0 = (X.ActivityC20710815uJ) r0
            boolean r0 = r0.d
            goto L1d
        L34:
            com.ss.android.ugc.aweme.im.zoom.IMViewZoomContextWrapper r1 = new com.ss.android.ugc.aweme.im.zoom.IMViewZoomContextWrapper
            r1.<init>(r3, r4)
            java.lang.Boolean r0 = r1.LJFF
            if (r0 == 0) goto L44
            boolean r0 = r0.booleanValue()
        L41:
            if (r0 == 0) goto L4f
            goto L1f
        L44:
            kotlin.Lazy r0 = r1.LJI
            java.lang.Object r0 = r0.getValue()
            X.15uI r0 = (X.C20710715uI) r0
            boolean r0 = r0.LIZLLL
            goto L41
        L4f:
            r1 = 0
            java.util.List<java.lang.Integer> r0 = com.ss.android.ugc.aweme.im.zoom.ZoomUtils.LIZ
            r0 = 0
            com.ss.android.ugc.aweme.im.zoom.ZoomUtils.LJIILIIL(r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20644815jf.LJIILIIL(android.content.Context, X.0y3P):android.content.Context");
    }

    @Override // X.InterfaceC1747010vSC
    public final Context LJIIIIZZ(Context context, Object scene, boolean z) {
        boolean zBooleanValue;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(scene, "scene");
        AbstractC1846960y3P abstractC1846960y3P = (AbstractC1846960y3P) scene;
        if (context instanceof FragmentActivity) {
            return LJIIL((FragmentActivity) context, scene, z);
        }
        if ((context instanceof IMViewZoomContextWrapper) || !abstractC1846960y3P.LIZIZ()) {
            return context;
        }
        if (ImBigFontModeLockAndMemOpt.LIZ() && !LJII()) {
            if (!C470940ISb.LIZ()) {
                if (z) {
                    C559630LqQ.LJFF("no support raw activity", false, false, false, 14);
                } else {
                    return context;
                }
            }
            C20710715uI c20710715uI = new C20710715uI(context);
            if (c20710715uI.LIZLLL) {
                IMViewZoomHelper.LIZIZ(c20710715uI);
                return c20710715uI;
            }
        } else {
            if (!IMViewZoomHelper.LIZJ() || (context instanceof Activity)) {
                return context;
            }
            if (!C470940ISb.LIZ()) {
                if (z) {
                    C559630LqQ.LJFF("wrapActivity need run in main thread", false, false, false, 14);
                } else {
                    return context;
                }
            }
            IMViewZoomContextWrapper iMViewZoomContextWrapper = new IMViewZoomContextWrapper(context, abstractC1846960y3P);
            Boolean bool = iMViewZoomContextWrapper.LJFF;
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                zBooleanValue = ((C20710715uI) iMViewZoomContextWrapper.LJI.getValue()).LIZLLL;
            }
            if (zBooleanValue) {
                IMViewZoomHelper.LIZIZ(iMViewZoomContextWrapper);
                List<Integer> list = ZoomUtils.LIZ;
                ZoomUtils.LJIILIIL(true);
                return iMViewZoomContextWrapper;
            }
            List<Integer> list2 = ZoomUtils.LIZ;
            ZoomUtils.LJIILIIL(false);
        }
        return context;
    }

    @Override // X.InterfaceC1747010vSC
    public final FragmentActivity LJIIL(FragmentActivity activity, Object scene, boolean z) {
        boolean zBooleanValue;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(scene, "scene");
        AbstractC1846960y3P abstractC1846960y3P = (AbstractC1846960y3P) scene;
        if (ImBigFontModeLockAndMemOpt.LIZ() && !LJII()) {
            if (activity instanceof ActivityC20710815uJ) {
                return activity;
            }
        } else if (activity instanceof IMViewZoomProxyActivityWrapper) {
            return activity;
        }
        if (!abstractC1846960y3P.LIZIZ()) {
            return activity;
        }
        if (ImBigFontModeLockAndMemOpt.LIZ() && !LJII()) {
            if (!C470940ISb.LIZ()) {
                if (z) {
                    C559630LqQ.LJFF("wrapActivity need run in main thread", false, false, false, 14);
                } else {
                    return activity;
                }
            }
            ActivityC20710815uJ activityC20710815uJ = new ActivityC20710815uJ(activity, abstractC1846960y3P);
            if (activityC20710815uJ.d) {
                IMViewZoomHelper.LIZIZ(activityC20710815uJ);
                return activityC20710815uJ;
            }
        } else if (IMViewZoomHelper.LIZJ()) {
            if (!C470940ISb.LIZ()) {
                if (z) {
                    C559630LqQ.LJFF("wrapActivity need run in main thread", false, false, false, 14);
                } else {
                    return activity;
                }
            }
            IMViewZoomProxyActivityWrapper iMViewZoomProxyActivityWrapper = new IMViewZoomProxyActivityWrapper(activity, abstractC1846960y3P);
            Boolean bool = iMViewZoomProxyActivityWrapper.f;
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                zBooleanValue = ((ActivityC20710815uJ) iMViewZoomProxyActivityWrapper.g.getValue()).d;
            }
            if (zBooleanValue) {
                IMViewZoomHelper.LIZIZ(iMViewZoomProxyActivityWrapper);
                List<Integer> list = ZoomUtils.LIZ;
                ZoomUtils.LJIILIIL(true);
                return iMViewZoomProxyActivityWrapper;
            }
            List<Integer> list2 = ZoomUtils.LIZ;
            ZoomUtils.LJIILIIL(false);
        }
        return activity;
    }
}
