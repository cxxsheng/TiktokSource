package X;

import Y.ACListenerS45S0200000_33;
import android.content.Context;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel;
import com.ss.android.ugc.aweme.mix.ext.MixDescExtensionKt;
import com.ss.android.ugc.aweme.mix.model.MixListDialogParam;
import com.ss.android.ugc.aweme.mix.recommend_mix2btn.view.RecommendMixListViewHolder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS506S0200000_33;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0uEG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1699930uEG extends AbstractC1307730k1g {
    public final Fragment b;
    public final InterfaceC1477705jg c;
    public final MixListDialogParam d;
    public final Lazy e;
    public List<Aweme> f;
    public int g;

    public final C1699570uDg LLLLJI() {
        return (C1699570uDg) this.e.getValue();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        C556810Lls c556810Lls = LLLLJI().a;
        if (c556810Lls != null) {
            return ((ArrayList) c556810Lls.nl1()).size() + (!BaseDataFlowViewModel.this.q ? 1 : 0);
        }
        return 0;
    }

    @Override // X.AbstractC1307730k1g
    public final Boolean LLLLIL() {
        C556810Lls c556810Lls;
        BaseDataFlowViewModel<T, K>.a aVar;
        BaseDataFlowViewModel<T, K>.a aVar2;
        C556810Lls c556810Lls2 = LLLLJI().a;
        boolean z = true;
        if ((c556810Lls2 == null || (aVar2 = c556810Lls2.f10126t) == null || !BaseDataFlowViewModel.this.q) && ((c556810Lls = LLLLJI().a) == null || (aVar = c556810Lls.f10126t) == null || !BaseDataFlowViewModel.this.r)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        C556810Lls c556810Lls = LLLLJI().a;
        if (c556810Lls == null || ((ArrayList) c556810Lls.nl1()).size() != i || BaseDataFlowViewModel.this.q) {
            return 0;
        }
        return 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        int iLIZ;
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i == 0) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d25b6, parent, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            return new RecommendMixListViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.b, this.c, this.d);
        }
        int i2 = C1699960uEJ.a;
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        MixListDialogParam param = this.d;
        Intrinsics.checkNotNullParameter(param, "param");
        AppCompatTextView appCompatTextView = new AppCompatTextView(context);
        appCompatTextView.setGravity(17);
        appCompatTextView.setTextSize(1, 13.0f);
        appCompatTextView.setText("暂时没有更多了");
        if (param.LJII) {
            iLIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060198);
        } else {
            iLIZ = C555070Lj4.LIZ(R.color.__res_0x7f060097);
        }
        appCompatTextView.setTextColor(iLIZ);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(appCompatTextView, new RecyclerView.LayoutParams(-1, C23573095k.LIZLLL(60)));
        return new C1699960uEJ(appCompatTextView);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        C556810Lls c556810Lls;
        List<Aweme> listNl1;
        Aweme aweme;
        int iRoundToInt;
        UrlModel cover;
        long diggCount;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if ((holder instanceof RecommendMixListViewHolder) && (c556810Lls = LLLLJI().a) != null && (listNl1 = c556810Lls.nl1()) != null && (aweme = (Aweme) ((ArrayList) listNl1).get(i)) != null) {
            RecommendMixListViewHolder recommendMixListViewHolder = (RecommendMixListViewHolder) holder;
            recommendMixListViewHolder.getClass();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(recommendMixListViewHolder.a, new ACListenerS45S0200000_33(recommendMixListViewHolder, aweme, 12));
            ViewGroup.LayoutParams layoutParams = recommendMixListViewHolder.h2().getLayoutParams();
            MixStruct mixInfo = aweme.getMixInfo();
            if (mixInfo != null && mixInfo.mixType == 7) {
                iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 150, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            } else {
                iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 64, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
            layoutParams.width = iRoundToInt;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(recommendMixListViewHolder.h2(), recommendMixListViewHolder.h2().getLayoutParams());
            RemoteImageView remoteImageViewH2 = recommendMixListViewHolder.h2();
            Video video = aweme.getVideo();
            Long lValueOf = null;
            if (video != null) {
                cover = video.getCover();
            } else {
                cover = null;
            }
            FrescoHelper.LJIIJJI(cover, remoteImageViewH2);
            if (C21629519e6.LJJJIL(aweme)) {
                ((View) recommendMixListViewHolder.g.getValue()).setVisibility(8);
                recommendMixListViewHolder.j.setVisibility(0);
            } else {
                ((View) recommendMixListViewHolder.g.getValue()).setVisibility(0);
                TextView textView = (TextView) recommendMixListViewHolder.g.getValue();
                if (aweme.getVideo() != null) {
                    lValueOf = Long.valueOf(r0.getDuration());
                }
                long jLJII = C0G0D.LJII(lValueOf);
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                String str = String.format("%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(timeUnit.toMinutes(jLJII) - TimeUnit.HOURS.toMinutes(timeUnit.toHours(jLJII))), Long.valueOf(timeUnit.toSeconds(jLJII) - TimeUnit.MINUTES.toSeconds(timeUnit.toMinutes(jLJII)))}, 2));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                textView.setText(str);
                recommendMixListViewHolder.j.setVisibility(8);
            }
            AwemeStatistics statistics = aweme.getStatistics();
            if (statistics != null) {
                diggCount = statistics.getDiggCount();
            } else {
                diggCount = 0;
            }
            ((TextView) recommendMixListViewHolder.h.getValue()).setText(C1HGI.LIZ(diggCount));
            ((TextView) recommendMixListViewHolder.f.getValue()).setText(aweme.getDesc());
            if (!C1699130uCy.LJIILLIIL(aweme) && !C1699130uCy.LJIJI(aweme)) {
                MixDescExtensionKt.LIZ(aweme, (TextView) recommendMixListViewHolder.f.getValue(), recommendMixListViewHolder.d.LJII);
            }
            ((C1699570uDg) ViewModelProviders.of(recommendMixListViewHolder.b).get(C1699570uDg.class)).c.observe(recommendMixListViewHolder.b, new C03GR(new ALambdaS506S0200000_33(aweme, recommendMixListViewHolder, 50)));
            if (C21629519e6.LJJLIIIJLLLLLLLZ(aweme)) {
                recommendMixListViewHolder.k.setVisibility(0);
            } else {
                recommendMixListViewHolder.k.setVisibility(8);
            }
        }
    }

    public C1699930uEG(Fragment fragment, C1699890uEC onItemClickListener, MixListDialogParam param) {
        LiveData liveDataOl1;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(onItemClickListener, "onItemClickListener");
        Intrinsics.checkNotNullParameter(param, "param");
        this.b = fragment;
        this.c = onItemClickListener;
        this.d = param;
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 554));
        this.g = -1;
        C556810Lls c556810Lls = LLLLJI().a;
        if (c556810Lls != null && (liveDataOl1 = c556810Lls.ol1()) != null) {
            liveDataOl1.observe(fragment, new C1173204bf(new ALambdaS917S0100000_33(this, 403)));
        }
    }
}
