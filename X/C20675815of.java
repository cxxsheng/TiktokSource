package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.refactor.douyin.live.share.LiveSharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15of, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20675815of {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(SharePackage sharePackage, String functionName) {
        LiveSharePackage liveSharePackage;
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(functionName, "functionName");
        if ((sharePackage instanceof LiveSharePackage) && (liveSharePackage = (LiveSharePackage) sharePackage) != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam(liveSharePackage.a.getLogV3Params());
            eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) liveSharePackage.a.getLogExtraParams());
            if (((LiveSharePackage) sharePackage).e == 31) {
                str = "live_take_page";
            } else if (liveSharePackage.a.isAnchor()) {
                str = "live_take_detail";
            } else {
                str = "live_detail";
            }
            eventMapBuilderNewBuilder.appendParam("event_page", str);
            eventMapBuilderNewBuilder.appendParam("enter_from", "live_room");
            eventMapBuilderNewBuilder.appendParam("function_name", functionName);
            if (liveSharePackage.a.isAnchor()) {
                str2 = "anchor";
            } else {
                str2 = "audience";
            }
            eventMapBuilderNewBuilder.appendParam("user_type", str2);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("more_button_function_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.refactor.douyin.live.share.LiveShareMobUtil", "com.ss.android.ugc.aweme.refactor.douyin.live.share.LiveShareMobUtil", "mobLiveSharePanelFunctionClick", "(Lcom/ss/android/ugc/aweme/sharer/ui/SharePackage;Ljava/lang/String;)V", "0");
        }
    }

    public static void LIZIZ(SharePackage sharePackage, String functionName) {
        LiveSharePackage liveSharePackage;
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(functionName, "functionName");
        if ((sharePackage instanceof LiveSharePackage) && (liveSharePackage = (LiveSharePackage) sharePackage) != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam(liveSharePackage.a.getLogV3Params());
            eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) liveSharePackage.a.getLogExtraParams());
            if (((LiveSharePackage) sharePackage).e == 31) {
                str = "live_take_page";
            } else if (liveSharePackage.a.isAnchor()) {
                str = "live_take_detail";
            } else {
                str = "live_detail";
            }
            eventMapBuilderNewBuilder.appendParam("event_page", str);
            eventMapBuilderNewBuilder.appendParam("enter_from", "live_room");
            eventMapBuilderNewBuilder.appendParam("function_name", functionName);
            if (liveSharePackage.a.isAnchor()) {
                str2 = "anchor";
            } else {
                str2 = "audience";
            }
            eventMapBuilderNewBuilder.appendParam("user_type", str2);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("more_button_function_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.refactor.douyin.live.share.LiveShareMobUtil", "com.ss.android.ugc.aweme.refactor.douyin.live.share.LiveShareMobUtil", "mobLiveSharePanelFunctionShow", "(Lcom/ss/android/ugc/aweme/sharer/ui/SharePackage;Ljava/lang/String;)V", "0");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0188  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(com.ss.android.ugc.aweme.sharer.ui.SharePackage r16, java.lang.String r17, boolean r18) {
        /*
            Method dump skipped, instructions count: 395
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20675815of.LIZJ(com.ss.android.ugc.aweme.sharer.ui.SharePackage, java.lang.String, boolean):void");
    }
}
