package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.util.AdvancedSettingsEntry;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0T3w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C744930T3w {
    public final BaseShortVideoContext LIZ;
    public final AdvancedSettingsEntry LIZIZ;

    public final EventMapBuilder LIZ(EventMapBuilder eventMapBuilder) {
        eventMapBuilder.appendParam("creation_id", this.LIZ.getEditContextModel().getCreationId());
        eventMapBuilder.appendParam("enter_from", this.LIZIZ.getEntry());
        eventMapBuilder.appendParam("shoot_way", this.LIZ.getEditReportModel().getShootWay());
        eventMapBuilder.appendParam("content_type", "multi_photo");
        eventMapBuilder.appendParam("content_source", this.LIZ.getEditReportModel().getContentSource());
        eventMapBuilder.appendParam("is_multi_content", MobUtilsKt.LJJJJLI(this.LIZ));
        eventMapBuilder.appendParam("group_id", this.LIZ.getEditContextModel().getOriginalGroupId());
        return eventMapBuilder;
    }

    public C744930T3w(BaseShortVideoContext shortVideoContext, AdvancedSettingsEntry createdBy) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullParameter(createdBy, "createdBy");
        this.LIZ = shortVideoContext;
        this.LIZIZ = createdBy;
    }
}
