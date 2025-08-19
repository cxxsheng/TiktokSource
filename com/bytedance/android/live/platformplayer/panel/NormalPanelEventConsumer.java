package com.bytedance.android.live.platformplayer.panel;

import X.C07F3;
import X.C1HHH;
import X.C2571509vi;
import com.bytedance.android.live.platformplayer.model.LivePanelEvent;
import com.bytedance.android.live.platformplayer.model.LivePanelType;
import com.bytedance.android.livesdkapi.model.StreamAutoAdapterConfig;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class NormalPanelEventConsumer implements C1HHH {
    public Pair<? extends LivePanelType, String> LIZ;
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(395));

    @Override // X.C1HHH
    public final void clear() {
        this.LIZ = null;
    }

    @Override // X.C1HHH
    public final boolean LIZIZ(LivePanelType panelType, boolean z) {
        Intrinsics.checkNotNullParameter(panelType, "panelType");
        if (z) {
            return false;
        }
        Pair<? extends LivePanelType, String> pair = this.LIZ;
        String second = null;
        if (pair != null && panelType == pair.getFirst()) {
            Pair<? extends LivePanelType, String> pair2 = this.LIZ;
            if (pair2 != null) {
                second = pair2.getSecond();
            }
            if (!Intrinsics.areEqual(second, "close")) {
                return true;
            }
        }
        return false;
    }

    @Override // X.C1HHH
    public final boolean LIZ(LivePanelEvent panelEvent, C2571509vi c2571509vi, boolean z) {
        String str;
        LivePanelType livePanelType;
        String second;
        LivePanelType first;
        Intrinsics.checkNotNullParameter(panelEvent, "panelEvent");
        StreamAutoAdapterService streamAutoAdapterService = StreamAutoAdapterService.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("receive ");
        sb.append(panelEvent.LIZ);
        sb.append(" panel ");
        if (Intrinsics.areEqual(panelEvent.LIZIZ, "open")) {
            str = "open";
        } else {
            str = "close";
        }
        sb.append(str);
        sb.append(" event");
        streamAutoAdapterService.LJ(StringBuilderCache.release(sb));
        if (z) {
            return false;
        }
        if (!((StreamAutoAdapterConfig) this.LIZIZ.getValue()).getBlackPanelList().contains(panelEvent.LIZ.getIdentifier()) && (livePanelType = panelEvent.LIZ) != LivePanelType.UN_KNOW && livePanelType != LivePanelType.GAME_DETAIL && livePanelType != LivePanelType.PREDICTOR && livePanelType != LivePanelType.LOTTERY) {
            Pair<? extends LivePanelType, String> pair = this.LIZ;
            Object second2 = null;
            if (pair != null) {
                second = pair.getSecond();
            } else {
                second = null;
            }
            if (Intrinsics.areEqual(second, "open")) {
                Pair<? extends LivePanelType, String> pair2 = this.LIZ;
                if (pair2 != null) {
                    first = pair2.getFirst();
                } else {
                    first = null;
                }
                if (first != panelEvent.LIZ) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("auto adapter failed. ");
                    Pair<? extends LivePanelType, String> pair3 = this.LIZ;
                    if (pair3 != null) {
                        second2 = pair3.getFirst();
                    }
                    sb2.append(second2);
                    sb2.append(" has open, not handle ");
                    sb2.append(panelEvent.LIZ);
                    sb2.append('_');
                    sb2.append(panelEvent.LIZIZ);
                    streamAutoAdapterService.LJ(StringBuilderCache.release(sb2));
                    return false;
                }
                if (Intrinsics.areEqual(panelEvent.LIZIZ, "open")) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("auto adapter failed. not handle ");
                    Pair<? extends LivePanelType, String> pair4 = this.LIZ;
                    if (pair4 != null) {
                        second2 = pair4.getFirst();
                    }
                    sb3.append(second2);
                    sb3.append(" second open.");
                    streamAutoAdapterService.LJ(StringBuilderCache.release(sb3));
                    return false;
                }
            } else {
                C07F3.LIZLLL().getClass();
                int i = C07F3.LJII;
                if (i > 1) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("cur has ");
                    sb4.append(i);
                    sb4.append(" dialog show, filter ");
                    sb4.append(panelEvent.LIZ);
                    sb4.append(" panel stream adapter");
                    streamAutoAdapterService.LJ(StringBuilderCache.release(sb4));
                    return false;
                }
                Pair<? extends LivePanelType, String> pair5 = this.LIZ;
                if (pair5 != null) {
                    second2 = pair5.getSecond();
                }
                if (Intrinsics.areEqual(second2, "close") && Intrinsics.areEqual(panelEvent.LIZIZ, "close")) {
                    return false;
                }
            }
            if (c2571509vi == null) {
                StreamAutoAdapterService.LJFF(panelEvent);
                return false;
            }
            this.LIZ = new Pair<>(panelEvent.LIZ, panelEvent.LIZIZ);
            return true;
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("auto adapter failed. panel ");
        sb5.append(panelEvent.LIZ);
        sb5.append(" in black list!");
        streamAutoAdapterService.LJ(StringBuilderCache.release(sb5));
        return false;
    }
}
