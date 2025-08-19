package X;

import android.view.View;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FnX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2321681FnX {
    public final View LIZ;
    public final RemoteImageView LIZIZ;
    public final DuxTextView LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final Function1<? super Boolean, Unit> LJFF;
    public final CompositeDisposable LJI;
    public final ViewOnAttachStateChangeListenerC2321701FnZ LJII;

    /* JADX WARN: Type inference failed for: r0v6, types: [X.1FnZ] */
    public C2321681FnX(View root, RemoteImageView icon, DuxTextView tipText, String activityName, String enterFrom, Function1<? super Boolean, Unit> function1) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(icon, "icon");
        Intrinsics.checkNotNullParameter(tipText, "tipText");
        Intrinsics.checkNotNullParameter(activityName, "activityName");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.LIZ = root;
        this.LIZIZ = icon;
        this.LIZJ = tipText;
        this.LIZLLL = activityName;
        this.LJ = enterFrom;
        this.LJFF = function1;
        this.LJI = new CompositeDisposable();
        this.LJII = new View.OnAttachStateChangeListener() { // from class: X.1FnZ
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                this.a.LJI.dispose();
            }
        };
    }
}
