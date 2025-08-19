package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.PopupWindow;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fau, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class ViewOnClickListenerC397130Fau implements View.OnClickListener {
    public final Context a;
    public final PopupWindow.OnDismissListener b;
    public final int c;
    public int d;
    public Function2<? super Integer, ? super Integer, Unit> e;
    public ViewGroup f;
    public ViewGroup g;
    public ImageView h;
    public ImageView i;
    public final int j;
    public final Lazy k;

    public final PopupWindow LIZIZ() {
        Object value = this.k.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (PopupWindow) value;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, ViewOnClickListenerC397130Fau.class.getName());
            LIZ(this, view);
        }
    }

    public final void LIZJ(int i) {
        if (i != 14) {
            if (i == 18) {
                ImageView imageView = this.i;
                if (imageView != null) {
                    ViewExtensionsKt.LJIIIIZZ(imageView);
                }
                ImageView imageView2 = this.h;
                if (imageView2 != null) {
                    ViewExtensionsKt.LJII(imageView2);
                    return;
                }
                return;
            }
            return;
        }
        ImageView imageView3 = this.i;
        if (imageView3 != null) {
            ViewExtensionsKt.LJII(imageView3);
        }
        ImageView imageView4 = this.h;
        if (imageView4 == null) {
            return;
        }
        ViewExtensionsKt.LJIIIIZZ(imageView4);
    }

    public ViewOnClickListenerC397130Fau(Context context, C397140Fav c397140Fav) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        this.b = c397140Fav;
        this.c = 0;
        this.j = ZoomUtils.LJI(context, 4);
        this.d = 14;
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 280));
    }

    public static void LIZ(ViewOnClickListenerC397130Fau viewOnClickListenerC397130Fau, View view) {
        int i;
        String simpleName;
        if (Intrinsics.areEqual(view, viewOnClickListenerC397130Fau.f)) {
            i = 14;
            viewOnClickListenerC397130Fau.LIZJ(14);
        } else if (Intrinsics.areEqual(view, viewOnClickListenerC397130Fau.g)) {
            i = 18;
            viewOnClickListenerC397130Fau.LIZJ(18);
        } else {
            i = -1;
        }
        if (i != viewOnClickListenerC397130Fau.d) {
            viewOnClickListenerC397130Fau.d = i;
            Function2<? super Integer, ? super Integer, Unit> function2 = viewOnClickListenerC397130Fau.e;
            if (function2 != null) {
                function2.invoke(Integer.valueOf(i), Integer.valueOf(i));
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss(viewOnClickListenerC397130Fau.LIZIZ());
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(viewOnClickListenerC397130Fau.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.gr.v.GroupMemberSortTypeMenu", "com_ss_android_ugc_aweme_im_sdk_group_view_GroupMemberSortTypeMenu_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
