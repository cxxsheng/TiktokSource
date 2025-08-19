package X;

import com.bytedance.bdp.app.miniapp.se.video.mount.model.VideoMountInfo;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS350S0300000_35;
import kotlin.jvm.internal.ALambdaS611S0200000_35;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0x27, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1807720x27 extends AbstractC1808180x2r<VideoMountInfo, Unit> {
    public final /* synthetic */ C488430Iys LIZIZ;

    @Override // X.AbstractC1808180x2r
    public final String LIZ() {
        return "VideoAnchorProcessor";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1807720x27(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZIZ = new C488430Iys();
    }

    @Override // X.AbstractC1808180x2r
    public final Chain<VideoMountInfo> LIZJ(VideoMountInfo videoMountInfo) {
        VideoMountInfo params = videoMountInfo;
        Intrinsics.checkNotNullParameter(params, "params");
        return Chain.Companion.create().map(new ALambdaS611S0200000_35(params, this, 12));
    }

    @Override // X.AbstractC1808180x2r
    public final Chain<VideoMountInfo> LIZLLL(VideoMountInfo videoMountInfo) {
        VideoMountInfo params = videoMountInfo;
        Intrinsics.checkNotNullParameter(params, "params");
        return Chain.Companion.create().map(new ALambdaS611S0200000_35(this, params, 13));
    }

    @Override // X.AbstractC1808180x2r
    public final Chain<VideoMountInfo> LJFF(VideoMountInfo videoMountInfo, C479190Ijy videoMessageModel) {
        VideoMountInfo params = videoMountInfo;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(videoMessageModel, "videoMessageModel");
        return Chain.Companion.create().map(new ALambdaS350S0300000_35(videoMessageModel, this, params, 1));
    }
}
