package X;

import android.content.Context;
import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.control.progressbar.presenter.SeekbarDraggingPresenter;
import com.ss.android.ugc.aweme.experiment.ChapterSeekBarOptExperiment;
import com.ss.android.ugc.aweme.experiment.SeekBarWeakenAB;
import com.ss.android.ugc.aweme.feed.experiment.ChapterReplayExp;
import com.ss.android.ugc.aweme.feed.experiment.FollowUpPlaybackSequenceExperiment;
import com.ss.android.ugc.aweme.feed.settings.FeedVideoSeekBarLargeModeExp;
import com.ss.android.ugc.aweme.jingxuan.core.experiment.JxSeekBarBrandColorAdaptExp;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.longvideoplus.api.ILongVideoPlusService;
import com.ss.android.ugc.aweme.ml.video.chapter.ChapterService;
import com.ss.android.ugc.aweme.ml.video.chapter.drawer.ChapterRepeatSeekBarDrawer;
import com.ss.android.ugc.aweme.ml.video.chapter.drawer.ChapterSeekBarDrawer;
import com.ss.android.ugc.aweme.o.oseekbar.model.OISeekbarModel;
import com.ss.android.ugc.aweme.o.oseekbar.model.OSeekbarConfig;
import com.ss.android.ugc.aweme.o.oseekbar.model.TimeDescConfig;
import com.ss.android.ugc.aweme.o.oseekbar.uimodule.OSeekbarContainerUIModule;
import com.ss.android.ugc.aweme.o.oseekbar.view.AbsSeekBarDrawer;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;
import org.greenrobot.eventbus.Subscribe;

/* renamed from: X.0tlE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1681930tlE {
    public final QUIManager LIZ;
    public C1657960t8Z LIZIZ;

    public final C2337208z1 LIZIZ() {
        return (C2337208z1) C09CR.LIZ(this.LIZ, C2337208z1.class);
    }

    public final Float LIZ() {
        int i;
        OISeekbarModel oISeekbarModel;
        NextLiveData<C1366190lXy> nextLiveData;
        C1366190lXy value;
        C2337208z1 c2337208z1LIZIZ = LIZIZ();
        if (c2337208z1LIZIZ != null && (nextLiveData = c2337208z1LIZIZ.d) != null && (value = nextLiveData.getValue()) != null) {
            i = value.LIZ;
        } else {
            i = 0;
        }
        C1657960t8Z c1657960t8Z = this.LIZIZ;
        if (c1657960t8Z != null && (oISeekbarModel = c1657960t8Z.a) != null) {
            long jDuration = oISeekbarModel.duration();
            if (jDuration > 0) {
                return Float.valueOf(i / jDuration);
            }
            return Float.valueOf(0.0f);
        }
        return null;
    }

    @Subscribe
    public final void onChapterRepeatEvent(C2299408sv event) {
        NextLiveData<List<Integer>> nextLiveData;
        NextLiveData<List<Integer>> nextLiveData2;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ) {
            C2337208z1 c2337208z1LIZIZ = LIZIZ();
            if (c2337208z1LIZIZ != null && (nextLiveData2 = c2337208z1LIZIZ.j) != null) {
                nextLiveData2.setValue(CollectionsKt__CollectionsKt.mutableListOf(30, 87));
                return;
            }
            return;
        }
        C2337208z1 c2337208z1LIZIZ2 = LIZIZ();
        if (c2337208z1LIZIZ2 == null || (nextLiveData = c2337208z1LIZIZ2.j) == null) {
            return;
        }
        nextLiveData.setValue(CollectionsKt__CollectionsKt.emptyList());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1681930tlE(C0W7K container, String str, int i) {
        OSeekbarConfig config;
        C1682540tmD c1682540tmD;
        List<AbsSeekBarDrawer> listLJJJJI;
        List<AbsSeekBarDrawer> listLJJJJI2;
        List<AbsSeekBarDrawer> listLJJJJI3;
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
        ChapterService.Companion companion = ChapterService.Companion;
        ChapterSeekBarDrawer chapterSeekBarDrawerLJIILIIL = companion.get().LJIILIIL();
        Intrinsics.checkNotNull(chapterSeekBarDrawerLJIILIIL, "null cannot be cast to non-null type com.ss.android.ugc.aweme.o.oseekbar.view.AbsSeekBarDrawer");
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
            c1682540tmD.LJIIZILJ(chapterSeekBarDrawerLJIILIIL);
            OSeekbarConfig oSeekbarConfig = c1682540tmD.LIZIZ;
            if (oSeekbarConfig != null) {
                oSeekbarConfig.f11465m = true;
            }
            ILongVideoPlusService.LIZ.getClass();
            Object objLJJIFFI = ILongVideoPlusService.Companion.LIZ().LJJIFFI(LIZIZ());
            if ((objLJJIFFI instanceof AbsSeekBarDrawer) && objLJJIFFI != null && (listLJJJJI3 = c1682540tmD.LJJJJI()) != 0) {
                listLJJJJI3.add(objLJJIFFI);
            }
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
            c1682540tmD.LJIIZILJ(chapterSeekBarDrawerLJIILIIL);
            OSeekbarConfig oSeekbarConfig2 = c1682540tmD.LIZIZ;
            if (oSeekbarConfig2 != null) {
                oSeekbarConfig2.f11465m = true;
            }
            ILongVideoPlusService.LIZ.getClass();
            Object objLJJIFFI2 = ILongVideoPlusService.Companion.LIZ().LJJIFFI(LIZIZ());
            if ((objLJJIFFI2 instanceof AbsSeekBarDrawer) && objLJJIFFI2 != null && (listLJJJJI = c1682540tmD.LJJJJI()) != 0) {
                listLJJJJI.add(objLJJIFFI2);
            }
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
        if (ChapterReplayExp.LIZ()) {
            ChapterRepeatSeekBarDrawer chapterRepeatSeekBarDrawerLJIIJJI = companion.get().LJIIJJI(LIZIZ());
            if ((chapterRepeatSeekBarDrawerLJIIJJI instanceof AbsSeekBarDrawer) && chapterRepeatSeekBarDrawerLJIIJJI != null && (listLJJJJI2 = c1682540tmD.LJJJJI()) != null) {
                listLJJJJI2.add(chapterRepeatSeekBarDrawerLJIIJJI);
            }
        }
        if (SeekBarWeakenAB.LIZIZ()) {
            float f2 = 8;
            c1682540tmD.LJJJIL(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            c1682540tmD.LJJIJ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        } else if (SeekBarWeakenAB.LIZ()) {
            float f3 = 8;
            c1682540tmD.LJJJIL(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            c1682540tmD.LJJIJ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        OSeekbarContainerUIModule oSeekbarContainerUIModuleLJIILIIL = c1682540tmD.LJIILIIL();
        oSeekbarContainerUIModuleLJIILIIL.a.setUseFramePreview(false);
        Context context = container.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        qUIManager.init(oSeekbarContainerUIModuleLJIILIIL, context);
        container.addView(qUIManager.rootView());
    }
}
