package X;

import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelGestureOpt;
import com.ss.android.ugc.aweme.ml.video.channel.card.playable.desc.PlayableCardDescLongClickPresenter;
import com.ss.android.ugc.aweme.ml.video.channel.card.playable.desc.PlayableCardDescPresenter;
import com.ss.android.ugc.aweme.ml.video.channel.card.playable.seekbar.PlayableCardExpendSeekBarPresenter;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.android.ugc.aweme.watchlater.experiment.WatchLaterEntranceInChannel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ttk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1687210ttk implements InterfaceC1687220ttl {
    public final List<InterfaceC1687220ttl> a;

    @Override // X.InterfaceC1687220ttl
    public final void unBind() {
        Iterator<InterfaceC1687220ttl> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().unBind();
        }
    }

    @Override // X.InterfaceC1687220ttl
    public final void LIZ(C2Model c2Model) {
        Iterator it = ((ArrayList) this.a).iterator();
        while (it.hasNext()) {
            ((InterfaceC1687220ttl) it.next()).LIZ(c2Model);
        }
    }

    public C1687210ttk(View root, QUIManager uiManager, C0M4N c0m4n, int i) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(uiManager, "uiManager");
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        arrayList.add(new PlayableCardDescPresenter(root));
        if (WatchLaterEntranceInChannel.LIZ()) {
            C568640MBv c568640MBv = new C568640MBv(root, uiManager, c0m4n);
            c568640MBv.d = i;
            arrayList.add(c568640MBv);
        } else {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.n9r);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            arrayList.add(new C14II(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById));
        }
        if (!MLChannelGestureOpt.LIZ()) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.n9t);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
            arrayList.add(new PlayableCardExpendSeekBarPresenter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, uiManager));
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.n9p);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
            arrayList.add(new PlayableCardDescLongClickPresenter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, uiManager));
        }
    }
}
