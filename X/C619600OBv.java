package X;

import android.app.Activity;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: X.0OBv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C619600OBv {
    public static Method LIZLLL;
    public static Field LJ;
    public final ViewGroup LIZ;
    public final int LIZIZ = System.identityHashCode(this);
    public final C1250604o9 LIZJ = new InterfaceC1250504o8() { // from class: X.04o9
    };

    public final void LIZ() throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (LIZLLL == null) {
            try {
                Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.view.View");
                if (clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName != null) {
                    Method declaredMethod = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredMethod("getListenerInfo", new Class[0]);
                    LIZLLL = declaredMethod;
                    if (declaredMethod != null) {
                        declaredMethod.setAccessible(true);
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.u.kit.tou.ges1", "in", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        if (LJ == null) {
            try {
                Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2 = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.view.View$ListenerInfo");
                if (clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2 != null) {
                    Field declaredField = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2.getDeclaredField("mOnClickListener");
                    LJ = declaredField;
                    if (declaredField != null) {
                        declaredField.setAccessible(true);
                    }
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.ie.u.kit.tou.ges1", "in", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        LIZJ(0, this.LIZ);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.04o9] */
    public C619600OBv(Activity activity) {
        ViewGroup viewGroup;
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow()) instanceof ViewGroup) {
            viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow());
        } else {
            viewGroup = null;
        }
        this.LIZ = viewGroup;
    }

    public final void LIZJ(int i, View view) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        boolean z;
        boolean z2;
        if (view.getVisibility() == 0) {
            if (i == 1) {
                z = true;
            } else {
                z = false;
            }
            if (view instanceof ViewGroup) {
                if (i > 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                ViewGroup viewGroup = (ViewGroup) view;
                if (((viewGroup instanceof AbsListView) || (viewGroup instanceof RecyclerView)) && !z2) {
                    i = 1;
                } else {
                    LIZIZ(i, view, z);
                    if (z2) {
                        i++;
                    }
                }
                int childCount = viewGroup.getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    LIZJ(i, viewGroup.getChildAt(i2));
                }
                return;
            }
            LIZIZ(i, view, z);
        }
    }

    public final void LIZIZ(int i, View view, boolean z) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        final View.OnClickListener onClickListener;
        if (!z) {
            if (view.isClickable()) {
                if (i == 0 && view.getTag(this.LIZIZ) != null) {
                    return;
                }
            } else {
                return;
            }
        }
        try {
            Object objInvoke = LIZLLL.invoke(view, new Object[0]);
            if (objInvoke != null && (onClickListener = (View.OnClickListener) LJ.get(objInvoke)) != null && !(onClickListener instanceof ViewOnClickListenerC1250404o7)) {
                Field field = LJ;
                final C1250604o9 c1250604o9 = this.LIZJ;
                field.set(objInvoke, new View.OnClickListener(onClickListener, c1250604o9) { // from class: X.04o7
                    public final InterfaceC1250504o8 a;
                    public final View.OnClickListener b;

                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        ViewEventTracker.onViewClick(view2);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view2);
                        } else {
                            OperateMonitor.onClick(view2, ViewOnClickListenerC1250404o7.class.getName());
                            LIZ(this, view2);
                        }
                    }

                    {
                        this.b = onClickListener;
                        this.a = c1250604o9;
                    }

                    public static void LIZ(ViewOnClickListenerC1250404o7 viewOnClickListenerC1250404o7, View view2) {
                        String simpleName;
                        if (viewOnClickListenerC1250404o7.a != null) {
                            C662102bQ.LIZ = SystemClock.elapsedRealtime();
                        }
                        View.OnClickListener onClickListener2 = viewOnClickListenerC1250404o7.b;
                        if (onClickListener2 != null) {
                            onClickListener2.onClick(view2);
                        }
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(viewOnClickListenerC1250404o7.toString());
                                sb.append(',');
                                if (view2 == null) {
                                    simpleName = null;
                                } else {
                                    simpleName = view2.getClass().getSimpleName();
                                }
                                sb.append(simpleName);
                                sb.append(',');
                                sb.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.ie.u.kit.tou.IProxyClickListener$WrapClickListener", "com_bytedance_ies_ugc_kita_touch_IProxyClickListener$WrapClickListener_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
                view.setTag(this.LIZIZ, Integer.valueOf(i));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.kit.tou.ges1", "hocllis", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
