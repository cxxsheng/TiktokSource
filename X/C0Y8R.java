package X;

import android.view.View;
import com.ss.android.ugc.aweme.discover.alading.video.SearchMultiVideoAladdinCard;
import com.ss.android.ugc.aweme.xsearch.horizontallist.SearchHorizontalSubHolder;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0Y8R, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Y8R {
    public static void LIZIZ(C0Y8S c0y8s) {
        Integer num;
        C0YD0 c0yd0LIZIZ;
        WeakReference<InterfaceC873680Y9b> weakReference;
        InterfaceC873680Y9b interfaceC873680Y9b;
        int iSessionId = c0y8s.sessionId();
        C876030YIc c876030YIc = C876030YIc.LIZ;
        C0YD0 c0yd0LIZIZ2 = c876030YIc.LIZIZ(iSessionId);
        if (c0yd0LIZIZ2 != null && (num = c0yd0LIZIZ2.LJII) != null && (c0yd0LIZIZ = c876030YIc.LIZIZ(num.intValue())) != null && (weakReference = c0yd0LIZIZ.LJIILIIL) != null && (interfaceC873680Y9b = weakReference.get()) != null && (interfaceC873680Y9b instanceof C0Y8U)) {
            InterfaceC873500Y8j interfaceC873500Y8jRQ = ((C0Y8U) interfaceC873680Y9b).RQ();
            if (interfaceC873500Y8jRQ instanceof SearchHorizontalSubHolder) {
                ((SearchMultiVideoAladdinCard) interfaceC873500Y8jRQ).LJIJ().f = true;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ(C0Y8S c0y8s, Runnable action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (c0y8s instanceof View) {
            int i = C1220080hkJ.LIZ;
            View view = (View) c0y8s;
            if (C1220080hkJ.LIZ(view) != null) {
                action.run();
                return;
            } else {
                TimonTransmit.android_view_View_post(view, action);
                return;
            }
        }
        action.run();
    }
}
