package X;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.route_monitor.RouteMonitorManager;
import com.ss.android.ugc.route_monitor.utils.Logger;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iat, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1252680iat implements InterfaceC1252720iax {
    public static final C1252680iat LIZ = new C1252680iat();

    @Override // X.InterfaceC1252720iax
    public final C1148920ftX LIZLLL(Activity activity, C1251120iYN c1251120iYN, List list) {
        return null;
    }

    @Override // X.InterfaceC1252720iax
    public final String getName() {
        return "DefaultBizLaunchModeInfoGetter";
    }

    public static String LJ(Intent intent) {
        String queryParameter;
        Uri data = null;
        if (intent != null) {
            data = intent.getData();
        }
        if (data != null && data.isHierarchical() && (queryParameter = data.getQueryParameter("launch_mode")) != null) {
            if (queryParameter.length() != 0 || (intent != null && (queryParameter = intent.getStringExtra("launch_mode")) != null)) {
                return queryParameter;
            }
            return "";
        }
        return "";
    }

    @Override // X.InterfaceC1252720iax
    public final C1148920ftX LIZIZ(Activity activity, C1251120iYN c1251120iYN, List list) {
        if (c1251120iYN.LIZJ) {
            Intent intent = c1251120iYN.LJI;
            String str = c1251120iYN.LJII;
            String strLJ = LJ(intent);
            if (strLJ.length() == 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("default_");
                sb.append(str);
                strLJ = StringBuilderCache.release(sb);
            }
            return new C1148920ftX(strLJ);
        }
        return null;
    }

    @Override // X.InterfaceC1252720iax
    public final C1148920ftX LIZJ(Activity activity, C1251120iYN c1251120iYN, List list) {
        if (c1251120iYN.LIZJ) {
            Intent intent = c1251120iYN.LJI;
            String str = c1251120iYN.LJII;
            String strLJ = LJ(intent);
            if (strLJ.length() == 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("default_");
                sb.append(str);
                strLJ = StringBuilderCache.release(sb);
            }
            return new C1148920ftX(strLJ);
        }
        return null;
    }

    @Override // X.InterfaceC1252720iax
    public final C1148920ftX LIZ(Activity activity, C1251120iYN c1251120iYN, List list) {
        boolean z;
        if (RouteMonitorManager.LJIIJJI.LJ().LJIILL().LIZ) {
            String name = activity.getClass().getName();
            String strLJ = LJ(activity.getIntent());
            if (strLJ.length() == 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("default_");
                sb.append(name);
                strLJ = StringBuilderCache.release(sb);
            }
            return new C1148920ftX(strLJ);
        }
        String packageName = activity.getPackageName();
        String activityClassName = activity.getClass().getName();
        Intent intent = activity.getIntent();
        String str = c1251120iYN.LIZIZ;
        String strLIZ = C1251150iYQ.LIZ(null);
        if (Intrinsics.areEqual(str, strLIZ)) {
            Intent intent2 = activity.getIntent();
            Intrinsics.checkExpressionValueIsNotNull(intent2, "firstActivity.intent");
            if (C1250930iY4.LIZIZ(intent2, "mSourceBounds") == null) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                C1148920ftX c1148920ftX = new C1148920ftX("os_suggest");
                c1148920ftX.LIZIZ = "os_suggest";
                ((ConcurrentHashMap) c1148920ftX.LIZJ).put("referrer", str);
                ((ConcurrentHashMap) c1148920ftX.LIZJ).put("launcher_package_name", strLIZ);
                return c1148920ftX;
            }
            AbstractC1252760ib1 abstractC1252760ib1LIZ = C1250900iY1.LIZ();
            Intrinsics.checkExpressionValueIsNotNull(activityClassName, "activityClassName");
            if (abstractC1252760ib1LIZ.LJIJ(activityClassName)) {
                C1148920ftX c1148920ftX2 = new C1148920ftX("enter_launch");
                c1148920ftX2.LIZIZ = "enter_launch";
                ((ConcurrentHashMap) c1148920ftX2.LIZJ).put("referrer", str);
                ((ConcurrentHashMap) c1148920ftX2.LIZJ).put("launcher_package_name", strLIZ);
                return c1148920ftX2;
            }
            String strLJ2 = LJ(intent);
            if (strLJ2.length() == 0) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("default_");
                sb2.append(activityClassName);
                strLJ2 = StringBuilderCache.release(sb2);
            }
            return new C1148920ftX(strLJ2);
        }
        if (!c1251120iYN.LIZJ && !(!Intrinsics.areEqual(str, packageName))) {
            Logger.LIZJ.e("DefaultBizLaunchModeInfoGetter", "illegal Status with getColdOrExternalLaunchModeInfoFromActivity()");
            String strLJ3 = LJ(intent);
            if (strLJ3.length() == 0) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("default_");
                sb3.append(activityClassName);
                strLJ3 = StringBuilderCache.release(sb3);
            }
            return new C1148920ftX(strLJ3);
        }
        String strLJ4 = LJ(intent);
        if (strLJ4.length() == 0) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("default_");
            sb4.append(activityClassName);
            strLJ4 = StringBuilderCache.release(sb4);
        }
        return new C1148920ftX(strLJ4);
    }
}
