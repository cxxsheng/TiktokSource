package X;

import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStatisStruct;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.094X, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C094X extends RecyclerView.Adapter<C094V> {
    public final List<C094W> a;
    public Function4<? super Long, ? super Long, ? super Integer, ? super Integer, Unit> b;
    public int c;
    public Aweme d;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.size();
    }

    public C094X(List<C094W> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.a = data;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = View.inflate(parent.getContext(), R.layout.__res_0x7f0d0a20, null);
        Intrinsics.checkNotNull(viewInflate);
        C094V c094v = new C094V(viewInflate);
        c094v.a = this.d;
        c094v.b = this.b;
        return c094v;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, final int i) {
        boolean z;
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        final C094V holder = (C094V) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        final C094W item = this.a.get(i);
        int i2 = this.c;
        holder.getClass();
        Intrinsics.checkNotNullParameter(item, "item");
        if (holder.itemView.getContext() != null) {
            final RelativeLayout relativeLayout = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.euq);
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.eur);
            if (i2 == i) {
                z = true;
            } else {
                z = false;
            }
            relativeLayout.setSelected(z);
            StateListDrawable stateListDrawable = new StateListDrawable();
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setShape(0);
            float f = 4;
            float fApplyDimension = TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
            gradientDrawable.setCornerRadii(new float[]{fApplyDimension, fApplyDimension, fApplyDimension, fApplyDimension, fApplyDimension, fApplyDimension, fApplyDimension, fApplyDimension});
            gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#0FFFFFFF"));
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setShape(0);
            float fApplyDimension2 = TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
            gradientDrawable2.setCornerRadii(new float[]{fApplyDimension2, fApplyDimension2, fApplyDimension2, fApplyDimension2, fApplyDimension2, fApplyDimension2, fApplyDimension2, fApplyDimension2});
            gradientDrawable2.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#26FFFFFF"));
            stateListDrawable.addState(new int[]{android.R.attr.state_selected}, gradientDrawable2);
            stateListDrawable.addState(new int[0], gradientDrawable);
            final long j = item.LIZIZ;
            final long j2 = item.LIZJ;
            long j3 = j2 - 1;
            if (j != j3) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(j);
                sb.append('-');
                sb.append(j3);
                textView.setText(StringBuilderCache.release(sb));
            } else {
                textView.setText(String.valueOf(j));
            }
            if (relativeLayout.isSelected()) {
                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#C0FFFFFF");
            } else {
                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#57FFFFFF");
            }
            textView.setTextColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
            C094Z.LIZLLL(textView, 12.0f, 1.15f, 1.3f);
            C094Z.LIZIZ(textView, null, 34, 1.15f, 1.3f);
            relativeLayout.setBackground(stateListDrawable);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(relativeLayout, new View.OnClickListener() { // from class: X.094U
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, C094U.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(C094U c094u, View view) {
                    long j4;
                    String aid;
                    String uid;
                    String mixId;
                    User author;
                    MixStruct mixInfo;
                    MixStatisStruct mixStatisStruct;
                    c094u.getClass();
                    String simpleName = null;
                    if (!NoDoubleClickUtils.isDoubleClick(view)) {
                        Function4<? super Long, ? super Long, ? super Integer, ? super Integer, Unit> function4 = holder.b;
                        if (function4 != null) {
                            function4.invoke(Long.valueOf(j), Long.valueOf(j2), Integer.valueOf(item.LIZLLL), Integer.valueOf(i));
                        }
                        relativeLayout.setSelected(true);
                        C094V c094v = holder;
                        C094W c094w = item;
                        int i3 = i;
                        Aweme aweme = c094v.a;
                        if (aweme != null && (mixInfo = aweme.getMixInfo()) != null && (mixStatisStruct = mixInfo.statis) != null) {
                            j4 = mixStatisStruct.updatedToEpisode;
                        } else {
                            j4 = 0;
                        }
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        Pair[] pairArr = new Pair[8];
                        pairArr[0] = TuplesKt.to("enter_from", "compilation_play");
                        Aweme aweme2 = c094v.a;
                        if (aweme2 != null) {
                            aid = aweme2.getAid();
                        } else {
                            aid = null;
                        }
                        pairArr[1] = TuplesKt.to("group_id", aid);
                        Aweme aweme3 = c094v.a;
                        if (aweme3 != null && (author = aweme3.getAuthor()) != null) {
                            uid = author.getUid();
                        } else {
                            uid = null;
                        }
                        pairArr[2] = TuplesKt.to("author_id", uid);
                        Aweme aweme4 = c094v.a;
                        if (aweme4 != null) {
                            mixId = aweme4.getMixId();
                        } else {
                            mixId = null;
                        }
                        pairArr[3] = TuplesKt.to("compilation_id", mixId);
                        pairArr[4] = TuplesKt.to("compilation_total_order", String.valueOf(j4));
                        pairArr[5] = TuplesKt.to("section_type", String.valueOf(c094w.LIZLLL));
                        pairArr[6] = TuplesKt.to("section_total_order", String.valueOf(c094w.LJ));
                        pairArr[7] = TuplesKt.to("section_order", String.valueOf(i3 + 1));
                        eventMapBuilderNewBuilder.appendParam(MapsKt__MapsKt.hashMapOf(pairArr));
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("compilation_section_icon_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.mix.videodetail.segment.CompilationSegmentViewHolder", "com.ss.android.ugc.aweme.mix.videodetail.segment.CompilationSegmentViewHolder", "mobClickEvent", "(Lcom/ss/android/ugc/aweme/mix/model/CompilationSegmentItem;I)V", "0");
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(System.currentTimeMillis());
                            sb2.append(",2,");
                            sb2.append(c094u.toString());
                            sb2.append(',');
                            if (view != null) {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb2.append(simpleName);
                            sb2.append(',');
                            sb2.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb2.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mix1.vid20.segment.CompilationSegmentViewHolder$onBind$1", "com_ss_android_ugc_aweme_mix_videodetail_segment_CompilationSegmentViewHolder$onBind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
    }
}
