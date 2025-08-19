package com.alibaba.gaiax.api;

import com.alibaba.gaiax.model.GXTrack;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public interface GXITrackListener {

    public static final class DefaultImpls {
        public static void onManualClickTrackEvent(GXITrackListener gXITrackListener, GXTrack gxTrack) {
            Intrinsics.checkNotNullParameter(gxTrack, "gxTrack");
        }

        public static void onManualExposureTrackEvent(GXITrackListener gXITrackListener, GXTrack gxTrack) {
            Intrinsics.checkNotNullParameter(gxTrack, "gxTrack");
        }

        public static void onTrackEvent(GXITrackListener gXITrackListener, GXTrack gxTrack) {
            Intrinsics.checkNotNullParameter(gxTrack, "gxTrack");
        }
    }

    void onManualClickTrackEvent(GXTrack gXTrack);

    void onManualExposureTrackEvent(GXTrack gXTrack);

    void onTrackEvent(GXTrack gXTrack);
}
