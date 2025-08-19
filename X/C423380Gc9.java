package X;

import Y.ACListenerS16S0200000_2;
import Y.ACListenerS46S0100000_9;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.ButtonStyle;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.rv.IFetcherCallback;
import com.ss.android.ugc.aweme.rv.IPanel;
import com.ss.android.ugc.aweme.rv.LoadType;
import com.ss.android.ugc.aweme.servicimpl.aicreation.AICreateEffectHistoryCategory;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.recorder.aicreation.AICreationComponent;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Gc9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C423380Gc9 {
    public final Function0<Unit> LIZ;
    public final RecyclerView LIZIZ;
    public final ViewGroup LIZJ;
    public final View LIZLLL;
    public final View LJ;
    public final DmtStatusView LJFF;
    public final AICreateEffectHistoryCategory LJI;
    public final C423420GcD LJII;
    public final C421050GWe LJIIIIZZ;
    public final C423390GcA LJIIIZ;

    public final void LIZ(boolean z) {
        if (z) {
            this.LIZIZ.setVisibility(8);
            this.LJFF.reset(false);
            this.LJFF.showError(true);
        } else {
            this.LIZIZ.setVisibility(0);
            this.LJFF.reset(true);
        }
    }

    /* JADX WARN: Type inference failed for: r11v0, types: [X.0GcA, com.ss.android.ugc.aweme.rv.IFetcherCallback] */
    public C423380Gc9(View pagerView, AICreationComponent aiCreationActionListener, C0GDR effectPlatform, C0GQU mob, Function0 goCreateEffect) {
        Intrinsics.checkNotNullParameter(pagerView, "pagerView");
        Intrinsics.checkNotNullParameter(aiCreationActionListener, "aiCreationActionListener");
        Intrinsics.checkNotNullParameter(effectPlatform, "effectPlatform");
        Intrinsics.checkNotNullParameter(mob, "mob");
        Intrinsics.checkNotNullParameter(goCreateEffect, "goCreateEffect");
        this.LIZ = goCreateEffect;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(pagerView, R.id.wl9);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.LIZIZ = recyclerView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(pagerView, R.id.hoy);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.LIZJ = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(pagerView, R.id.j2__res_0x7f0a4463);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.LIZLLL = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(pagerView, R.id.kxr);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.LJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        DmtStatusView dmtStatusView = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(pagerView, R.id.uje);
        this.LJFF = dmtStatusView;
        AICreateEffectHistoryCategory aICreateEffectHistoryCategory = new AICreateEffectHistoryCategory("历史创建");
        this.LJI = aICreateEffectHistoryCategory;
        Context context = pagerView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C423420GcD c423420GcD = new C423420GcD(context, aiCreationActionListener, mob, aICreateEffectHistoryCategory);
        this.LJII = c423420GcD;
        C421050GWe c421050GWe = new C421050GWe(effectPlatform);
        this.LJIIIIZZ = c421050GWe;
        ?? r11 = new IFetcherCallback<C0GWQ>() { // from class: X.0GcA
            public final /* synthetic */ C423420GcD a;

            @Override // com.ss.android.ugc.aweme.rv.IFetcherCallback
            public final void onFetchFailed(LoadType type, int i, String str) {
                Intrinsics.checkNotNullParameter(type, "type");
                this.a.onFetchFailed(type, i, str);
            }

            {
                this.a = this.b.LJII;
            }

            @Override // com.ss.android.ugc.aweme.rv.IFetcherCallback
            public final void onFetchSuccess(LoadType type, IPanel iPanel) {
                List<Effect> list;
                C0GWQ data = (C0GWQ) iPanel;
                Intrinsics.checkNotNullParameter(type, "type");
                Intrinsics.checkNotNullParameter(data, "data");
                if (type == LoadType.FIRST && ((list = data.LIZ) == null || list.isEmpty())) {
                    this.b.LIZJ.setVisibility(0);
                    this.b.LIZIZ.setVisibility(8);
                } else {
                    this.b.LIZJ.setVisibility(8);
                    this.b.LIZIZ.setVisibility(0);
                }
                this.b.LJII.onFetchSuccess(type, data);
            }
        };
        this.LJIIIZ = r11;
        c423420GcD.d = new ALambdaS840S0100000_9(this, 100);
        c423420GcD.e = new ALambdaS893S0100000_9(this, 322);
        c423420GcD.f = new ALambdaS840S0100000_9(this, 101);
        recyclerView.setAdapter(c423420GcD);
        recyclerView.setLayoutManager(new StaggeredGridLayoutManager(2, 1));
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(dmtStatusView.getContext());
        builder.LIZLLL(R.drawable.__res_0x7f0840ac);
        builder.title(R.string.__res_0x7f11b48d);
        builder.desc(R.string.__res_0x7f11b489);
        builder.button(ButtonStyle.BORDER, R.string.__res_0x7f11b495, new ACListenerS46S0100000_9(this, 16));
        DmtDefaultStatus dmtDefaultStatusBuild = builder.build();
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(dmtStatusView.getContext());
        builderCreateDefaultBuilder.setErrorViewStatus(dmtDefaultStatusBuild);
        dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, new ACListenerS16S0200000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, this, 945));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, new ACListenerS16S0200000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, this, 958));
        LIZ(false);
        c421050GWe.LIZ(aICreateEffectHistoryCategory, r11, false, null, null);
    }
}
