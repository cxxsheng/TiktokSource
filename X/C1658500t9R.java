package X;

import com.ss.android.ugc.aweme.familiar.feed.api.pinch.VideoPinchConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0t9R, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1658500t9R {
    public static C1658270t94 LIZ(VideoPinchConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        C1658270t94 c1658270t94 = new C1658270t94();
        c1658270t94.LJII = config.getAweme();
        c1658270t94.LJ = config.getEventType();
        c1658270t94.LJIIL = config.getFromPage();
        c1658270t94.LJFF = config.getPageType();
        c1658270t94.LJI = config.getPreviousPage();
        c1658270t94.LJIJ = config.getAwemeFromPage();
        c1658270t94.LJJIIJZLJL = config.isPlaying();
        c1658270t94.LJIIIIZZ = config.getOriginView();
        c1658270t94.LJIIIZ = config.getPinchViewContainer();
        c1658270t94.LJIL = config.getEnablePinch();
        c1658270t94.LJIJJ = config.getSupportStableView();
        config.getEnablePinchPage();
        c1658270t94.LJJ = config.getClipChildrenOnAnimationEnd();
        c1658270t94.LJJI = config.isInStoryStartPosition();
        c1658270t94.LIZ = config.getActivity();
        c1658270t94.LIZIZ = config.getFragment();
        config.getPinchContext();
        config.getVideoContext();
        c1658270t94.LJJIJIIJIL = config.getImageContext();
        c1658270t94.LJJII = config.getSlidesPosition();
        c1658270t94.LJJIFFI = config.getSlidesPinchCallback();
        c1658270t94.LJJIIJ = config.isStoryItemMode();
        c1658270t94.LJJIIZI = config.getEnablePinchInVideoClip();
        c1658270t94.LJJIJ = config.isVideoClip();
        c1658270t94.LJJIJIIJI = config.getSlidesEnterFrom();
        c1658270t94.LJJIJLIJ = config.getPinchBgColor();
        return c1658270t94;
    }
}
