package X;

import Y.ACListenerS242S0200000_6;
import Y.ACListenerS40S0100000_2;
import Y.ARunnableS341S0100000_2;
import android.R;
import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import androidx.appcompat.app.AlertDialog;
import com.GlobalProxyLancet;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.dux.popover.PopoverHelper;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.BreakPointConfig;
import com.bytedance.dux.window.bean.BreakPointUpdate;
import com.bytedance.dux.window.interfaces.OnBreakPointChangeListener;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.ss.android.ugc.aweme.common.ui.AlertDialogHelper;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0yZ1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1866560yZ1 {
    public static WeakReference<View> LIZIZ;
    public static Point LIZJ;
    public static boolean LIZLLL;
    public static int LJI;
    public static final C1866560yZ1 LIZ = new C1866560yZ1();
    public static final List<C1366480lYR> LJ = new ArrayList();
    public static int LJFF = 48;

    public static void LIZLLL() {
        LIZJ = null;
        ((ArrayList) LJ).clear();
        LIZIZ = null;
        LJFF = 48;
        LJI = 0;
    }

    public static void LIZJ(Context context) {
        ViewGroup viewGroup;
        Activity activityLIZ = C0WV8.LIZ(context);
        if (activityLIZ != null && (viewGroup = (ViewGroup) activityLIZ.findViewById(R.id.content)) != null) {
            Iterator<View> it = new C0WI6(viewGroup).iterator();
            while (true) {
                C0WI5 c0wi5 = (C0WI5) it;
                if (c0wi5.hasNext()) {
                    View view = (View) c0wi5.next();
                    if (Intrinsics.areEqual(view.getTag(), "popover_view_mask")) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
                        LIZLLL = false;
                    }
                } else {
                    return;
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LJFF(final Activity activity) {
        View view;
        Intrinsics.checkNotNullParameter(activity, "activity");
        IMLog.i("long press show popover");
        WeakReference<View> weakReference = LIZIZ;
        if (weakReference != null && (view = weakReference.get()) != null) {
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            C1366470lYQ c1366470lYQ = new C1366470lYQ(context);
            Iterator it = ((ArrayList) LJ).iterator();
            while (it.hasNext()) {
                Object item = it.next();
                Intrinsics.checkNotNullParameter(item, "item");
                c1366470lYQ.LIZIZ.add(item);
            }
            C05KX c05kxLIZ = c1366470lYQ.LIZ();
            DuxPopover.Builder builder = new DuxPopover.Builder(activity);
            builder.setUseDefaultView(false);
            builder.setOnDismissListener(new DuxPopover.OnBubbleDismissListener() { // from class: X.0yZ4
                @Override // com.bytedance.dux.popover.DuxPopover.OnBubbleDismissListener
                public final void bubbleDismiss() {
                    C1866560yZ1 c1866560yZ1 = C1866560yZ1.LIZ;
                    Activity activity2 = activity;
                    c1866560yZ1.getClass();
                    C1866560yZ1.LIZJ(activity2);
                    C1866560yZ1.LIZLLL();
                }
            });
            if (C1865790yXm.LJIILJJIL()) {
                AhaUtil.Companion.getClass();
                Context context2 = view.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                builder.setBgColor(C829940WaL.LIZ(context2, com.ss.android.ugc.aweme.R.color.__res_0x7f06012a));
            } else {
                AhaUtil.Companion.getClass();
                Context context3 = view.getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                builder.setBgColor(C829940WaL.LIZ(context3, com.ss.android.ugc.aweme.R.color.BGPrimary));
            }
            builder.setView(c05kxLIZ);
            builder.LJJIIJZLJL = true;
            builder.LJFF = true;
            builder.setNeedShadow(true);
            builder.LJJII = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view.getContext(), com.ss.android.ugc.aweme.R.color.__res_0x7f060265);
            final DuxPopover duxPopoverBuild = builder.build();
            duxPopoverBuild.setElevation(100.0f);
            LIZIZ(activity, duxPopoverBuild);
            c05kxLIZ.setOnItemClickListener(new ALambdaS867S0100000_36(duxPopoverBuild, 825));
            duxPopoverBuild.setEnableAutoDismiss(false);
            duxPopoverBuild.setOutsideTouchable(true);
            duxPopoverBuild.setFocusable(true);
            PopoverHelper.LIZ.autoOffsetShow(duxPopoverBuild, view, LJFF, true, ZoomUtils.LJI(activity, 10), 0);
            if (C1754270vdu.LJI().LIZ()) {
                BreakPointConfig breakPointConfig = new BreakPointConfig(view);
                DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
                OnBreakPointChangeListener onBreakPointChangeListener = new OnBreakPointChangeListener() { // from class: X.0WgI
                    @Override // com.bytedance.dux.window.interfaces.OnBreakPointChangeListener
                    public final void onChange(BreakPointUpdate breakPointUpdate) {
                        Intrinsics.checkNotNullParameter(breakPointUpdate, "breakPointUpdate");
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(duxPopoverBuild);
                    }
                };
                duxWindowAdaptManager.getClass();
                DuxWindowAdaptManager.LIZ(breakPointConfig, onBreakPointChangeListener);
            }
            IMLog.i("real long press show popover");
            return;
        }
        IMLog.LIZJ("popover has empty anchor");
    }

    public static void LJII(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        IMLog.i("long press show dialog");
        List list = CollectionsKt___CollectionsKt.toList(LJ);
        if (list.isEmpty()) {
            IMLog.LIZJ("dialog has no item");
            return;
        }
        LIZLLL();
        AlertDialogHelper alertDialogHelper = new AlertDialogHelper(activity);
        C0BGK c0bgk = new C0BGK();
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            C0BGL c0bgl = new C0BGL(i, String.valueOf(((C1366480lYR) obj).LIZIZ));
            Map<Integer, C0BGL> map = c0bgk.LIZ;
            int i3 = c0bgk.LIZIZ;
            c0bgk.LIZIZ = i3 + 1;
            map.put(Integer.valueOf(i3), c0bgl);
            i = i2;
        }
        alertDialogHelper.setItems((CharSequence[]) ((ArrayList) c0bgk.LIZ()).toArray(new String[0]), new ACListenerS242S0200000_6(list, c0bgk, 29));
        final AlertDialog alertDialogShow = alertDialogHelper.show();
        if (C1754270vdu.LJI().LIZ()) {
            BreakPointConfig breakPointConfig = new BreakPointConfig(activity);
            DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
            OnBreakPointChangeListener onBreakPointChangeListener = new OnBreakPointChangeListener() { // from class: X.0yZ2
                @Override // com.bytedance.dux.window.interfaces.OnBreakPointChangeListener
                public final void onChange(BreakPointUpdate breakPointUpdate) {
                    Intrinsics.checkNotNullParameter(breakPointUpdate, "breakPointUpdate");
                    alertDialogShow.dismiss();
                }
            };
            duxWindowAdaptManager.getClass();
            DuxWindowAdaptManager.LIZ(breakPointConfig, onBreakPointChangeListener);
        }
        ListView listView = alertDialogShow.getListView();
        TimonTransmit.android_view_View_post(listView, new ARunnableS341S0100000_2(listView, 1));
        IMLog.i("real long press show dialog");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0137  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJI(final android.app.Activity r18) {
        /*
            Method dump skipped, instructions count: 412
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1866560yZ1.LJI(android.app.Activity):void");
    }

    public static void LIZIZ(Context context, final DuxPopover duxPopover) {
        Activity activityLIZ;
        ViewGroup viewGroup;
        if (!LIZLLL && (activityLIZ = C0WV8.LIZ(context)) != null && (viewGroup = (ViewGroup) activityLIZ.findViewById(R.id.content)) != null) {
            View view = new View(context);
            view.setTag("popover_view_mask");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(duxPopover, 3135));
            view.setOnKeyListener(new View.OnKeyListener() { // from class: X.0Wnj
                @Override // android.view.View.OnKeyListener
                public final boolean onKey(View view2, int i, KeyEvent keyEvent) {
                    if (i != 4) {
                        return false;
                    }
                    if (keyEvent != null && keyEvent.getAction() == 1) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(duxPopover);
                    }
                    return true;
                }
            });
            if (viewGroup.indexOfChild(view) == -1) {
                viewGroup.addView(view, new ViewGroup.LayoutParams(-1, -1));
            }
            LIZLLL = true;
        }
    }

    public static void LJ(int i, int i2, View anchorView) {
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        LIZLLL();
        LIZIZ = new WeakReference<>(anchorView);
        LIZJ = new Point(i, i2);
    }

    public static void LIZ(int i, CharSequence charSequence, boolean z, Function0 function0) {
        ((ArrayList) LJ).add(new C1366480lYR(i, charSequence, z, function0, LJI));
    }
}
