package X;

import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate;
import com.ss.android.ugc.aweme.sticker.delegate.IEditPageEventsDelegate;
import com.ss.android.ugc.aweme.sticker.delegate.IPreviewApiDelegate;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Sez, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C730900Sez {
    public static final void LIZ(C716760RxH c716760RxH, final Function0<? extends IEditPageEventsDelegate> eventsDelegate) {
        Intrinsics.checkNotNullParameter(c716760RxH, "<this>");
        Intrinsics.checkNotNullParameter(eventsDelegate, "eventsDelegate");
        Intrinsics.checkNotNullExpressionValue(c716760RxH.LIZLLL(IEditPageEventsDelegate.class, null, new AbstractC716790RxK<IEditPageEventsDelegate>() { // from class: X.0Sf3
            /* JADX WARN: Type inference failed for: r0v2, types: [com.ss.android.ugc.aweme.sticker.delegate.IEditPageEventsDelegate, java.lang.Object] */
            @Override // X.AbstractC716790RxK
            public final IEditPageEventsDelegate LIZIZ(ObjectContainer container) {
                Intrinsics.checkNotNullParameter(container, "container");
                return eventsDelegate.invoke();
            }
        }), "crossinline provider: (O…ntainer)\n        }\n    })");
        Intrinsics.checkNotNullExpressionValue(c716760RxH.LIZLLL(IEditDataDelegate.class, null, new AbstractC716790RxK<IEditDataDelegate>() { // from class: X.0SJP
            @Override // X.AbstractC716790RxK
            public final IEditDataDelegate LIZIZ(ObjectContainer container) {
                Intrinsics.checkNotNullParameter(container, "container");
                return ((IEditPageEventsDelegate) eventsDelegate.invoke()).LIZLLL();
            }
        }), "crossinline provider: (O…ntainer)\n        }\n    })");
        Intrinsics.checkNotNullExpressionValue(c716760RxH.LIZLLL(InterfaceC732900SiD.class, null, new AbstractC716790RxK<InterfaceC732900SiD>() { // from class: X.0S4h
            @Override // X.AbstractC716790RxK
            public final InterfaceC732900SiD LIZIZ(ObjectContainer container) {
                Intrinsics.checkNotNullParameter(container, "container");
                return ((IEditPageEventsDelegate) eventsDelegate.invoke()).getEditor();
            }
        }), "crossinline provider: (O…ntainer)\n        }\n    })");
        Intrinsics.checkNotNullExpressionValue(c716760RxH.LIZLLL(IPreviewApiDelegate.class, null, new AbstractC716790RxK<IPreviewApiDelegate>() { // from class: X.0Sf0
            @Override // X.AbstractC716790RxK
            public final IPreviewApiDelegate LIZIZ(ObjectContainer container) {
                Intrinsics.checkNotNullParameter(container, "container");
                return ((IEditPageEventsDelegate) eventsDelegate.invoke()).LJIIJJI();
            }
        }), "crossinline provider: (O…ntainer)\n        }\n    })");
        Intrinsics.checkNotNullExpressionValue(c716760RxH.LIZLLL(InterfaceC740980SvF.class, null, new AbstractC716790RxK<InterfaceC740980SvF>() { // from class: X.0Sf2
            @Override // X.AbstractC716790RxK
            public final InterfaceC740980SvF LIZIZ(ObjectContainer container) {
                Intrinsics.checkNotNullParameter(container, "container");
                return ((IEditPageEventsDelegate) eventsDelegate.invoke()).LIZIZ();
            }
        }), "crossinline provider: (O…ntainer)\n        }\n    })");
        C716680Rx9 c716680Rx9LIZLLL = c716760RxH.LIZLLL(C0SPT.class, null, new AbstractC716790RxK<C0SPT>() { // from class: X.0Sf1
            @Override // X.AbstractC716790RxK
            public final C0SPT LIZIZ(ObjectContainer container) {
                Intrinsics.checkNotNullParameter(container, "container");
                return ((IEditPageEventsDelegate) eventsDelegate.invoke()).getGestureService();
            }
        });
        Intrinsics.checkNotNullExpressionValue(c716680Rx9LIZLLL, "crossinline provider: (O…ntainer)\n        }\n    })");
        c716680Rx9LIZLLL.LIZ(InterfaceC726790SWc.class);
    }
}
