package com.bytedance.android.live.broadcastgame.opengame.service;

import X.C1428370nAG;
import X.C1458540nwv;
import X.C1476930oQa;
import X.C1476940oQb;
import X.C941030aUE;
import X.InterfaceC1466590o9u;
import X.InterfaceC1466620o9x;
import X.InterfaceC1466690oA4;
import Y.AConsumerS117S0100000_30;
import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ComponentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.android.live.broadcastgame.api.openplatform.PluginType;
import com.bytedance.android.live.broadcastgame.opengame.message.ReviewApi;
import com.bytedance.android.live.broadcastgame.opengame.network.LiveOpenGameClient;
import com.bytedance.android.live.broadcastgame.opengame.runtime.PluginContext;
import com.bytedance.android.live.broadcastgame.opengame.service.PanelStateReportService;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes25.dex */
public final class PanelStateReportService implements InterfaceC1466690oA4, InterfaceC1466620o9x, InterfaceC1466590o9u {
    public final PluginContext a;
    public final Lazy b;
    public final Lazy c;
    public boolean d;
    public final Lazy e;
    public final C1476930oQa f;

    @Override // X.InterfaceC1466590o9u
    public final void fail(String error) {
        Intrinsics.checkNotNullParameter(error, "error");
    }

    @Override // X.InterfaceC1466590o9u
    public final void launch() {
    }

    @Override // X.InterfaceC1466620o9x
    public final void onBackPressed() {
    }

    @Override // X.InterfaceC1466620o9x
    public final void onPanelCancel() {
    }

    @Override // X.InterfaceC1466620o9x
    public final void onPanelFromLockScreen() {
    }

    @Override // X.InterfaceC1466690oA4
    public final void onServiceInit() {
    }

    @Override // X.InterfaceC1466590o9u
    public final void start() {
    }

    @Override // X.InterfaceC1466590o9u
    public final void hide() {
        LIZ();
    }

    @Override // X.InterfaceC1466590o9u
    public final void stop() {
        LIZ();
    }

    public static final class PanelState {
        public final String LIZ;
        public final long LIZIZ;
        public EnumC0068PanelState LIZJ;

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* renamed from: com.bytedance.android.live.broadcastgame.opengame.service.PanelStateReportService$PanelState$PanelState, reason: collision with other inner class name */
        public static final class EnumC0068PanelState {
            public static final /* synthetic */ EnumEntries $ENTRIES;
            public static final /* synthetic */ EnumC0068PanelState[] $VALUES;
            public static final EnumC0068PanelState Hide;
            public static final EnumC0068PanelState Show;

            public static EnumEntries<EnumC0068PanelState> getEntries() {
                return $ENTRIES;
            }

            public static EnumC0068PanelState[] values() {
                return (EnumC0068PanelState[]) $VALUES.clone();
            }

            static {
                EnumC0068PanelState enumC0068PanelState = new EnumC0068PanelState("Show", 0);
                Show = enumC0068PanelState;
                EnumC0068PanelState enumC0068PanelState2 = new EnumC0068PanelState("Hide", 1);
                Hide = enumC0068PanelState2;
                EnumC0068PanelState[] enumC0068PanelStateArr = {enumC0068PanelState, enumC0068PanelState2};
                $VALUES = enumC0068PanelStateArr;
                $ENTRIES = EnumEntriesKt.enumEntries(enumC0068PanelStateArr);
            }

            public static EnumC0068PanelState valueOf(String str) {
                return (EnumC0068PanelState) Enum.valueOf(EnumC0068PanelState.class, str);
            }

            public EnumC0068PanelState(String str, int i) {
            }
        }

        public final Disposable LIZ(EnumC0068PanelState enumC0068PanelState) {
            Observable<C941030aUE<Object>> observableReportPanelShow;
            if (!StringsKt__StringsKt.isBlank(this.LIZ) && this.LIZIZ > 0 && this.LIZJ != enumC0068PanelState) {
                this.LIZJ = enumC0068PanelState;
                int i = C1476940oQb.LIZ[enumC0068PanelState.ordinal()];
                if (i != 1) {
                    if (i == 2) {
                        Lazy<LiveOpenGameClient> lazy = LiveOpenGameClient.LIZLLL;
                        observableReportPanelShow = ((ReviewApi) C1458540nwv.LIZ().LIZ(ReviewApi.class)).reportPanelHide(this.LIZ, this.LIZIZ);
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    Lazy<LiveOpenGameClient> lazy2 = LiveOpenGameClient.LIZLLL;
                    observableReportPanelShow = ((ReviewApi) C1458540nwv.LIZ().LIZ(ReviewApi.class)).reportPanelShow(this.LIZ, this.LIZIZ);
                }
                return observableReportPanelShow.subscribe(new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(131), 292), new AConsumerS117S0100000_30((Function1) new ALambdaS899S0100000_15(enumC0068PanelState, 72), 292));
            }
            return null;
        }

        public PanelState(String appId, long j) {
            Intrinsics.checkNotNullParameter(appId, "appId");
            this.LIZ = appId;
            this.LIZIZ = j;
            this.LIZJ = EnumC0068PanelState.Hide;
        }
    }

    public final void LIZ() {
        PanelState panelState = (PanelState) this.e.getValue();
        panelState.getClass();
        panelState.LIZ(PanelState.EnumC0068PanelState.Hide);
    }

    @Override // X.InterfaceC1466620o9x
    public final void onPanelCreate() {
        if (this.a.getPluginType() == PluginType.LYNX || this.a.getPluginType() == PluginType.SONIC_GAME) {
            Context context = this.a.getContext();
            if ((context instanceof AppCompatActivity) && context != null) {
                ((ComponentActivity) context).getLifecycle().addObserver(this.f);
            }
        }
    }

    @Override // X.InterfaceC1466620o9x
    public final void onPanelInternalDestroy() {
        if (this.a.getPluginType() == PluginType.LYNX || this.a.getPluginType() == PluginType.SONIC_GAME) {
            Context context = this.a.getContext();
            if ((context instanceof AppCompatActivity) && context != null) {
                ((ComponentActivity) context).getLifecycle().removeObserver(this.f);
            }
        }
        LIZ();
    }

    @Override // X.InterfaceC1466590o9u
    public final void show(Map<String, String> map) {
        PanelState panelState = (PanelState) this.e.getValue();
        panelState.getClass();
        panelState.LIZ(PanelState.EnumC0068PanelState.Show);
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.0oQa] */
    public PanelStateReportService(PluginContext pluginContext) {
        Intrinsics.checkNotNullParameter(pluginContext, "pluginContext");
        new C1428370nAG();
        this.a = pluginContext;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 398));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 400));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 399));
        this.f = new ByteXGenericLifecycleObserver() { // from class: X.0oQa
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_STOP) {
                    onStop();
                } else if (event == Lifecycle.Event.ON_RESUME) {
                    onResume();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
            public final void onResume() {
                PanelStateReportService panelStateReportService = this.a;
                if (panelStateReportService.d) {
                    panelStateReportService.d = false;
                    PanelStateReportService.PanelState panelState = (PanelStateReportService.PanelState) panelStateReportService.e.getValue();
                    panelState.getClass();
                    panelState.LIZ(PanelStateReportService.PanelState.EnumC0068PanelState.Show);
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
            public final void onStop() {
                if (((PanelStateReportService.PanelState) this.a.e.getValue()).LIZJ == PanelStateReportService.PanelState.EnumC0068PanelState.Show) {
                    PanelStateReportService panelStateReportService = this.a;
                    panelStateReportService.d = true;
                    panelStateReportService.LIZ();
                }
            }
        };
    }
}
