package X;

import Y.ACallableS389S0100000_1;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewStub;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.dux.badge.DuxBadgeView;
import com.bytedance.im.core.model.Conversation;
import com.google.gson.Gson;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.module.session.SessionRedDotViewStub;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.setting.SkinResourceManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yMo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1858990yMo {
    public static final /* synthetic */ int LJ = 0;
    public final InterfaceC1859010yMq LIZ;
    public final SessionRedDotViewStub LIZIZ;
    public final Context LIZJ;
    public final int LIZLLL;

    public final void LIZIZ() {
        int i;
        SessionRedDotViewStub sessionRedDotViewStub = this.LIZIZ;
        SkinResourceManager skinResourceManager = SkinResourceManager.INSTANCE;
        Context context = this.LIZJ;
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        Drawable dotBackground = skinResourceManager.getDotBackground(context, platformAbility.getAwemeMain().p0());
        ImageView imageView = sessionRedDotViewStub.a;
        if (imageView != null) {
            imageView.setImageDrawable(dotBackground);
        }
        SessionRedDotViewStub sessionRedDotViewStub2 = this.LIZIZ;
        Context context2 = this.LIZJ;
        if (platformAbility.getApplication().isNightMode()) {
            i = R.drawable.im_session_list_dot_count_dark;
        } else {
            i = R.drawable.im_session_list_dot_count_light;
        }
        skinResourceManager.getDotBackground(context2, i);
        sessionRedDotViewStub2.getClass();
        SessionRedDotViewStub sessionRedDotViewStub3 = this.LIZIZ;
        int badgeTextColor = skinResourceManager.getBadgeTextColor(this.LIZJ, R.color.BGPrimary);
        DuxBadgeView duxBadgeView = sessionRedDotViewStub3.b;
        if (duxBadgeView != null) {
            duxBadgeView.setTextColor(badgeTextColor);
        }
    }

    public final void LIZJ(AbstractC1859050yMu session) {
        boolean z;
        Intrinsics.checkNotNullParameter(session, "session");
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(session.LJIIZILJ());
        Gson gson = C1743770vMy.LIZ;
        CharSequence charSequenceLJI = C1743770vMy.LJI(session, conversationLJII);
        ImTask.callInBackground("UnreadViewContainer_refreshUnreadCount", new ACallableS389S0100000_1(charSequenceLJI, 47));
        if (!TextUtils.isEmpty(charSequenceLJI)) {
            if (session.LJJIJIL() && conversationLJII != null && conversationLJII.isMute()) {
                z = true;
            } else {
                z = false;
            }
            LIZLLL(session, z);
        }
    }

    public final void LIZ(int i, boolean z) {
        int i2 = 0;
        if (z) {
            if (i <= 0) {
                i2 = 8;
            }
            LJ(i2, 8, 8, i, false);
        } else {
            if (i <= 0) {
                i2 = 8;
            }
            LJ(8, i2, 8, i, false);
        }
    }

    public C1858990yMo(View itemView, InterfaceC1859010yMq interfaceC1859010yMq) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.LIZ = interfaceC1859010yMq;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.n_6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LIZIZ = new SessionRedDotViewStub((ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        this.LIZJ = itemView.getContext();
        this.LIZLLL = 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(X.AbstractC1859050yMu r7, boolean r8) {
        /*
            r6 = this;
            X.14qf r1 = X.C1723450uqC.LIZ()
            java.lang.String r0 = r7.LJIIZILJ()
            com.bytedance.im.core.model.Conversation r2 = r1.LJII(r0)
            int r4 = r6.LIZLLL
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.group.config.GroupConfigsManager.LJLJJI(r2)
            r5 = 1
            r3 = 0
            if (r0 == 0) goto L56
            if (r8 == 0) goto L1e
            int r0 = r7.LJJI()
            if (r0 <= 0) goto L42
        L1e:
            com.google.gson.Gson r0 = X.C1743770vMy.LIZ
            boolean r0 = X.C1743770vMy.LJII(r2)
            if (r0 == 0) goto L36
            X.0xqJ r0 = X.C1838840xqJ.LIZIZ
            X.0y6W r1 = r0.LIZJ()
            java.lang.String r0 = r7.LJIIZILJ()
            boolean r0 = r1.LJIIL(r0)
            if (r0 == 0) goto L42
        L36:
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.module.session.expire.IMABSessionExpired.LIZ(r2)
            if (r0 == 0) goto L51
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.module.session.expire.SessionExpiredHelper.LJ(r2)
        L40:
            if (r0 == 0) goto L43
        L42:
            r4 = 0
        L43:
            int r2 = r7.LJJII()
            int r1 = r7.LJJI()
            if (r4 != 0) goto L5c
            r6.LIZ(r2, r5)
            return
        L51:
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.module.session.DemoteExpiredSessionHelper.LIZJ(r2)
            goto L40
        L56:
            r0 = 1
            if (r8 == 0) goto L1e
            if (r0 != 0) goto L42
            goto L1e
        L5c:
            int r0 = r6.LIZLLL
            if (r4 != r0) goto L6a
            if (r8 == 0) goto L66
            r6.LIZ(r1, r3)
            return
        L66:
            r6.LIZ(r2, r3)
            return
        L6a:
            r6.LIZ(r2, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1858990yMo.LIZLLL(X.0yMu, boolean):void");
    }

    public final void LJ(int i, int i2, int i3, int i4, boolean z) {
        if (i2 == 0 || i == 0 || i3 == 0) {
            this.LIZIZ.tryInflate();
            LIZIZ();
        }
        this.LIZIZ.LJIIJJI(i);
        this.LIZIZ.LJII(i4);
        this.LIZIZ.LJIIJ(i2);
        SessionRedDotViewStub sessionRedDotViewStub = this.LIZIZ;
        if (i4 == 0) {
            DuxBadgeView duxBadgeView = sessionRedDotViewStub.c;
            if (duxBadgeView != null) {
                duxBadgeView.setVisibility(8);
            }
            sessionRedDotViewStub.LIZJ();
        } else {
            DuxBadgeView duxBadgeView2 = sessionRedDotViewStub.c;
            if (duxBadgeView2 != null) {
                int i5 = 99;
                if (i4 <= 99) {
                    i5 = i4;
                }
                if (duxBadgeView2.getVisibility() == 8) {
                    sessionRedDotViewStub.setVisibility(0);
                }
                duxBadgeView2.setCount(i5);
                SessionRedDotViewStub.Companion.LIZ(duxBadgeView2, String.valueOf(i5));
                sessionRedDotViewStub.LIZJ();
            }
        }
        this.LIZIZ.LJI(i3);
        InterfaceC1859010yMq interfaceC1859010yMq = this.LIZ;
        if (interfaceC1859010yMq != null) {
            interfaceC1859010yMq.LIZ(i, i2, i3, i4, z);
        }
    }
}
