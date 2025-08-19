package X;

import android.graphics.Typeface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.model.ExpressionSection;
import com.bytedance.android.livesdk.widget.ui.subscribe.SubscribeExpressionSection;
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

/* renamed from: X.0rDS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1584110rDS extends RecyclerView.Adapter<C1584130rDU> {
    public final RecyclerView a;
    public final List<ExpressionSection> b;
    public final boolean c;
    public Function2<? super Integer, ? super ExpressionSection, Unit> d;
    public int e;
    public final LinkedHashSet<Integer> f;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.b.size();
    }

    public final void LLLLJI(int i) {
        int i2 = this.e;
        if (i2 == i) {
            return;
        }
        this.f.remove(Integer.valueOf(i2));
        C1584130rDU c1584130rDU = (C1584130rDU) this.a.findViewHolderForLayoutPosition(this.e);
        if (c1584130rDU != null) {
            c1584130rDU.i2(false);
        } else {
            int i3 = this.e;
            notifyItemChanged(i3, this.b.get(i3));
        }
        int i4 = this.e;
        if (i4 >= 0 && i4 < this.b.size()) {
            this.b.get(i4).getClass();
        }
        this.f.add(Integer.valueOf(i));
        notifyItemChanged(i, this.b.get(i));
        this.e = i;
        Function2<? super Integer, ? super ExpressionSection, Unit> function2 = this.d;
        if (function2 != null) {
            function2.invoke(Integer.valueOf(i), this.b.get(this.e));
        }
        int i5 = this.e;
        ExpressionSection.EnterType enterType = ExpressionSection.EnterType.DRAW;
        if (i5 >= 0 && i5 < this.b.size()) {
            this.b.get(i5).LJ(enterType);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: LLLLIL, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(final C1584130rDU holder, final int i) {
        String string;
        Intrinsics.checkNotNullParameter(holder, "holder");
        final ExpressionSection expressionSection = this.b.get(i);
        holder.h2(expressionSection);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new View.OnClickListener() { // from class: X.0rDR
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC1584100rDR.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(ViewOnClickListenerC1584100rDR viewOnClickListenerC1584100rDR, View view) {
                String simpleName;
                C1584110rDS c1584110rDS = viewOnClickListenerC1584100rDR.a;
                int i2 = c1584110rDS.e;
                if (i2 != i) {
                    c1584110rDS.f.remove(Integer.valueOf(i2));
                    C1584110rDS c1584110rDS2 = viewOnClickListenerC1584100rDR.a;
                    C1584130rDU c1584130rDU = (C1584130rDU) c1584110rDS2.a.findViewHolderForLayoutPosition(c1584110rDS2.e);
                    if (c1584130rDU != null) {
                        c1584130rDU.i2(false);
                    } else {
                        C1584110rDS c1584110rDS3 = viewOnClickListenerC1584100rDR.a;
                        int i3 = c1584110rDS3.e;
                        c1584110rDS3.notifyItemChanged(i3, c1584110rDS3.b.get(i3));
                    }
                    C1584110rDS c1584110rDS4 = viewOnClickListenerC1584100rDR.a;
                    int i4 = i;
                    if (i4 >= 0 && i4 < c1584110rDS4.b.size()) {
                        c1584110rDS4.b.get(i4).getClass();
                    } else {
                        c1584110rDS4.getClass();
                    }
                    holder.i2(true);
                    viewOnClickListenerC1584100rDR.a.e = holder.getAdapterPosition();
                    C1584110rDS c1584110rDS5 = viewOnClickListenerC1584100rDR.a;
                    c1584110rDS5.f.add(Integer.valueOf(c1584110rDS5.e));
                    Function2<? super Integer, ? super ExpressionSection, Unit> function2 = viewOnClickListenerC1584100rDR.a.d;
                    if (function2 != null) {
                        function2.invoke(Integer.valueOf(holder.getAdapterPosition()), expressionSection);
                    }
                    C1584110rDS c1584110rDS6 = viewOnClickListenerC1584100rDR.a;
                    int i5 = c1584110rDS6.e;
                    ExpressionSection.EnterType enterType = ExpressionSection.EnterType.CLICK;
                    if (i5 >= 0 && i5 < c1584110rDS6.b.size()) {
                        c1584110rDS6.b.get(i5).LJ(enterType);
                    }
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC1584100rDR.toString());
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
                    CatcherTrace.reportThrowable(e, "c.b.a.li.w.boa.ExpressionSectionListAdapter$onBindViewHolder$1", "com_bytedance_android_livesdk_widget_board_ExpressionSectionListAdapter$onBindViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        holder.itemView.setFocusable(true);
        View view = holder.itemView;
        CharSequence charSequenceLIZJ = expressionSection.LIZJ();
        if (charSequenceLIZJ != null) {
            string = charSequenceLIZJ.toString();
        } else {
            string = null;
        }
        LiveAccessibilityHelper.LIZIZ(view, string, true);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (this.c) {
            final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d3b47, parent, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            return new C1584130rDU(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate) { // from class: X.0rDT
                public final /* synthetic */ C1584110rDS c;

                @Override // X.C1584130rDU
                public final void i2(boolean z) {
                    this.itemView.setSelected(z);
                    if (z) {
                        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.xls)).setTextColor(C1621630sBy.LJ(R.color.__res_0x7f061aee));
                        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.xls)).setTypeface(Typeface.DEFAULT_BOLD);
                    } else {
                        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.xls)).setTextColor(C1621630sBy.LJ(R.color.__res_0x7f061aed));
                        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.xls)).setTypeface(Typeface.DEFAULT);
                    }
                }

                @Override // X.C1584130rDU
                public final void h2(ExpressionSection section) {
                    boolean z;
                    String str;
                    String str2;
                    InterfaceC1162204Zt<? extends C1584160rDX> interfaceC1162204ZtSQ0;
                    C1584160rDX value;
                    InterfaceC1162204Zt<? extends C1584160rDX> interfaceC1162204ZtSQ02;
                    C1584160rDX value2;
                    Intrinsics.checkNotNullParameter(section, "section");
                    ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.xls)).setText(section.LIZJ());
                    i2(this.c.f.contains(Integer.valueOf(getAdapterPosition())));
                    if (section.LIZ()) {
                        ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.xlq)).setImageResource(section.LIZIZ());
                        UtilityKotlinExtentionsKt.LJIL(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.xlq));
                    } else {
                        UtilityKotlinExtentionsKt.LJIJI(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.xlq));
                    }
                    InterfaceC1576830r1i interfaceC1576830r1iLJIIJJI = C1635900sYz.LJIIJJI();
                    if (interfaceC1576830r1iLJIIJJI != null && (interfaceC1162204ZtSQ02 = interfaceC1576830r1iLJIIJJI.sQ0()) != null && (value2 = interfaceC1162204ZtSQ02.getValue()) != null && value2.LJII) {
                        z = true;
                    } else {
                        z = false;
                    }
                    InterfaceC1576830r1i interfaceC1576830r1iLJIIJJI2 = C1635900sYz.LJIIJJI();
                    C0AY7 c0ay7 = null;
                    if (interfaceC1576830r1iLJIIJJI2 != null && (interfaceC1162204ZtSQ0 = interfaceC1576830r1iLJIIJJI2.sQ0()) != null && (value = interfaceC1162204ZtSQ0.getValue()) != null) {
                        c0ay7 = value.LJI;
                    }
                    if ((section instanceof SubscribeExpressionSection) && z && c0ay7 != null && (str = c0ay7.g) != null && str.length() != 0) {
                        UtilityKotlinExtentionsKt.LJIJI(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.xlq));
                        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.xls);
                        if (c0ay7 == null || (str2 = c0ay7.g) == null) {
                            str2 = "";
                        }
                        textView.setText(str2);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "itemView");
                    this.c = this;
                }
            };
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d3b46, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
        return new C1584130rDU(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1584110rDS(RecyclerView recyclerView, List<? extends ExpressionSection> data, boolean z) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(data, "data");
        this.a = recyclerView;
        this.b = data;
        this.c = z;
        this.f = new LinkedHashSet<>();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i, List payloads) {
        C1584130rDU holder = (C1584130rDU) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (payloads.isEmpty()) {
            onBindViewHolder(holder, i);
        } else {
            holder.i2(this.f.contains(Integer.valueOf(i)));
        }
    }
}
