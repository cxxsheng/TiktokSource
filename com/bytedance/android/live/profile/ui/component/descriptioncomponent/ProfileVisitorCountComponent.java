package com.bytedance.android.live.profile.ui.component.descriptioncomponent;

import X.AbstractC954790aqQ;
import X.C954840aqV;
import X.C955080aqt;
import X.InterfaceC954800aqR;
import X.InterfaceC954850aqW;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.NewProfileUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.profile.p008enum.TrackArea;
import com.bytedance.android.live.profile.ui.base.ComponentType;
import com.bytedance.android.live.room.api.view.SimpleIndicatorTextSwitcher;
import com.bytedance.android.live.service.preinflate.ProfilePreInflateUtil;
import com.bytedance.android.live.service.preinflate.ProfilePreInflateViewInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.Disposable;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes16.dex */
public final class ProfileVisitorCountComponent extends AbstractC954790aqQ {
    public final InterfaceC954850aqW LIZIZ;
    public ImageView LIZJ;
    public TextView LIZLLL;
    public TextView LJ;
    public SimpleIndicatorTextSwitcher LJFF;
    public View LJI;
    public View LJII;
    public View LJIIIIZZ;
    public Context LJIIIZ;
    public Disposable LJIIJ;
    public Disposable LJIIJJI;
    public final String LJIIL;
    public final String LJIILIIL;
    public final String LJIILJJIL;
    public final String LJIILL;
    public final String LJIILLIIL;

    @Override // X.InterfaceC955240ar9
    public final ComponentType getComponentType() {
        return ComponentType.VisitorCount.INSTANCE;
    }

    @Override // X.AbstractC954790aqQ, X.InterfaceC955240ar9
    public final void LIZJ() {
        Disposable disposable = this.LJIIJ;
        if (disposable != null && (!disposable.isDisposed())) {
            disposable.dispose();
        }
        Disposable disposable2 = this.LJIIJJI;
        if (disposable2 != null && (!disposable2.isDisposed())) {
            disposable2.dispose();
        }
    }

    @Override // X.AbstractC954790aqQ, X.InterfaceC955240ar9
    public final void LJFF(NewProfileUser user) {
        Intrinsics.checkNotNullParameter(user, "user");
        this.LIZIZ.bi(TrackArea.TopWhiteArea, "visitor_entrance");
    }

    @Override // X.InterfaceC955240ar9
    public final void LJIIIIZZ(NewProfileUser newUser) {
        Intrinsics.checkNotNullParameter(newUser, "newUser");
        ALogger.i("NewUserProfile_ProfilePre", "ProfileVisitorCountComponent update");
    }

    public ProfileVisitorCountComponent(C954840aqV profileContext) {
        Intrinsics.checkNotNullParameter(profileContext, "profileContext");
        this.LIZIZ = profileContext;
        this.LJIIL = "entrance_type";
        this.LJIILIIL = "red_dot";
        this.LJIILJJIL = "visitor_number";
        this.LJIILL = "click_user_position";
        this.LJIILLIIL = "package_id";
    }

    public static String LJIIJJI(long j) {
        boolean z;
        if (j <= 9999) {
            return String.valueOf(j);
        }
        double dRound = Math.round((j / 10000) * 100) / 100.0d;
        if (dRound % 1 == 0.0d) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append((int) dRound);
            sb.append((char) 19975);
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        String str = String.format("%.2f", Arrays.copyOf(new Object[]{Double.valueOf(dRound)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        sb2.append(StringsKt__StringsKt.trimEnd(StringsKt__StringsKt.trimEnd(str, '0'), '.'));
        sb2.append((char) 19975);
        return StringBuilderCache.release(sb2);
    }

    @Override // X.AbstractC954790aqQ, X.InterfaceC955240ar9
    public final void LJ(InterfaceC954800aqR interfaceC954800aqR) {
        View viewLIZIZ;
        SimpleIndicatorTextSwitcher simpleIndicatorTextSwitcher;
        ImageView imageView;
        TextView textView;
        TextView textView2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.LJIIIZ = ((C955080aqt) interfaceC954800aqR).getContext();
        if (ProfilePreInflateUtil.LIZ()) {
            viewLIZIZ = ((C955080aqt) interfaceC954800aqR).LIZJ(ProfilePreInflateViewInfo.TTLIVE_PROFILE_VISITOR_COUNT, true);
        } else {
            viewLIZIZ = ((C955080aqt) interfaceC954800aqR).LIZIZ(R.layout.__res_0x7f0d4073, true);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = null;
        if (viewLIZIZ != null) {
            simpleIndicatorTextSwitcher = (SimpleIndicatorTextSwitcher) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ, R.id._1gj_res_0x7f0ab2c7);
        } else {
            simpleIndicatorTextSwitcher = null;
        }
        this.LJFF = simpleIndicatorTextSwitcher;
        if (viewLIZIZ != null) {
            imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ, R.id._1ch_res_0x7f0ab225);
        } else {
            imageView = null;
        }
        this.LIZJ = imageView;
        if (viewLIZIZ != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ, R.id._1gl_res_0x7f0ab2c9);
        } else {
            textView = null;
        }
        this.LIZLLL = textView;
        if (viewLIZIZ != null) {
            textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ, R.id._1gn_res_0x7f0ab2cb);
        } else {
            textView2 = null;
        }
        this.LJ = textView2;
        if (viewLIZIZ != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ, R.id._1dl_res_0x7f0ab251);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.LJI = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (viewLIZIZ != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ, R.id._1gk_res_0x7f0ab2c8);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        }
        this.LJII = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        if (viewLIZIZ != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ, R.id._1gm_res_0x7f0ab2ca);
        }
        this.LJIIIIZZ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        SimpleIndicatorTextSwitcher simpleIndicatorTextSwitcher2 = this.LJFF;
        if (simpleIndicatorTextSwitcher2 != null) {
            simpleIndicatorTextSwitcher2.setAnimateFirstView(false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x0261  */
    @Override // X.InterfaceC955240ar9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(com.bytedance.android.live.base.model.user.NewProfileUser r14) {
        /*
            Method dump skipped, instructions count: 790
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.profile.ui.component.descriptioncomponent.ProfileVisitorCountComponent.LIZLLL(com.bytedance.android.live.base.model.user.NewProfileUser):void");
    }
}
