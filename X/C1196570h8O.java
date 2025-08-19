package X;

import Y.ACListenerS16S0200000_2;
import Y.ACListenerS4S0300000_2;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.FormConfig;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.FormItem;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.Option;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.SearchSurveyTask;
import com.ss.android.ugc.aweme.search.utils.FeelGoodEntranceParams;
import com.ss.android.ugc.aweme.search.utils.SearchTools;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0h8O, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1196570h8O {
    public static void LIZ(Fragment lifecycleOwner, FrameLayout frameLayout, FeelGoodEntranceParams params) {
        long jIntValue;
        SearchSurveyTask searchSurveyTask;
        Integer delayDuration;
        FormConfig formConfig;
        List<FormItem> items;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(frameLayout, "frameLayout");
        Intrinsics.checkNotNullParameter(params, "params");
        final C1196560h8N c1196560h8N = (C1196560h8N) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id.w8s);
        if (c1196560h8N == null) {
            Context context = frameLayout.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            c1196560h8N = new C1196560h8N(context);
            c1196560h8N.setId(R.id.w8s);
            SceneContextHookUtil.setViewInvokePoint(c1196560h8N, "com.ss.android.ugc.aweme.discover.widget.SearchFeelGoodBottomBarView$Companion.showFeelGood()");
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2, 80);
            layoutParams.bottomMargin = (int) UIUtils.dip2Px(frameLayout.getContext(), 16.0f);
            frameLayout.addView(c1196560h8N, layoutParams);
        }
        lifecycleOwner.getLifecycle().addObserver(c1196560h8N);
        c1196560h8N.setVisibility(8);
        c1196560h8N.a = params;
        SearchSurveyTask searchSurveyTask2 = params.LJIILL;
        if (searchSurveyTask2 != null && (formConfig = searchSurveyTask2.getFormConfig()) != null && (items = formConfig.getItems()) != null && !items.isEmpty()) {
            FormItem formItem = items.get(0);
            c1196560h8N.b = formItem;
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1196560h8N, R.id.zkl);
            if (textView != null) {
                textView.setTextSize(0, SearchTools.LJII(14));
                textView.setMaxWidth(UIUtils.getScreenWidth(textView.getContext()) - C850710XIs.LIZJ(188));
                textView.setText(formItem.getTitle());
            }
            RecyclerView recyclerView = c1196560h8N.c;
            if (recyclerView != null) {
                final List<Option> options = formItem.getOptions();
                if (options == null) {
                    options = CollectionsKt__CollectionsKt.emptyList();
                }
                final ALambdaS910S0100000_26 aLambdaS910S0100000_26 = new ALambdaS910S0100000_26(c1196560h8N, 109);
                recyclerView.setAdapter(new RecyclerView.Adapter<C05G0>(options, aLambdaS910S0100000_26) { // from class: X.05G1
                    public final List<Option> a;
                    public final Function1<Option, Unit> b;

                    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                    public final int getItemCount() {
                        return this.a.size();
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        Intrinsics.checkNotNullParameter(options, "data");
                        Intrinsics.checkNotNullParameter(aLambdaS910S0100000_26, "clickCallback");
                        this.a = options;
                        this.b = aLambdaS910S0100000_26;
                    }

                    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
                        C05G0 holder = (C05G0) viewHolder;
                        Intrinsics.checkNotNullParameter(holder, "holder");
                        Option option = this.a.get(i);
                        holder.getClass();
                        Intrinsics.checkNotNullParameter(option, "option");
                        View view = holder.itemView;
                        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.widget.TextView");
                        ((TextView) view).setText(option.getContent());
                        View itemView = holder.itemView;
                        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS4S0300000_2(itemView, holder, option, 64));
                    }

                    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
                    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
                        Intrinsics.checkNotNullParameter(parent, "parent");
                        TextView textView2 = new TextView(parent.getContext());
                        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams((int) C850710XIs.LIZIZ(44), -1);
                        marginLayoutParams.setMarginEnd((int) C850710XIs.LIZIZ(12));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView2, marginLayoutParams);
                        textView2.setTextSize(0, SearchTools.LJII(12));
                        textView2.setGravity(17);
                        textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"));
                        textView2.setBackgroundResource(R.drawable.__res_0x7f0854ec);
                        return new C05G0(textView2, this.b);
                    }
                });
            }
            RecyclerView recyclerView2 = c1196560h8N.c;
            if (recyclerView2 != null) {
                recyclerView2.setLayoutManager(new LinearLayoutManager(c1196560h8N.getContext(), 0, false));
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c1196560h8N, R.id.cya);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS16S0200000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, c1196560h8N, 439));
            }
        }
        c1196560h8N.setAlpha(0.0f);
        c1196560h8N.setTranslationY(C850710XIs.LIZIZ(64));
        FeelGoodEntranceParams feelGoodEntranceParams = c1196560h8N.a;
        if (feelGoodEntranceParams != null && (searchSurveyTask = feelGoodEntranceParams.LJIILL) != null && (delayDuration = searchSurveyTask.getDelayDuration()) != null) {
            jIntValue = delayDuration.intValue() * 1000;
        } else {
            jIntValue = ImSdkSlowDbOpCostLimitSettings.DEFAULT;
        }
        c1196560h8N.e.postDelayed(new Runnable() { // from class: X.0h8S
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                final C1196560h8N c1196560h8N2 = c1196560h8N;
                c1196560h8N2.animate().alpha(1.0f).translationY(0.0f).setListener(new AnimatorListenerAdapter() { // from class: X.0h8Q
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        super.onAnimationStart(animation);
                        c1196560h8N2.setVisibility(0);
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) throws JSONException {
                        SearchSurveyTask searchSurveyTask3;
                        String taskId;
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        super.onAnimationEnd(animation);
                        FeelGoodEntranceParams feelGoodEntranceParams2 = c1196560h8N2.a;
                        if (feelGoodEntranceParams2 != null && (searchSurveyTask3 = feelGoodEntranceParams2.LJIILL) != null && (taskId = searchSurveyTask3.getTaskId()) != null) {
                            C1196560h8N c1196560h8N3 = c1196560h8N2;
                            c1196560h8N3.d = System.currentTimeMillis();
                            C1196550h8M.a.getClass();
                            C1196550h8M.d.put(taskId, Long.valueOf(c1196560h8N3.d));
                        }
                        C1196550h8M.LJIIZILJ(C1196550h8M.a, c1196560h8N2.a);
                    }
                });
            }
        }, jIntValue);
    }
}
