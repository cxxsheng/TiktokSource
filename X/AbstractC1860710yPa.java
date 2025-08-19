package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewStub;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import com.GlobalProxyLancet;
import com.bytedance.dux.badge.DuxBadgeView;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.module.session.SessionRedDotViewStub;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.vh.BaseSessionViewHolder;
import com.ss.android.ugc.aweme.im.sdk.utils.report.RedPointReporter;
import com.ss.android.ugc.aweme.im.service.rips.NoticeSessionUtilsKt;
import com.ss.android.ugc.aweme.im.service.rips.UnreadState;
import com.ss.android.ugc.aweme.setting.SkinResourceManager;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yPa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public abstract class AbstractC1860710yPa extends BaseSessionViewHolder {
    public final AppCompatImageView s;

    /* renamed from: t, reason: collision with root package name */
    public final SessionRedDotViewStub f3838t;
    public ImageView u;
    public final ViewStub v;

    public final void A2(boolean z) {
        if (z && this.u == null && this.v.getParent() != null) {
            View viewInflate = this.v.inflate();
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            if (viewInflate instanceof ImageView) {
                this.u = (ImageView) viewInflate;
            }
        }
        ImageView imageView = this.u;
        if (imageView == null) {
            return;
        }
        if (z) {
            imageView.setVisibility(0);
            ImageView imageView2 = this.u;
            if (imageView2 != null) {
                imageView2.setAlpha(0.5f);
                return;
            }
            return;
        }
        imageView.setVisibility(8);
    }

    public final void C2(C1860750yPe c1860750yPe) {
        int i = 0;
        if ((c1860750yPe != null && c1860750yPe.LIZJ()) || 0 != 0) {
            AppCompatImageView appCompatImageView = this.s;
            if (!c1860750yPe.LIZLLL()) {
                i = 8;
            }
            appCompatImageView.setVisibility(i);
            C1511405p7.LIZIZ(this.k);
            return;
        }
        this.s.setVisibility(8);
        if (c1860750yPe != null) {
            Integer numLIZIZ = c1860750yPe.LIZIZ();
            Integer numLIZ = c1860750yPe.LIZ();
            if (numLIZIZ != null && numLIZ != null) {
                View view = this.k;
                int iLIZ = C1859550yNi.LIZ(numLIZIZ.intValue(), c1860750yPe.LIZLLL());
                numLIZ.intValue();
                C1511405p7.LIZ(iLIZ, view);
                return;
            }
        }
        C1511405p7.LIZIZ(this.k);
    }

    public final void z2(InterfaceC1857730yKm interfaceC1857730yKm) {
        int iLIZLLL;
        int i;
        UnreadState.UnreadStyle unreadStyleLIZJ;
        UnreadState unreadStateLIZIZ = interfaceC1857730yKm.LIZIZ();
        String id = interfaceC1857730yKm.getId();
        if (id == null) {
            id = "";
        }
        int iLIZLLL2 = 0;
        if (unreadStateLIZIZ != null) {
            iLIZLLL = unreadStateLIZIZ.LIZLLL();
        } else {
            iLIZLLL = 0;
        }
        Integer numValueOf = null;
        if (iLIZLLL > 0) {
            this.f3838t.tryInflate();
            SessionRedDotViewStub sessionRedDotViewStub = this.f3838t;
            SkinResourceManager skinResourceManager = SkinResourceManager.INSTANCE;
            Context context = this.itemView.getContext();
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            Drawable dotBackground = skinResourceManager.getDotBackground(context, platformAbility.getAwemeMain().p0());
            ImageView imageView = sessionRedDotViewStub.a;
            if (imageView != null) {
                imageView.setImageDrawable(dotBackground);
            }
            SessionRedDotViewStub sessionRedDotViewStub2 = this.f3838t;
            Context context2 = this.itemView.getContext();
            if (platformAbility.getApplication().isNightMode()) {
                i = R.drawable.im_session_list_dot_count_dark;
            } else {
                i = R.drawable.im_session_list_dot_count_light;
            }
            skinResourceManager.getDotBackground(context2, i);
            sessionRedDotViewStub2.getClass();
            SessionRedDotViewStub sessionRedDotViewStub3 = this.f3838t;
            int badgeTextColor = skinResourceManager.getBadgeTextColor(this.itemView.getContext(), R.color.BGPrimary);
            DuxBadgeView duxBadgeView = sessionRedDotViewStub3.b;
            if (duxBadgeView != null) {
                duxBadgeView.setTextColor(badgeTextColor);
            }
            if (unreadStateLIZIZ != null) {
                unreadStyleLIZJ = unreadStateLIZIZ.LIZJ();
            } else {
                unreadStyleLIZJ = null;
            }
            UnreadState.UnreadStyle unreadStyle = UnreadState.UnreadStyle.Number;
            if (unreadStyleLIZJ == unreadStyle) {
                this.f3838t.LJIIJJI(8);
                this.f3838t.LJI(8);
                this.f3838t.LJIIJ(0);
                this.f3838t.LJII(unreadStateLIZIZ.LIZLLL());
                SessionRedDotViewStub.Companion.LIZIZ(id, unreadStyle.toString());
            } else {
                this.f3838t.LJIIJJI(0);
                this.f3838t.LJI(8);
                this.f3838t.LJIIJ(8);
                SessionRedDotViewStub.Companion.LIZIZ(id, UnreadState.UnreadStyle.Dot.toString());
            }
        } else {
            this.f3838t.LJIIJJI(8);
            this.f3838t.LJI(8);
            this.f3838t.LJIIJ(8);
        }
        if (this.f3838t.LIZLLL() == 0 && unreadStateLIZIZ != null && unreadStateLIZIZ.LIZLLL() > 0) {
            RedPointReporter redPointReporter = RedPointReporter.a;
            if (unreadStateLIZIZ != null) {
                iLIZLLL2 = unreadStateLIZIZ.LIZLLL();
            }
            int type = interfaceC1857730yKm.getType();
            if (unreadStateLIZIZ != null) {
                numValueOf = Integer.valueOf(unreadStateLIZIZ.LIZIZ());
            }
            redPointReporter.LJIIIZ(id, iLIZLLL2, true, type, numValueOf);
            return;
        }
        RedPointReporter redPointReporter2 = RedPointReporter.a;
        int type2 = interfaceC1857730yKm.getType();
        if (unreadStateLIZIZ != null) {
            numValueOf = Integer.valueOf(unreadStateLIZIZ.LIZIZ());
        }
        redPointReporter2.LJIIIZ(id, 0, true, type2, numValueOf);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.vh.BaseSessionViewHolder
    public void h2(InterfaceC1857730yKm sessionState, int i) {
        boolean z;
        boolean z2;
        CharSequence text;
        Intrinsics.checkNotNullParameter(sessionState, "sessionState");
        super.h2(sessionState, i);
        if (sessionState instanceof InterfaceC1860950yPy) {
            InterfaceC1860950yPy interfaceC1860950yPy = (InterfaceC1860950yPy) sessionState;
            C2(interfaceC1860950yPy.LJ());
            A2(interfaceC1860950yPy.LJI());
        } else {
            this.s.setVisibility(8);
            C1511405p7.LIZIZ(this.k);
        }
        z2(sessionState);
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        SessionRedDotViewStub sessionRedDotViewStub = this.f3838t;
        if (sessionRedDotViewStub != null && sessionRedDotViewStub.LIZLLL() == 0) {
            z = true;
        } else {
            z = false;
        }
        SessionRedDotViewStub sessionRedDotViewStub2 = this.f3838t;
        if (sessionRedDotViewStub2 != null && sessionRedDotViewStub2.LJ() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        AppCompatTextView appCompatTextView = this.f;
        if (appCompatTextView != null) {
            text = appCompatTextView.getText();
        } else {
            text = null;
        }
        C1857740yKn.LIZIZ(sessionState, itemView, z, z2, text, this.h);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1860710yPa(View itemView, String str, String str2) {
        super(itemView, str, str2);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ldj);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.s = (AppCompatImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.n_6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.f3838t = new SessionRedDotViewStub((ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.k___res_0x7f0a4c65);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.v = (ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.vh.BaseSessionViewHolder
    public void o2(InterfaceC1857730yKm sessionState, int i, List<? extends AbstractC1860840yPn> payloads) {
        boolean z;
        boolean z2;
        CharSequence text;
        Intrinsics.checkNotNullParameter(sessionState, "sessionState");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.o2(sessionState, i, payloads);
        if (payloads.contains(C1861200yQN.LIZ)) {
            NoticeSessionUtilsKt.LIZLLL("ripsSession/vh", "bindWithPayload with sticky");
            if (sessionState instanceof InterfaceC1860950yPy) {
                C2(((InterfaceC1860950yPy) sessionState).LJ());
            } else {
                this.s.setVisibility(8);
                C1511405p7.LIZIZ(this.k);
            }
        }
        if (payloads.contains(C1861150yQI.LIZ)) {
            NoticeSessionUtilsKt.LIZLLL("ripsSession/vh", "bindWithPayload with mute");
            if (sessionState instanceof InterfaceC1860950yPy) {
                A2(((InterfaceC1860950yPy) sessionState).LJI());
            }
        }
        if (payloads.contains(C1861230yQQ.LIZ)) {
            NoticeSessionUtilsKt.LIZLLL("ripsSession/vh", "bindWithPayload with unread");
            z2(sessionState);
        }
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        SessionRedDotViewStub sessionRedDotViewStub = this.f3838t;
        if (sessionRedDotViewStub != null && sessionRedDotViewStub.LIZLLL() == 0) {
            z = true;
        } else {
            z = false;
        }
        SessionRedDotViewStub sessionRedDotViewStub2 = this.f3838t;
        if (sessionRedDotViewStub2 != null && sessionRedDotViewStub2.LJ() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        AppCompatTextView appCompatTextView = this.f;
        if (appCompatTextView != null) {
            text = appCompatTextView.getText();
        } else {
            text = null;
        }
        C1857740yKn.LIZIZ(sessionState, itemView, z, z2, text, this.h);
    }
}
