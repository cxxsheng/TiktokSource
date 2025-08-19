package X;

import android.view.View;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VuC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C816770VuC {
    public static boolean LIZIZ(View view) {
        if (view != null && view.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    public static void LIZ(InterfaceC816740Vu9 interfaceC816740Vu9, InterfaceC816630Vty module) {
        Intrinsics.checkNotNullParameter(module, "module");
        C816760VuB delegate = interfaceC816740Vu9.getDelegate();
        delegate.getClass();
        delegate.LIZIZ = module;
    }

    public static void LIZJ(InterfaceC816740Vu9 interfaceC816740Vu9, int i) {
        InterfaceC816630Vty interfaceC816630Vty = interfaceC816740Vu9.getDelegate().LIZIZ;
        if (interfaceC816630Vty != null) {
            interfaceC816630Vty.setModuleVisibility(i);
        }
    }

    public static void LIZLLL(InterfaceC816740Vu9 interfaceC816740Vu9, VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        if (interfaceC816740Vu9.shouldShow(videoItemParams)) {
            interfaceC816740Vu9.setModuleVisibility(0);
        }
    }
}
