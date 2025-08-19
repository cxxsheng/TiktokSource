package X;

import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.livesdk.chatroom.viewmodule.AnchorStickerWrapperWidget;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07Xt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1921407Xt extends AbstractC1799506uU {
    public final /* synthetic */ AnchorStickerWrapperWidget b;

    @Override // X.AbstractC1799506uU
    public final int LJ() {
        return R.id.red_dot;
    }

    public C1921407Xt(AnchorStickerWrapperWidget anchorStickerWrapperWidget) {
        this.b = anchorStickerWrapperWidget;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LJFF(this, view);
        } else {
            OperateMonitor.onClick(view, C1921407Xt.class.getName());
            LJFF(this, view);
        }
    }

    @Override // X.AbstractC1799506uU, X.C078W
    public final void LLLLLLIL(View view, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        super.LLLLLLIL(view, dataCenter);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.red_dot);
        C0WAJ c0waj = C1566205xx.LIZ;
        if (Intrinsics.areEqual(((IBroadcastService) c0waj.LIZIZ(IBroadcastService.class)).getBroadcastDotManager().LIZIZ("room_toolbar_decoration", "sticker", new WeakReference<>(this)), Boolean.TRUE)) {
            ((IBroadcastService) c0waj.LIZIZ(IBroadcastService.class)).getBroadcastDotManager().LIZLLL("room_toolbar_decoration", "sticker");
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJFF(X.C1921407Xt r6, android.view.View r7) {
        /*
            Method dump skipped, instructions count: 328
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1921407Xt.LJFF(X.07Xt, android.view.View):void");
    }
}
