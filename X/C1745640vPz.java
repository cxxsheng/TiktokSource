package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.InjectionViewModelKt;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.AIPlogMsgContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.plog.PlogItemBulletContent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vPz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1745640vPz extends AbstractC1745650vQ0<PlogItemBulletContent> {
    public final LifecycleOwner LJFF;
    public final Message LJI;
    public final AIPlogMsgContent LJII;
    public InterfaceC1745860vQL LJIIIIZZ;
    public FrameLayout LJIIIZ;
    public int LJIIJ;
    public final SessionInfo LJIIJJI;

    @Override // X.AbstractC1745650vQ0
    public final void LJ(C1745670vQ2 plogCellData) {
        Intrinsics.checkNotNullParameter(plogCellData, "plogCellData");
    }

    @Override // X.AbstractC1745650vQ0
    public final View LIZIZ() throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.LIZ), R.layout.__res_0x7f0d196e, null, false);
        this.LJIIIZ = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.container);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1745640vPz(Context context, LifecycleOwner lifecycleOwner, Message message, AIPlogMsgContent aIPlogMsgContent) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.LJFF = lifecycleOwner;
        this.LJI = message;
        this.LJII = aIPlogMsgContent;
        this.LJIIJJI = (SessionInfo) InjectionViewModelKt.LIZIZ(context, "sessionInfo");
    }
}
