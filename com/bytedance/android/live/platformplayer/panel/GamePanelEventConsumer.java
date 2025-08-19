package com.bytedance.android.live.platformplayer.panel;

import X.C07F3;
import X.C1HHH;
import X.C2571509vi;
import com.bytedance.android.live.core.utils.ScreenUtils;
import com.bytedance.android.live.platformplayer.model.LivePanelEvent;
import com.bytedance.android.live.platformplayer.model.LivePanelType;
import com.bytedance.android.livesdkapi.model.GameOpenPanelContentAdapterConfig;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS349S0000000_51;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes48.dex */
public final class GamePanelEventConsumer implements C1HHH {
    public Pair<? extends LivePanelType, String> LIZ;
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS349S0000000_51.get$arr$(5));

    @Override // X.C1HHH
    public final boolean LIZIZ(LivePanelType panelType, boolean z) {
        Intrinsics.checkNotNullParameter(panelType, "panelType");
        return false;
    }

    @Override // X.C1HHH
    public final void clear() {
        this.LIZ = null;
    }

    @Override // X.C1HHH
    public final boolean LIZ(LivePanelEvent panelEvent, C2571509vi c2571509vi, boolean z) {
        String str;
        String second;
        LivePanelType first;
        List<String> blockUrlPanelList;
        List<String> blockUrlPanelList2;
        Intrinsics.checkNotNullParameter(panelEvent, "panelEvent");
        if (!((GameOpenPanelContentAdapterConfig) this.LIZIZ.getValue()).getSwitch()) {
            return false;
        }
        StreamAutoAdapterService streamAutoAdapterService = StreamAutoAdapterService.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GamePanelEventConsumer receive ");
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
        if (z && (!((GameOpenPanelContentAdapterConfig) this.LIZIZ.getValue()).getLandscapeAdapt() || panelEvent.LIZ != LivePanelType.INPUT)) {
            return false;
        }
        Object second2 = null;
        if (!z) {
            List<String> panelList = ((GameOpenPanelContentAdapterConfig) this.LIZIZ.getValue()).getPanelList();
            if (panelList != null && panelList.contains(panelEvent.LIZ.getIdentifier())) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("panelEvent：");
                sb2.append(panelEvent.LIZ.getIdentifier());
                sb2.append(" in config panelList");
                streamAutoAdapterService.LJ(StringBuilderCache.release(sb2));
                LivePanelType livePanelType = panelEvent.LIZ;
                LivePanelType livePanelType2 = LivePanelType.UN_KNOW;
                if (livePanelType == livePanelType2 && livePanelType == livePanelType2 && panelEvent.LJIIIIZZ.length() != 0 && (blockUrlPanelList = ((GameOpenPanelContentAdapterConfig) this.LIZIZ.getValue()).getBlockUrlPanelList()) != null && !blockUrlPanelList.isEmpty() && (blockUrlPanelList2 = ((GameOpenPanelContentAdapterConfig) this.LIZIZ.getValue()).getBlockUrlPanelList()) != null) {
                    for (String str2 : blockUrlPanelList2) {
                        if (str2.length() > 0 && StringsKt__StringsKt.contains$default((CharSequence) panelEvent.LJIIIIZZ, (CharSequence) str2, false, 2, (Object) null)) {
                            StreamAutoAdapterService streamAutoAdapterService2 = StreamAutoAdapterService.a;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("panelEvent：");
                            sb3.append(panelEvent.LIZ.getIdentifier());
                            sb3.append(" path filter");
                            streamAutoAdapterService2.LJ(StringBuilderCache.release(sb3));
                            return false;
                        }
                    }
                }
                if (panelEvent.LIZJ >= ScreenUtils.getScreenHeight() * 0.8d) {
                    StreamAutoAdapterService streamAutoAdapterService3 = StreamAutoAdapterService.a;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("panelEvent：");
                    sb4.append(panelEvent.LIZ.getIdentifier());
                    sb4.append(" height filter");
                    streamAutoAdapterService3.LJ(StringBuilderCache.release(sb4));
                    return false;
                }
            } else {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("panelEvent：");
                sb5.append(panelEvent.LIZ.getIdentifier());
                sb5.append(" not in config panelList");
                streamAutoAdapterService.LJ(StringBuilderCache.release(sb5));
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("panelEvent：");
                sb6.append(panelEvent.LIZ.getIdentifier());
                sb6.append(" type filter");
                streamAutoAdapterService.LJ(StringBuilderCache.release(sb6));
                return false;
            }
        }
        Pair<? extends LivePanelType, String> pair = this.LIZ;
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
                StreamAutoAdapterService streamAutoAdapterService4 = StreamAutoAdapterService.a;
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append("auto adapter failed. ");
                Pair<? extends LivePanelType, String> pair3 = this.LIZ;
                if (pair3 != null) {
                    second2 = pair3.getFirst();
                }
                sb7.append(second2);
                sb7.append(" has open, not handle ");
                sb7.append(panelEvent.LIZ);
                sb7.append('_');
                sb7.append(panelEvent.LIZIZ);
                streamAutoAdapterService4.LJ(StringBuilderCache.release(sb7));
                return false;
            }
            if (Intrinsics.areEqual(panelEvent.LIZIZ, "open")) {
                StreamAutoAdapterService streamAutoAdapterService5 = StreamAutoAdapterService.a;
                StringBuilder sb8 = StringBuilderCache.get();
                sb8.append("auto adapter failed. not handle ");
                Pair<? extends LivePanelType, String> pair4 = this.LIZ;
                if (pair4 != null) {
                    second2 = pair4.getFirst();
                }
                sb8.append(second2);
                sb8.append(" second open.");
                streamAutoAdapterService5.LJ(StringBuilderCache.release(sb8));
                return false;
            }
        } else {
            C07F3.LIZLLL().getClass();
            int i = C07F3.LJII;
            if (i > 1) {
                StreamAutoAdapterService streamAutoAdapterService6 = StreamAutoAdapterService.a;
                StringBuilder sb9 = StringBuilderCache.get();
                sb9.append("cur has ");
                sb9.append(i);
                sb9.append(" dialog show, filter ");
                sb9.append(panelEvent.LIZ);
                sb9.append(" panel stream adapter");
                streamAutoAdapterService6.LJ(StringBuilderCache.release(sb9));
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
        this.LIZ = new Pair<>(panelEvent.LIZ, panelEvent.LIZIZ);
        return true;
    }
}
