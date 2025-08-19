package X;

import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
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
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QT2, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0QT2 extends RecyclerView.Adapter<C0QT1> {
    public final InterfaceC675020QSz a;
    public ArrayList<String> b;
    public int c;
    public boolean d;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        ArrayList<String> arrayList = this.b;
        if (arrayList == null) {
            return 0;
        }
        if (this.d) {
            Intrinsics.checkNotNull(arrayList);
            return arrayList.size();
        }
        Intrinsics.checkNotNull(arrayList);
        int size = arrayList.size();
        if (size <= 12) {
            return size;
        }
        return 12;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d2b74, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C0QT1(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        final String str;
        final boolean z;
        float f;
        float f2;
        int i2;
        final C0QT1 holder = (C0QT1) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        ArrayList<String> arrayList = this.b;
        if (arrayList != null) {
            str = arrayList.get(i);
        } else {
            str = null;
        }
        if (!this.d && i == 11) {
            z = true;
        } else {
            z = false;
        }
        int i3 = this.c;
        int i4 = 8;
        if (z) {
            View view = holder.a;
            if (i3 >= 11) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            view.setVisibility(i2);
            holder.b.setVisibility(8);
            holder.c.setVisibility(0);
        } else {
            holder.c.setVisibility(8);
            holder.b.setVisibility(0);
            View view2 = holder.a;
            if (i == i3) {
                i4 = 0;
            }
            view2.setVisibility(i4);
            if (str != null && str.length() != 0) {
                try {
                    View view3 = holder.b;
                    GradientDrawable gradientDrawable = new GradientDrawable();
                    gradientDrawable.setShape(1);
                    gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str));
                    view3.setBackground(gradientDrawable);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.ui_.v.ada.pro241", "secol", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
        if (!this.d) {
            int adapterPosition = holder.getAdapterPosition();
            f = 16.0f;
            f2 = 2.0f;
            if (adapterPosition != 0) {
                if (adapterPosition != 11) {
                    f = 2.0f;
                } else {
                    f2 = 16.0f;
                    f = 2.0f;
                }
            }
        } else {
            f = 0.0f;
            f2 = 0.0f;
        }
        ViewGroup.LayoutParams layoutParams = holder.itemView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView.LayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.leftMargin = (int) C0R3Y.LIZ(f);
        marginLayoutParams.rightMargin = (int) C0R3Y.LIZ(f2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new View.OnClickListener() { // from class: X.0QSy
            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                ViewEventTracker.onViewClick(view4);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view4);
                } else {
                    OperateMonitor.onClick(view4, ViewOnClickListenerC675010QSy.class.getName());
                    LIZ(this, view4);
                }
            }

            public static void LIZ(ViewOnClickListenerC675010QSy viewOnClickListenerC675010QSy, View view4) {
                String simpleName;
                if (!z) {
                    int adapterPosition2 = holder.getAdapterPosition();
                    if (adapterPosition2 >= 0) {
                        this.a.LIZIZ(adapterPosition2);
                        C0QT2 c0qt2 = this;
                        if (c0qt2.c != adapterPosition2) {
                            c0qt2.c = adapterPosition2;
                            c0qt2.a.LIZJ(adapterPosition2, str);
                            this.notifyDataSetChanged();
                        }
                    }
                } else {
                    this.a.LIZ();
                    this.d = true;
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC675010QSy.toString());
                        sb.append(',');
                        if (view4 == null) {
                            simpleName = null;
                        } else {
                            simpleName = view4.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.ie.ui_.v.ada.ProfileNaviCategoryColorAdapter$onBindViewHolder$1", "com_bytedance_ies_ui_for_d_view_adapter_ProfileNaviCategoryColorAdapter$onBindViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }

    public C0QT2(C2187071Abu clickListener, ArrayList arrayList, int i) {
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        this.a = clickListener;
        this.b = arrayList;
        this.c = i;
    }
}
