package X;

import com.bytedance.ies.hunter.base.HunterContainerView;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.ss.android.ugc.aweme.page.AbsCommentHunterPageItemFragment;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0e2m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public abstract class AbstractC1077770e2m implements JsEventSubscriber {
    public final String a;
    public final /* synthetic */ AbsCommentHunterPageItemFragment b;

    public abstract void LIZ(Js2NativeEvent js2NativeEvent);

    @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
    public final void onReceiveJsEvent(Js2NativeEvent jsEvent) {
        String strOptString;
        Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
        XReadableMap params = jsEvent.getParams();
        String containerId = null;
        if (params != null) {
            strOptString = XCollectionsKt.optString(params, "containerID", "");
        } else {
            strOptString = null;
        }
        HunterContainerView hunterContainerView = this.b.h;
        if (hunterContainerView != null) {
            containerId = hunterContainerView.getContainerId();
        }
        if (Intrinsics.areEqual(strOptString, containerId) && Intrinsics.areEqual(jsEvent.getEventName(), this.a)) {
            LIZ(jsEvent);
        }
    }

    public AbstractC1077770e2m(AbsCommentHunterPageItemFragment absCommentHunterPageItemFragment, String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        this.b = absCommentHunterPageItemFragment;
        this.a = eventName;
    }
}
