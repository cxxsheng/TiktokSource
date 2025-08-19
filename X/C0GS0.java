package X;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GS0, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GS0 extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final InterfaceC1750106mW a;
    public final List<C419240GPf> b;
    public int c;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.b).size();
    }

    public C0GS0(C0GS2 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a = listener;
        this.b = new ArrayList();
        this.c = -1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1e37, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        LLLLIL(context, C427150GiE.LIZ(76.0d), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C0GS1(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, final int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        C419240GPf currentItem = (C419240GPf) ((ArrayList) this.b).get(i);
        C0GS1 c0gs1 = (C0GS1) holder;
        c0gs1.getClass();
        Intrinsics.checkNotNullParameter(currentItem, "currentItem");
        C0GS0 c0gs0 = c0gs1.d;
        FrameLayout frameLayout = c0gs1.a;
        Context context = c0gs1.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        c0gs0.LLLLIL(context, C427150GiE.LIZ(76.0d), frameLayout);
        C0GS0 c0gs02 = c0gs1.d;
        View view = c0gs1.b;
        Context context2 = c0gs1.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        c0gs02.LLLLIL(context2, C427150GiE.LIZ(104.0d), view);
        final int i2 = currentItem.LIZ.a;
        DuxTextView duxTextView = c0gs1.c;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(i2);
        sb.append(" 人");
        duxTextView.setText(StringBuilderCache.release(sb));
        FrameLayout frameLayout2 = c0gs1.a;
        final C0GS0 c0gs03 = c0gs1.d;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout2, new View.OnClickListener() { // from class: X.06mV
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view2);
                } else {
                    OperateMonitor.onClick(view2, ViewOnClickListenerC1750006mV.class.getName());
                    LIZ(this, view2);
                }
            }

            public static void LIZ(ViewOnClickListenerC1750006mV viewOnClickListenerC1750006mV, View view2) {
                String simpleName;
                C0GS0 c0gs04 = viewOnClickListenerC1750006mV.a;
                int i3 = c0gs04.c;
                int i4 = i;
                if (i3 != i4) {
                    c0gs04.c = i4;
                    c0gs04.notifyDataSetChanged();
                    viewOnClickListenerC1750006mV.a.a.onClick(i2);
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(System.currentTimeMillis());
                        sb2.append(",2,");
                        sb2.append(viewOnClickListenerC1750006mV.toString());
                        sb2.append(',');
                        if (view2 == null) {
                            simpleName = null;
                        } else {
                            simpleName = view2.getClass().getSimpleName();
                        }
                        sb2.append(simpleName);
                        sb2.append(',');
                        sb2.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb2.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ser1.aic.lor.due.MultiLoraDuetPanelAdapter$LoraDuetPersonViewHolder$bind$1", "com_ss_android_ugc_aweme_servicimpl_aicreation_lora_duet_MultiLoraDuetPanelAdapter$LoraDuetPersonViewHolder$bind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        C0GS0 c0gs04 = c0gs1.d;
        int i3 = c0gs04.c;
        if (i3 == -1 && i == 0) {
            c0gs04.a.onClick(i2);
            c0gs1.a.setBackgroundResource(R.drawable.__res_0x7f08492c);
        } else if (i == i3) {
            c0gs04.a.onClick(i2);
            c0gs1.a.setBackgroundResource(R.drawable.__res_0x7f08492c);
        } else {
            c0gs1.a.setBackgroundResource(R.drawable.__res_0x7f084931);
        }
    }

    public final void LLLLIL(Context context, int i, View view) {
        Object systemService = context.getSystemService("window");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) systemService).getDefaultDisplay().getMetrics(displayMetrics);
        int i2 = (displayMetrics.widthPixels - i) / 5;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = i2;
            layoutParams.height = i2;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        }
    }
}
