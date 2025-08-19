package X;

import Y.ACListenerS16S0200000_2;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.ISearchHistoryManager;
import com.ss.android.ugc.aweme.discover.model.SearchHistory;
import com.ss.android.ugc.aweme.discover.model.SearchHistoryHelper;
import com.ss.android.ugc.aweme.discover.model.SearchHistoryManager;
import com.ss.android.ugc.aweme.discover.model.suggest.Word;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.performance.SearchPerformanceHelper;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;

/* renamed from: X.05WA, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C05WA extends RecyclerView.ViewHolder {
    public static final /* synthetic */ int o = 0;
    public final LinearLayout a;
    public final RecyclerView b;
    public final LinearLayout c;
    public final TextView d;
    public final ImageView e;
    public final ImageView f;
    public final TextView g;
    public final TextView h;
    public final View i;
    public List<? extends SearchHistory> j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f1182m;
    public C0Z1O n;

    public final void i2(FragmentActivity fragmentActivity) {
        if (this.j.isEmpty()) {
            this.a.setVisibility(8);
            return;
        }
        this.a.setVisibility(0);
        h2(fragmentActivity);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.c, new ACListenerS16S0200000_2(this, fragmentActivity, 929));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.f, new ACListenerS16S0200000_2(this, fragmentActivity, 930));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.g, new ACListenerS16S0200000_2(this, fragmentActivity, 931));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.h, new ACListenerS16S0200000_2(this, fragmentActivity, 932));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C05WA(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.history_record_container);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.history_record_list);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.history_record_show_more);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.c = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.history_record_show_more_text);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.d = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.history_record_show_more_icon);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        ImageView imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        this.e = imageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.history_record_title_right_delete);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        ImageView imageView2 = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        this.f = imageView2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.history_record_title_right_complete);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.g = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.history_record_title_right_delete_all);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.h = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.history_record_title_right_separator);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        this.i = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        this.j = CollectionsKt__CollectionsKt.emptyList();
        DrawableCompat.setTint(imageView.getDrawable(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(itemView.getContext(), R.color.TextPrimary));
        DrawableCompat.setTint(imageView2.getDrawable(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(itemView.getContext(), R.color.TextPrimary));
    }

    public final void h2(final FragmentActivity fragmentActivity) {
        int i;
        String str;
        float f;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        final List<? extends SearchHistory> listSubList = this.j;
        int i7 = 8;
        if (listSubList.size() <= 4) {
            View view = this.i;
            if (this.l) {
                i4 = 0;
            } else {
                i4 = 8;
            }
            view.setVisibility(i4);
            this.c.setVisibility(8);
            ImageView imageView = this.f;
            if (this.l) {
                i5 = 8;
            } else {
                i5 = 0;
            }
            imageView.setVisibility(i5);
            TextView textView = this.g;
            if (this.l) {
                i6 = 0;
            } else {
                i6 = 8;
            }
            textView.setVisibility(i6);
            TextView textView2 = this.h;
            if (this.l) {
                i7 = 0;
            }
            textView2.setVisibility(i7);
        } else {
            this.i.setVisibility(0);
            LinearLayout linearLayout = this.c;
            if (this.l) {
                i = 8;
            } else {
                i = 0;
            }
            linearLayout.setVisibility(i);
            TextView textView3 = this.d;
            if (this.k) {
                str = "收起";
            } else {
                str = "展开";
            }
            textView3.setText(str);
            ImageView imageView2 = this.e;
            if (this.k) {
                f = 180.0f;
            } else {
                f = 0.0f;
            }
            imageView2.setRotation(f);
            ImageView imageView3 = this.f;
            if (this.l) {
                i2 = 8;
            } else {
                i2 = 0;
            }
            imageView3.setVisibility(i2);
            TextView textView4 = this.g;
            if (this.l) {
                i3 = 0;
            } else {
                i3 = 8;
            }
            textView4.setVisibility(i3);
            TextView textView5 = this.h;
            if (this.l) {
                i7 = 0;
            }
            textView5.setVisibility(i7);
            if (!this.k) {
                listSubList = this.j.subList(0, 4);
            }
        }
        RecyclerView recyclerView = this.b;
        final boolean z = this.l;
        recyclerView.setAdapter(new RecyclerView.Adapter<C0Z1Q>(fragmentActivity, listSubList, z) { // from class: X.0Z1R
            public final List<SearchHistory> a;
            public final boolean b;
            public final FragmentActivity c;

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final int getItemCount() {
                return this.a.size();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i8) {
                Intrinsics.checkNotNullParameter(parent, "parent");
                int i9 = C0Z1Q.g;
                FragmentActivity context = this.c;
                Intrinsics.checkNotNullParameter(context, "context");
                return new C0Z1Q(context, SearchPerformanceHelper.LIZJ(R.layout.__res_0x7f0d302d, parent));
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i8) {
                int i9;
                final C0Z1Q holder = (C0Z1Q) viewHolder;
                Intrinsics.checkNotNullParameter(holder, "holder");
                final SearchHistory data = this.a.get(i8);
                final boolean z2 = this.b;
                holder.getClass();
                Intrinsics.checkNotNullParameter(data, "data");
                final SearchEnterParam searchEnterParamLJIJJLI = C1168140gOX.LJIJJLI(holder.b);
                if (searchEnterParamLJIJJLI != null) {
                    TextView textView6 = holder.d;
                    String strLIZLLL = data.LIZLLL();
                    if (strLIZLLL == null) {
                        strLIZLLL = "";
                    }
                    textView6.setText(strLIZLLL);
                    ImageView imageView4 = holder.e;
                    if (z2) {
                        i9 = 0;
                    } else {
                        i9 = 8;
                    }
                    imageView4.setVisibility(i9);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.c, new View.OnClickListener() { // from class: X.0Z1S
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            ViewEventTracker.onViewClick(view2);
                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                LIZ(this, view2);
                            } else {
                                OperateMonitor.onClick(view2, C0Z1S.class.getName());
                                LIZ(this, view2);
                            }
                        }

                        public static void LIZ(C0Z1S c0z1s, View view2) {
                            String simpleName;
                            if (z2) {
                                SearchHistoryHelper searchHistoryHelper = SearchHistoryHelper.INSTANCE;
                                SearchEnterParam enterParam = searchEnterParamLJIJJLI;
                                SearchHistory searchHistory = data;
                                searchHistoryHelper.getClass();
                                Intrinsics.checkNotNullParameter(enterParam, "enterParam");
                                ISearchHistoryManager iSearchHistoryManagerLJ = SearchHistoryManager.LJ(enterParam);
                                if (searchHistory == null) {
                                    iSearchHistoryManagerLJ.LJIIIZ();
                                } else {
                                    iSearchHistoryManagerLJ.LIZIZ(searchHistory);
                                }
                                ((C0Z1O) holder.f.getValue()).a.setValue(SearchHistoryHelper.LIZ(searchEnterParamLJIJJLI));
                            } else {
                                EventBus eventBus = EventBus.getDefault();
                                Word word = new Word();
                                word.setWord(data.LIZLLL());
                                eventBus.post(new C1168240gOh(word, "history", "", "", holder.b.hashCode(), null, null, null, null, null, null, null, null, null, 0, null, null, null, 0, 523008));
                            }
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    String strLIZ = v2.LIZ();
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(System.currentTimeMillis());
                                    sb.append(",2,");
                                    sb.append(c0z1s.toString());
                                    sb.append(',');
                                    if (view2 == null) {
                                        simpleName = null;
                                    } else {
                                        simpleName = view2.getClass().getSimpleName();
                                    }
                                    sb.append(simpleName);
                                    sb.append(',');
                                    sb.append(strLIZ);
                                    C0XNL.LIZJ.LIZ(sb.toString());
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.int7.fal.HistoryRecordViewHolder$bind$1", "com_ss_android_ugc_aweme_search_intermediate_fallback_HistoryRecordViewHolder$bind$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    });
                }
            }

            {
                Intrinsics.checkNotNullParameter(listSubList, "data");
                Intrinsics.checkNotNullParameter(fragmentActivity, "context");
                this.a = listSubList;
                this.b = z;
                this.c = fragmentActivity;
            }
        });
        this.b.setLayoutManager(new GridLayoutManager(this.itemView.getContext(), 2));
    }
}
