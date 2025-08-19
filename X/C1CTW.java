package X;

import android.content.Context;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.SeekBar;
import com.GlobalProxyLancet;
import com.bytedance.dux.picker.DuxPicker;
import com.bytedance.dux.picker.OnWheelChangedListener;
import com.bytedance.dux.picker.WheelView;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.ugc.aweme.large_font_mode_api.enums.FontMode;
import com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.1CTW, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1CTW {
    public static final C1CTW LIZ = new C1CTW();
    public static long LIZIZ;

    public static boolean LIZLLL() {
        FontMode fontMode;
        ILargeFontModeService iLargeFontModeService = (ILargeFontModeService) ServiceManagerExt.getOrNull(ILargeFontModeService.class);
        if (iLargeFontModeService == null || (fontMode = iLargeFontModeService.getFontMode()) == null) {
            return false;
        }
        if (fontMode != FontMode.LargeFont130 && fontMode != FontMode.LargeFont130V2 && (fontMode != FontMode.FollowSystem || fontMode.getFontScale() != 1.3f)) {
            return false;
        }
        return true;
    }

    public static List LIZJ(C1CTW c1ctw, int i) {
        c1ctw.getClass();
        ArrayList arrayList = new ArrayList();
        if (i >= 0) {
            int i2 = 0;
            loop0: while (true) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append('0');
                sb.append(i2);
                String strRelease = StringBuilderCache.release(sb);
                while (true) {
                    arrayList.add(strRelease);
                    if (i2 == i) {
                        break loop0;
                    }
                    i2++;
                    if (i2 >= 10) {
                        strRelease = String.valueOf(i2);
                    }
                }
            }
        }
        return arrayList;
    }

    public static void LIZ(WheelView wheelView, int i, Context context) {
        String currentItem = wheelView.getCurrentItem();
        if (currentItem == null) {
            return;
        }
        if (i != 1) {
            if (i == 2) {
                currentItem = context.getString(R.string.__res_0x7f110179, currentItem);
                Intrinsics.checkNotNullExpressionValue(currentItem, "getString(...)");
            }
        } else {
            currentItem = context.getString(R.string.__res_0x7f110176, currentItem);
            Intrinsics.checkNotNullExpressionValue(currentItem, "getString(...)");
        }
        C1473905j4.LIZ(wheelView, currentItem);
    }

    public final void LIZIZ(DuxPicker duxPicker, long j, final Context context, boolean z) {
        int iIntValue;
        long j2 = j;
        long j3 = LIZIZ;
        long j4 = 7200000 + j3;
        if (j2 <= j3 || !z) {
            j2 = j4;
        }
        ArrayList arrayList = new ArrayList();
        Date date = new Date(j3);
        Calendar calendar = Calendar.getInstance();
        Intrinsics.checkNotNullExpressionValue(calendar, "getInstance(...)");
        calendar.setTime(date);
        int i = 0;
        while (true) {
            int i2 = calendar.get(2) + 1;
            int i3 = calendar.get(5);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(i2);
            sb.append((char) 26376);
            sb.append(i3);
            sb.append((char) 26085);
            arrayList.add(StringBuilderCache.release(sb));
            calendar.add(6, 1);
            if (i == 14) {
                break;
            } else {
                i++;
            }
        }
        List<String> listLIZJ = LIZJ(this, 23);
        List<String> listLIZJ2 = LIZJ(this, 59);
        Date date2 = new Date(j2);
        Calendar calendar2 = Calendar.getInstance();
        Intrinsics.checkNotNullExpressionValue(calendar2, "getInstance(...)");
        calendar2.setTime(date2);
        int i4 = calendar2.get(2) + 1;
        int i5 = calendar2.get(5);
        int i6 = calendar2.get(11);
        int i7 = calendar2.get(12);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(i4);
        sb2.append((char) 26376);
        sb2.append(i5);
        sb2.append((char) 26085);
        Integer numValueOf = Integer.valueOf(arrayList.indexOf(StringBuilderCache.release(sb2)));
        if (numValueOf.intValue() >= 0) {
            iIntValue = numValueOf.intValue();
        } else {
            iIntValue = 0;
        }
        final List<WheelView> entries = duxPicker.setEntries(arrayList, listLIZJ, listLIZJ2);
        final int i8 = 0;
        for (Object obj : entries) {
            int i9 = i8 + 1;
            if (i8 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            final WheelView wheelView = (WheelView) obj;
            wheelView.setFocusable(true);
            wheelView.setFocusableInTouchMode(true);
            wheelView.setImportantForAccessibility(1);
            wheelView.setAccessibilityDelegate(new View.AccessibilityDelegate() { // from class: X.1CTX
                @Override // android.view.View.AccessibilityDelegate
                public final void onInitializeAccessibilityNodeInfo(View v, AccessibilityNodeInfo info) {
                    Intrinsics.checkNotNullParameter(v, "v");
                    Intrinsics.checkNotNullParameter(info, "info");
                    super.onInitializeAccessibilityNodeInfo(v, info);
                    WheelView wheelView2 = wheelView;
                    info.setClassName(SeekBar.class.getName());
                    info.setContentDescription(wheelView2.getContentDescription());
                    info.setScrollable(true);
                    info.setFocusable(true);
                    if (wheelView2.p || wheelView2.getCurrentIndex() < wheelView2.getItemSize() - 1) {
                        info.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_FORWARD);
                    }
                    if (wheelView2.p || wheelView2.getCurrentIndex() > 0) {
                        info.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_BACKWARD);
                    }
                }

                @Override // android.view.View.AccessibilityDelegate
                public final boolean performAccessibilityAction(View host, int i10, Bundle bundle) {
                    Intrinsics.checkNotNullParameter(host, "host");
                    if (i10 != 4096) {
                        if (i10 != 8192) {
                            return super.performAccessibilityAction(host, i10, bundle);
                        }
                        WheelView wheelView2 = wheelView;
                        if (!wheelView2.p && wheelView2.getCurrentIndex() <= 0) {
                            return false;
                        }
                        WheelView wheelView3 = wheelView;
                        wheelView3.setCurrentIndex(wheelView3.getCurrentIndex() - 1, false);
                        C1CTW.LIZ(wheelView, i8, context);
                        return true;
                    }
                    WheelView wheelView4 = wheelView;
                    if (!wheelView4.p && wheelView4.getCurrentIndex() >= wheelView4.getItemSize() - 1) {
                        return false;
                    }
                    WheelView wheelView5 = wheelView;
                    wheelView5.setCurrentIndex(wheelView5.getCurrentIndex() + 1, false);
                    C1CTW.LIZ(wheelView, i8, context);
                    return true;
                }
            });
            i8 = i9;
        }
        entries.get(0).setOnWheelChangedListener(new OnWheelChangedListener() { // from class: X.1CTY
            @Override // com.bytedance.dux.picker.OnWheelChangedListener
            public final void onChanged(int i10, int i11) {
            }

            @Override // com.bytedance.dux.picker.OnWheelChangedListener
            public final void onStopped(int i10) {
                C1CTW.LIZ(entries.get(0), 0, context);
            }
        });
        entries.get(1).setOnWheelChangedListener(new OnWheelChangedListener() { // from class: X.1CTZ
            @Override // com.bytedance.dux.picker.OnWheelChangedListener
            public final void onChanged(int i10, int i11) {
            }

            @Override // com.bytedance.dux.picker.OnWheelChangedListener
            public final void onStopped(int i10) {
                C1CTW.LIZ(entries.get(1), 1, context);
            }
        });
        entries.get(2).setOnWheelChangedListener(new OnWheelChangedListener() { // from class: X.1CTa
            @Override // com.bytedance.dux.picker.OnWheelChangedListener
            public final void onChanged(int i10, int i11) {
            }

            @Override // com.bytedance.dux.picker.OnWheelChangedListener
            public final void onStopped(int i10) {
                C1CTW.LIZ(entries.get(2), 2, context);
            }
        });
        WheelView wheelView2 = entries.get(0);
        wheelView2.setCurrentIndex(iIntValue);
        Object[] objArr = new Object[1];
        String currentItem = wheelView2.getCurrentItem();
        String str = "";
        if (currentItem == null) {
            currentItem = "";
        }
        objArr[0] = currentItem;
        wheelView2.setContentDescription(context.getString(R.string.__res_0x7f110174, objArr));
        WheelView wheelView3 = entries.get(1);
        wheelView3.setCurrentIndex(i6);
        Object[] objArr2 = new Object[1];
        String currentItem2 = wheelView3.getCurrentItem();
        if (currentItem2 == null) {
            currentItem2 = "";
        }
        objArr2[0] = currentItem2;
        wheelView3.setContentDescription(context.getString(R.string.__res_0x7f110177, objArr2));
        WheelView wheelView4 = entries.get(2);
        wheelView4.setCurrentIndex(i7);
        Object[] objArr3 = new Object[1];
        String currentItem3 = wheelView4.getCurrentItem();
        if (currentItem3 != null) {
            str = currentItem3;
        }
        objArr3[0] = str;
        wheelView4.setContentDescription(context.getString(R.string.__res_0x7f11017a, objArr3));
        if (LIZLLL()) {
            float f = 8;
            entries.get(0).setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, 0, 0);
            entries.get(2).setPadding(0, 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0);
        }
    }
}
