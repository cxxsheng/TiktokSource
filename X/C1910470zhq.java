package X;

import android.R;
import android.app.Application;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.dito.Dito;
import com.bytedance.locallife.dito.core.viewmodel.DitoViewModel;
import com.bytedance.locallife.dito.data.DitoNode;
import com.bytedance.locallife.dito.data.DitoStyle;
import com.bytedance.locallife.dito.exception.DitoWarnThrowable;
import com.bytedance.locallife.dito.log.error.CONFIG_SCREEN_SIZE_ERROR;
import com.bytedance.locallife.dito.log.error.STYLE_IMAGE_DRAW_ERROR;
import com.bytedance.locallife.dito.utils.ApplicationUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0zhq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1910470zhq {
    public static final boolean LIZ;
    public static final boolean LIZIZ;
    public static final boolean LIZJ;
    public static int LIZLLL;
    public static int LJ;

    public static int LJII() {
        return ApplicationUtil.LIZ().getResources().getDisplayMetrics().widthPixels;
    }

    static {
        Dito dito = Dito.LIZ;
        LIZ = C1912680zlP.LJIIJ().getFixGroupBottomMargin();
        LIZIZ = C1912680zlP.LJIIJ().getFixReuseViewStyle();
        LIZJ = C1912680zlP.LJIIJ().getFixGroupMargin();
        LIZLLL = -1;
        LJ = -1;
    }

    public static int LJI(DitoViewModel ditoViewModel) {
        if (LIZLLL == -1) {
            LJIIIZ(ditoViewModel);
        }
        return LIZLLL;
    }

    public static Integer LJIIIIZZ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (ViewCompat.isAttachedToWindow(view)) {
            int[] iArr = new int[2];
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
            return Integer.valueOf(iArr[1] + view.getHeight());
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ViewGroup LIZLLL(ViewParent viewParent) {
        if (viewParent == 0) {
            return null;
        }
        ViewParent parent = viewParent.getParent();
        if (parent != null && parent.getParent() != null) {
            return LIZLLL(viewParent.getParent());
        }
        return (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) viewParent, R.id.content);
    }

    public static List LJ(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            IntRange intRangeUntil = RangesKt___RangesKt.until(0, viewGroup.getChildCount());
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRangeUntil, 10));
            Iterator<Integer> it = intRangeUntil.iterator();
            while (it.hasNext()) {
                arrayList.add(viewGroup.getChildAt(((IntIterator) it).nextInt()));
            }
            return CollectionsKt___CollectionsKt.toList(arrayList);
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public static Integer LJFF(String color) {
        Intrinsics.checkNotNullParameter(color, "color");
        char[] charArray = color.toCharArray();
        Intrinsics.checkNotNullExpressionValue(charArray, "toCharArray(...)");
        if (charArray[0] == '#') {
            try {
                return Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(color));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lo.dit.ut.dit1", "gcol", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        }
        int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(ApplicationUtil.LIZ().getResources(), color, "color", ApplicationUtil.LIZ().getPackageName());
        if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier != 0) {
            return Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(ApplicationUtil.LIZ().getResources(), iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier));
        }
        return null;
    }

    public static void LJIIIZ(DitoViewModel ditoViewModel) {
        WindowManager windowManager;
        Application applicationLIZ = ApplicationUtil.LIZ();
        try {
            Object systemService = applicationLIZ.getSystemService("window");
            if ((systemService instanceof WindowManager) && (windowManager = (WindowManager) systemService) != null) {
                Display defaultDisplay = windowManager.getDefaultDisplay();
                if (defaultDisplay == null) {
                    return;
                }
                Point point = new Point();
                defaultDisplay.getRealSize(point);
                LIZLLL = point.y;
                LJ = point.x;
                return;
            }
            DisplayMetrics displayMetrics = applicationLIZ.getResources().getDisplayMetrics();
            LIZLLL = displayMetrics.heightPixels;
            LJ = displayMetrics.widthPixels;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.dit.ut.dit1", "inscrsi", "java/lang/Exception", ProfileManager.VERSION);
            if (ditoViewModel != null) {
                C1912220zkf.LJIIJ(ditoViewModel, CONFIG_SCREEN_SIZE_ERROR.LIZ, Log.getStackTraceString(e), new LinkedHashMap(), e, null);
            }
        }
    }

    public static void LIZJ(Canvas c, Bitmap bitmap, Rect rect, Rect dest, DitoViewModel ditoViewModel) {
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(dest, "dest");
        try {
            c.drawBitmap(bitmap, rect, dest, (Paint) null);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.dit.ut.dit1", "drabit", "java/lang/Throwable", ProfileManager.VERSION);
            if (ditoViewModel != null) {
                C1912220zkf.LJIIJ(ditoViewModel, STYLE_IMAGE_DRAW_ERROR.LIZ, null, new LinkedHashMap(), th, null);
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZIZ(View view, C1910330zhc c1910330zhc, Map map, DitoViewModel ditoViewModel, Function1 function1) {
        DitoStyle style;
        String floatGravity;
        FrameLayout.LayoutParams layoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        InterfaceC1910540zhx interfaceC1910540zhx;
        InterfaceC1910560zhz interfaceC1910560zhz;
        if (view == 0 || c1910330zhc == null) {
            return;
        }
        DitoNode ditoNode = c1910330zhc.LIZ;
        DitoStyle style2 = null;
        if (ditoNode != null) {
            style = ditoNode.getStyle();
            if (style != null) {
                if ((view instanceof InterfaceC1910560zhz) && (interfaceC1910560zhz = (InterfaceC1910560zhz) view) != null) {
                    style.setPresetSize(interfaceC1910560zhz);
                }
                try {
                    Drawable background = style.getBackground(view, map, c1910330zhc.LIZIZ, ditoViewModel);
                    if (background != null) {
                        view.setBackground(background);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.lo.dit.ut.dit1", "biditsty", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("node tag:");
                    sb.append(c1910330zhc.LIZIZ);
                    sb.append(",errorMsg:");
                    sb.append(e.getMessage());
                    sb.append(",style:");
                    DitoNode ditoNode2 = c1910330zhc.LIZ;
                    if (ditoNode2 != null) {
                        style2 = ditoNode2.getStyle();
                    }
                    sb.append(style2);
                    function1.invoke(new DitoWarnThrowable(StringBuilderCache.release(sb), e));
                }
            }
        } else {
            style = null;
        }
        if ((view instanceof InterfaceC1910540zhx) && (interfaceC1910540zhx = (InterfaceC1910540zhx) view) != null) {
            if (style != null) {
                style.setRadius(interfaceC1910540zhx);
                style.setBorder(interfaceC1910540zhx, view.getContext(), map);
                style.setPadding(view);
                style.setMargin(view);
            }
        } else if (style != null) {
            style.setPadding(view);
            style.setMargin(view);
        }
        if (LIZIZ) {
            if (style == null || style.getPadding() == null) {
                view.setPadding(0, 0, 0, 0);
            }
            if (style == null || style.getMargin() == null) {
                ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null && (marginLayoutParams.leftMargin != 0 || marginLayoutParams.rightMargin != 0 || marginLayoutParams.topMargin != 0 || marginLayoutParams.bottomMargin != 0)) {
                    marginLayoutParams.setMargins(0, 0, 0, 0);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
                }
            }
        }
        if (style != null && (floatGravity = style.getFloatGravity()) != null) {
            ViewGroup.LayoutParams layoutParams3 = view.getLayoutParams();
            if ((layoutParams3 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams3) != null) {
                List<String> listSplit$default = StringsKt__StringsKt.split$default((CharSequence) floatGravity, new String[]{"|"}, false, 0, 6, (Object) null);
                ArrayList arrayList = new ArrayList();
                for (String str : listSplit$default) {
                    switch (str.hashCode()) {
                        case -1383228885:
                            if (str.equals("bottom")) {
                                arrayList.add(80);
                                break;
                            } else {
                                break;
                            }
                        case -1364013995:
                            if (str.equals("center")) {
                                arrayList.add(17);
                                break;
                            } else {
                                break;
                            }
                        case 100571:
                            if (str.equals("end")) {
                                arrayList.add(8388613);
                                break;
                            } else {
                                break;
                            }
                        case 115029:
                            if (str.equals("top")) {
                                arrayList.add(48);
                                break;
                            } else {
                                break;
                            }
                        case 109757538:
                            if (str.equals("start")) {
                                arrayList.add(8388611);
                                break;
                            } else {
                                break;
                            }
                    }
                }
                int size = arrayList.size();
                int iIntValue = -1;
                for (int i = 0; i < size; i++) {
                    if (i == 0) {
                        iIntValue = ((Number) arrayList.get(i)).intValue();
                    } else {
                        iIntValue |= ((Number) arrayList.get(i)).intValue();
                    }
                }
                layoutParams.gravity = iIntValue;
                layoutParams.width = -2;
                layoutParams.height = -2;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0279  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x02ee  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C1910330zhc LIZ(android.view.View r23, X.C1910330zhc r24, int r25, int r26, java.util.Map r27, boolean r28, kotlin.jvm.functions.Function1 r29) {
        /*
            Method dump skipped, instructions count: 1197
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1910470zhq.LIZ(android.view.View, X.0zhc, int, int, java.util.Map, boolean, kotlin.jvm.functions.Function1):X.0zhc");
    }
}
