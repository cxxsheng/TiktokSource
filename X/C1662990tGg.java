package X;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.horizon.api.IPlayerContext;
import com.ss.android.ugc.aweme.horizon.holder.CommonVHPresenter;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tGg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1662990tGg extends CommonVHPresenter {
    public final C1657080t79 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1662990tGg(C1662890tGW vhContext) {
        super(vhContext);
        Intrinsics.checkNotNullParameter(vhContext, "vhContext");
        Fragment feedItemFragment = this.k.getFeedItemFragment();
        this.p = C1303190juM.LIZ(feedItemFragment == null ? this.k.getFragment() : feedItemFragment);
    }

    @Override // com.ss.android.ugc.aweme.horizon.holder.CommonVHPresenter
    public final void LJIIIIZZ(CommonHorizonStruct struct, int i) {
        Intrinsics.checkNotNullParameter(struct, "struct");
        ViewCompat.setAccessibilityDelegate(this.a, new AccessibilityDelegateCompat() { // from class: X.0tGe
            public final void LIZ(View view) {
                InterfaceC1662950tGc interfaceC1662950tGc;
                String contentDescription;
                C1657080t79 c1657080t79 = this.a.p;
                if (c1657080t79 != null && (interfaceC1662950tGc = c1657080t79.y) != null && (contentDescription = interfaceC1662950tGc.getContentDescription()) != null) {
                    if (view != null) {
                        view.setContentDescription(contentDescription);
                        return;
                    }
                    return;
                }
                IPlayerContext playerContext = this.a.k.getPlayerContext();
                if (playerContext != null && playerContext.isPlaying()) {
                    if (view != null) {
                        view.setContentDescription(this.a.g.getResources().getString(R.string.__res_0x7f112ede));
                    }
                } else {
                    if (view == null) {
                        return;
                    }
                    view.setContentDescription(this.a.g.getResources().getString(R.string.__res_0x7f112ee0));
                }
            }

            @Override // androidx.core.view.AccessibilityDelegateCompat
            public void onInitializeAccessibilityEvent(View host, AccessibilityEvent event) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(event, "event");
                super.onInitializeAccessibilityEvent(host, event);
                LIZ(host);
            }

            @Override // androidx.core.view.AccessibilityDelegateCompat
            public void onPopulateAccessibilityEvent(View host, AccessibilityEvent event) {
                Intrinsics.checkNotNullParameter(host, "host");
                Intrinsics.checkNotNullParameter(event, "event");
                super.onPopulateAccessibilityEvent(host, event);
                LIZ(host);
            }

            @Override // androidx.core.view.AccessibilityDelegateCompat
            public final boolean performAccessibilityAction(View host, int i2, Bundle bundle) {
                InterfaceC1657260t7R interfaceC1657260t7R;
                Intrinsics.checkNotNullParameter(host, "host");
                if (i2 != 16) {
                    if (i2 == 64) {
                        LIZ(host);
                    }
                } else {
                    C1657080t79 c1657080t79 = this.a.p;
                    if (c1657080t79 != null && (interfaceC1657260t7R = c1657080t79.z) != null) {
                        interfaceC1657260t7R.LIZ();
                    }
                }
                return super.performAccessibilityAction(host, i2, bundle);
            }
        });
    }
}
