package com.bytedance.android.live.platformplayer.model;

import X.C1621630sBy;
import X.C1A9T;
import android.app.Dialog;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class LivePanelEvent {
    public static final Companion LJIIIZ = new Companion();
    public int LIZJ;
    public long LJI;
    public boolean LJII;
    public LivePanelType LIZ = LivePanelType.UN_KNOW;
    public String LIZIZ = "undefine";
    public WeakReference<Dialog> LIZLLL = new WeakReference<>(null);
    public int LJ = -1;
    public long LJFF = 248;
    public String LJIIIIZZ = "";

    public final void LIZ(LivePanelType livePanelType) {
        Intrinsics.checkNotNullParameter(livePanelType, "<set-?>");
        this.LIZ = livePanelType;
    }

    /* loaded from: classes42.dex */
    public static final class Companion {
        public final int getCustomPanelHeightForAnnie(LivePanelType type) {
            Intrinsics.checkNotNullParameter(type, "type");
            if (C1A9T.LIZ[type.ordinal()] == 1) {
                return (int) (C1621630sBy.LJIL() * 0.4d);
            }
            return 0;
        }

        public final LivePanelType translateToPanelTypeForAnnie(String str) {
            LivePanelType livePanelType = LivePanelType.AUDIENCE_LIST;
            if (!Intrinsics.areEqual(str, livePanelType.getIdentifier())) {
                LivePanelType livePanelType2 = LivePanelType.HOUR_RANK_LIST;
                if (!Intrinsics.areEqual(str, livePanelType2.getIdentifier())) {
                    LivePanelType livePanelType3 = LivePanelType.SHOPPING_RANK_LIST;
                    if (!Intrinsics.areEqual(str, livePanelType3.getIdentifier())) {
                        LivePanelType livePanelType4 = LivePanelType.SHOPPING_CAT;
                        if (!Intrinsics.areEqual(str, livePanelType4.getIdentifier())) {
                            LivePanelType livePanelType5 = LivePanelType.RECOGNITION_CONTAINER;
                            if (!Intrinsics.areEqual(str, livePanelType5.getIdentifier())) {
                                LivePanelType livePanelType6 = LivePanelType.LOTTERY;
                                if (!Intrinsics.areEqual(str, livePanelType6.getIdentifier())) {
                                    LivePanelType livePanelType7 = LivePanelType.PREDICTOR;
                                    if (!Intrinsics.areEqual(str, livePanelType7.getIdentifier())) {
                                        return LivePanelType.UN_KNOW;
                                    }
                                    return livePanelType7;
                                }
                                return livePanelType6;
                            }
                            return livePanelType5;
                        }
                        return livePanelType4;
                    }
                    return livePanelType3;
                }
                return livePanelType2;
            }
            return livePanelType;
        }
    }
}
