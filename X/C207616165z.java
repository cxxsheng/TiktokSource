package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.165z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C207616165z {
    public static void LIZ(Function1 callback) {
        int i;
        Intrinsics.checkNotNullParameter(callback, "callback");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "scan");
        eventMapBuilderNewBuilder.appendParam("tab_name", "all");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_upload_tab", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.qrcode.presenter.ScanPresenterV2", "com.ss.android.ugc.aweme.qrcode.presenter.ScanPresenterV2", "clickAlbum", "(Lkotlin/jvm/functions/Function1;)V", "0");
        if (C20717015vJ.LIZIZ()) {
            i = 9;
        } else {
            i = 2;
        }
        callback.invoke(Integer.valueOf(i));
    }
}
