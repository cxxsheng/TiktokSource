package X;

import com.bytedance.ies.ugc.aweme.classroom.lesson.vm.OrientationType;

/* renamed from: X.0WwM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C843590WwM {
    public static OrientationType LIZ(InterfaceC843780Wwf interfaceC843780Wwf) {
        InterfaceC842820Wv7 videoStateInquirer;
        if (interfaceC843780Wwf != null && (videoStateInquirer = interfaceC843780Wwf.getVideoStateInquirer()) != null) {
            if (videoStateInquirer.LIZJ()) {
                return OrientationType.PORTRAIT_FULL_SCREEN;
            }
            if (videoStateInquirer.isFullScreen()) {
                return OrientationType.LANDSCAPE_FULL_SCREEN;
            }
        }
        return OrientationType.HALF_SCREEN;
    }
}
