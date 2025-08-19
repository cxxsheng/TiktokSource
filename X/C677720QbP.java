package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModelExt;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.jvm.internal.ALambdaS98S1200000_16;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QbP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C677720QbP {
    public static final void LIZ(EventMapBuilder eventMapBuilder, VideoPublishEditModel model, String toolType) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(toolType, "toolType");
        if (VideoPublishEditModelExt.LJJJJJ(model)) {
            CreativeMonitorExperiment.LJII("edit_tool_click", new ALambdaS98S1200000_16(eventMapBuilder, model, toolType, 0));
        }
    }
}
