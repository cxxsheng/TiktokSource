package X;

import android.view.MotionEvent;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.listen.v2.presenter.ListenAwemeBasePresenter;
import com.ss.android.ugc.aweme.listen.v2.widget.DoubleClickDiggLayout;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0l59, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1348320l59 extends ListenAwemeBasePresenter {
    public DoubleClickDiggLayout i;

    @Override // com.ss.android.ugc.aweme.listen.v2.presenter.ListenAwemeBasePresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        EventBusWrapper.unregister(this);
        this.i = null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1348320l59(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    @Override // com.ss.android.ugc.aweme.listen.v2.presenter.ListenAwemeBasePresenter
    public final void Z(C20140813kZ c20140813kZ) {
        EventBusWrapper.unregister(this);
        DoubleClickDiggLayout doubleClickDiggLayout = (DoubleClickDiggLayout) getQuery().find(R.id.f6h).view();
        this.i = doubleClickDiggLayout;
        if (doubleClickDiggLayout != null) {
            doubleClickDiggLayout.setDoubleClickDiggListener(new InterfaceC1328550kZG() { // from class: X.0l5A
                @Override // X.InterfaceC1328550kZG
                public final void LIZ() {
                }

                @Override // X.InterfaceC1328550kZG
                public final void LIZIZ() {
                }

                @Override // X.InterfaceC1328550kZG
                public final void onClick() {
                }

                @Override // X.InterfaceC1328550kZG
                public final void onDoubleClick(MotionEvent motionEvent) {
                    String aid;
                    Aweme aweme;
                    C1348320l59 c1348320l59 = this.LIZ;
                    DoubleClickDiggLayout doubleClickDiggLayout2 = c1348320l59.i;
                    if (doubleClickDiggLayout2 != null) {
                        doubleClickDiggLayout2.LIZIZ(motionEvent.getX(), motionEvent.getY());
                    }
                    C1348350l5C c1348350l5C = new C1348350l5C();
                    C20140813kZ c20140813kZ2 = c1348320l59.b;
                    if (c20140813kZ2 != null && (aweme = c20140813kZ2.getAweme()) != null) {
                        aid = aweme.getAid();
                    } else {
                        aid = null;
                    }
                    c1348350l5C.LIZ = aid;
                    EventBusWrapper.post(c1348350l5C);
                }
            });
        }
    }
}
