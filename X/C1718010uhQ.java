package X;

import android.view.View;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.old.bar.CommonActionBar;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.old.bar.InputChannelItemView;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uhQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1718010uhQ implements InterfaceC13334053p {
    public final /* synthetic */ CommonActionBar a;

    public C1718010uhQ(CommonActionBar commonActionBar) {
        this.a = commonActionBar;
    }

    @Override // X.InterfaceC13334053p
    public final void onSendBtnClick(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.a.LJIILIIL = false;
    }

    @Override // X.InterfaceC13334053p
    public final void onMultiViewClick(View view) {
        InputChannelItemView next;
        Intrinsics.checkNotNullParameter(view, "view");
        Iterator<InputChannelItemView> it = this.a.LIZLLL.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next.getChannel() instanceof C1718240uhn) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        InputChannelItemView inputChannelItemView = next;
        if (inputChannelItemView != null) {
            this.a.LJIJI.LIZ(view, inputChannelItemView.getChannel(), 0, false);
        }
    }

    @Override // X.InterfaceC13334053p
    public final void onOnceSeeItemClick(View originView, View clickedView) {
        Intrinsics.checkNotNullParameter(originView, "originView");
        Intrinsics.checkNotNullParameter(clickedView, "clickedView");
        this.a.LJIILIIL(originView, clickedView);
    }
}
