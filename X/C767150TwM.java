package X;

import com.ss.android.ugc.aweme.property.CreateEnableImageDynamic;
import com.ss.android.ugc.aweme.property.NoteEnableGetEditorOpt;
import com.ss.android.ugc.aweme.property.NoteEnableOptGetImages;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TwM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C767150TwM {
    public static final boolean LIZ(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        if (CreationReviewerExtKt.LLLZ(creationData)) {
            Lazy lazy = NoteEnableGetEditorOpt.LIZ;
            if (((Boolean) NoteEnableGetEditorOpt.LIZ.getValue()).booleanValue()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static final boolean LIZIZ(CreationData creationData) {
        if (CreationReviewerExtKt.LLLZ(creationData)) {
            Lazy lazy = NoteEnableOptGetImages.LIZ;
            if (((Boolean) NoteEnableOptGetImages.LIZ.getValue()).booleanValue()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static final boolean LIZJ(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        if (LIZLLL(creationData) && CreateEnableImageDynamic.LIZ()) {
            return true;
        }
        return false;
    }

    public static final boolean LIZLLL(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        if (CreateEnableImageDynamic.LIZ() && CreationReviewerExtKt.LLLZ(creationData)) {
            return true;
        }
        return false;
    }
}
