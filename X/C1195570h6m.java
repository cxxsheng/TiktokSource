package X;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.search.vision.result.content.card.PicSearchEntityShow;
import com.ss.android.ugc.aweme.search.visualsearch.adapter.BaseSelectorViewHolder;
import com.ss.android.ugc.aweme.search.visualsearch.model.VisualSearchParams;
import com.ss.android.ugc.aweme.search.visualsearch.vm.VisualSearchResultViewModel;
import com.ss.android.ugc.aweme.search.visualsearch.vm.VisualSearchViewModel;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0h6m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1195570h6m extends RecyclerView.Adapter<BaseSelectorViewHolder> {
    public C969920bEp a;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.LIZ.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return this.a.LIZIZ;
    }

    public C1195570h6m(C969920bEp items) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.a = items;
    }

    public final void LLLLJI(C969920bEp value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (!Intrinsics.areEqual(value, this.a)) {
            this.a = value;
            notifyDataSetChanged();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i == 1) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d30ce, parent, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            return new C837880Wn9(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d44e0, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
        return new BaseSelectorViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2) { // from class: X.0Wch
            public final Lazy e;
            public final Lazy f;
            public final Lazy g;

            @Override // com.ss.android.ugc.aweme.search.visualsearch.adapter.BaseSelectorViewHolder
            public final String k2() {
                return "question";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "vision_question");
                Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "view");
                this.e = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(833));
                this.f = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(834));
                this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 676));
            }

            @Override // com.ss.android.ugc.aweme.search.visualsearch.adapter.BaseSelectorViewHolder
            public final void i2(int i2, Integer num) {
                GradientDrawable gradientDrawable;
                GradientDrawable gradientDrawable2;
                Drawable background = null;
                if (num != null && i2 == num.intValue()) {
                    View view = (View) this.g.getValue();
                    if (view != null) {
                        background = view.getBackground();
                    }
                    if ((background instanceof GradientDrawable) && (gradientDrawable2 = (GradientDrawable) background) != null) {
                        gradientDrawable2.setColor(((Number) this.e.getValue()).intValue());
                        return;
                    }
                    return;
                }
                View view2 = (View) this.g.getValue();
                if (view2 != null) {
                    background = view2.getBackground();
                }
                if (!(background instanceof GradientDrawable) || (gradientDrawable = (GradientDrawable) background) == null) {
                    return;
                }
                gradientDrawable.setColor(((Number) this.f.getValue()).intValue());
            }

            @Override // com.ss.android.ugc.aweme.search.visualsearch.adapter.BaseSelectorViewHolder
            public final void h2(C837910WnC data, int i2, Integer num) {
                GradientDrawable gradientDrawable;
                GradientDrawable gradientDrawable2;
                Intrinsics.checkNotNullParameter(data, "data");
                Drawable background = null;
                if (num != null && i2 == num.intValue()) {
                    View view = (View) this.g.getValue();
                    if (view != null) {
                        background = view.getBackground();
                    }
                    if ((background instanceof GradientDrawable) && (gradientDrawable2 = (GradientDrawable) background) != null) {
                        gradientDrawable2.setColor(((Number) this.e.getValue()).intValue());
                    }
                } else {
                    View view2 = (View) this.g.getValue();
                    if (view2 != null) {
                        background = view2.getBackground();
                    }
                    if ((background instanceof GradientDrawable) && (gradientDrawable = (GradientDrawable) background) != null) {
                        gradientDrawable.setColor(((Number) this.f.getValue()).intValue());
                    }
                }
                TextView textView = (TextView) this.g.getValue();
                if (textView != null) {
                    textView.setText(String.valueOf(i2 + 1));
                }
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: LLLLIL, reason: merged with bridge method [inline-methods] */
    public final void onBindViewHolder(final BaseSelectorViewHolder holder, final int i) {
        final boolean z;
        String str;
        String strLIZLLL;
        MutableLiveData mutableLiveDataDl1;
        String authorId;
        String groupId;
        String str2;
        String str3;
        String enterFrom;
        String enterFromSecond;
        String scanType;
        NextLiveData<VisualSearchParams> nextLiveDataAl1;
        VisualSearchParams value;
        NextLiveData<VisualSearchParams> nextLiveDataAl12;
        VisualSearchParams value2;
        NextLiveData<VisualSearchParams> nextLiveDataAl13;
        VisualSearchParams value3;
        NextLiveData<VisualSearchParams> nextLiveDataAl14;
        VisualSearchParams value4;
        HashMap<String, String> logMap;
        NextLiveData<VisualSearchParams> nextLiveDataAl15;
        VisualSearchParams value5;
        HashMap<String, String> logMap2;
        NextLiveData<VisualSearchParams> nextLiveDataAl16;
        VisualSearchParams value6;
        NextLiveData<VisualSearchParams> nextLiveDataAl17;
        VisualSearchParams value7;
        Integer numLl1;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (i < this.a.LIZ.size()) {
            final C837910WnC data = this.a.LIZ.get(i);
            holder.getClass();
            Intrinsics.checkNotNullParameter(data, "data");
            VisualSearchResultViewModel visualSearchResultViewModelM2 = holder.m2();
            if (visualSearchResultViewModelM2 != null && (numLl1 = visualSearchResultViewModelM2.ll1(holder.a)) != null && numLl1.intValue() == i) {
                z = true;
                str = ProfileManager.VERSION;
            } else {
                z = false;
                str = "0";
            }
            RectF rectF = data.LIZ;
            if (rectF != null) {
                strLIZLLL = C1195720h71.LIZJ(rectF);
            } else {
                C1194990h5q c1194990h5q = data.LIZIZ;
                if (c1194990h5q != null) {
                    strLIZLLL = C1195720h71.LIZLLL(c1194990h5q.LIZ());
                } else {
                    strLIZLLL = "";
                }
            }
            Object obj = ((LinkedHashMap) holder.d).get(strLIZLLL);
            Boolean bool = Boolean.TRUE;
            Integer num = null;
            if (!Intrinsics.areEqual(obj, bool)) {
                holder.d.put(strLIZLLL, bool);
                PicSearchEntityShow picSearchEntityShow = new PicSearchEntityShow();
                VisualSearchViewModel visualSearchViewModelO2 = holder.o2();
                if (visualSearchViewModelO2 != null && (nextLiveDataAl17 = visualSearchViewModelO2.al1()) != null && (value7 = nextLiveDataAl17.getValue()) != null) {
                    authorId = value7.getAuthorId();
                } else {
                    authorId = null;
                }
                picSearchEntityShow.LJJIFFI(authorId);
                VisualSearchViewModel visualSearchViewModelO22 = holder.o2();
                if (visualSearchViewModelO22 != null && (nextLiveDataAl16 = visualSearchViewModelO22.al1()) != null && (value6 = nextLiveDataAl16.getValue()) != null) {
                    groupId = value6.getGroupId();
                } else {
                    groupId = null;
                }
                picSearchEntityShow.LJJIJIL(groupId);
                VisualSearchViewModel visualSearchViewModelO23 = holder.o2();
                if (visualSearchViewModelO23 != null && (nextLiveDataAl15 = visualSearchViewModelO23.al1()) != null && (value5 = nextLiveDataAl15.getValue()) != null && (logMap2 = value5.getLogMap()) != null) {
                    str2 = logMap2.get("room_id");
                } else {
                    str2 = null;
                }
                picSearchEntityShow.LJJI("room_id", str2);
                Intrinsics.checkNotNull(picSearchEntityShow, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseMobEvent");
                VisualSearchViewModel visualSearchViewModelO24 = holder.o2();
                if (visualSearchViewModelO24 != null && (nextLiveDataAl14 = visualSearchViewModelO24.al1()) != null && (value4 = nextLiveDataAl14.getValue()) != null && (logMap = value4.getLogMap()) != null) {
                    str3 = logMap.get("anchor_id");
                } else {
                    str3 = null;
                }
                picSearchEntityShow.LJJI("anchor_id", str3);
                Intrinsics.checkNotNull(picSearchEntityShow, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseMobEvent");
                VisualSearchViewModel visualSearchViewModelO25 = holder.o2();
                if (visualSearchViewModelO25 != null && (nextLiveDataAl13 = visualSearchViewModelO25.al1()) != null && (value3 = nextLiveDataAl13.getValue()) != null) {
                    enterFrom = value3.getEnterFrom();
                } else {
                    enterFrom = null;
                }
                picSearchEntityShow.LJJIJIIJI(enterFrom);
                VisualSearchViewModel visualSearchViewModelO26 = holder.o2();
                if (visualSearchViewModelO26 != null && (nextLiveDataAl12 = visualSearchViewModelO26.al1()) != null && (value2 = nextLiveDataAl12.getValue()) != null) {
                    enterFromSecond = value2.getEnterFromSecond();
                } else {
                    enterFromSecond = null;
                }
                picSearchEntityShow.LJJI("enter_from_second", enterFromSecond);
                Intrinsics.checkNotNull(picSearchEntityShow, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.vision.result.content.card.PicSearchBaseMobEvent");
                VisualSearchViewModel visualSearchViewModelO27 = holder.o2();
                if (visualSearchViewModelO27 != null && (nextLiveDataAl1 = visualSearchViewModelO27.al1()) != null && (value = nextLiveDataAl1.getValue()) != null) {
                    scanType = value.getScanType();
                } else {
                    scanType = null;
                }
                picSearchEntityShow.LJJI("tab_name", scanType);
                Intrinsics.checkNotNull(picSearchEntityShow, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.vision.result.content.card.PicSearchBaseMobEvent");
                picSearchEntityShow.LJJI("entity_coord", strLIZLLL);
                Intrinsics.checkNotNull(picSearchEntityShow, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.vision.result.content.card.PicSearchBaseMobEvent");
                picSearchEntityShow.LJJI("is_user_add", str);
                Intrinsics.checkNotNull(picSearchEntityShow, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.vision.result.content.card.PicSearchBaseMobEvent");
                picSearchEntityShow.LJJI("search_page", holder.k2());
                Intrinsics.checkNotNull(picSearchEntityShow, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.vision.result.content.card.PicSearchBaseMobEvent");
                picSearchEntityShow.LJJI("words_position", String.valueOf(i));
                Intrinsics.checkNotNull(picSearchEntityShow, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.vision.result.content.card.PicSearchBaseMobEvent");
                picSearchEntityShow.LJJI("raw_pic", holder.l2(data));
                Intrinsics.checkNotNull(picSearchEntityShow, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.vision.result.content.card.PicSearchBaseMobEvent");
                picSearchEntityShow.LJJI("words_source", "photo_search");
                Intrinsics.checkNotNull(picSearchEntityShow, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.vision.result.content.card.PicSearchBaseMobEvent");
                picSearchEntityShow.post();
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new View.OnClickListener() { // from class: X.0h6o
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, ViewOnClickListenerC1195590h6o.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(ViewOnClickListenerC1195590h6o viewOnClickListenerC1195590h6o, View view) {
                    String str4;
                    String strLIZLLL2;
                    String simpleName;
                    VisualSearchViewModel visualSearchViewModelO28 = holder.o2();
                    String strL2 = holder.l2(data);
                    int i2 = i;
                    if (z) {
                        str4 = ProfileManager.VERSION;
                    } else {
                        str4 = "0";
                    }
                    BaseSelectorViewHolder baseSelectorViewHolder = holder;
                    C837910WnC c837910WnC = data;
                    baseSelectorViewHolder.getClass();
                    RectF rectF2 = c837910WnC.LIZ;
                    if (rectF2 != null) {
                        strLIZLLL2 = C1195720h71.LIZJ(rectF2);
                    } else {
                        C1194990h5q c1194990h5q2 = c837910WnC.LIZIZ;
                        if (c1194990h5q2 != null) {
                            strLIZLLL2 = C1195720h71.LIZLLL(c1194990h5q2.LIZ());
                        } else {
                            strLIZLLL2 = "";
                        }
                    }
                    C1195430h6Y.LIZ(visualSearchViewModelO28, strL2, i2, str4, strLIZLLL2, "click_pic");
                    VisualSearchResultViewModel visualSearchResultViewModelM22 = holder.m2();
                    if (visualSearchResultViewModelM22 != null) {
                        visualSearchResultViewModelM22.j = "switch_entity";
                    }
                    VisualSearchResultViewModel visualSearchResultViewModelM23 = holder.m2();
                    if (visualSearchResultViewModelM23 != null) {
                        visualSearchResultViewModelM23.ql1(Integer.valueOf(i), holder.a);
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC1195590h6o.toString());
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis1.ada.BaseSelectorViewHolder$bind$1", "com_ss_android_ugc_aweme_search_visualsearch_adapter_BaseSelectorViewHolder$bind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            VisualSearchResultViewModel visualSearchResultViewModelM22 = holder.m2();
            if (visualSearchResultViewModelM22 != null && (mutableLiveDataDl1 = visualSearchResultViewModelM22.dl1(holder.a)) != null) {
                num = (Integer) mutableLiveDataDl1.getValue();
            }
            holder.h2(data, i, num);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i, List payloads) {
        Integer num;
        MutableLiveData mutableLiveDataDl1;
        BaseSelectorViewHolder holder = (BaseSelectorViewHolder) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (payloads.isEmpty()) {
            onBindViewHolder(holder, i);
            return;
        }
        if (!Intrinsics.areEqual(payloads.get(0).toString(), "changeSelectStatus")) {
            return;
        }
        VisualSearchResultViewModel visualSearchResultViewModelM2 = holder.m2();
        if (visualSearchResultViewModelM2 != null && (mutableLiveDataDl1 = visualSearchResultViewModelM2.dl1(holder.a)) != null) {
            num = (Integer) mutableLiveDataDl1.getValue();
        } else {
            num = null;
        }
        holder.i2(i, num);
    }
}
