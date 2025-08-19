package X;

import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.ss.android.vesdk.VEEditor;
import com.ss.android.vesdk.VEEditorModel;
import com.ss.android.vesdk.VETimelineParams;
import dmt.av.video.VEPreviewParams;
import dmt.av.video.editorfactory.VEVideoEditorDefaultImpl;
import dmt.av.video.editorfactory.VideoEditorConfigure;
import java.util.ArrayList;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rxq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public class C717110Rxq extends VEVideoEditorDefaultImpl {
    @Override // dmt.av.video.editorfactory.VEVideoEditorDefaultImpl
    public final C717100Rxp LJJIZ() {
        C717100Rxp c717100RxpLJJIZ = super.LJJIZ();
        ((ArrayList) c717100RxpLJJIZ.LIZ).add(0, new InterfaceC717120Rxr() { // from class: X.0Rxu
            @Override // X.InterfaceC717120Rxr
            public final AbstractC717190Rxy LIZIZ(InterfaceC714950RuM params) {
                VEPreviewParams vEPreviewParams;
                final VEEditorModel vEEditorModel;
                Intrinsics.checkNotNullParameter(params, "params");
                if (params.getEditorHandler() <= 0 || !(params instanceof VEPreviewParams) || (vEPreviewParams = (VEPreviewParams) params) == null || (vEEditorModel = vEPreviewParams.mEditorModel) == null) {
                    return null;
                }
                final VETimelineParams vETimelineParams = ((VEPreviewParams) params).mTimelineParams;
                AbstractC717190Rxy abstractC717190Rxy = new AbstractC717190Rxy(vEEditorModel, vETimelineParams) { // from class: X.0Rxv
                    public final VEEditorModel LIZ;
                    public final VETimelineParams LIZIZ;

                    {
                        Intrinsics.checkNotNullParameter(vEEditorModel, "model");
                        this.LIZ = vEEditorModel;
                        this.LIZIZ = vETimelineParams;
                    }

                    @Override // X.AbstractC717190Rxy
                    public final int LIZ(VEEditor editor, boolean z) {
                        Intrinsics.checkNotNullParameter(editor, "editor");
                        return editor.init(this.LIZ, this.LIZIZ);
                    }
                };
                C0RQ1.LIZ.d("initVEEditor with editorModel");
                return abstractC717190Rxy;
            }

            @Override // X.InterfaceC717120Rxr
            public final C717020Rxh LIZ(InterfaceC714950RuM params, NLEEditor empty) {
                Intrinsics.checkNotNullParameter(empty, "empty");
                Intrinsics.checkNotNullParameter(params, "params");
                return new C717020Rxh();
            }
        });
        return c717100RxpLJJIZ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C717110Rxq(VideoEditorConfigure videoEditorConfigure, ScheduledExecutorService executorService) {
        super(videoEditorConfigure, executorService);
        Intrinsics.checkNotNullParameter(executorService, "executorService");
    }
}
