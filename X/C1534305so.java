package X;

import com.bytedance.android.live.core.cmc.CMCIdentifyGen;
import com.bytedance.android.live.core.utils.GlobalHandler;
import com.bytedance.android.livesdk.config.LiveDescriptorLoadConfig;
import com.bytedance.android.livesdk.config.LoadStrategyConfig;
import com.bytedance.android.livesdk.widget.schedule.v2.AbsLiveWidgetLoadTaskScheduler;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05so, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1534305so {
    public final LoadStrategyConfig LIZ;
    public final C069X LIZIZ;
    public final InterfaceC1144304Sw<C1544805uV> LIZJ;

    public final AbsLiveWidgetLoadTaskScheduler LIZ() {
        String loadStrategy;
        LoadStrategyConfig loadStrategyConfig = this.LIZ;
        if (loadStrategyConfig != null) {
            loadStrategy = loadStrategyConfig.getLoadStrategy();
        } else {
            loadStrategy = null;
        }
        LiveDescriptorLoadConfig.Companion companion = LiveDescriptorLoadConfig.Companion;
        if (Intrinsics.areEqual(loadStrategy, companion.getLOAD_STRATEGY_IN_ORDER())) {
            final C069X c069x = this.LIZIZ;
            final InterfaceC1144304Sw<C1544805uV> interfaceC1144304Sw = this.LIZJ;
            final LoadStrategyConfig loadStrategyConfig2 = this.LIZ;
            return new AbsLiveWidgetLoadTaskScheduler(interfaceC1144304Sw, loadStrategyConfig2, c069x) { // from class: X.069T
                public final C069X LJIL;
                public final InterfaceC1144304Sw<C1544805uV> LJJ;
                public final LoadStrategyConfig LJJI;
                public long LJJIFFI;

                @Override // com.bytedance.android.livesdk.widget.schedule.v2.AbsLiveWidgetLoadTaskScheduler, com.bytedance.android.livesdk.widget.schedule.api.ILiveWidgetLoadTaskScheduler
                public final void onAllWidgetLoaded() {
                }

                @Override // com.bytedance.android.livesdk.widget.schedule.v2.AbsLiveWidgetLoadTaskScheduler, com.bytedance.android.livesdk.widget.schedule.api.ILiveWidgetLoadTaskScheduler
                public final void onDestroy() {
                    super.onDestroy();
                    C1572105yu.LIZJ("onDestroy");
                }

                @Override // com.bytedance.android.livesdk.widget.schedule.v2.AbsLiveWidgetLoadTaskScheduler, com.bytedance.android.livesdk.widget.schedule.api.ILiveWidgetLoadTaskScheduler
                public final void onContinueShow() {
                    if (this.LJIL.checkCanLoad() && (!this.LJII)) {
                        super.onContinueShow();
                        C1572105yu.LIZJ("onContinueShow");
                        LIZLLL();
                    }
                }

                @Override // com.bytedance.android.livesdk.widget.schedule.api.ILiveWidgetLoadTaskScheduler
                public final void onP0WidgetLoaded() {
                    if (this.LJIL.checkCanLoad() && (!this.LJII)) {
                        this.LJFF = true;
                        this.LJJIFFI = System.currentTimeMillis();
                        LIZLLL();
                    }
                }

                @Override // com.bytedance.android.livesdk.widget.schedule.v2.AbsLiveWidgetLoadTaskScheduler, com.bytedance.android.livesdk.widget.schedule.api.ILiveWidgetLoadTaskScheduler
                public final void onP1WidgetLoaded() {
                    long loadP2DelayTime;
                    if (this.LJIL.checkCanLoad() && (!this.LJII)) {
                        LoadStrategyConfig loadStrategyConfig3 = this.LJJI;
                        if (loadStrategyConfig3 != null) {
                            loadP2DelayTime = loadStrategyConfig3.getLoadP2DelayTime();
                        } else {
                            loadP2DelayTime = 0;
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("post p2LoadTask, delayTime=");
                        sb.append(loadP2DelayTime);
                        C1572105yu.LIZJ(StringBuilderCache.release(sb));
                        GlobalHandler.postDelayed(CMCIdentifyGen.genRoomIdentify(this.LJIIIIZZ), this.LJIILLIIL, loadP2DelayTime);
                    }
                }

                @Override // com.bytedance.android.livesdk.widget.schedule.v2.AbsLiveWidgetLoadTaskScheduler, com.bytedance.android.livesdk.widget.schedule.api.ILiveWidgetLoadTaskScheduler
                public final void onP2WidgetLoaded() {
                    long loadOtherDelayTime;
                    if (this.LJIL.checkCanLoad() && (!this.LJII)) {
                        LoadStrategyConfig loadStrategyConfig3 = this.LJJI;
                        if (loadStrategyConfig3 != null) {
                            loadOtherDelayTime = loadStrategyConfig3.getLoadOtherDelayTime();
                        } else {
                            loadOtherDelayTime = 0;
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("post otherLoadTask, delayTime=");
                        sb.append(loadOtherDelayTime);
                        C1572105yu.LIZJ(StringBuilderCache.release(sb));
                        GlobalHandler.postDelayed(CMCIdentifyGen.genRoomIdentify(this.LJIIIIZZ), this.LJIJ, loadOtherDelayTime);
                    }
                }

                @Override // com.bytedance.android.livesdk.widget.schedule.v2.AbsLiveWidgetLoadTaskScheduler, com.bytedance.android.livesdk.widget.schedule.api.ILiveWidgetLoadTaskScheduler
                public final void onPartShow() {
                    if (this.LJIL.checkCanLoad() && (!this.LJII)) {
                        super.onPartShow();
                        LoadStrategyConfig loadStrategyConfig3 = this.LJJI;
                        if (loadStrategyConfig3 != null) {
                            long loadP0DelayTime = loadStrategyConfig3.getLoadP0DelayTime();
                            if (loadP0DelayTime != 0) {
                                C1572105yu.LIZJ("onPartShow and postP0Task");
                                GlobalHandler.postDelayed(CMCIdentifyGen.genRoomIdentify(this.LJIIIIZZ), this.LJIIJ, loadP0DelayTime);
                                return;
                            }
                        }
                        C1572105yu.LIZJ("onPartShow and direct loadP0Task");
                        this.LJIIJ.run();
                    }
                }

                @Override // com.bytedance.android.livesdk.widget.schedule.v2.AbsLiveWidgetLoadTaskScheduler, com.bytedance.android.livesdk.widget.schedule.api.ILiveWidgetLoadTaskScheduler
                public final void onDirectCompleteShow() {
                    long loadP0DelayTime;
                    Object obj;
                    if (this.LJIL.checkCanLoad() && (!this.LJII)) {
                        super.onDirectCompleteShow();
                        C1572105yu.LIZJ("onDirectCompletetShow");
                        LoadStrategyConfig loadStrategyConfig3 = this.LJJI;
                        if (loadStrategyConfig3 != null) {
                            loadP0DelayTime = loadStrategyConfig3.getLoadP0DelayTime();
                        } else {
                            loadP0DelayTime = 0;
                        }
                        DataCenter dataCenter = this.LJIIIIZZ;
                        if (dataCenter != null) {
                            obj = dataCenter.get("cmd_anchor_start_live_page_mode", "");
                        } else {
                            obj = null;
                        }
                        if (!Intrinsics.areEqual(obj, "single_page") && loadP0DelayTime != 0) {
                            GlobalHandler.postDelayed(CMCIdentifyGen.genRoomIdentify(this.LJIIIIZZ), this.LJIIJ, loadP0DelayTime);
                        } else {
                            this.LJIIJ.run();
                        }
                    }
                }

                public final void LIZLLL() {
                    long loadP1DelayTime;
                    Long l;
                    if (this.LJIL.checkCanLoad() && (!this.LJII) && this.LJ && this.LJFF) {
                        if (!this.LIZLLL) {
                            this.LJIL.updateP0Widget(this.LJJ.get().LIZ);
                            C1572105yu.LIZJ("update p0Widget");
                        }
                        GlobalHandler.post(CMCIdentifyGen.genRoomIdentify(this.LJIIIIZZ), this.LJIIL);
                        LoadStrategyConfig loadStrategyConfig3 = this.LJJI;
                        long j = 0;
                        if (loadStrategyConfig3 != null) {
                            loadP1DelayTime = loadStrategyConfig3.getLoadP1DelayTime();
                        } else {
                            loadP1DelayTime = 0;
                        }
                        DataCenter dataCenter = this.LJIIIIZZ;
                        if (dataCenter != null && (l = (Long) dataCenter.get("cmd_anchor_p1_widget_delayed_time", (String) 0L)) != null) {
                            long jLongValue = l.longValue();
                            if (jLongValue > 0) {
                                loadP1DelayTime = jLongValue;
                            }
                        }
                        if (loadP1DelayTime > 0 && this.LJJIFFI > 0) {
                            long jCurrentTimeMillis = loadP1DelayTime - (System.currentTimeMillis() - this.LJJIFFI);
                            if (jCurrentTimeMillis > 0) {
                                j = jCurrentTimeMillis;
                            }
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("post p1LoadTask, delayTime=");
                            sb.append(j);
                            C1572105yu.LIZJ(StringBuilderCache.release(sb));
                            GlobalHandler.postDelayed(CMCIdentifyGen.genRoomIdentify(this.LJIIIIZZ), this.LJIILJJIL, j);
                            return;
                        }
                        C1572105yu.LIZJ("post p1LoadTask, delayTime=0");
                        GlobalHandler.post(CMCIdentifyGen.genRoomIdentify(this.LJIIIIZZ), this.LJIILJJIL);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(c069x, interfaceC1144304Sw);
                    Intrinsics.checkNotNullParameter(c069x, "widgetLoadStep");
                    Intrinsics.checkNotNullParameter(interfaceC1144304Sw, "interactionRoomSupplier");
                    this.LJIL = c069x;
                    this.LJJ = interfaceC1144304Sw;
                    this.LJJI = loadStrategyConfig2;
                    this.LJJIFFI = -1L;
                }
            };
        }
        if (Intrinsics.areEqual(loadStrategy, companion.getLOAD_STRATEGY_TOGETHER())) {
            final C069X c069x2 = this.LIZIZ;
            final InterfaceC1144304Sw<C1544805uV> interfaceC1144304Sw2 = this.LIZJ;
            final LoadStrategyConfig loadStrategyConfig3 = this.LIZ;
            return new AbsLiveWidgetLoadTaskScheduler(interfaceC1144304Sw2, loadStrategyConfig3, c069x2) { // from class: X.069U
                public final C069X LJIL;
                public final InterfaceC1144304Sw<C1544805uV> LJJ;
                public final LoadStrategyConfig LJJI;
                public long LJJIFFI;

                @Override // com.bytedance.android.livesdk.widget.schedule.v2.AbsLiveWidgetLoadTaskScheduler, com.bytedance.android.livesdk.widget.schedule.api.ILiveWidgetLoadTaskScheduler
                public final void onDestroy() {
                    super.onDestroy();
                    C1572105yu.LIZLLL("onDestroy");
                }

                @Override // com.bytedance.android.livesdk.widget.schedule.api.ILiveWidgetLoadTaskScheduler
                public final void onP0WidgetLoaded() {
                    if (this.LJIL.checkCanLoad() && (!this.LJII)) {
                        this.LJFF = true;
                        LIZLLL();
                    }
                }

                @Override // com.bytedance.android.livesdk.widget.schedule.v2.AbsLiveWidgetLoadTaskScheduler, com.bytedance.android.livesdk.widget.schedule.api.ILiveWidgetLoadTaskScheduler
                public final void onPartShow() {
                    if (this.LJIL.checkCanLoad() && (!this.LJII)) {
                        this.LJJIFFI = System.currentTimeMillis();
                        super.onPartShow();
                        this.LJIIJ.run();
                    }
                }

                public final void LIZLLL() {
                    if (this.LJIL.checkCanLoad() && (!this.LJII) && this.LJ && this.LJFF && !this.LIZLLL) {
                        this.LJIL.updateP0Widget(this.LJJ.get().LIZ);
                        C1572105yu.LIZLLL("update p0 widget");
                    }
                }

                @Override // com.bytedance.android.livesdk.widget.schedule.v2.AbsLiveWidgetLoadTaskScheduler, com.bytedance.android.livesdk.widget.schedule.api.ILiveWidgetLoadTaskScheduler
                public final void onContinueShow() {
                    if (this.LJIL.checkCanLoad() && (!this.LJII)) {
                        super.onContinueShow();
                        C1572105yu.LIZLLL("onContinueShow");
                        LIZLLL();
                        this.LJIIL.run();
                        LJ();
                    }
                }

                @Override // com.bytedance.android.livesdk.widget.schedule.v2.AbsLiveWidgetLoadTaskScheduler, com.bytedance.android.livesdk.widget.schedule.api.ILiveWidgetLoadTaskScheduler
                public final void onDirectCompleteShow() {
                    if (this.LJIL.checkCanLoad() && (!this.LJII)) {
                        this.LJJIFFI = System.currentTimeMillis();
                        super.onDirectCompleteShow();
                        C1572105yu.LIZLLL("onDirectCompleteShow");
                        this.LJIIJ.run();
                        this.LJIIL.run();
                        LJ();
                    }
                }

                public final void LJ() {
                    long loadP1DelayTime;
                    long loadP2DelayTime;
                    long loadOtherDelayTime;
                    if (this.LJIL.checkCanLoad() && (!this.LJII)) {
                        long jCurrentTimeMillis = System.currentTimeMillis() - this.LJJIFFI;
                        LoadStrategyConfig loadStrategyConfig4 = this.LJJI;
                        long j = 0;
                        if (loadStrategyConfig4 != null) {
                            loadP1DelayTime = loadStrategyConfig4.getLoadP1DelayTime();
                        } else {
                            loadP1DelayTime = 0;
                        }
                        long j2 = loadP1DelayTime - jCurrentTimeMillis;
                        if (j2 <= 0) {
                            j2 = 0;
                        }
                        LoadStrategyConfig loadStrategyConfig5 = this.LJJI;
                        if (loadStrategyConfig5 != null) {
                            loadP2DelayTime = loadStrategyConfig5.getLoadP2DelayTime();
                        } else {
                            loadP2DelayTime = 0;
                        }
                        long j3 = loadP2DelayTime - jCurrentTimeMillis;
                        if (j3 <= 0) {
                            j3 = 0;
                        }
                        LoadStrategyConfig loadStrategyConfig6 = this.LJJI;
                        if (loadStrategyConfig6 != null) {
                            loadOtherDelayTime = loadStrategyConfig6.getLoadOtherDelayTime();
                        } else {
                            loadOtherDelayTime = 0;
                        }
                        long j4 = loadOtherDelayTime - jCurrentTimeMillis;
                        if (j4 > 0) {
                            j = j4;
                        }
                        LJFF(this.LJIILJJIL, j2);
                        LJFF(this.LJIILLIIL, j3);
                        LJFF(this.LJIJ, j);
                    }
                }

                public final void LJFF(C069W c069w, long j) {
                    if (j == 0) {
                        c069w.run();
                    } else {
                        GlobalHandler.postDelayed(CMCIdentifyGen.genRoomIdentify(this.LJIIIIZZ), c069w, j);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(c069x2, interfaceC1144304Sw2);
                    Intrinsics.checkNotNullParameter(c069x2, "widgetLoadStep");
                    Intrinsics.checkNotNullParameter(interfaceC1144304Sw2, "interactionRoomSupplier");
                    this.LJIL = c069x2;
                    this.LJJ = interfaceC1144304Sw2;
                    this.LJJI = loadStrategyConfig3;
                    this.LJJIFFI = -1L;
                }
            };
        }
        if (Intrinsics.areEqual(loadStrategy, companion.getLOAD_STRATEGY_TRIGGER())) {
            return new C069V(this.LIZJ, this.LIZIZ);
        }
        final C069X c069x3 = this.LIZIZ;
        final InterfaceC1144304Sw<C1544805uV> interfaceC1144304Sw3 = this.LIZJ;
        final LoadStrategyConfig loadStrategyConfig4 = this.LIZ;
        return new AbsLiveWidgetLoadTaskScheduler(interfaceC1144304Sw3, loadStrategyConfig4, c069x3) { // from class: X.069U
            public final C069X LJIL;
            public final InterfaceC1144304Sw<C1544805uV> LJJ;
            public final LoadStrategyConfig LJJI;
            public long LJJIFFI;

            @Override // com.bytedance.android.livesdk.widget.schedule.v2.AbsLiveWidgetLoadTaskScheduler, com.bytedance.android.livesdk.widget.schedule.api.ILiveWidgetLoadTaskScheduler
            public final void onDestroy() {
                super.onDestroy();
                C1572105yu.LIZLLL("onDestroy");
            }

            @Override // com.bytedance.android.livesdk.widget.schedule.api.ILiveWidgetLoadTaskScheduler
            public final void onP0WidgetLoaded() {
                if (this.LJIL.checkCanLoad() && (!this.LJII)) {
                    this.LJFF = true;
                    LIZLLL();
                }
            }

            @Override // com.bytedance.android.livesdk.widget.schedule.v2.AbsLiveWidgetLoadTaskScheduler, com.bytedance.android.livesdk.widget.schedule.api.ILiveWidgetLoadTaskScheduler
            public final void onPartShow() {
                if (this.LJIL.checkCanLoad() && (!this.LJII)) {
                    this.LJJIFFI = System.currentTimeMillis();
                    super.onPartShow();
                    this.LJIIJ.run();
                }
            }

            public final void LIZLLL() {
                if (this.LJIL.checkCanLoad() && (!this.LJII) && this.LJ && this.LJFF && !this.LIZLLL) {
                    this.LJIL.updateP0Widget(this.LJJ.get().LIZ);
                    C1572105yu.LIZLLL("update p0 widget");
                }
            }

            @Override // com.bytedance.android.livesdk.widget.schedule.v2.AbsLiveWidgetLoadTaskScheduler, com.bytedance.android.livesdk.widget.schedule.api.ILiveWidgetLoadTaskScheduler
            public final void onContinueShow() {
                if (this.LJIL.checkCanLoad() && (!this.LJII)) {
                    super.onContinueShow();
                    C1572105yu.LIZLLL("onContinueShow");
                    LIZLLL();
                    this.LJIIL.run();
                    LJ();
                }
            }

            @Override // com.bytedance.android.livesdk.widget.schedule.v2.AbsLiveWidgetLoadTaskScheduler, com.bytedance.android.livesdk.widget.schedule.api.ILiveWidgetLoadTaskScheduler
            public final void onDirectCompleteShow() {
                if (this.LJIL.checkCanLoad() && (!this.LJII)) {
                    this.LJJIFFI = System.currentTimeMillis();
                    super.onDirectCompleteShow();
                    C1572105yu.LIZLLL("onDirectCompleteShow");
                    this.LJIIJ.run();
                    this.LJIIL.run();
                    LJ();
                }
            }

            public final void LJ() {
                long loadP1DelayTime;
                long loadP2DelayTime;
                long loadOtherDelayTime;
                if (this.LJIL.checkCanLoad() && (!this.LJII)) {
                    long jCurrentTimeMillis = System.currentTimeMillis() - this.LJJIFFI;
                    LoadStrategyConfig loadStrategyConfig42 = this.LJJI;
                    long j = 0;
                    if (loadStrategyConfig42 != null) {
                        loadP1DelayTime = loadStrategyConfig42.getLoadP1DelayTime();
                    } else {
                        loadP1DelayTime = 0;
                    }
                    long j2 = loadP1DelayTime - jCurrentTimeMillis;
                    if (j2 <= 0) {
                        j2 = 0;
                    }
                    LoadStrategyConfig loadStrategyConfig5 = this.LJJI;
                    if (loadStrategyConfig5 != null) {
                        loadP2DelayTime = loadStrategyConfig5.getLoadP2DelayTime();
                    } else {
                        loadP2DelayTime = 0;
                    }
                    long j3 = loadP2DelayTime - jCurrentTimeMillis;
                    if (j3 <= 0) {
                        j3 = 0;
                    }
                    LoadStrategyConfig loadStrategyConfig6 = this.LJJI;
                    if (loadStrategyConfig6 != null) {
                        loadOtherDelayTime = loadStrategyConfig6.getLoadOtherDelayTime();
                    } else {
                        loadOtherDelayTime = 0;
                    }
                    long j4 = loadOtherDelayTime - jCurrentTimeMillis;
                    if (j4 > 0) {
                        j = j4;
                    }
                    LJFF(this.LJIILJJIL, j2);
                    LJFF(this.LJIILLIIL, j3);
                    LJFF(this.LJIJ, j);
                }
            }

            public final void LJFF(C069W c069w, long j) {
                if (j == 0) {
                    c069w.run();
                } else {
                    GlobalHandler.postDelayed(CMCIdentifyGen.genRoomIdentify(this.LJIIIIZZ), c069w, j);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(c069x3, interfaceC1144304Sw3);
                Intrinsics.checkNotNullParameter(c069x3, "widgetLoadStep");
                Intrinsics.checkNotNullParameter(interfaceC1144304Sw3, "interactionRoomSupplier");
                this.LJIL = c069x3;
                this.LJJ = interfaceC1144304Sw3;
                this.LJJI = loadStrategyConfig4;
                this.LJJIFFI = -1L;
            }
        };
    }

    public C1534305so(InterfaceC1144304Sw interactionRoomSupplier, LoadStrategyConfig loadStrategyConfig, C069X widgetLoadStep) {
        Intrinsics.checkNotNullParameter(widgetLoadStep, "widgetLoadStep");
        Intrinsics.checkNotNullParameter(interactionRoomSupplier, "interactionRoomSupplier");
        this.LIZ = loadStrategyConfig;
        this.LIZIZ = widgetLoadStep;
        this.LIZJ = interactionRoomSupplier;
    }
}
