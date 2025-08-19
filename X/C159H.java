package X;

import X.C128800Uh;
import X.C159H;
import X.C205139158s;
import android.content.Context;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.model.AppImageUri;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.im.service.rips.ContentState;
import com.ss.android.ugc.aweme.im.service.rips.UnreadState;
import com.ss.android.ugc.aweme.im.service.session.IAction;
import com.ss.android.ugc.aweme.notice.api.NoticeManager;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.socialnotice.session.config.SessionInteractExtKt;
import com.ss.android.ugc.aweme.socialnotice.session.config.SocialNoticeConfigModel;
import com.ss.android.ugc.aweme.socialnotice.utils.NoticeConstantsHelper;
import com.ss.android.ugc.aweme.socialnotice.view.activity.NotificationDetailActivity;
import com.ss.android.ugc.aweme.utils.SocialLog;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.159H, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C159H extends AnonymousClass1592 {
    public String s;

    /* renamed from: t, reason: collision with root package name */
    public C1860750yPe f4166t;

    @Override // X.AnonymousClass1592
    public final String LJJ() {
        return "flame";
    }

    @Override // X.InterfaceC1857260yK1
    public final AbstractC1859050yMu LJ() {
        final int i = this.l;
        final BaseNotice baseNotice = this.f4162m;
        AbstractC205131158k abstractC205131158k = new AbstractC205131158k(i, baseNotice) { // from class: X.159J
            @Override // X.AbstractC1859050yMu
            public final String LJIIZILJ() {
                return "flame_session";
            }

            @Override // X.AbstractC1859580yNl
            public final int LJJJJZ() {
                return 7;
            }

            @Override // X.AbstractC205131158k
            public final void LJJJLZIJ() {
            }

            @Override // X.AbstractC205131158k, X.AbstractC1859050yMu
            public final IAction LIZ() {
                return new IAction() { // from class: X.158x
                    @Override // com.ss.android.ugc.aweme.im.service.session.IAction
                    public final void LIZ(Context context, AbstractC1859050yMu abstractC1859050yMu, int i2, int i3, Map<String, String> map) {
                        if (i2 != 1 && i2 != 2) {
                            return;
                        }
                        int[] iArr = {NoticeConstantsHelper.LIZIZ()};
                        Lazy lazy = NoticeManager.LIZ;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, NotificationDetailActivity.Y3(context, 7, NoticeManager.LJI(iArr), null, null));
                    }
                };
            }

            @Override // X.AbstractC205131158k, X.AbstractC1859050yMu
            public final void LJJIIZ() {
                super.LJJIIZ();
                LJJJJIZL(99993);
                LJJJJI(AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f1163bb));
                LJJIL(AppImageUri.parse(R.drawable.__res_0x7f080939));
            }

            @Override // X.AbstractC1859580yNl
            public final void LJJJLL(Object eventMapBuilder) {
                Intrinsics.checkNotNullParameter(eventMapBuilder, "eventMapBuilder");
                C1069970dqC.LIZ((EventMapBuilder) eventMapBuilder, LJJLI(), "notification_notice");
            }
        };
        abstractC205131158k.LJJIL(LJIIJ().getAvatar());
        abstractC205131158k.LJJJJI(LJIIJ().getTitle());
        return abstractC205131158k;
    }

    @Override // com.ss.android.ugc.aweme.im.service.rips.SessionInteract
    public final InterfaceC1857730yKm LJII() {
        String str;
        UnreadState.UnreadStyle unreadStyle;
        LJJIIJ();
        boolean zBooleanValue = C158Z.LIZIZ.LJJ().getSecond().booleanValue();
        if (C158L.LIZIZ(this.l)) {
            zBooleanValue = true;
        }
        SocialLog socialLog = SocialLog.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FlameSessionInteract buildUIState, unreadCount ");
        sb.append(this.q);
        sb.append(", isShowYellowDot ");
        sb.append(zBooleanValue);
        socialLog.LIZLLL("Social_Notice", StringBuilderCache.release(sb));
        this.p = zBooleanValue;
        C1860750yPe c1860750yPe = null;
        String strLJJIFFI = LJJIFFI(null);
        Intrinsics.checkNotNullParameter(strLJJIFFI, "<set-?>");
        this.o = strLJJIFFI;
        int i = this.b;
        String string = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f1163bb);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        AppImageUri appImageUri = AppImageUri.parse(R.drawable.__res_0x7f080939);
        ContentState contentState = new ContentState(this.o, CollectionsKt__CollectionsKt.emptyList());
        if (!IMInternalProxy.get().getExperimentService().LJIIL()) {
            str = null;
        } else {
            str = this.s;
        }
        int i2 = this.q;
        if (zBooleanValue) {
            unreadStyle = UnreadState.UnreadStyle.Dot;
        } else {
            unreadStyle = UnreadState.UnreadStyle.Number;
        }
        UnreadState unreadState = new UnreadState(i2, unreadStyle, 0, this.l);
        if (C128800Uh.LIZ()) {
            c1860750yPe = this.f4166t;
        }
        return new C1857680yKh("flame_session", i, string, appImageUri, contentState, str, unreadState, new Function5<View, View, Integer, Integer, Map<String, ? extends String>, Unit>() { // from class: com.ss.android.ugc.aweme.socialnotice.session.FlameSessionInteract$buildUIState$1
            {
                super(5);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function5
            public /* bridge */ /* synthetic */ Unit invoke(View view, View view2, Integer num, Integer num2, Map<String, ? extends String> map) {
                View itemView = view;
                View view3 = view2;
                num.intValue();
                int iIntValue = num2.intValue();
                Map<String, ? extends String> param = map;
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                Intrinsics.checkNotNullParameter(view3, "view");
                Intrinsics.checkNotNullParameter(param, "param");
                if (iIntValue != 1 && iIntValue != 2) {
                    if (iIntValue == 0 && C128800Uh.LIZ()) {
                        C159H c159h = this.this$0;
                        Context context = view3.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        C159H c159h2 = this.this$0;
                        SessionInteractExtKt.LIZIZ(c159h, context, c159h2.l, "flame_session", new ALambdaS896S0100000_12(c159h2, 913));
                    }
                } else {
                    this.this$0.LJJII(param);
                    this.this$0.LJJIII();
                    C205139158s.LIZIZ.LJIJJLI().LIZ(7, this.this$0.l);
                    Context context2 = itemView.getContext();
                    int[] iArr = {NoticeConstantsHelper.LIZIZ()};
                    Lazy lazy = NoticeManager.LIZ;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context2, NotificationDetailActivity.Y3(context2, 7, NoticeManager.LJI(iArr), null, null));
                    C159H c159h3 = this.this$0;
                    c159h3.q = 0;
                    c159h3.LJIIZILJ();
                }
                return Unit.INSTANCE;
            }
        }, false, null, c1860750yPe);
    }

    @Override // X.AnonymousClass1592, X.InterfaceC1861720yRD
    public final void LIZLLL(Function0<String> provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.s = provider.invoke();
    }

    @Override // X.AnonymousClass1592
    public final void LJIJJLI(EventMapBuilder eventMapBuilder) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "eventMapBuilder");
        C1069970dqC.LIZ(eventMapBuilder, this.f4162m, "notification_notice");
    }

    @Override // X.AnonymousClass1592
    public final int LJJI(int i) {
        return NoticeManager.LJII(i);
    }

    @Override // X.AnonymousClass1592, X.InterfaceC1861720yRD
    public final void LIZJ(Function1<? super Boolean, C1860750yPe> provider) {
        boolean z;
        Intrinsics.checkNotNullParameter(provider, "provider");
        if (!C128800Uh.LIZ()) {
            return;
        }
        if (this.i == 50) {
            z = true;
        } else {
            z = false;
        }
        this.f4166t = provider.invoke(Boolean.valueOf(z));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C159H(int i, BaseNotice baseNotice) {
        int i2;
        C1860750yPe c1860750yPeLIZ;
        if (!C128800Uh.LIZ()) {
            i2 = 99993;
        } else if (SocialNoticeConfigModel.LIZ(i)) {
            i2 = 50;
        } else {
            i2 = 0;
        }
        long createTime = 0;
        if (baseNotice != null) {
            if (baseNotice.getCreateTime() < 10000000000L) {
                if (baseNotice != null) {
                    createTime = baseNotice.getCreateTime();
                }
                createTime *= 1000;
            } else if (baseNotice != null) {
                createTime = baseNotice.getCreateTime();
            }
        } else {
            createTime *= 1000;
        }
        super("flame_session", createTime, i2, i, baseNotice);
        if (C128800Uh.LIZ()) {
            c1860750yPeLIZ = SessionInteractExtKt.LIZ(this);
        } else {
            c1860750yPeLIZ = null;
        }
        this.f4166t = c1860750yPeLIZ;
        LJJIIJ();
        SocialLog socialLog = SocialLog.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FlameSessionInteract init, unreadCount ");
        sb.append(this.q);
        socialLog.LIZLLL("Social_Notice", StringBuilderCache.release(sb));
    }
}
