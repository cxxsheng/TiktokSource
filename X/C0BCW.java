package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.discover.model.SearchHistory;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BCW, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BCW extends RecyclerView.Adapter<C0BCV> {
    public C0BCT a;
    public int b;
    public int c;
    public final List<SearchHistory> d = new ArrayList();
    public final List<SearchHistory> e = new ArrayList();

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.d).size();
    }

    public final void LLLLIL(List<? extends SearchHistory> list) {
        ((ArrayList) this.d).clear();
        int i = this.c;
        if (i != 0) {
            if (i != 1) {
                if (list != null) {
                    ((ArrayList) this.d).addAll(list);
                }
            } else if (list != null) {
                ((ArrayList) this.d).addAll(list);
            }
        } else if (list != null) {
            ArrayList arrayList = (ArrayList) list;
            int size = arrayList.size();
            int i2 = C0BCY.h;
            if (size > i2) {
                ((ArrayList) this.d).addAll(arrayList.subList(0, i2));
            } else {
                ((ArrayList) this.d).addAll(list);
            }
        }
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        int i2 = C0BCV.e;
        C0BCT c0bct = this.a;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d307e, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C0BCV(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, parent, c0bct);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, final int i) {
        final boolean z;
        final C0BCV holder = (C0BCV) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        final SearchHistory item = (SearchHistory) ((ArrayList) this.d).get(i);
        int i2 = 0;
        if (this.c == 2) {
            z = true;
        } else {
            z = false;
        }
        holder.getClass();
        Intrinsics.checkNotNullParameter(item, "item");
        ViewGroup viewGroup = holder.a;
        Intrinsics.checkNotNull(viewGroup, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
        RecyclerView.LayoutManager layoutManager = ((RecyclerView) viewGroup).getLayoutManager();
        Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager");
        int spanIndex = ((GridLayoutManager) layoutManager).getSpanSizeLookup().getSpanIndex(holder.getAdapterPosition(), 2);
        ViewGroup.LayoutParams layoutParams = holder.itemView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        int iDp2px = UnitUtils.dp2px(16.0d);
        if (spanIndex % 2 == 0) {
            marginLayoutParams.leftMargin = 0;
            marginLayoutParams.rightMargin = iDp2px;
        } else {
            marginLayoutParams.leftMargin = iDp2px;
            marginLayoutParams.rightMargin = 0;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(holder.itemView, marginLayoutParams);
        ImageView imageView = holder.d;
        if (!z) {
            i2 = 8;
        }
        imageView.setVisibility(i2);
        holder.c.setText(item.LIZLLL());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new View.OnClickListener() { // from class: X.0BCS
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, C0BCS.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(C0BCS c0bcs, View view) {
                String simpleName;
                if (z) {
                    C0BCT c0bct = holder.b;
                    if (c0bct != null) {
                        c0bct.ZR(item, i);
                    }
                } else {
                    C0BCT c0bct2 = holder.b;
                    if (c0bct2 != null) {
                        c0bct2.Lg(item, i);
                    }
                }
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(c0bcs.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ada.vie.SearchHistoryTwoColumnViewHolder$SearchHistoryViewHolder$bind$1", "com_ss_android_ugc_aweme_discover_adapter_viewholder_SearchHistoryTwoColumnViewHolder$SearchHistoryViewHolder$bind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }
}
