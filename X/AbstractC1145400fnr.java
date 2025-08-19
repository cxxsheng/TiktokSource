package X;

import android.app.Dialog;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ViewType;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import com.ss.android.ugc.aweme.metrics.FollowUserEvent;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fnr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public abstract class AbstractC1145400fnr<T> extends AbstractC1141970fiK<T> {
    public C19442610vF LIZIZ;

    @Override // X.AbstractC1141970fiK
    public final void LJFF() {
        this.LIZ.setContentView(R.layout.__res_0x7f0d1482);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1145400fnr(Dialog dialog) {
        super(dialog);
        Intrinsics.checkNotNullParameter(dialog, "dialog");
    }

    @Override // X.AbstractC1141970fiK
    public final View LIZJ(ViewType type) {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Intrinsics.checkNotNullParameter(type, "type");
        Window window = this.LIZ.getWindow();
        if (window != null) {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = null;
        }
        if (type == C1142530fjE.LIZLLL) {
            if (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView == null) {
                return null;
            }
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, R.id.l6__res_0x7f0a520f);
        }
        if (type == C1142530fjE.LIZJ) {
            if (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView == null) {
                return null;
            }
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, R.id.l7b);
        }
        if (type == C1142530fjE.LIZIZ) {
            if (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView == null) {
                return null;
            }
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, R.id.l67);
        }
        if (type == C1142530fjE.LIZ) {
            if (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView == null) {
                return null;
            }
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, R.id.l7a);
        }
        if (type != C1142530fjE.LJ || viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView == null) {
            return null;
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, R.id.l6__res_0x7f0a520f);
    }

    public final void LJIIIZ(View rootView, final C1145410fns c1145410fns) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        if (c1145410fns == null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.l8m).setVisibility(8);
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.l8m).setVisibility(0);
        if (StringUtilsKt.isNonNullOrEmpty(c1145410fns.LIZ())) {
            ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.l8h);
            if (imageView != null) {
                imageView.setVisibility(0);
            }
            FrescoHelper.bindImage((RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.l8h), c1145410fns.LIZ());
        } else {
            ImageView imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.l8h);
            if (imageView2 != null) {
                imageView2.setVisibility(8);
            }
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.l8n);
        if (textView != null) {
            textView.setText(c1145410fns.LIZJ());
        }
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.l8l);
        if (textView2 != null) {
            textView2.setText(c1145410fns.LIZIZ());
        }
        User user = new User();
        user.setUid(c1145410fns.LJFF());
        user.setSecUid(c1145410fns.LJ());
        user.setFollowStatus(0);
        if (c1145410fns.LIZLLL() == 3) {
            user.setFollowerStatus(1);
        } else {
            user.setFollowerStatus(0);
        }
        C19442610vF c19442610vF = new C19442610vF((InterfaceC1382030lxW) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.l8i), (InterfaceC19442910vI) new C19321610bj() { // from class: X.10Xz
            @Override // X.C19321610bj, X.InterfaceC19442910vI
            public final String getEnterFrom() {
                return "command_pop_invited";
            }

            @Override // X.C19321610bj, X.InterfaceC19442910vI
            public final String getPreviousPage() {
                if (GoldBoosterDowngradeImpl.LIZ().isTaskTabPageVisible()) {
                    return "task_page";
                }
                return "homepage_hot";
            }

            @Override // X.C19321610bj, X.InterfaceC19442910vI
            public final void LJ(int i, User user2) {
                String str;
                if (i != 0) {
                    FollowUserEvent followUserEvent = new FollowUserEvent("follow");
                    followUserEvent.LIZJ = "command_pop_invited";
                    followUserEvent.LJJJJZI = getPreviousPage();
                    String uid = user2.getUid();
                    followUserEvent.LJJJLL = uid;
                    followUserEvent.LLFII = uid;
                    if (c1145410fns.LIZLLL() == 3) {
                        str = "mutual";
                    } else {
                        str = "single";
                    }
                    followUserEvent.LJJZ = str;
                    followUserEvent.LJ("follow_tag", String.valueOf(c1145410fns.LIZLLL()), InterfaceC1992507kW.LIZ);
                    followUserEvent.post();
                }
            }
        }, false);
        this.LIZIZ = c19442610vF;
        c19442610vF.LJ(user);
        C19442610vF c19442610vF2 = this.LIZIZ;
        if (c19442610vF2 != null) {
            c19442610vF2.k = new InterfaceC19443610vP() { // from class: X.0fnu
                @Override // X.InterfaceC19443610vP
                public final boolean LIZ(int i) {
                    return i != 0;
                }
            };
        }
    }
}
