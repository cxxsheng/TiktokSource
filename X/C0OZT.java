package X;

import com.livecore.base.tinyjson.annotations.Serialized;
import com.ss.avframework.livestreamv2.utils.NumberInit;

/* renamed from: X.0OZT, reason: invalid class name */
/* loaded from: classes8.dex */
public class C0OZT {

    @Serialized("roi_asset_dir")
    public String roiAssetDir;

    @Serialized("roi_on")
    public int roiOn;

    @Serialized("roi_qp")
    public int roiQp = -100;

    @Serialized("roi_bitrate_ratio")
    public double roiBitrateRatio = NumberInit.UNDEFINED_DOUBLE_VALUE;
}
