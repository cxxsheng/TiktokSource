package X;

import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.familiar.FamiliarFeedUtil;
import com.ss.android.ugc.aweme.initializer.AVServiceProxyImpl;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.shortvideo.CurPlayVideoRecord;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kpe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1338710kpe {
    public static final String LIZ;
    public static final String LIZIZ;
    public static final String LIZJ;
    public static final String LIZLLL;
    public static final String LJ;

    static {
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        String string = appContextManager.getApplicationContext().getString(R.string.__res_0x7f112418);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        LIZ = string;
        String string2 = appContextManager.getApplicationContext().getString(R.string.__res_0x7f112411);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        LIZIZ = string2;
        String string3 = appContextManager.getApplicationContext().getString(R.string.__res_0x7f11602a);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        LIZJ = string3;
        String string4 = appContextManager.getApplicationContext().getString(R.string.__res_0x7f112417);
        Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
        LIZLLL = string4;
        String string5 = appContextManager.getApplicationContext().getString(R.string.__res_0x7f112410);
        Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
        LJ = string5;
    }

    public static void LIZ(String str) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("shoot_way", "inspiration_page");
        eventMapBuilderNewBuilder.appendParam("creation_id", FamiliarFeedUtil.LIZJ);
        eventMapBuilderNewBuilder.appendParam("enter_from", "inspiration_page");
        CurPlayVideoRecord curPlayVideoRecord = CurPlayVideoRecord.INSTANCE;
        String videoId = curPlayVideoRecord.getVideoId();
        String str2 = "";
        if (videoId == null) {
            videoId = "";
        }
        eventMapBuilderNewBuilder.appendParam("group_id", videoId);
        String videoId2 = curPlayVideoRecord.getVideoId();
        if (videoId2 == null) {
            videoId2 = "";
        }
        eventMapBuilderNewBuilder.appendParam("from_group_id", videoId2);
        String videoId3 = curPlayVideoRecord.getVideoId();
        if (videoId3 != null) {
            str2 = videoId3;
        }
        eventMapBuilderNewBuilder.appendParam("last_group_id", str2);
        eventMapBuilderNewBuilder.appendParam("inspiration_selected_from", str);
        eventMapBuilderNewBuilder.appendParam(AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false).getShootMobService().getShootCommonParams());
        IExternalService orNull = IExternalService.Companion.getOrNull();
        if (orNull != null) {
            orNull.monitorService().provideMobService().onEventV3("shoot", eventMapBuilderNewBuilder.builder());
        }
    }
}
