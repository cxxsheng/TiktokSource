package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.o.oseekbar.model.BackgroundConfig;
import com.ss.android.ugc.aweme.o.oseekbar.model.ChapterConfig;
import com.ss.android.ugc.aweme.o.oseekbar.model.OSeekbarConfig;
import com.ss.android.ugc.aweme.o.oseekbar.model.ProgressConfig;
import com.ss.android.ugc.aweme.o.oseekbar.model.SeekbarConfig;
import com.ss.android.ugc.aweme.o.oseekbar.model.ThumbConfig;
import com.ss.android.ugc.aweme.o.oseekbar.model.TimeDescConfig;
import com.ss.android.ugc.aweme.o.oseekbar.uimodule.OSeekbarContainerUIModule;
import com.ss.android.ugc.aweme.o.oseekbar.uimodule.OSeekbarUIModule;
import com.ss.android.ugc.aweme.o.oseekbar.view.AbsSeekBarDrawer;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tmD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1682540tmD {
    public final long LIZ;
    public OSeekbarConfig LIZIZ;
    public int LIZJ;

    public final List<AbsSeekBarDrawer> LJJJJI() {
        return this.LIZIZ.getSeekbarConfig().getDrawers();
    }

    public final void LJII() {
        C1682590tmI c1682590tmI;
        SeekbarConfig activeSeekbarStyle = this.LIZIZ.getSeekbarConfig().getActiveSeekbarStyle();
        if (activeSeekbarStyle != null && (c1682590tmI = activeSeekbarStyle.LIZJ) != null) {
            c1682590tmI.LIZIZ = 520093695;
        }
    }

    public final void LJIIIIZZ() {
        ThumbConfig thumbConfig;
        SeekbarConfig activeSeekbarStyle = this.LIZIZ.getSeekbarConfig().getActiveSeekbarStyle();
        if (activeSeekbarStyle != null && (thumbConfig = activeSeekbarStyle.getThumbConfig()) != null) {
            thumbConfig.setAlpha(0);
        }
    }

    public final void LJJIII() {
        ThumbConfig thumbConfig;
        SeekbarConfig defaultSeekbarStyle = this.LIZIZ.getSeekbarConfig().getDefaultSeekbarStyle();
        if (defaultSeekbarStyle != null && (thumbConfig = defaultSeekbarStyle.getThumbConfig()) != null) {
            thumbConfig.setAlpha(0);
        }
    }

    public final void LJJIZ() {
        C1682590tmI c1682590tmI;
        SeekbarConfig dragSeekbarStyle = this.LIZIZ.getSeekbarConfig().getDragSeekbarStyle();
        if (dragSeekbarStyle != null && (c1682590tmI = dragSeekbarStyle.LIZJ) != null) {
            c1682590tmI.LIZIZ = 520093695;
        }
    }

    public final OSeekbarContainerUIModule LJIILIIL() {
        int i = this.LIZJ;
        OSeekbarConfig oSeekbarConfig = this.LIZIZ;
        OSeekbarContainerUIModule oSeekbarContainerUIModule = new OSeekbarContainerUIModule(i, oSeekbarConfig, oSeekbarConfig.d, oSeekbarConfig.c);
        long j = this.LIZ;
        long jCurrentTimeMillis = System.currentTimeMillis() - j;
        if (j > 0) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("duration", jCurrentTimeMillis);
            eventMapBuilderNewBuilder.appendParam("type", "total_seekbar_container");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("o_seekbar_container_build_event", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.o.oseekbar.mob.OSeekbarPerformanceMobUtil", "com.ss.android.ugc.aweme.o.oseekbar.mob.OSeekbarPerformanceMobUtil", "mobOSeekbarContainerUIModule", "(J)V", "0");
        }
        return oSeekbarContainerUIModule;
    }

    public /* synthetic */ C1682540tmD(int i) {
        this("");
    }

    public final void LJJJJIZL(int i) {
        LJJJJJ(this, 0, i, 1);
    }

    public final void LIZJ(int i) {
        SeekbarConfig activeSeekbarStyle = this.LIZIZ.getSeekbarConfig().getActiveSeekbarStyle();
        if (activeSeekbarStyle != null) {
            activeSeekbarStyle.LJFF = i;
        }
    }

    public final void LIZLLL(int i) {
        SeekbarConfig activeSeekbarStyle = this.LIZIZ.getSeekbarConfig().getActiveSeekbarStyle();
        if (activeSeekbarStyle != null) {
            activeSeekbarStyle.LJIIIIZZ = i;
        }
    }

    public final void LJ(int i) {
        SeekbarConfig activeSeekbarStyle = this.LIZIZ.getSeekbarConfig().getActiveSeekbarStyle();
        if (activeSeekbarStyle != null) {
            activeSeekbarStyle.LJIIIZ = i;
        }
    }

    public final void LJIILL(float f) {
        ChapterConfig chapterConfig = this.LIZIZ.getChapterConfig();
        if (chapterConfig != null) {
            chapterConfig.b = f;
        }
    }

    public final void LJIILLIIL(float f) {
        ChapterConfig chapterConfig = this.LIZIZ.getChapterConfig();
        if (chapterConfig != null) {
            chapterConfig.a = f;
        }
    }

    public final void LJIJJ(int i) {
        SeekbarConfig defaultSeekbarStyle = this.LIZIZ.getSeekbarConfig().getDefaultSeekbarStyle();
        if (defaultSeekbarStyle != null) {
            defaultSeekbarStyle.LJFF = i;
        }
    }

    public final void LJIJJLI(int i) {
        SeekbarConfig defaultSeekbarStyle = this.LIZIZ.getSeekbarConfig().getDefaultSeekbarStyle();
        if (defaultSeekbarStyle != null) {
            defaultSeekbarStyle.LJII = i;
        }
    }

    public final void LJIL(int i) {
        SeekbarConfig defaultSeekbarStyle = this.LIZIZ.getSeekbarConfig().getDefaultSeekbarStyle();
        if (defaultSeekbarStyle != null) {
            defaultSeekbarStyle.LJIIIIZZ = i;
        }
    }

    public final void LJJ(int i) {
        SeekbarConfig defaultSeekbarStyle = this.LIZIZ.getSeekbarConfig().getDefaultSeekbarStyle();
        if (defaultSeekbarStyle != null) {
            defaultSeekbarStyle.LJIIIZ = i;
        }
    }

    public final void LJJIJ(int i) {
        SeekbarConfig dragSeekbarStyle = this.LIZIZ.getSeekbarConfig().getDragSeekbarStyle();
        if (dragSeekbarStyle != null) {
            dragSeekbarStyle.LJFF = i;
        }
    }

    public final void LJJIJIIJI(int i) {
        SeekbarConfig dragSeekbarStyle = this.LIZIZ.getSeekbarConfig().getDragSeekbarStyle();
        if (dragSeekbarStyle != null) {
            dragSeekbarStyle.LJII = i;
        }
    }

    public final void LJJIJIIJIL(int i) {
        SeekbarConfig dragSeekbarStyle = this.LIZIZ.getSeekbarConfig().getDragSeekbarStyle();
        if (dragSeekbarStyle != null) {
            dragSeekbarStyle.LJIIIIZZ = i;
        }
    }

    public final void LJJIJIL(int i) {
        SeekbarConfig dragSeekbarStyle = this.LIZIZ.getSeekbarConfig().getDragSeekbarStyle();
        if (dragSeekbarStyle != null) {
            dragSeekbarStyle.LJIIIZ = i;
        }
    }

    public final void LJJIJL(int i) {
        SeekbarConfig dragSeekbarStyle = this.LIZIZ.getSeekbarConfig().getDragSeekbarStyle();
        if (dragSeekbarStyle != null) {
            dragSeekbarStyle.LJI = i;
        }
    }

    public final void LJJJJ(boolean z) {
        this.LIZIZ.getSeekbarConfig().LIZJ = z;
    }

    public final void LJJJJJL(int i) {
        TimeDescConfig timeDescConfig = this.LIZIZ.getTimeDescConfig();
        if (timeDescConfig != null) {
            timeDescConfig.a = Integer.valueOf(i);
        }
    }

    public final void LJJJJLI(Pair size) {
        Intrinsics.checkNotNullParameter(size, "size");
        TimeDescConfig timeDescConfig = this.LIZIZ.getTimeDescConfig();
        if (timeDescConfig != null) {
            timeDescConfig.f = size;
        }
    }

    public C1682540tmD(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ = System.currentTimeMillis();
        this.LIZIZ = new OSeekbarConfig();
        this.LIZJ = -1;
    }

    public final void LIZ(int i) {
        BackgroundConfig backgroundConfig;
        SeekbarConfig activeSeekbarStyle = this.LIZIZ.getSeekbarConfig().getActiveSeekbarStyle();
        if (activeSeekbarStyle != null && (backgroundConfig = activeSeekbarStyle.getBackgroundConfig()) != null) {
            backgroundConfig.setAlpha(i);
        }
    }

    public final void LIZIZ(int i) {
        BackgroundConfig backgroundConfig;
        SeekbarConfig activeSeekbarStyle = this.LIZIZ.getSeekbarConfig().getActiveSeekbarStyle();
        if (activeSeekbarStyle != null && (backgroundConfig = activeSeekbarStyle.getBackgroundConfig()) != null) {
            backgroundConfig.setColor(i);
        }
    }

    public final void LJFF(int i) {
        ProgressConfig progressConfig;
        SeekbarConfig activeSeekbarStyle = this.LIZIZ.getSeekbarConfig().getActiveSeekbarStyle();
        if (activeSeekbarStyle != null && (progressConfig = activeSeekbarStyle.getProgressConfig()) != null) {
            progressConfig.setAlpha(i);
        }
    }

    public final void LJI(int i) {
        ProgressConfig progressConfig;
        SeekbarConfig activeSeekbarStyle = this.LIZIZ.getSeekbarConfig().getActiveSeekbarStyle();
        if (activeSeekbarStyle != null && (progressConfig = activeSeekbarStyle.getProgressConfig()) != null) {
            progressConfig.setColor(i);
        }
    }

    public final void LJIIIZ(int i) {
        ThumbConfig thumbConfig;
        SeekbarConfig activeSeekbarStyle = this.LIZIZ.getSeekbarConfig().getActiveSeekbarStyle();
        if (activeSeekbarStyle != null && (thumbConfig = activeSeekbarStyle.getThumbConfig()) != null) {
            thumbConfig.setColor(i);
        }
    }

    public final void LJIIJ(int i) {
        ThumbConfig thumbConfig;
        SeekbarConfig activeSeekbarStyle = this.LIZIZ.getSeekbarConfig().getActiveSeekbarStyle();
        if (activeSeekbarStyle != null && (thumbConfig = activeSeekbarStyle.getThumbConfig()) != null) {
            thumbConfig.LIZJ = i;
        }
    }

    public final void LJIIL(QIPresenter presenter) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        ((ArrayList) this.LIZIZ.getSeekbarConfig().LJIIJ).add(presenter);
    }

    public final void LJIIZILJ(AbsSeekBarDrawer drawer) {
        ChapterConfig chapterConfig;
        Intrinsics.checkNotNullParameter(drawer, "drawer");
        OSeekbarConfig oSeekbarConfig = this.LIZIZ;
        if (oSeekbarConfig != null && (chapterConfig = oSeekbarConfig.getChapterConfig()) != null) {
            chapterConfig.g = drawer;
        }
    }

    public final void LJIJ(int i) {
        BackgroundConfig backgroundConfig;
        SeekbarConfig defaultSeekbarStyle = this.LIZIZ.getSeekbarConfig().getDefaultSeekbarStyle();
        if (defaultSeekbarStyle != null && (backgroundConfig = defaultSeekbarStyle.getBackgroundConfig()) != null) {
            backgroundConfig.setAlpha(i);
        }
    }

    public final void LJIJI(int i) {
        BackgroundConfig backgroundConfig;
        SeekbarConfig defaultSeekbarStyle = this.LIZIZ.getSeekbarConfig().getDefaultSeekbarStyle();
        if (defaultSeekbarStyle != null && (backgroundConfig = defaultSeekbarStyle.getBackgroundConfig()) != null) {
            backgroundConfig.setColor(i);
        }
    }

    public final void LJJI(int i) {
        ProgressConfig progressConfig;
        SeekbarConfig defaultSeekbarStyle = this.LIZIZ.getSeekbarConfig().getDefaultSeekbarStyle();
        if (defaultSeekbarStyle != null && (progressConfig = defaultSeekbarStyle.getProgressConfig()) != null) {
            progressConfig.setAlpha(i);
        }
    }

    public final void LJJIFFI(int i) {
        ProgressConfig progressConfig;
        SeekbarConfig defaultSeekbarStyle = this.LIZIZ.getSeekbarConfig().getDefaultSeekbarStyle();
        if (defaultSeekbarStyle != null && (progressConfig = defaultSeekbarStyle.getProgressConfig()) != null) {
            progressConfig.setColor(i);
        }
    }

    public final void LJJII(int i) {
        C1682590tmI c1682590tmI;
        SeekbarConfig defaultSeekbarStyle = this.LIZIZ.getSeekbarConfig().getDefaultSeekbarStyle();
        if (defaultSeekbarStyle != null && (c1682590tmI = defaultSeekbarStyle.LIZJ) != null) {
            c1682590tmI.LIZIZ = i;
        }
    }

    public final void LJJIIJ(int i) {
        ThumbConfig thumbConfig;
        SeekbarConfig defaultSeekbarStyle = this.LIZIZ.getSeekbarConfig().getDefaultSeekbarStyle();
        if (defaultSeekbarStyle != null && (thumbConfig = defaultSeekbarStyle.getThumbConfig()) != null) {
            thumbConfig.setColor(i);
        }
    }

    public final void LJJIIJZLJL(int i) {
        ThumbConfig thumbConfig;
        SeekbarConfig defaultSeekbarStyle = this.LIZIZ.getSeekbarConfig().getDefaultSeekbarStyle();
        if (defaultSeekbarStyle != null && (thumbConfig = defaultSeekbarStyle.getThumbConfig()) != null) {
            thumbConfig.LIZJ = i;
        }
    }

    public final void LJJIIZI(int i) {
        BackgroundConfig backgroundConfig;
        SeekbarConfig dragSeekbarStyle = this.LIZIZ.getSeekbarConfig().getDragSeekbarStyle();
        if (dragSeekbarStyle != null && (backgroundConfig = dragSeekbarStyle.getBackgroundConfig()) != null) {
            backgroundConfig.setColor(i);
        }
    }

    public final void LJJIJLIJ(int i) {
        ProgressConfig progressConfig;
        SeekbarConfig dragSeekbarStyle = this.LIZIZ.getSeekbarConfig().getDragSeekbarStyle();
        if (dragSeekbarStyle != null && (progressConfig = dragSeekbarStyle.getProgressConfig()) != null) {
            progressConfig.setAlpha(i);
        }
    }

    public final void LJJIL(int i) {
        ProgressConfig progressConfig;
        SeekbarConfig dragSeekbarStyle = this.LIZIZ.getSeekbarConfig().getDragSeekbarStyle();
        if (dragSeekbarStyle != null && (progressConfig = dragSeekbarStyle.getProgressConfig()) != null) {
            progressConfig.setColor(i);
        }
    }

    public final void LJJJ(int i) {
        ThumbConfig thumbConfig;
        SeekbarConfig dragSeekbarStyle = this.LIZIZ.getSeekbarConfig().getDragSeekbarStyle();
        if (dragSeekbarStyle != null && (thumbConfig = dragSeekbarStyle.getThumbConfig()) != null) {
            thumbConfig.setColor(i);
        }
    }

    public final void LJJJI(int i) {
        ThumbConfig thumbConfig;
        SeekbarConfig dragSeekbarStyle = this.LIZIZ.getSeekbarConfig().getDragSeekbarStyle();
        if (dragSeekbarStyle != null && (thumbConfig = dragSeekbarStyle.getThumbConfig()) != null) {
            thumbConfig.LIZJ = i;
        }
    }

    public static OSeekbarUIModule LJIILJJIL(C1682540tmD c1682540tmD) {
        OSeekbarUIModule oSeekbarUIModule = new OSeekbarUIModule(c1682540tmD.LIZJ, null, c1682540tmD.LIZIZ);
        long j = c1682540tmD.LIZ;
        long jCurrentTimeMillis = System.currentTimeMillis() - j;
        if (j > 0) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("duration", jCurrentTimeMillis);
            eventMapBuilderNewBuilder.appendParam("type", "only_seekbar");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("o_seekbar_container_build_event", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.o.oseekbar.mob.OSeekbarPerformanceMobUtil", "com.ss.android.ugc.aweme.o.oseekbar.mob.OSeekbarPerformanceMobUtil", "mobOSeekbarUIModule", "(J)V", "0");
        }
        return oSeekbarUIModule;
    }

    public final void LJJJJL(float f, int i) {
        TimeDescConfig timeDescConfig = this.LIZIZ.getTimeDescConfig();
        if (timeDescConfig != null) {
            timeDescConfig.b = TuplesKt.to(Float.valueOf(f), Integer.valueOf(i));
        }
    }

    public final void LJJJJLL(float f, int i) {
        TimeDescConfig timeDescConfig = this.LIZIZ.getTimeDescConfig();
        if (timeDescConfig != null) {
            timeDescConfig.d = TuplesKt.to(Float.valueOf(f), Integer.valueOf(i));
        }
    }

    public final void LJIIJJI(int i, int i2) {
        ThumbConfig thumbConfig;
        ThumbConfig thumbConfig2;
        SeekbarConfig activeSeekbarStyle = this.LIZIZ.getSeekbarConfig().getActiveSeekbarStyle();
        if (activeSeekbarStyle != null && (thumbConfig2 = activeSeekbarStyle.getThumbConfig()) != null) {
            thumbConfig2.LIZ = i;
        }
        SeekbarConfig activeSeekbarStyle2 = this.LIZIZ.getSeekbarConfig().getActiveSeekbarStyle();
        if (activeSeekbarStyle2 != null && (thumbConfig = activeSeekbarStyle2.getThumbConfig()) != null) {
            thumbConfig.LIZIZ = i2;
        }
    }

    public final void LJJIIZ(int i, int i2) {
        ThumbConfig thumbConfig;
        ThumbConfig thumbConfig2;
        SeekbarConfig defaultSeekbarStyle = this.LIZIZ.getSeekbarConfig().getDefaultSeekbarStyle();
        if (defaultSeekbarStyle != null && (thumbConfig2 = defaultSeekbarStyle.getThumbConfig()) != null) {
            thumbConfig2.LIZ = i;
        }
        SeekbarConfig defaultSeekbarStyle2 = this.LIZIZ.getSeekbarConfig().getDefaultSeekbarStyle();
        if (defaultSeekbarStyle2 != null && (thumbConfig = defaultSeekbarStyle2.getThumbConfig()) != null) {
            thumbConfig.LIZIZ = i2;
        }
    }

    public final void LJJJIL(int i, int i2) {
        ThumbConfig thumbConfig;
        ThumbConfig thumbConfig2;
        SeekbarConfig dragSeekbarStyle = this.LIZIZ.getSeekbarConfig().getDragSeekbarStyle();
        if (dragSeekbarStyle != null && (thumbConfig2 = dragSeekbarStyle.getThumbConfig()) != null) {
            thumbConfig2.LIZ = i;
        }
        SeekbarConfig dragSeekbarStyle2 = this.LIZIZ.getSeekbarConfig().getDragSeekbarStyle();
        if (dragSeekbarStyle2 != null && (thumbConfig = dragSeekbarStyle2.getThumbConfig()) != null) {
            thumbConfig.LIZIZ = i2;
        }
    }

    public static void LJJJJJ(C1682540tmD c1682540tmD, int i, int i2, int i3) {
        if ((i3 & 1) != 0) {
            i = -1;
        }
        if ((i3 & 2) != 0) {
            i2 = -1;
        }
        TimeDescConfig timeDescConfig = c1682540tmD.LIZIZ.getTimeDescConfig();
        if (timeDescConfig != null) {
            timeDescConfig.h = TuplesKt.to(Integer.valueOf(i), Integer.valueOf(i2));
        }
    }
}
