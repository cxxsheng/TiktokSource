package X;

import Y.ACListenerS10S1300000_48;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.AvatarImageWithVerify;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.friends.model.SugMonitorBean;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.utils.UserVerify;
import java.util.regex.Matcher;
import java.util.regex.PatternSyntaxException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.1Cm1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2244301Cm1 extends C1383790m0M<IMUser> {
    public final View a;
    public final C2244291Cm0 b;
    public final TextView c;
    public final TextView d;
    public final AvatarImageWithVerify e;
    public final TextView f;
    public final TextView g;
    public final ImageView h;
    public int i;
    public String j;
    public InterfaceC2244221Clt k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public User f4664m;
    public final Lazy n;
    public final Lazy o;
    public SugMonitorBean p;
    public final boolean q;
    public final boolean r;
    public final /* synthetic */ C2244291Cm0 s;

    @Override // X.C1383790m0M
    public final void h2() {
    }

    public final int k2() {
        return ((Number) this.l.getValue()).intValue();
    }

    public final void i2(User user, String str) {
        if (!this.q) {
            View view = this.itemView;
            view.setBackground(C1030090cns.LIZ(view.getContext()));
        }
        this.f4664m = user;
        AvatarImageWithVerify avatarImageWithVerify = this.e;
        String customVerify = user.getCustomVerify();
        int verificationType = user.getVerificationType();
        UrlModel avatarThumb = user.getAvatarThumb();
        String weiboVerify = user.getWeiboVerify();
        avatarImageWithVerify.setUserData(new UserVerify(avatarThumb, customVerify, user.getEnterpriseVerifyReason(), Integer.valueOf(verificationType), weiboVerify, user.getAccountCertInfoStruct()));
        if (user.getFollowStatus() == 2 && !this.r) {
            this.h.setVisibility(0);
            this.h.setImageResource(R.drawable.__res_0x7f082586);
        } else {
            this.h.setVisibility(8);
        }
        this.d.setVisibility(8);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.a, new ACListenerS10S1300000_48(user, this, str, this.s, 0));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2244301Cm1(C2244291Cm0 c2244291Cm0, View container, C2244291Cm0 adapter) {
        boolean z;
        super(container);
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        this.s = c2244291Cm0;
        this.a = container;
        this.b = adapter;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(container, R.id.xli);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.c = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(container, R.id.lp__res_0x7f0a4f60);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.d = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(container, R.id.avatar);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.e = (AvatarImageWithVerify) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(container, R.id.ob2);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.f = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(container, R.id.desc);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.g = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(container, R.id.vwe);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.h = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        this.i = -1;
        this.j = "";
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 156));
        this.n = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 158));
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 157));
        if (c2244291Cm0.v == 2 && ((IExternalService) ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).ensureReady()).configService().avsettingsConfig().enableEditPageTitleEntry()) {
            z = true;
        } else {
            z = false;
        }
        this.q = z;
        this.r = c2244291Cm0.v == 1 || z;
    }

    public final SpannableString j2(int i, int i2, String str, String str2) {
        String strReplace$default = str2;
        if (StringsKt__StringsKt.contains$default((CharSequence) strReplace$default, '.', false, 2, (Object) null)) {
            strReplace$default = StringsKt__StringsJVMKt.replace$default(strReplace$default, ".", "\\.", false, 4, (Object) null);
        }
        SpannableString spannableString = new SpannableString(str);
        try {
            Matcher matcher = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(strReplace$default).matcher(spannableString);
            if (matcher.find()) {
                int iStart = matcher.start();
                int iEnd = matcher.end();
                if (iStart >= i2) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(i), iStart, iEnd, 33);
                }
            }
            return spannableString;
        } catch (PatternSyntaxException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fri.ada.atf", "ghigligkwo", "java/util/regex/PatternSyntaxException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return spannableString;
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.fri.ada.atf", "ghigligkwo", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Pattern.matcher: ");
            sb.append(e2.getMessage());
            CrashlyticsWrapper.log(6, "AtFriendsSearchAdapter", StringBuilderCache.release(sb));
            return spannableString;
        }
    }
}
