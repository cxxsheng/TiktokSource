package X;

import android.graphics.drawable.Drawable;
import android.view.View;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.ABIMLongPressPanelOpt;
import com.ss.android.ugc.aweme.im.abtest.ABIMLongPressPanelReplyOpt;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uU7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1709760uU7 extends LongClickFuncBtn {
    public Drawable LJIIIZ;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
    public final String LJI() {
        return "quote";
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
    public final int LJII() {
        return R.id.v2u;
    }

    public C1709760uU7() {
        super(2);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
    public final int LJFF() {
        if (((Number) ABIMLongPressPanelReplyOpt.LIZ.getValue()).intValue() == 1) {
            return R.drawable.im_ic_long_click_reply_opt;
        }
        return R.drawable.im_ic_long_click_reply;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
    public final int LJIIJ() {
        if (ABIMLongPressPanelOpt.LIZ()) {
            if (((Number) ABIMLongPressPanelOpt.LIZ.getValue()).intValue() == 2) {
                return R.string.__res_0x7f114868;
            }
            return R.string.__res_0x7f114890;
        }
        if (((Number) ABIMLongPressPanelReplyOpt.LIZ.getValue()).intValue() == 1) {
            return R.string.__res_0x7f114868;
        }
        return R.string.__res_0x7f114890;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
    public final boolean LIZLLL(InterfaceC1709500uTh config) {
        Intrinsics.checkNotNullParameter(config, "config");
        return config.LJIILIIL();
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x003d  */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(android.view.View r4, final android.widget.TextView r5) {
        /*
            r3 = this;
            java.lang.String r0 = "btn"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "rootView"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            super.LIZIZ(r4, r5)
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.im.abtest.ABIMLongPressPanelReplyOpt.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            if (r0 <= 0) goto L1c
            return
        L1c:
            android.content.Context r2 = r5.getContext()
            com.ss.android.ugc.aweme.im.service.experiment.ImFeedShareAndReplyIconSettings r0 = com.ss.android.ugc.aweme.im.service.experiment.ImFeedShareAndReplyIconSettings.LIZ
            com.im.platform.PlatformAbility r0 = com.im.platform.PlatformAbility.LIZIZ
            X.0vI1 r0 = r0.getApplication()
            boolean r0 = r0.isNightMode()
            if (r0 == 0) goto L48
            com.ss.android.ugc.aweme.im.service.experiment.ImFeedShareAndReplyIconSettings r0 = com.ss.android.ugc.aweme.im.service.experiment.ImFeedShareAndReplyIconSettings.LIZ
            r0.getClass()
            X.0Uhw r0 = com.ss.android.ugc.aweme.im.service.experiment.ImFeedShareAndReplyIconSettings.LIZJ()
            java.lang.String r0 = r0.LJFF()
            if (r0 != 0) goto L3f
        L3d:
            java.lang.String r0 = ""
        L3f:
            android.graphics.drawable.Drawable r1 = r3.LJIIIZ
            if (r1 == 0) goto L58
            r0 = 0
            r5.setCompoundDrawables(r0, r1, r0, r0)
            return
        L48:
            com.ss.android.ugc.aweme.im.service.experiment.ImFeedShareAndReplyIconSettings r0 = com.ss.android.ugc.aweme.im.service.experiment.ImFeedShareAndReplyIconSettings.LIZ
            r0.getClass()
            X.0Uhw r0 = com.ss.android.ugc.aweme.im.service.experiment.ImFeedShareAndReplyIconSettings.LIZJ()
            java.lang.String r0 = r0.LJ()
            if (r0 != 0) goto L3f
            goto L3d
        L58:
            com.bytedance.lighten.core.LightenImageRequestBuilder r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_im_LightenLancet_load(r0)
            r1.with(r2)
            android.graphics.Bitmap$Config r0 = android.graphics.Bitmap.Config.ARGB_8888
            r1.bitmapConfig(r0)
            X.0WnU r0 = new X.0WnU
            r0.<init>()
            r1.loadBitmap(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1709760uU7.LIZIZ(android.view.View, android.widget.TextView):void");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
    public final void LJIIIZ(InterfaceC1709710uU2 handler, View btn, Message message, C0MZQ c0mzq, AbstractC1707130uPs abstractC1707130uPs) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        Intrinsics.checkNotNullParameter(btn, "btn");
        Intrinsics.checkNotNullParameter(message, "message");
        handler.LJFF(btn);
    }
}
