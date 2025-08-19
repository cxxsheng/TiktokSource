package com.bytedance.android.livesdk.announcement.highlight;

import X.C1486070ofK;
import X.C1487900oiH;
import X.C264100AGn;
import X.InterfaceC1485280oe3;
import android.content.Context;
import android.view.View;
import com.bytedance.android.live.core.setting.CoreSettingUtil;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.user.LiveEmptyObserver;
import com.bytedance.android.livesdk.user.MiddlewareLoginParams;
import com.bytedance.android.livesdk.user.UserCenter;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public /* synthetic */ class AnnouncementHighlightAudienceWidgetOpt$customDragView$2 extends FunctionReferenceImpl implements Function1<View, Unit> {
    public AnnouncementHighlightAudienceWidgetOpt$customDragView$2(Object obj) {
        super(1, obj, AnnouncementHighlightAudienceWidgetOpt.class, "onSubscribe", "onSubscribe(Landroid/view/View;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(View view) {
        invoke2(view);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(View p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        AnnouncementHighlightAudienceWidgetOpt announcementHighlightAudienceWidgetOpt = (AnnouncementHighlightAudienceWidgetOpt) this.receiver;
        announcementHighlightAudienceWidgetOpt.getClass();
        if (!((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ().isLogin()) {
            InterfaceC1485280oe3 interfaceC1485280oe3LJIIIIZZ = ((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ();
            Context context = announcementHighlightAudienceWidgetOpt.getContext();
            MiddlewareLoginParams.Builder builder = MiddlewareLoginParams.builder();
            builder.setMsg(CoreSettingUtil.getLoginPromptForFollow());
            builder.setImageUrl(CoreSettingUtil.getLoginImageForFollow());
            builder.setEnterFrom("live_detail");
            builder.setActionType("subscribe");
            builder.setSource("live");
            builder.setFromType(-1);
            ((UserCenter) interfaceC1485280oe3LJIIIIZZ).login(context, builder.build()).subscribe(new LiveEmptyObserver());
            return;
        }
        announcementHighlightAudienceWidgetOpt.Fh(false);
        C264100AGn c264100AGn = announcementHighlightAudienceWidgetOpt.w;
        boolean z = announcementHighlightAudienceWidgetOpt.v;
        C1487900oiH.LJIIJ(c264100AGn, !z, z);
    }
}
