package X;

import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.GlobalProxyLancet;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.homepage.tab.util.ViewExtKt;
import com.ss.android.ugc.aweme.jingxuan.core.experiment.JXHomePageC2UIExp;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0ttM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1686970ttM extends C2Section {
    public final InterfaceC1686980ttN i;

    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
    public final List<AbstractC2204171B8i> LJIILIIL() {
        final InterfaceC1686980ttN interfaceC1686980ttN = this.i;
        return CollectionsKt__CollectionsJVMKt.listOf(new AbstractC2204171B8i(interfaceC1686980ttN) { // from class: X.0M4Y
            public final InterfaceC1686980ttN a;

            {
                Intrinsics.checkNotNullParameter(interfaceC1686980ttN, "config");
                this.a = interfaceC1686980ttN;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.AbstractC2204171B8i
            public final void onBindData(Aweme aweme) {
                TextView textView;
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                super.onBindData(aweme);
                View rootView = getRootView();
                T t2 = 0;
                if (rootView != null) {
                    textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.yxz);
                } else {
                    textView = null;
                }
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    CallResult callResult = callScope.getCallResult();
                    if (textView != null) {
                        textView.setText(this.a.LJIIIIZZ(aweme));
                        t2 = Unit.INSTANCE;
                    }
                    callResult.value = t2;
                }
                callScope.getCallResult();
            }
        });
    }

    public C1686970ttM(InterfaceC1686980ttN durationConfig) {
        Intrinsics.checkNotNullParameter(durationConfig, "durationConfig");
        this.i = durationConfig;
    }

    @Override // com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section
    public final InterfaceC1688400tvf LJIIZILJ(Context context, ViewGroup viewParent) {
        Intrinsics.checkNotNullParameter(viewParent, "viewParent");
        Intrinsics.checkNotNullParameter(context, "context");
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewParent, R.id.gn_);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null && this.i.LJIIJJI()) {
            ViewExtKt.LIZJ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewParent, R.id.goh);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 18, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            if (this.i.LJIIJJI()) {
                ViewExtKt.LIZJ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
                C1214150hak.LJFF(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
        }
        C1688390tve c1688390tve = InterfaceC1688400tvf.LIZIZ;
        AppCompatTextView appCompatTextView = new AppCompatTextView(context);
        appCompatTextView.setId(R.id.yxz);
        SceneContextHookUtil.setViewInvokePoint(appCompatTextView, "com.ss.android.ugc.aweme.ml.video.channel.newarch.card.common.duration.DurationSection.generateSectionView()");
        appCompatTextView.setTextSize(this.i.getTextSize());
        appCompatTextView.setTextColor(ViewExtentionKt.getResToColor(this.i.getTextColor()));
        float f = 1.0f;
        if (this.i.LJIIJJI()) {
            if (JXHomePageC2UIExp.LIZ()) {
                appCompatTextView.setShadowLayer(1.0f, 0.0f, 0.5f, ViewExtentionKt.getResToColor(R.color.__res_0x7f0613f4));
            } else {
                appCompatTextView.setShadowLayer(2.0f, 0.0f, 0.0f, ViewExtentionKt.getResToColor(R.color.__res_0x7f0613f3));
            }
        }
        float currentFontScale = LargeFontModeService.LIZ().getCurrentFontScale();
        if (currentFontScale >= 1.0f) {
            f = currentFontScale;
        }
        appCompatTextView.setGravity(17);
        if (JXHomePageC2UIExp.LIZ()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(appCompatTextView, new ViewGroup.LayoutParams(-2, -2));
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(appCompatTextView, new ViewGroup.LayoutParams(-2, MathKt__MathJVMKt.roundToInt(iRoundToInt * f)));
        }
        c1688390tve.getClass();
        return C1688390tve.LIZ(appCompatTextView);
    }
}
