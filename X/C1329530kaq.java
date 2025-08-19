package X;

import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.challenge.ui.header.widget.CommonWidget;
import com.ss.android.ugc.aweme.challenge.ui.title.AbsTitleBarWidget;
import com.ss.android.ugc.aweme.challenge.ui.title.FormatTitleBarWidget;
import com.ss.android.ugc.aweme.challenge.ui.title.LiveTitleBarWidget;
import com.ss.android.ugc.aweme.challenge.ui.title.TitleBarWithBoxWidget;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kaq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1329530kaq extends CommonWidget {
    public AbsTitleBarWidget l;

    /* renamed from: m, reason: collision with root package name */
    public final MutableLiveData<Unit> f3198m;

    @Override // com.ss.android.ugc.aweme.challenge.ui.header.widget.CommonWidget
    public final void LJIJJ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.header.widget.CommonWidget, X.AbstractC1330370kcC, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public C1329530kaq() {
        super(0);
        this.f3198m = new MutableLiveData<>();
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.header.widget.CommonWidget, X.AbstractC1330370kcC
    public final void LJIJ(View view) {
        AbsTitleBarWidget titleBarWithBoxWidget;
        boolean zLJ = C1330020kbd.LJ(LJIJI().b);
        boolean zLIZIZ = C1330020kbd.LIZIZ(LJIJI().b);
        if (zLJ) {
            titleBarWithBoxWidget = new LiveTitleBarWidget(this.f3198m);
        } else if (zLIZIZ) {
            titleBarWithBoxWidget = new FormatTitleBarWidget(this.f3198m);
        } else {
            titleBarWithBoxWidget = new TitleBarWithBoxWidget(this.f3198m);
        }
        this.l = titleBarWithBoxWidget;
        LJIIZILJ().load(R.id.vx1, this.l);
    }
}
