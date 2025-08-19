package X;

import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0SI3, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SI3 {
    public static boolean LIZ(VideoPublishEditModel editModel) {
        Intrinsics.checkNotNullParameter(editModel, "editModel");
        if (VideoPublishEditModelExtKt.LJLIIL(editModel)) {
            return false;
        }
        String shootWay = editModel.getEditReportModel().getShootWay();
        if ("".length() == 0 || shootWay == null || shootWay.length() == 0) {
            return true;
        }
        return !StringsKt__StringsKt.contains$default((CharSequence) "", (CharSequence) shootWay, false, 2, (Object) null);
    }

    public static boolean LIZIZ(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        if (CreationReviewerExtKt.LLZLL(creationData)) {
            return false;
        }
        String shootWay = creationData.getEditReportModel().getShootWay();
        if ("".length() == 0 || shootWay == null || shootWay.length() == 0) {
            return true;
        }
        return !StringsKt__StringsKt.contains$default((CharSequence) "", (CharSequence) shootWay, false, 2, (Object) null);
    }
}
