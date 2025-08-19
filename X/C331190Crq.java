package X;

import com.bytedance.android.ecom.arch.slice.ISlice;
import com.bytedance.android.ecom.arch.slice.SliceGroup;
import com.bytedance.android.shopping.anchorv4.dto.PackParsedDTO;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.AnchorV4HeadV2VO;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.HeaderContentModel;
import com.bytedance.android.shopping.anchorv4.voavhs.headv2.HeaderMediaModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0Crq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C331190Crq {
    public final C334990Cxy LIZ;
    public final C335000Cxz LIZIZ;
    public final C332130CtM LIZJ;

    public static String LIZIZ(float f) {
        boolean z;
        if (f == -1.0f) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return "small_mode";
        }
        try {
            String str = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(f)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.anc1.per1.mon.PdpUxMonitorManager", "formatPicScale", "java/lang/Throwable", ProfileManager.VERSION);
            return "1.00";
        }
    }

    public static float LIZJ(AnchorV4HeadV2VO anchorV4HeadV2VO) {
        List<HeaderContentModel> cells;
        HeaderContentModel headerContentModel;
        Float wHScale;
        if (anchorV4HeadV2VO != null) {
            if (anchorV4HeadV2VO.getChangeKeyPosition() >= 1) {
                return -1.0f;
            }
            if (anchorV4HeadV2VO != null && (cells = anchorV4HeadV2VO.getCells()) != null && (headerContentModel = (HeaderContentModel) CollectionsKt___CollectionsKt.firstOrNull((List) cells)) != null && (wHScale = headerContentModel.getWHScale(false)) != null) {
                return wHScale.floatValue();
            }
            return 1.0f;
        }
        return 1.0f;
    }

    public static String LIZLLL(AnchorV4HeadV2VO anchorV4HeadV2VO) {
        List<HeaderContentModel> cells;
        HeaderContentModel headerContentModel;
        HeaderMediaModel media;
        if (anchorV4HeadV2VO != null && (cells = anchorV4HeadV2VO.getCells()) != null && (headerContentModel = (HeaderContentModel) CollectionsKt___CollectionsKt.firstOrNull((List) cells)) != null && (media = headerContentModel.getMedia()) != null && media.getVideo() != null) {
            return UGCMonitor.TYPE_VIDEO;
        }
        return "image";
    }

    public static String LIZ(PackParsedDTO packParsedDTO) {
        List<ISlice> components;
        SliceGroup sliceGroup;
        String sliceId;
        ISlice iSlice;
        Object obj;
        Object obj2;
        Map map;
        Object obj3;
        Map map2;
        if (packParsedDTO == null || (components = packParsedDTO.getComponents()) == null) {
            return null;
        }
        for (ISlice iSlice2 : components) {
            if ((iSlice2 instanceof SliceGroup) && (sliceId = (sliceGroup = (SliceGroup) iSlice2).getSliceId()) != null && (StringsKt__StringsKt.contains$default((CharSequence) sliceId, (CharSequence) "girdle", false, 2, (Object) null) || StringsKt__StringsKt.contains$default((CharSequence) sliceId, (CharSequence) "Girdle", false, 2, (Object) null))) {
                List<ISlice> slices = sliceGroup.getSlices();
                if (slices != null && (iSlice = (ISlice) CollectionsKt___CollectionsKt.getOrNull(slices, 0)) != null) {
                    Map<String, Object> data = iSlice.getData();
                    if (data != null) {
                        obj = data.get("bg_style");
                    } else {
                        obj = null;
                    }
                    if ((obj instanceof Map) && (map2 = (Map) obj) != null) {
                        obj2 = map2.get("bg_image");
                    } else {
                        obj2 = null;
                    }
                    if (!(obj2 instanceof Map) || (map = (Map) obj2) == null || (obj3 = map.get("url")) == null) {
                        return null;
                    }
                    return obj3.toString();
                }
            }
        }
        return null;
    }

    public C331190Crq(C334990Cxy timingPoints, C335000Cxz perfInfo) {
        Intrinsics.checkNotNullParameter(timingPoints, "timingPoints");
        Intrinsics.checkNotNullParameter(perfInfo, "perfInfo");
        this.LIZ = timingPoints;
        this.LIZIZ = perfInfo;
        this.LIZJ = new C332130CtM();
    }

    public final long LJ(Long l, Long l2) {
        this.LIZ.getClass();
        Long lLIZ = C334990Cxy.LIZ(l, l2);
        if (lLIZ == null) {
            return -1L;
        }
        if (lLIZ.longValue() < 0) {
            return 0L;
        }
        return lLIZ.longValue();
    }
}
