package X;

import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.videoshop.api.IVideoPlayListener;
import com.ss.android.videoshop.api.VideoStateInquirer;
import com.ss.android.videoshop.entity.PlayEntity;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06lT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1743606lT extends IVideoPlayListener.Stub {
    public final Function1<Long, Unit> a;
    public boolean b;

    /* JADX WARN: Multi-variable type inference failed */
    public C1743606lT(DataCenter dataCenter, Function1<? super Long, Unit> function1) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.a = function1;
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
    public final void onRenderStart(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
        Function1<Long, Unit> function1;
        Long lValueOf;
        if (!this.b && (function1 = this.a) != null) {
            if (videoStateInquirer != null) {
                lValueOf = Long.valueOf(videoStateInquirer.getDuration());
            } else {
                lValueOf = null;
            }
            function1.invoke(lValueOf);
        }
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
    public final void onProgressUpdate(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, int i, int i2) {
        Function1<Long, Unit> function1;
        if (!this.b && (function1 = this.a) != null) {
            if (videoStateInquirer != null) {
                i2 = videoStateInquirer.getDuration();
            }
            function1.invoke(Long.valueOf(i2));
        }
    }
}
