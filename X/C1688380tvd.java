package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.dispatcher.IDispatcher;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.video.channel.extensions.MLVideoCommonMobExtentionsKt;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tvd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1688380tvd extends AbstractC2204171B8i {
    public final InterfaceC1688340tvZ a;

    public C1688380tvd(InterfaceC1688340tvZ config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.a = config;
    }

    @Override // X.AbstractC2204171B8i
    public final void onCardDisplay(CardContextState contextState) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        super.onCardDisplay(contextState);
        Aweme aweme = getAweme();
        if (aweme != null) {
            getPageContext().M70(new C2203461B5p(aweme, getCardContext().LJFF(), this.a.LIZ(aweme), contextState.LIZIZ), IDispatcher.EventType.NONE);
        }
    }

    @Override // X.AbstractC2204171B8i
    public final void onBindData(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        super.onBindData(aweme);
        int iLJFF = getCardContext().LJFF();
        String strLIZ = this.a.LIZ(aweme);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("show_order", iLJFF);
        if (strLIZ != null) {
            eventMapBuilderNewBuilder.appendParam(MiPushMessage.KEY_TITLE, strLIZ);
        }
        MLVideoCommonMobExtentionsKt.LJ(eventMapBuilderNewBuilder, aweme);
        MLVideoCommonMobExtentionsKt.LIZ(aweme, "homepage_mediumvideo", eventMapBuilderNewBuilder);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("client_show_step_one_pix", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.ml.video.channel.mob.business.MLChannelCardMobKt", "com.ss.android.ugc.aweme.ml.video.channel.mob.business.MLChannelCardMobKt", "mlCustomClientShowBind", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;ILjava/lang/String;)V", ProfileManager.VERSION);
    }
}
