package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.editSticker.text.view.ColorCircleView;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Wjl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C835780Wjl extends RecyclerView.Adapter<C835790Wjm> {
    public final Function1<Integer, Unit> a;
    public List<Integer> b;
    public Integer c;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<Integer> list = this.b;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C835780Wjl(Function1<? super Integer, Unit> itemClick) {
        Intrinsics.checkNotNullParameter(itemClick, "itemClick");
        this.a = itemClick;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d05b7, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C835790Wjm(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, final int i) {
        Integer num;
        int iFirst;
        C835790Wjm holder = (C835790Wjm) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        List<Integer> list = this.b;
        if (list != null && (num = (Integer) CollectionsKt___CollectionsKt.getOrNull(list, i)) != null) {
            final int iIntValue = num.intValue();
            Integer num2 = this.c;
            if (num2 != null && iIntValue == num2.intValue()) {
                ColorCircleView colorCircleView = holder.a;
                List<Integer> list2 = this.b;
                Intrinsics.checkNotNull(list2);
                int iIntValue2 = list2.get(i).intValue();
                colorCircleView.h = true;
                colorCircleView.i = true;
                colorCircleView.f = iIntValue2;
                colorCircleView.a.setColor(iIntValue2);
                colorCircleView.g = true;
            } else {
                ColorCircleView colorCircleView2 = holder.a;
                List<Integer> list3 = this.b;
                Intrinsics.checkNotNull(list3);
                int iIntValue3 = list3.get(i).intValue();
                colorCircleView2.h = true;
                colorCircleView2.i = true;
                colorCircleView2.f = iIntValue3;
                colorCircleView2.a.setColor(iIntValue3);
                colorCircleView2.g = false;
            }
            View view = holder.itemView;
            Context context = view.getContext();
            int[] iArr = C835800Wjn.LIZIZ;
            Integer orNull = ArraysKt___ArraysKt.getOrNull(iArr, i);
            if (orNull != null) {
                iFirst = orNull.intValue();
            } else {
                iFirst = ArraysKt___ArraysKt.first(iArr);
            }
            view.setContentDescription(context.getString(iFirst));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new View.OnClickListener() { // from class: X.08ka
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ViewEventTracker.onViewClick(view2);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view2);
                    } else {
                        OperateMonitor.onClick(view2, ViewOnClickListenerC2247708ka.class.getName());
                        LIZ(this, view2);
                    }
                }

                public static void LIZ(ViewOnClickListenerC2247708ka viewOnClickListenerC2247708ka, View view2) {
                    String simpleName;
                    viewOnClickListenerC2247708ka.getClass();
                    C1096410eWq c1096410eWq = C1096410eWq.LIZJ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("画颜色点击- ");
                    sb.append(i);
                    c1096410eWq.LIZ(StringBuilderCache.release(sb));
                    this.c = Integer.valueOf(iIntValue);
                    this.a.invoke(Integer.valueOf(iIntValue));
                    this.notifyDataSetChanged();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(System.currentTimeMillis());
                            sb2.append(",2,");
                            sb2.append(viewOnClickListenerC2247708ka.toString());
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.bru.ui.BrushColorListAdapter$onBindViewHolder$1", "com_ss_android_ugc_aweme_tools_infini_brush_ui_BrushColorListAdapter$onBindViewHolder$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
    }
}
