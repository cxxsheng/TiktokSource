package X;

import Y.ACallableS2S1000000_9;
import android.text.TextUtils;
import bolts.Task;
import com.bytedance.common.utility.Lists;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoStatusRecordData;
import com.ss.android.ugc.aweme.shortvideo.ui.TimeSpeedModelExtension;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GUd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C420520GUd {
    public static String LIZ = C2268221DjV.LIZ().LIZ().getFileProvider().LJI("EffectCapturedPhoto");

    @JvmStatic
    public static final void LIZJ(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String str2 = LIZ;
        if (!TextUtils.isEmpty(str2)) {
            Task.call(new ACallableS2S1000000_9(str2, 3), Task.BACKGROUND_EXECUTOR);
        }
    }

    public static List LIZ(AwemeDraft draft) {
        ArrayList<TimeSpeedModelExtension> arrayList;
        Intrinsics.checkNotNullParameter(draft, "draft");
        MultiEditVideoStatusRecordData multiEditVideoStatusRecordDataLJJLJLI = draft.LJJLJLI();
        if (multiEditVideoStatusRecordDataLJJLJLI != null) {
            arrayList = multiEditVideoStatusRecordDataLJJLJLI.editCutSegments;
        } else {
            arrayList = null;
        }
        if (Lists.notEmpty(arrayList)) {
            return draft.LJJLJLI().editCutSegments;
        }
        return ShortVideoContext.LJLLL(draft.LLILII());
    }

    public static String LIZIZ(String str, String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C2268221DjV.LIZ().LJJIJL().LIZIZ(str, DraftResourceType.EFFECT_CAPTURED_PHOTO));
        sb.append(id);
        sb.append("_watermark.png");
        return StringBuilderCache.release(sb);
    }
}
