package com.bytedance.android.livesdk.announcement.highlight;

import X.C1449190nhq;
import X.C1487900oiH;
import X.C1IDI;
import android.view.View;
import com.bytedance.android.livesdk.rxbus.RxBus;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes49.dex */
public /* synthetic */ class AnnouncementHighlightAudienceWidget$customDragView$1 extends FunctionReferenceImpl implements Function1<View, Unit> {
    public AnnouncementHighlightAudienceWidget$customDragView$1(Object obj) {
        super(1, obj, AnnouncementHighlightAudienceWidget.class, "blockCurrentHighlight", "blockCurrentHighlight(Landroid/view/View;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(View view) {
        invoke2(view);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(View view) {
        AnnouncementHighlightAudienceWidget announcementHighlightAudienceWidget = (AnnouncementHighlightAudienceWidget) this.receiver;
        announcementHighlightAudienceWidget.getClass();
        C1449190nhq.LIZ("click");
        announcementHighlightAudienceWidget.x = true;
        announcementHighlightAudienceWidget.zh("audience_close");
        C1487900oiH.LJII(announcementHighlightAudienceWidget.w, false);
        RxBus.LIZJ().LIZ(new C1IDI());
    }
}
