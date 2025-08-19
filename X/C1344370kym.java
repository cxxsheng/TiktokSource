package X;

import android.text.TextUtils;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.google.common.collect.Lists;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.qrcode.handler.ScanResult;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kym, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1344370kym extends AbstractC942680aWt {
    @Override // X.AbstractC942680aWt
    public final String LIZJ() {
        return "prop";
    }

    @Override // X.AbstractC942680aWt
    public final boolean LIZIZ(ScanResult data) throws NumberFormatException {
        Intrinsics.checkNotNullParameter(data, "data");
        super.LIZIZ(data);
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(AppMonitor.INSTANCE.getCurrentActivity(), "//stickers/detail");
        smartRouteBuildRoute.withParam("extra_stickers", Lists.LIZ(data.LJI));
        smartRouteBuildRoute.open();
        if (!TextUtils.isEmpty(data.LJI)) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "scan");
            eventMapBuilderNewBuilder.appendParam("prop_id", data.LJI);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_prop_detail", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.refactor.douyin.feed.share.scanhandler.action.StickerDetailSchemaAction", "com.ss.android.ugc.aweme.refactor.douyin.feed.share.scanhandler.action.StickerDetailSchemaAction", "doAction", "(Lcom/ss/android/ugc/aweme/qrcode/handler/ScanResult;)Z", "0");
        }
        return true;
    }
}
