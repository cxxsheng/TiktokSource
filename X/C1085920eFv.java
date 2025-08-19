package X;

import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eFv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1085920eFv {
    public static final ArrayList<String> LIZ = CollectionsKt__CollectionsKt.arrayListOf("copy", "qr_code");

    public static final boolean LIZIZ(SheetAction sheetAction) {
        Intrinsics.checkNotNullParameter(sheetAction, "<this>");
        return LIZ.contains(sheetAction.key());
    }

    public static final boolean LIZ(SheetAction sheetAction, Context context, Aweme aweme, String eventType) {
        Intrinsics.checkNotNullParameter(sheetAction, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        if (CommonAdDataBaseUtils.LJJIL(aweme)) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", eventType);
            eventMapBuilderNewBuilder.appendParam("group_id", aweme.getAid());
            eventMapBuilderNewBuilder.appendParam("author_id", aweme.getAuthorUid());
            TrackerAttributionWrapper.mobClickHelperOnEventV3("dou_promote_layer_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.share.improve.ext.SheetActionExtensionsKt", "com.ss.android.ugc.aweme.share.improve.ext.SheetActionExtensionsKt", "checkAdxStatus", "(Lcom/ss/android/ugc/aweme/sharer/ui/SheetAction;Landroid/content/Context;Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;)Z", ProfileManager.VERSION);
            DmtToast.makeNegativeToast(context, R.string.__res_0x7f110288).show();
            return false;
        }
        return true;
    }
}
