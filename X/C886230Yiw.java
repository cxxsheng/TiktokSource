package X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.android.material.appbar.AppBarLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;
import com.ss.android.ugc.aweme.search.utils.SearchDensityTool;
import com.ss.android.ugc.tools.utils.UIUtils;
import java.util.Iterator;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Yiw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C886230Yiw {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final int LIZLLL() throws Resources.NotFoundException {
        String str;
        float f = InterfaceC885870YiM.LIZ;
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(applicationContext.getResources(), R.color.__res_0x7f0600f2);
        if (f > 0.0f) {
            try {
                if (C0Z8X.LIZ(applicationContext)) {
                    str = C888050Yls.LIZ;
                } else {
                    str = C888060Ylt.LIZ;
                }
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = C887680YlH.LIZ(str);
                return iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.h.sea291", "gdiv1col", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor;
    }

    @JvmStatic
    public static final void LIZ(View view) {
        int i;
        if (!C899050Z8q.LIZ || C1211300hW9.LIZIZ() || view == null) {
            return;
        }
        Context context = view.getContext();
        if (C860140Xhx.LIZ()) {
            i = R.color.__res_0x7f06013d;
        } else {
            i = R.color.BGPrimary;
        }
        view.setBackground(new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i)));
    }

    @JvmStatic
    public static final int LIZJ(int i) {
        int iLIZ;
        if (i == -1) {
            iLIZ = UIUtils.getScreenWidth(AppContextManager.INSTANCE.getApplicationContext());
        } else {
            iLIZ = SearchDensityTool.LIZ(i);
        }
        int i2 = C896300YzB.LIZ;
        int i3 = iLIZ - C896300YzB.LIZ;
        if (C860160Xhz.LIZ) {
            if (i3 > 0) {
                return i3 / 2;
            }
            return 0;
        }
        return i3 / 2;
    }

    @JvmStatic
    public static final void LIZIZ(int i, View view) {
        FrameLayout.LayoutParams layoutParams;
        if (!C899050Z8q.LIZ || view == null) {
            return;
        }
        int iLIZJ = LIZJ(i);
        int iLIZLLL = LIZLLL();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.w6b);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.w6c);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vua);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cj);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xfg);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackground(new ColorDrawable(iLIZLLL));
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setBackground(new ColorDrawable(iLIZLLL));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setBackground(new ColorDrawable(iLIZLLL));
        }
        ViewGroup.LayoutParams layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
        layoutParams2.width = iLIZJ;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams2);
        ViewGroup.LayoutParams layoutParams3 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams();
        layoutParams3.width = iLIZJ;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, layoutParams3);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setPadding(iLIZJ, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.getPaddingTop(), iLIZJ, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.getPaddingBottom());
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 != null) {
            ViewGroup.LayoutParams layoutParams4 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5.getLayoutParams();
            if (layoutParams4 instanceof FrameLayout.LayoutParams) {
                layoutParams = (FrameLayout.LayoutParams) layoutParams4;
                if (layoutParams != null) {
                    layoutParams.leftMargin = iLIZJ;
                    layoutParams.rightMargin = iLIZJ;
                }
            } else {
                layoutParams = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, layoutParams);
        }
    }

    public static void LJ(int i, View view, View view2, View view3, AppBarLayout appBarLayout, View view4, View view5, Fragment fragment) {
        IModule iModuleLIZ;
        String str;
        Object next;
        FrameLayout.LayoutParams layoutParams;
        if (view == null || view2 == null) {
            return;
        }
        LIZ(view3);
        LIZ(appBarLayout);
        int iLIZLLL = LIZLLL();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cj);
        if (view4 != null) {
            view4.setBackground(new ColorDrawable(iLIZLLL));
        }
        if (view5 != null) {
            view5.setBackground(new ColorDrawable(iLIZLLL));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        if (view4 != null) {
            ViewGroup.LayoutParams layoutParams2 = view4.getLayoutParams();
            if (layoutParams2 != null) {
                layoutParams2.width = i;
            }
            if (view4 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view4, layoutParams2);
            }
        }
        if (view5 != null) {
            ViewGroup.LayoutParams layoutParams3 = view5.getLayoutParams();
            if (layoutParams3 != null) {
                layoutParams3.width = i;
            }
            if (view5 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view5, layoutParams3);
            }
        }
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setPadding(i, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getPaddingTop(), i, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getPaddingBottom());
        }
        ViewGroup.LayoutParams layoutParams4 = view2.getLayoutParams();
        if ((layoutParams4 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams4) != null) {
            layoutParams.leftMargin = i;
            layoutParams.rightMargin = i;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams);
        }
        if (fragment instanceof C900290ZDk) {
            C0ZHI c0zhi = (C0ZHI) fragment;
            C874120YAt c874120YAt = c0zhi.c;
            if (c874120YAt != null) {
                iModuleLIZ = c874120YAt.LIZ("ambient");
            } else {
                iModuleLIZ = null;
            }
            boolean z = iModuleLIZ instanceof InterfaceC900500ZEf;
            C874120YAt c874120YAt2 = c0zhi.c;
            if (c874120YAt2 != null) {
                Iterator<T> it = c874120YAt2.LIZIZ().iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (next instanceof C0ZCK) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                if ((next instanceof C0ZCK) && next != null) {
                    return;
                }
            }
            CONFIG config = c0zhi.d;
            if (config != 0) {
                str = config.LIZ;
            } else {
                str = null;
            }
            if (Intrinsics.areEqual(UGCMonitor.TYPE_VIDEO, str)) {
                View view6 = c0zhi.getView();
                if (view6 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view6, R.id.vua);
                }
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.hashCode();
                }
            }
        }
    }
}
