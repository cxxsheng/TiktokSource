package com.bytedance.android.livesdk.announcement.highlight;

import X.C1449190nhq;
import X.C1487900oiH;
import X.C1IDI;
import X.C264100AGn;
import android.view.View;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.wrds.syncdata.highlight.HighlightItem;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes49.dex */
public /* synthetic */ class AnnouncementHighlightAudienceWidgetOpt$customDragView$1 extends FunctionReferenceImpl implements Function1<View, Unit> {
    public AnnouncementHighlightAudienceWidgetOpt$customDragView$1(Object obj) {
        super(1, obj, AnnouncementHighlightAudienceWidgetOpt.class, "blockCurrentHighlight", "blockCurrentHighlight(Landroid/view/View;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(View view) {
        invoke2(view);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(View view) {
        C264100AGn c264100AGn;
        AnnouncementHighlightAudienceWidgetOpt announcementHighlightAudienceWidgetOpt = (AnnouncementHighlightAudienceWidgetOpt) this.receiver;
        announcementHighlightAudienceWidgetOpt.getClass();
        C1449190nhq.LIZ("click");
        announcementHighlightAudienceWidgetOpt.x = true;
        announcementHighlightAudienceWidgetOpt.zh("audience_close");
        HighlightItem highlightItem = announcementHighlightAudienceWidgetOpt.j;
        if (highlightItem != null) {
            c264100AGn = highlightItem.appointmentData;
        } else {
            c264100AGn = null;
        }
        C1487900oiH.LJII(c264100AGn, false);
        RxBus.LIZJ().LIZ(new C1IDI());
    }
}
