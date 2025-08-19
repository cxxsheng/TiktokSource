package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rm7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C709840Rm7 {
    public static final void LIZ(EventMapBuilder eventMapBuilder, BaseShortVideoContext baseShortVideoContext) {
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        if ((baseShortVideoContext instanceof VideoPublishEditModel) && ((VideoPublishEditModel) baseShortVideoContext).isImageEditMode()) {
            eventMapBuilder.appendParam("content_type", "multi_photo");
        }
    }
}
