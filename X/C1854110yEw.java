package X;

import bolts.Continuation;
import bolts.Task;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.im.service.service.ActionType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yEw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public class C1854110yEw implements InterfaceC1854050yEq {
    public final int LIZ;
    public final String LIZIZ;
    public long LIZJ;

    @Override // X.InterfaceC1854050yEq
    public void LIZ(C1853930yEe data) {
        Intrinsics.checkNotNullParameter(data, "data");
        int i = C1854000yEl.LIZ[data.LIZ.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    C21602919Zo.LIZJ("avatar_icon", "click", C13E4.LIZ(this.LIZ), "icon", false);
                }
            } else {
                LIZJ("avatar_icon_call_click", this.LIZIZ);
            }
        } else {
            LIZJ("avatar_icon_video_click", this.LIZIZ);
        }
        this.LIZJ = System.currentTimeMillis();
    }

    public C1854110yEw(int i, String str) {
        this.LIZ = i;
        this.LIZIZ = str;
    }

    public static void LIZJ(String str, String str2) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.popwindow.FeedPopupActionCallback", "com.ss.android.ugc.aweme.feed.popwindow.FeedPopupActionCallback", "logEvent", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    @Override // X.InterfaceC1854050yEq
    public final void LIZIZ(Object obj, C1853930yEe data) {
        Intrinsics.checkNotNullParameter(data, "data");
        ActionType actionType = data.LIZ;
        final long j = this.LIZJ;
        if (actionType == ActionType.ACTION_TYPE_REPLY && (obj instanceof Task)) {
            ((Task) obj).continueWith(new Continuation() { // from class: X.0yEx
                @Override // bolts.Continuation
                public final Object then(Task<?> task) {
                    Object result = task.getResult();
                    if (Intrinsics.areEqual(result, (Object) 1)) {
                        C21602919Zo.LIZJ("avatar_icon", "send", C13E4.LIZ(this.a.LIZ), "icon", false);
                        return null;
                    }
                    if (!Intrinsics.areEqual(result, (Object) 2)) {
                        return null;
                    }
                    C13E4.LJFF(this.a.LIZ, Long.valueOf(j));
                    return null;
                }
            });
        }
    }
}
