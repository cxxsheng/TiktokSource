package X;

import android.graphics.drawable.Drawable;
import android.view.View;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uU8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1709770uU8 extends LongClickFuncBtn {
    public Drawable LJIIIZ;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
    public final int LJFF() {
        return R.drawable.im_ic_long_click_share2;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
    public final String LJI() {
        return "forward";
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
    public final int LJII() {
        return R.id.x6u;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
    public final int LJIIJ() {
        return R.string.__res_0x7f1149cc;
    }

    public C1709770uU8() {
        super(9);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
    public final boolean LIZLLL(InterfaceC1709500uTh config) {
        Intrinsics.checkNotNullParameter(config, "config");
        return config.LJIIL();
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x002e  */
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
            android.content.Context r2 = r5.getContext()
            com.ss.android.ugc.aweme.im.service.experiment.ImFeedShareAndReplyIconSettings r0 = com.ss.android.ugc.aweme.im.service.experiment.ImFeedShareAndReplyIconSettings.LIZ
            com.im.platform.PlatformAbility r0 = com.im.platform.PlatformAbility.LIZIZ
            X.0vI1 r0 = r0.getApplication()
            boolean r0 = r0.isNightMode()
            if (r0 == 0) goto L39
            com.ss.android.ugc.aweme.im.service.experiment.ImFeedShareAndReplyIconSettings r0 = com.ss.android.ugc.aweme.im.service.experiment.ImFeedShareAndReplyIconSettings.LIZ
            r0.getClass()
            X.0Uhw r0 = com.ss.android.ugc.aweme.im.service.experiment.ImFeedShareAndReplyIconSettings.LIZJ()
            java.lang.String r0 = r0.LJII()
            if (r0 != 0) goto L30
        L2e:
            java.lang.String r0 = ""
        L30:
            android.graphics.drawable.Drawable r1 = r3.LJIIIZ
            if (r1 == 0) goto L49
            r0 = 0
            r5.setCompoundDrawables(r0, r1, r0, r0)
            return
        L39:
            com.ss.android.ugc.aweme.im.service.experiment.ImFeedShareAndReplyIconSettings r0 = com.ss.android.ugc.aweme.im.service.experiment.ImFeedShareAndReplyIconSettings.LIZ
            r0.getClass()
            X.0Uhw r0 = com.ss.android.ugc.aweme.im.service.experiment.ImFeedShareAndReplyIconSettings.LIZJ()
            java.lang.String r0 = r0.LJI()
            if (r0 != 0) goto L30
            goto L2e
        L49:
            com.bytedance.lighten.core.LightenImageRequestBuilder r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_im_LightenLancet_load(r0)
            r1.with(r2)
            android.graphics.Bitmap$Config r0 = android.graphics.Bitmap.Config.ARGB_8888
            r1.bitmapConfig(r0)
            X.0hsv r0 = new X.0hsv
            r0.<init>()
            r1.loadBitmap(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1709770uU8.LIZIZ(android.view.View, android.widget.TextView):void");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.LongClickFuncBtn
    public final void LJIIIZ(InterfaceC1709710uU2 handler, View btn, Message message, C0MZQ c0mzq, AbstractC1707130uPs abstractC1707130uPs) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        Intrinsics.checkNotNullParameter(btn, "btn");
        Intrinsics.checkNotNullParameter(message, "message");
        handler.LJIIJ(btn);
    }
}
