package X;

import io.reactivex.subjects.PublishSubject;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* renamed from: X.0c0Q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C999430c0Q {
    public static final C999430c0Q LIZ = new C999430c0Q();
    public static final PublishSubject<String> LIZIZ;
    public static boolean LIZJ;

    static {
        PublishSubject<String> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        LIZIZ = publishSubjectCreate;
    }

    @Subscribe(threadMode = ThreadMode.BACKGROUND)
    public final void onVideoPlayerStatus(C871930Y2i c871930Y2i) {
        if (c871930Y2i != null && c871930Y2i.LIZJ == 2) {
            PublishSubject<String> publishSubject = LIZIZ;
            String str = c871930Y2i.LJFF;
            if (str == null) {
                str = "";
            }
            publishSubject.onNext(str);
        }
    }
}
