package X;

import X.AnonymousClass1591;
import X.C159G;
import X.C19315010af;
import X.C205139158s;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.model.AppImageUri;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.im.service.rips.ContentState;
import com.ss.android.ugc.aweme.im.service.rips.UnreadState;
import com.ss.android.ugc.aweme.im.service.session.IAction;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.notice.api.NoticeManager;
import com.ss.android.ugc.aweme.notice.api.bean.NotificationIndicator;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.socialnotice.bean.FollowNotice;
import com.ss.android.ugc.aweme.socialnotice.session.config.SessionInteractExtKt;
import com.ss.android.ugc.aweme.socialnotice.session.config.SocialNoticeConfigModel;
import com.ss.android.ugc.aweme.socialnotice.utils.NoticeConstantsHelper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.SocialLog;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.159G, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C159G extends AnonymousClass1592 {
    public String s;

    /* renamed from: t, reason: collision with root package name */
    public C1860750yPe f4165t;

    @Override // X.AnonymousClass1592
    public final void LJIJJLI(EventMapBuilder eventMapBuilder) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "eventMapBuilder");
    }

    @Override // X.AnonymousClass1592
    public final String LJJ() {
        return "fans";
    }

    @Override // X.InterfaceC1857260yK1
    public final AbstractC1859050yMu LJ() {
        final int i = this.l;
        final BaseNotice baseNotice = this.f4162m;
        AbstractC205131158k abstractC205131158k = new AbstractC205131158k(i, baseNotice) { // from class: X.159I
            @Override // X.AbstractC1859050yMu
            public final String LJIIZILJ() {
                return "fans_session";
            }

            @Override // X.AbstractC1859580yNl
            public final int LJJJJZ() {
                return 0;
            }

            @Override // X.AbstractC1859580yNl
            public final void LJJJLL(Object eventMapBuilder) {
                Intrinsics.checkNotNullParameter(eventMapBuilder, "eventMapBuilder");
            }

            @Override // X.AbstractC205131158k, X.AbstractC1859050yMu
            public final IAction LIZ() {
                return new IAction() { // from class: X.1590
                    @Override // com.ss.android.ugc.aweme.im.service.session.IAction
                    public final void LIZ(Context context, AbstractC1859050yMu abstractC1859050yMu, int i2, int i3, Map<String, String> map) {
                        if (i2 != 1 && i2 != 2) {
                            return;
                        }
                        C19315010af.LIZ("message", "click");
                        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "//notification_fans");
                        smartRouteBuildRoute.withParam("unRead_message_count", LJJII());
                        smartRouteBuildRoute.withParam("previous_page", "message");
                        smartRouteBuildRoute.withParam("show_unread_count_at_top_left_corner", true);
                        smartRouteBuildRoute.open();
                    }
                };
            }

            @Override // X.AbstractC205131158k, X.AbstractC1859050yMu
            public final void LJJIIZ() {
                super.LJJIIZ();
                LJJJJIZL(99997);
                LJJJJI(C19391710n2.LIZIZ.LJJIIJZLJL().LIZIZ());
                LJJIL(AppImageUri.parse(R.drawable.__res_0x7f080938));
            }

            @Override // X.AbstractC205131158k
            public final void LJJJLZIJ() {
                CrashlyticsWrapper.log(4, "InterActiveNoticeLog", "clear unread count before enter fans detail");
                int iLJI = NoticeConstantsHelper.LJI();
                NoticeManager.LIZ("FansNoticeSession_clearUnreadCount", iLJI);
                IMLog2.INSTANCE.getDelegate().logPostUnread(iLJI, 0, "social Fans clear");
                EventBusWrapper.post(new NotificationIndicator("FansNoticeSession_clearUnreadCount", iLJI, 0));
            }
        };
        abstractC205131158k.LJJIL(LJIIJ().getAvatar());
        abstractC205131158k.LJJJJI(LJIIJ().getTitle());
        return abstractC205131158k;
    }

    @Override // com.ss.android.ugc.aweme.im.service.rips.SessionInteract
    public final InterfaceC1857730yKm LJII() {
        String content;
        String str;
        UnreadState.UnreadStyle unreadStyle;
        boolean zLIZIZ;
        FollowNotice followNotice;
        LJJIIJ();
        boolean zBooleanValue = C158Z.LIZIZ.LJJ().getSecond().booleanValue();
        if (C158L.LIZIZ(this.l)) {
            zBooleanValue = true;
        }
        SocialLog socialLog = SocialLog.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FansSessionInteract buildUIState, unreadCount ");
        sb.append(this.q);
        sb.append(", isShowYellowDot ");
        sb.append(zBooleanValue);
        socialLog.LIZLLL("Social_Notice", StringBuilderCache.release(sb));
        this.p = zBooleanValue;
        C19391710n2 c19391710n2 = C19391710n2.LIZIZ;
        InterfaceC194728110h interfaceC194728110hLJJIIJZLJL = c19391710n2.LJJIIJZLJL();
        BaseNotice baseNotice = this.f4162m;
        C1860750yPe c1860750yPe = null;
        if (baseNotice != null && (followNotice = baseNotice.getFollowNotice()) != null) {
            content = followNotice.getContent();
        } else {
            content = null;
        }
        this.r = interfaceC194728110hLJJIIJZLJL.LIZ(content);
        String strLJJIFFI = LJJIFFI(null);
        Intrinsics.checkNotNullParameter(strLJJIFFI, "<set-?>");
        this.o = strLJJIFFI;
        String str2 = this.a;
        int i = this.b;
        String strLIZIZ = c19391710n2.LJJIIJZLJL().LIZIZ();
        AppImageUri appImageUri = AppImageUri.parse(R.drawable.__res_0x7f080938);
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
        AnonymousClass1591 anonymousClass1591 = this.j;
        if (anonymousClass1591 != null) {
            zLIZIZ = anonymousClass1591.LIZIZ(this);
        } else {
            zLIZIZ = false;
        }
        if (C205139158s.LIZIZ.LIZIZ().LJIJJ()) {
            c1860750yPe = this.f4165t;
        }
        return new C1857680yKh(str2, i, strLIZIZ, appImageUri, contentState, str, unreadState, new Function5<View, View, Integer, Integer, Map<String, ? extends String>, Unit>() { // from class: com.ss.android.ugc.aweme.socialnotice.session.FansSessionInteract$buildUIState$1
            {
                super(5);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function5
            public /* bridge */ /* synthetic */ Unit invoke(View view, View view2, Integer num, Integer num2, Map<String, ? extends String> map) {
                boolean z;
                String strCreateJumpSourceBtmToken;
                View itemView = view;
                View view3 = view2;
                int iIntValue = num.intValue();
                int iIntValue2 = num2.intValue();
                Map<String, ? extends String> param = map;
                Intrinsics.checkNotNullParameter(itemView, "itemView");
                Intrinsics.checkNotNullParameter(view3, "view");
                Intrinsics.checkNotNullParameter(param, "param");
                if (iIntValue2 != 1 && iIntValue2 != 2) {
                    if (iIntValue2 == 0 && C205139158s.LIZIZ.LIZIZ().LJIJJ()) {
                        C159G c159g = this.this$0;
                        Context context = view3.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        C159G c159g2 = this.this$0;
                        SessionInteractExtKt.LIZIZ(c159g, context, c159g2.l, "fans_session", new ALambdaS896S0100000_12(c159g2, 912));
                    }
                } else {
                    this.this$0.LJJII(param);
                    this.this$0.LJJIII();
                    C19315010af.LIZ("message", "click");
                    int i3 = this.this$0.l;
                    C205139158s c205139158s = C205139158s.LIZIZ;
                    c205139158s.LJIJJLI().LIZ(0, i3);
                    AnonymousClass1591 anonymousClass15912 = this.this$0.j;
                    if (anonymousClass15912 != null && anonymousClass15912.LIZ()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        Bundle bundle = new Bundle();
                        bundle.putInt("unRead_message_count", this.this$0.q);
                        bundle.putString("previous_page", "message");
                        bundle.putString("enter_method", "click_message_notification");
                        bundle.putBoolean("show_unread_count_at_top_left_corner", true);
                        Fragment fragmentLJJIIZI = c205139158s.LJJIIZI(bundle);
                        AnonymousClass1591 anonymousClass15913 = this.this$0.j;
                        if (anonymousClass15913 != null) {
                            Context context2 = view3.getContext();
                            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                            anonymousClass15913.LIZLLL(context2, fragmentLJJIIZI, "fans_fragment");
                        }
                    } else {
                        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(AppContextManager.INSTANCE.getApplicationContext(), "//notification_fans");
                        smartRouteBuildRoute.withParam("unRead_message_count", this.this$0.q);
                        smartRouteBuildRoute.withParam("previous_page", "message");
                        smartRouteBuildRoute.withParam("enter_method", "click_message_notification");
                        smartRouteBuildRoute.withParam("show_unread_count_at_top_left_corner", true);
                        if (PlatformAbility.LIZIZ.getBizSessionLegou().LJIILL()) {
                            BtmSDK btmSDK = BtmSDK.INSTANCE;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("c580804.d010544_i");
                            sb2.append(iIntValue);
                            String strRelease = StringBuilderCache.release(sb2);
                            PageFinder pageFinderVia = PageFinder.via(view3);
                            Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
                            strCreateJumpSourceBtmToken = btmSDK.createJumpSourceBtmToken(strRelease, pageFinderVia, null);
                        } else {
                            strCreateJumpSourceBtmToken = null;
                        }
                        smartRouteBuildRoute.withParam("source_btm_token", strCreateJumpSourceBtmToken);
                        smartRouteBuildRoute.open();
                    }
                    C159G c159g3 = this.this$0;
                    c159g3.q = 0;
                    c159g3.LJIIZILJ();
                }
                return Unit.INSTANCE;
            }
        }, zLIZIZ, null, c1860750yPe);
    }

    @Override // X.AnonymousClass1592, X.InterfaceC1861720yRD
    public final void LIZLLL(Function0<String> provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.s = provider.invoke();
    }

    @Override // X.AnonymousClass1592
    public final int LJJI(int i) {
        return NoticeManager.LJII(i);
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [T, kotlin.Unit] */
    @Override // X.AnonymousClass1592, X.InterfaceC1861720yRD
    public final void LIZJ(Function1<? super Boolean, C1860750yPe> provider) {
        boolean z;
        Intrinsics.checkNotNullParameter(provider, "provider");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        if (!C205139158s.LIZIZ.LIZIZ().LJIJJ()) {
            return;
        }
        if (this.i == 50) {
            z = true;
        } else {
            z = false;
        }
        this.f4165t = provider.invoke(Boolean.valueOf(z));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Type inference failed for: r0v11, types: [T, kotlin.Unit] */
    public C159G(int i, BaseNotice baseNotice) {
        int i2;
        if (!C205139158s.LIZIZ.LIZIZ().LJIJJ()) {
            i2 = 99997;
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
        super("fans_session", createTime, i2, i, baseNotice);
        this.f4165t = SessionInteractExtKt.LIZ(this);
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        LJJIIJ();
        SocialLog socialLog = SocialLog.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FansSessionInteract init, unreadCount ");
        sb.append(this.q);
        socialLog.LIZLLL("Social_Notice", StringBuilderCache.release(sb));
    }
}
