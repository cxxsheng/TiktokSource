package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cWK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public class C1019210cWK extends RecyclerView.Adapter<C1019230cWM> {
    public final RecyclerView a;
    public final List<AbstractC1019250cWO> b;
    public Function2<? super Integer, ? super AbstractC1019250cWO, Unit> c;
    public int d;
    public final LinkedHashSet<Integer> e;
    public final int f;
    public final int g;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.b.size();
    }

    public C1019230cWM LLLLJI(ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d3fc5, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C1019230cWM(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return LLLLJI(viewGroup);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1019210cWK(RecyclerView recyclerView, List<? extends AbstractC1019250cWO> data) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(data, "data");
        this.a = recyclerView;
        this.b = data;
        this.e = new LinkedHashSet<>();
        this.f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823");
        this.g = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#99161823");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: LLLLIL, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(final C1019230cWM holder, final int i) {
        CharSequence charSequenceLIZ;
        Intrinsics.checkNotNullParameter(holder, "holder");
        final AbstractC1019250cWO selection = this.b.get(i);
        holder.getClass();
        Intrinsics.checkNotNullParameter(selection, "selection");
        holder.a = selection;
        holder.h2(holder.b.e.contains(Integer.valueOf(holder.getAdapterPosition())));
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.xls);
        AbstractC1019250cWO abstractC1019250cWO = holder.a;
        if (abstractC1019250cWO != null) {
            charSequenceLIZ = abstractC1019250cWO.LIZ();
        } else {
            charSequenceLIZ = null;
        }
        textView.setText(charSequenceLIZ);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new View.OnClickListener() { // from class: X.0cWJ
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC1019200cWJ.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(ViewOnClickListenerC1019200cWJ viewOnClickListenerC1019200cWJ, View view) {
                C1019230cWM c1019230cWM;
                C1019210cWK c1019210cWK = viewOnClickListenerC1019200cWJ.a;
                int i2 = c1019210cWK.d;
                String simpleName = null;
                if (i2 != i) {
                    c1019210cWK.e.remove(Integer.valueOf(i2));
                    C1019210cWK c1019210cWK2 = viewOnClickListenerC1019200cWJ.a;
                    RecyclerView.ViewHolder viewHolderFindViewHolderForLayoutPosition = c1019210cWK2.a.findViewHolderForLayoutPosition(c1019210cWK2.d);
                    if (viewHolderFindViewHolderForLayoutPosition instanceof C1019230cWM) {
                        c1019230cWM = (C1019230cWM) viewHolderFindViewHolderForLayoutPosition;
                    } else {
                        c1019230cWM = null;
                    }
                    if (c1019230cWM != null) {
                        c1019230cWM.h2(false);
                    } else {
                        C1019210cWK c1019210cWK3 = viewOnClickListenerC1019200cWJ.a;
                        int i3 = c1019210cWK3.d;
                        c1019210cWK3.notifyItemChanged(i3, c1019210cWK3.b.get(i3));
                    }
                    C1019210cWK c1019210cWK4 = viewOnClickListenerC1019200cWJ.a;
                    int i4 = i;
                    if (i4 >= 0 && i4 < c1019210cWK4.b.size()) {
                        c1019210cWK4.b.get(i4).LIZJ();
                    } else {
                        c1019210cWK4.getClass();
                    }
                    holder.h2(true);
                    viewOnClickListenerC1019200cWJ.a.d = holder.getAdapterPosition();
                    C1019210cWK c1019210cWK5 = viewOnClickListenerC1019200cWJ.a;
                    c1019210cWK5.e.add(Integer.valueOf(c1019210cWK5.d));
                    Function2<? super Integer, ? super AbstractC1019250cWO, Unit> function2 = viewOnClickListenerC1019200cWJ.a.c;
                    if (function2 != null) {
                        function2.invoke(Integer.valueOf(holder.getAdapterPosition()), selection);
                    }
                    C1019210cWK c1019210cWK6 = viewOnClickListenerC1019200cWJ.a;
                    int i5 = i;
                    if (i5 >= 0 && i5 < c1019210cWK6.b.size()) {
                        c1019210cWK6.b.get(i5).LIZIZ();
                    } else {
                        c1019210cWK6.getClass();
                    }
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC1019200cWJ.toString());
                        sb.append(',');
                        if (view != null) {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.int.api.inp.vie4.SelectionListAdapter$onBindViewHolder$1", "com_bytedance_android_livesdk_interactivity_api_input_viewpager_SelectionListAdapter$onBindViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i, List payloads) {
        C1019230cWM holder = (C1019230cWM) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (payloads.isEmpty()) {
            onBindViewHolder(holder, i);
        } else {
            holder.h2(this.e.contains(Integer.valueOf(i)));
        }
    }
}
