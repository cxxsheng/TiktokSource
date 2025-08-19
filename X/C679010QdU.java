package X;

import android.graphics.drawable.Animatable;
import com.facebook.drawee.controller.BaseControllerListener;
import com.ss.android.ugc.aweme.shortvideo.performance.AVPerformance;
import com.ss.android.ugc.gamora.recorder.dockbar.v3.RecordDockBarUploadSlotItem;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QdU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C679010QdU extends BaseControllerListener<Object> {
    public final /* synthetic */ RecordDockBarUploadSlotItem LIZ;

    public C679010QdU(RecordDockBarUploadSlotItem recordDockBarUploadSlotItem) {
        this.LIZ = recordDockBarUploadSlotItem;
    }

    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
    public final void onFinalImageSet(String id, Object obj, Animatable animatable) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.LIZ.LJIILJJIL(-1, false);
        AVPerformance.a.end("tool_performance_record_album_cover_loaded_time", "onFinalImageSet");
    }
}
