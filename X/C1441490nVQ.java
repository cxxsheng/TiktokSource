package X;

import com.bytedance.android.live.broadcast.api.model.RoomCreateInfo;
import com.bytedance.android.live.broadcast.preview.base.IPreviewWidget;
import com.bytedance.android.live.broadcast.preview.toolbar.PreviewSimpleToolbarItem;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nVQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public class C1441490nVQ extends PreviewSimpleToolbarItem {
    public IPreviewWidget L;

    @Override // com.bytedance.android.live.broadcast.preview.toolbar.PreviewSimpleToolbarItem
    public final Map<String, String> LJIJJLI() {
        Map<String, String> mapQc;
        IPreviewWidget iPreviewWidget = this.L;
        if (iPreviewWidget == null || (mapQc = iPreviewWidget.qc()) == null) {
            return new HashMap();
        }
        return mapQc;
    }

    @Override // com.bytedance.android.live.broadcast.preview.toolbar.PreviewSimpleToolbarItem
    public final Map<String, String> LJIL() {
        Map<String, String> mapPc;
        IPreviewWidget iPreviewWidget = this.L;
        if (iPreviewWidget == null || (mapPc = iPreviewWidget.pc()) == null) {
            return new HashMap();
        }
        return mapPc;
    }

    @Override // com.bytedance.android.live.broadcast.preview.toolbar.PreviewSimpleToolbarItem
    public final void LJJIFFI() {
        Function0<Unit> function0Jc;
        super.LJJIFFI();
        IPreviewWidget iPreviewWidget = this.L;
        if (iPreviewWidget != null && (function0Jc = iPreviewWidget.jc()) != null) {
            function0Jc.invoke();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1441490nVQ(RoomCreateInfo.ConfigItem config, IPreviewWidget iPreviewWidget) {
        super(config);
        Intrinsics.checkNotNullParameter(config, "config");
        this.L = iPreviewWidget;
        if (iPreviewWidget != null) {
            iPreviewWidget.ec(this);
        }
    }
}
