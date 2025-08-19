package X;

import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.utils.FpsMonitor;
import com.ss.android.ugc.aweme.utils.FpsMonitorFactory;
import com.ss.android.ugc.aweme.utils.IFpsMonitorListener;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CsJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2248201CsJ implements InterfaceC1728800uyp {
    public final FpsMonitor LIZ;

    public final C2248201CsJ LIZ(Function0 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ.LIZJ(callback);
        return this;
    }

    public C2248201CsJ(RecyclerView recyclerView, final InterfaceC2248221CsL interfaceC2248221CsL, String str) {
        FpsMonitor fpsMonitorCreate = FpsMonitorFactory.Companion.create(str);
        Intrinsics.checkNotNullParameter(interfaceC2248221CsL, "<this>");
        fpsMonitorCreate.setMonitorListener(new IFpsMonitorListener(interfaceC2248221CsL) { // from class: X.1CsK
            public final InterfaceC2248221CsL LIZ;

            public final int hashCode() {
                return Objects.hash(this.LIZ);
            }

            public final String toString() {
                return CheckNpe.toStringFormat("FpsMonitorListenerProxyKt$unwrap$Internal:%s", this.LIZ);
            }

            @Override // com.ss.android.ugc.aweme.utils.IFpsMonitorListener
            public final void onDropFrameCount(float f) {
                IFpsMonitorListener.DefaultImpls.onDropFrameCount(this, f);
            }

            @Override // com.ss.android.ugc.aweme.utils.IFpsMonitorListener
            public final void onSampleDismiss(String str2) {
                IFpsMonitorListener.DefaultImpls.onSampleDismiss(this, str2);
            }

            {
                Intrinsics.checkNotNullParameter(interfaceC2248221CsL, "real");
                this.LIZ = interfaceC2248221CsL;
            }

            @Override // com.ss.android.ugc.aweme.utils.IFpsMonitorListener
            public final void onPreStop(String type) {
                Intrinsics.checkNotNullParameter(type, "type");
                this.LIZ.onPreStop(type);
            }

            @Override // com.ss.android.ugc.aweme.utils.IFpsMonitorListener
            public final void onStart(String type) {
                Intrinsics.checkNotNullParameter(type, "type");
                this.LIZ.onStart(type);
            }

            @Override // com.ss.android.ugc.aweme.utils.IFpsMonitorListener
            public final void onStop(String type) {
                Intrinsics.checkNotNullParameter(type, "type");
                this.LIZ.onStop(type);
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C2248211CsK)) {
                    return false;
                }
                return CheckNpe.checkEqual(new Object[]{((C2248211CsK) obj).LIZ}, new Object[]{this.LIZ});
            }

            @Override // com.ss.android.ugc.aweme.utils.IFpsMonitorListener
            public final void onPreStart(String type, boolean z) {
                Intrinsics.checkNotNullParameter(type, "type");
                this.LIZ.LIZ(type);
            }
        });
        fpsMonitorCreate.startRecyclerView(recyclerView);
        this.LIZ = fpsMonitorCreate;
    }
}
