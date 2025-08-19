package X;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.os.IBinder;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.oscar.common.lifecircle.AppLifeCircleMgr;
import com.bytedance.oscar.common.screen.ScreenUtils;
import com.bytedance.oscar.common.view.FWindow;
import com.bytedance.oscar.common.view.FloatingWindowManager;
import com.bytedance.oscar.logger.LLog;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* renamed from: X.0WZS, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WZS {
    public static void LIZ(Function2<Bitmap, Long, Unit> function2) {
        AppLifeCircleMgr.g.getClass();
        Activity topActivity = AppLifeCircleMgr.getTopActivity();
        if (!FloatingWindowManager.LIZ(topActivity)) {
            new ScreenUtils(0).LIZJ(topActivity.getWindow(), function2);
            return;
        }
        Bitmap bitmapLIZIZ = LIZIZ(topActivity.getWindow());
        if (bitmapLIZIZ == null) {
            new ScreenUtils(0).LIZJ(topActivity.getWindow(), function2);
        } else {
            function2.invoke(bitmapLIZIZ, Long.valueOf(System.currentTimeMillis()));
        }
    }

    public static Bitmap LIZIZ(Window window) {
        ArrayList arrayList;
        Object value;
        Field field;
        if (window == null) {
            LLog.LIZJ("ScreenUtilsBelow5", "Parameter window cannot be null", new Object[0]);
            return null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
        if (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getWidth() > 0 && viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getHeight() > 0) {
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getWidth(), viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getHeight(), Bitmap.Config.RGB_565);
            Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
            View rootView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window).getRootView();
            canvas.translate(rootView.getLeft(), rootView.getTop());
            rootView.draw(canvas);
            KProperty[] kPropertyArr = FloatingWindowManager.LIZ;
            View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
            Intrinsics.checkExpressionValueIsNotNull(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2, "window.decorView");
            IBinder windowToken = viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2.getWindowToken();
            FWindow.LJI.getClass();
            List listLIZIZ = FWindow.LIZIZ();
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZIZ, 10));
            Iterator it = listLIZIZ.iterator();
            while (it.hasNext()) {
                arrayList2.add(it.next());
            }
            List list = CollectionsKt___CollectionsKt.toList(arrayList2);
            Iterator it2 = list.iterator();
            int i = 0;
            while (true) {
                if (it2.hasNext()) {
                    if (Intrinsics.areEqual(it2.next(), viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2)) {
                        break;
                    }
                    i++;
                } else {
                    i = -1;
                    break;
                }
            }
            FWindow.LJI.getClass();
            List listLIZ = FWindow.LIZ();
            try {
                Lazy lazy = FWindow.LIZJ;
                KProperty[] kPropertyArr2 = FWindow.LIZ;
                value = lazy.getValue();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.os.com.v.FWindow", "getRoots", "java/lang/Throwable", ProfileManager.VERSION);
            }
            if (value != null && (field = (Field) FWindow.LJFF.getValue()) != null) {
                Object obj = field.get(value);
                if (obj != null) {
                    arrayList = (ArrayList) obj;
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.ArrayList<kotlin.Any?> /* = java.util.ArrayList<kotlin.Any?> */");
                }
            } else {
                arrayList = new ArrayList();
            }
            IBinder iBinder = ((WindowManager.LayoutParams) listLIZ.get(i)).token;
            ArrayList arrayList3 = new ArrayList();
            int i2 = 0;
            for (Object obj2 : listLIZ) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                IBinder iBinder2 = ((WindowManager.LayoutParams) obj2).token;
                if (i2 != i && (Intrinsics.areEqual(iBinder2, windowToken) || iBinder2 == null || Intrinsics.areEqual(iBinder2, iBinder))) {
                    C0WZT c0wzt = new C0WZT();
                    c0wzt.LIZ = (View) list.get(i2);
                    c0wzt.LIZIZ = (WindowManager.LayoutParams) listLIZ.get(i2);
                    c0wzt.LIZJ = arrayList.get(i2);
                    arrayList3.add(c0wzt);
                }
                i2 = i3;
            }
            for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                View view = ((C0WZT) arrayList3.get(i4)).LIZ;
                WindowManager.LayoutParams layoutParams = ((C0WZT) arrayList3.get(i4)).LIZIZ;
                Object obj3 = ((C0WZT) arrayList3.get(i4)).LIZJ;
                if ((layoutParams.flags & 2) == 2) {
                    new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap).drawARGB((int) (layoutParams.dimAmount * 255.0f), 0, 0, 0);
                }
                Object objLIZIZ = C624202Ov.LIZIZ(obj3, "mAttachInfo");
                int i5 = Integer.parseInt(C624202Ov.LIZIZ(objLIZIZ, "mWindowTop").toString());
                int i6 = Integer.parseInt(C624202Ov.LIZIZ(objLIZIZ, "mWindowLeft").toString());
                Canvas canvas2 = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                canvas2.translate(i6, i5);
                view.draw(canvas2);
            }
            return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
        }
        LLog.LIZJ("ScreenUtilsBelow5", "getScreenshotBitmap failed, width or height <= 0", new Object[0]);
        return null;
    }
}
