package X;

import android.view.View;
import android.view.ViewGroup;
import androidx.collection.RenamedArrayMap;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.v2;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;

/* renamed from: X.0E4J, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0E4J implements View.OnClickListener {
    public final RenamedArrayMap a;
    public final View.OnClickListener b;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZIZ(this, view);
        } else {
            OperateMonitor.onClick(view, C0E4J.class.getName());
            LIZIZ(this, view);
        }
    }

    public static String LIZ(View view) {
        String strValueOf = "";
        try {
            CharSequence charSequence = (CharSequence) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(view.getClass().getMethod("getText", new Class[0]), view, new Object[0]);
            if (charSequence != null && charSequence.length() > 0) {
                strValueOf = String.valueOf(charSequence);
                return strValueOf;
            }
        } catch (IllegalAccessException e) {
            CatcherTrace.reportThrowable(e, "c.b.ja.exp9.pro15.tou.ShadowClick", "clickGetViewText", "java/lang/IllegalAccessException", ProfileManager.VERSION);
        } catch (NoSuchMethodException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ja.exp9.pro15.tou.ShadowClick", "clickGetViewText", "java/lang/NoSuchMethodException", ProfileManager.VERSION);
            return strValueOf;
        } catch (InvocationTargetException e3) {
            CatcherTrace.reportThrowable(e3, "c.b.ja.exp9.pro15.tou.ShadowClick", "clickGetViewText", "java/lang/reflect/InvocationTargetException", ProfileManager.VERSION);
            return strValueOf;
        }
        return strValueOf;
    }

    public C0E4J(View view, View.OnClickListener onClickListener) {
        this.b = onClickListener;
        if (view != null) {
            RenamedArrayMap renamedArrayMap = new RenamedArrayMap();
            this.a = renamedArrayMap;
            renamedArrayMap.put("id", String.valueOf(view.getId()));
            renamedArrayMap.put("vName", view.getClass().getName());
        }
    }

    public static ArrayList LIZJ(int i, ViewGroup viewGroup) {
        ArrayList arrayList = new ArrayList();
        if (i > 3) {
            return arrayList;
        }
        for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
            View childAt = viewGroup.getChildAt(i2);
            if (childAt instanceof ViewGroup) {
                arrayList.addAll(LIZJ(i + 1, (ViewGroup) childAt));
            } else {
                String strLIZ = LIZ(childAt);
                if (!strLIZ.equals("")) {
                    arrayList.add(strLIZ);
                }
            }
        }
        return arrayList;
    }

    public static void LIZIZ(C0E4J c0e4j, View view) {
        String strLIZ;
        String simpleName = null;
        if (c0e4j.b != null) {
            if (C1261570ipE.LIZIZ() && view != null && C1261510ip8.LIZ) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (C1261510ip8.LIZJ) {
                    if (view instanceof ViewGroup) {
                        ArrayList arrayListLIZJ = LIZJ(0, (ViewGroup) view);
                        if (!arrayListLIZJ.isEmpty()) {
                            StringBuilder sb = new StringBuilder((String) arrayListLIZJ.get(0));
                            for (int i = 1; i < arrayListLIZJ.size(); i++) {
                                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                                sb.append((String) arrayListLIZJ.get(i));
                                if (sb.length() > 40) {
                                    break;
                                }
                            }
                            strLIZ = sb.toString();
                            if (strLIZ.length() > 40) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append(strLIZ.substring(0, 39));
                                sb2.append("...");
                                strLIZ = StringBuilderCache.release(sb2);
                            }
                        } else {
                            strLIZ = null;
                        }
                    } else {
                        strLIZ = LIZ(view);
                    }
                    c0e4j.a.put("text", strLIZ);
                }
                C1261570ipE.LJ(C1282220jMX.LJJIII, jCurrentTimeMillis, c0e4j.b.getClass().getName(), c0e4j.a);
            }
            c0e4j.b.onClick(view);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ2 = v2.LIZ();
                StringBuilder sb3 = new StringBuilder();
                sb3.append(System.currentTimeMillis());
                sb3.append(",2,");
                sb3.append(c0e4j.toString());
                sb3.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb3.append(simpleName);
                sb3.append(',');
                sb3.append(strLIZ2);
                C0XNL.LIZJ.LIZ(sb3.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ja.exp9.pro15.tou.ShadowClick", "com_bytedance_jarvis_experiencemap_proxy_touch_ShadowClick_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
