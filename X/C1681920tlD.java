package X;

import android.content.Context;
import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.horizon.feed.ui.SeekbarDraggingPresenter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.experiment.ChapterSeekBarOptExperiment;
import com.ss.android.ugc.aweme.feed.experiment.FollowUpPlaybackSequenceExperiment;
import com.ss.android.ugc.aweme.feed.settings.FeedVideoSeekBarLargeModeExp;
import com.ss.android.ugc.aweme.jingxuan.core.experiment.JxSeekBarBrandColorAdaptExp;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.o.oseekbar.model.OISeekbarModel;
import com.ss.android.ugc.aweme.o.oseekbar.model.OSeekbarConfig;
import com.ss.android.ugc.aweme.o.oseekbar.model.TimeDescConfig;
import com.ss.android.ugc.aweme.o.oseekbar.uimodule.OSeekbarContainerUIModule;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONException;

/* renamed from: X.0tlD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1681920tlD {
    public final QUIManager LIZ;
    public C1658260t93 LIZIZ;

    public final C2337208z1 LIZJ() {
        return (C2337208z1) C09CR.LIZ(this.LIZ, C2337208z1.class);
    }

    public final Float LIZIZ() {
        int i;
        OISeekbarModel oISeekbarModel;
        NextLiveData<C1366190lXy> nextLiveData;
        C1366190lXy value;
        C2337208z1 c2337208z1LIZJ = LIZJ();
        if (c2337208z1LIZJ != null && (nextLiveData = c2337208z1LIZJ.d) != null && (value = nextLiveData.getValue()) != null) {
            i = value.LIZ;
        } else {
            i = 0;
        }
        C1658260t93 c1658260t93 = this.LIZIZ;
        if (c1658260t93 != null && (oISeekbarModel = c1658260t93.a) != null) {
            long jDuration = oISeekbarModel.duration();
            if (jDuration > 0) {
                return Float.valueOf(i / jDuration);
            }
            return Float.valueOf(0.0f);
        }
        return null;
    }

    public final void LIZ(OISeekbarModel model, InterfaceC1399020mOv interfaceC1399020mOv) throws JSONException {
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZIZ = new C1658260t93(model, interfaceC1399020mOv);
        this.LIZ.unbind(OSeekbarContainerUIModule.class);
        this.LIZ.bind(OSeekbarContainerUIModule.class, this.LIZIZ);
    }

    public C1681920tlD(C0W7J container, String str, int i) {
        OSeekbarConfig config;
        C1682540tmD c1682540tmD;
        if ((i & 2) != 0) {
            config = new OSeekbarConfig();
        } else {
            config = null;
        }
        str = (i & 4) != 0 ? null : str;
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(config, "config");
        QUIManager qUIManager = new QUIManager();
        this.LIZ = qUIManager;
        if (!ChapterSeekBarOptExperiment.LIZJ()) {
            c1682540tmD = new C1682540tmD(0);
            c1682540tmD.LJFF(0);
            c1682540tmD.LIZ(0);
            c1682540tmD.LJIIIIZZ();
            c1682540tmD.LJJI(0);
            c1682540tmD.LJIJ(0);
            c1682540tmD.LJJIII();
            c1682540tmD.LJJIJIIJI(UnitUtils.dp2px(4.0d));
            c1682540tmD.LJJIJL(UnitUtils.dp2px(4.0d));
            c1682540tmD.LJJJJJL(R.layout.__res_0x7f0d10c1);
            c1682540tmD.LJJJJIZL(UnitUtils.dp2px(68.0d));
        } else {
            c1682540tmD = new C1682540tmD(0);
            c1682540tmD.LJFF(0);
            c1682540tmD.LIZ(0);
            c1682540tmD.LJIIIIZZ();
            c1682540tmD.LJJI(0);
            c1682540tmD.LJIJ(0);
            c1682540tmD.LJJIII();
            c1682540tmD.LJJIJIIJI(UnitUtils.dp2px(4.0d));
            c1682540tmD.LJJIJL(UnitUtils.dp2px(4.0d));
            c1682540tmD.LJJJJJL(R.layout.__res_0x7f0d10c1);
            c1682540tmD.LJJJJIZL(UnitUtils.dp2px(68.0d));
            c1682540tmD.LIZIZ.j = true;
        }
        if (FollowUpPlaybackSequenceExperiment.LIZIZ() && str != null) {
            c1682540tmD.LJIIL(new SeekbarDraggingPresenter(str));
        }
        if (FeedVideoSeekBarLargeModeExp.LIZ()) {
            c1682540tmD.LJIILLIIL(TypedValue.applyDimension(1, 12 * RangesKt___RangesKt.coerceAtMost(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getConfiguration().fontScale, 1.15f), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            c1682540tmD.LJIILL(TypedValue.applyDimension(1, 15 * RangesKt___RangesKt.coerceAtMost(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getConfiguration().fontScale, 1.15f), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            float f = 16;
            c1682540tmD.LJJJJL(TypedValue.applyDimension(1, RangesKt___RangesKt.coerceAtMost(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getConfiguration().fontScale, 1.15f) * f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), 0);
            c1682540tmD.LJJJJLL(TypedValue.applyDimension(1, f * RangesKt___RangesKt.coerceAtMost(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getConfiguration().fontScale, 1.15f), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), 0);
            c1682540tmD.LJJJJLI(TuplesKt.to(Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 11, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())))));
            TimeDescConfig timeDescConfig = c1682540tmD.LIZIZ.getTimeDescConfig();
            if (timeDescConfig != null) {
                timeDescConfig.c = TuplesKt.to(Float.valueOf(24.0f), 1);
            }
            TimeDescConfig timeDescConfig2 = c1682540tmD.LIZIZ.getTimeDescConfig();
            if (timeDescConfig2 != null) {
                timeDescConfig2.e = TuplesKt.to(Float.valueOf(24.0f), 1);
            }
            Pair<Integer, Integer> size = TuplesKt.to(Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 17, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
            Intrinsics.checkNotNullParameter(size, "size");
            TimeDescConfig timeDescConfig3 = c1682540tmD.LIZIZ.getTimeDescConfig();
            if (timeDescConfig3 != null) {
                timeDescConfig3.g = size;
            }
        }
        if (JxSeekBarBrandColorAdaptExp.LIZ()) {
            c1682540tmD.LJJIL(ViewExtentionKt.getResToColor(R.color.__res_0x7f060156));
        }
        OSeekbarContainerUIModule oSeekbarContainerUIModuleLJIILIIL = c1682540tmD.LJIILIIL();
        oSeekbarContainerUIModuleLJIILIIL.a.setUseFramePreview(false);
        Context context = container.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        qUIManager.init(oSeekbarContainerUIModuleLJIILIIL, context);
        container.addView(qUIManager.rootView());
    }
}
