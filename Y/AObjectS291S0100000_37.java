package Y;

import X.AbstractC845703Ca;
import X.C08VT;
import X.C0CXA;
import X.C0SM6;
import X.C0T8N;
import X.C1776250wDM;
import X.C1G59;
import X.C432510Gqs;
import X.C694510R5y;
import X.C723090SHw;
import X.C768910TzC;
import X.InterfaceC741680SwN;
import X.InterfaceC756950Tfu;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.creationkit.domainservice.model.Asset;
import com.bytedance.creationkit.domainservice.model.ILAImageBuffer;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.shortvideo.edit.chapterdetail.edit.ChapterGenerateActionUIComponent;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.effect.slide.InfiniSlideSlipBottomStickerComponent;
import com.ss.android.ugc.aweme.tools.infini.effect.slide.refactor.business.InfiniSlideGenericTemplateComponent;
import com.ss.android.ugc.aweme.tools.infini.music.beat.InfiniAbstractSlidesMusicBeatStrategy;
import com.ss.android.ugc.aweme.tools.infini.music.beat.InfiniPhotosMusicBeatStrategy;
import com.ss.android.ugc.aweme.tools.infini.music.beat.InfiniPublishPhotosMusicBeatStrategy;
import com.ss.android.ugc.aweme.tools.infini.music.beat.InfiniStableMusicBeatStrategy;
import com.ss.android.ugc.aweme.tools.infini.prepublish.ImageGroupPrePublishComponent;
import com.ss.android.ugc.aweme.tools.infini.prepublish.SlidesPrePublishComponent;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public class AObjectS291S0100000_37 implements C08VT {
    public final int $t;
    public Object l0;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
            case 2:
                onChanged$2(this, obj);
                break;
            case 3:
                onChanged$3(this, obj);
                break;
            case 4:
                onChanged$4(this, obj);
                break;
            case 5:
                onChanged$5(this, obj);
                break;
            case 6:
                onChanged$6(this, obj);
                break;
            case 7:
                onChanged$7(this, obj);
                break;
            case 8:
                onChanged$8(this, obj);
                break;
            case 9:
                onChanged$9(this, obj);
                break;
        }
    }

    public AObjectS291S0100000_37(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onChanged$3(AObjectS291S0100000_37 aObjectS291S0100000_37, Object obj) {
        boolean z;
        InfiniAbstractSlidesMusicBeatStrategy infiniAbstractSlidesMusicBeatStrategy = (InfiniAbstractSlidesMusicBeatStrategy) aObjectS291S0100000_37.l0;
        if (obj != null) {
            z = true;
        } else {
            z = false;
        }
        infiniAbstractSlidesMusicBeatStrategy.LJJIII(z);
    }

    public static final void onChanged$0(AObjectS291S0100000_37 aObjectS291S0100000_37, Object obj) {
        ((ChapterGenerateActionUIComponent) aObjectS291S0100000_37.l0).setState(new ALambdaS921S0100000_37((Boolean) obj, 472));
    }

    public static final void onChanged$4(AObjectS291S0100000_37 aObjectS291S0100000_37, Object obj) {
        InfiniAbstractSlidesMusicBeatStrategy infiniAbstractSlidesMusicBeatStrategy = (InfiniAbstractSlidesMusicBeatStrategy) aObjectS291S0100000_37.l0;
        int size = infiniAbstractSlidesMusicBeatStrategy.LIZIZ.Ae().LJJIJLIJ().size();
        C432510Gqs tag = C432510Gqs.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[SlidesBeat:onItemSizeChanged] size: ");
        sb.append(size);
        StringBuilderCache.release(sb);
        int i = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
        infiniAbstractSlidesMusicBeatStrategy.LJJIFFI(infiniAbstractSlidesMusicBeatStrategy.LJII.LJJIJLIJ().size(), infiniAbstractSlidesMusicBeatStrategy.LJIJI().LIZ());
    }

    public static final void onChanged$6(AObjectS291S0100000_37 aObjectS291S0100000_37, Object obj) {
        int size;
        InterfaceC756950Tfu interfaceC756950TfuAe;
        List<InterfaceC741680SwN> listLJJIJLIJ;
        InfiniPublishPhotosMusicBeatStrategy infiniPublishPhotosMusicBeatStrategy = (InfiniPublishPhotosMusicBeatStrategy) aObjectS291S0100000_37.l0;
        InfiniWindowsPreviewApi infiniWindowsPreviewApi = infiniPublishPhotosMusicBeatStrategy.LIZIZ;
        if (infiniWindowsPreviewApi != null && (interfaceC756950TfuAe = infiniWindowsPreviewApi.Ae()) != null && (listLJJIJLIJ = interfaceC756950TfuAe.LJJIJLIJ()) != null) {
            size = listLJJIJLIJ.size();
        } else {
            size = 0;
        }
        C432510Gqs tag = C432510Gqs.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[InfiniPhotosMusicBeatStrategy:onItemSizeChanged] size: ");
        sb.append(size);
        StringBuilderCache.release(sb);
        int i = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
        infiniPublishPhotosMusicBeatStrategy.LJJ(infiniPublishPhotosMusicBeatStrategy.LJIJI(), infiniPublishPhotosMusicBeatStrategy.LJIJJLI());
    }

    public static final void onChanged$7(AObjectS291S0100000_37 aObjectS291S0100000_37, Object obj) {
        if (((InterfaceC741680SwN) ((Pair) obj).getFirst()).getData().getOriginDataList().size() <= 1) {
            InfiniStableMusicBeatStrategy infiniStableMusicBeatStrategy = (InfiniStableMusicBeatStrategy) aObjectS291S0100000_37.l0;
            if (infiniStableMusicBeatStrategy.LJIILIIL) {
                infiniStableMusicBeatStrategy.LJJIL(infiniStableMusicBeatStrategy.LJJI(false));
                return;
            }
        }
        InfiniStableMusicBeatStrategy infiniStableMusicBeatStrategy2 = (InfiniStableMusicBeatStrategy) aObjectS291S0100000_37.l0;
        if (infiniStableMusicBeatStrategy2.LJIILIIL) {
            return;
        }
        infiniStableMusicBeatStrategy2.LJJIL(infiniStableMusicBeatStrategy2.LJJI(true));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onChanged$9(AObjectS291S0100000_37 aObjectS291S0100000_37, Object obj) {
        MutableLiveData mutableLiveDataUA0;
        C768910TzC c768910TzC;
        C0CXA c0cxa = (C0CXA) obj;
        SlidesPrePublishComponent slidesPrePublishComponent = (SlidesPrePublishComponent) aObjectS291S0100000_37.l0;
        C0SM6 c0sm6 = (C0SM6) slidesPrePublishComponent.e.getValue(slidesPrePublishComponent, SlidesPrePublishComponent.l[3]);
        if (c0sm6 != null && (mutableLiveDataUA0 = c0sm6.uA0()) != null && (c768910TzC = (C768910TzC) mutableLiveDataUA0.getValue()) != null && c768910TzC.LIZ) {
            SlidesPrePublishComponent slidesPrePublishComponent2 = (SlidesPrePublishComponent) aObjectS291S0100000_37.l0;
            final String str = c0cxa.LIZ;
            final List<Integer> list = c0cxa.LIZIZ;
            slidesPrePublishComponent2.u0(new AbstractC845703Ca(str, list) { // from class: X.03CZ
                public final String LIZ;
                public final List<Integer> LIZIZ;

                public final boolean equals(Object obj2) {
                    if (this == obj2) {
                        return true;
                    }
                    if (!(obj2 instanceof C03CZ)) {
                        return false;
                    }
                    C03CZ c03cz = (C03CZ) obj2;
                    return Intrinsics.areEqual(this.LIZ, c03cz.LIZ) && Intrinsics.areEqual(this.LIZIZ, c03cz.LIZIZ);
                }

                public final int hashCode() {
                    String str2 = this.LIZ;
                    int iHashCode = (str2 == null ? 0 : str2.hashCode()) * 31;
                    List<Integer> list2 = this.LIZIZ;
                    return iHashCode + (list2 != null ? list2.hashCode() : 0);
                }

                public final String toString() {
                    String strJoinToString$default;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("MusicBeatStatus.Open(musicId=");
                    sb.append(this.LIZ);
                    sb.append(",beats=");
                    List<Integer> list2 = this.LIZIZ;
                    if (list2 != null) {
                        strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(list2, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
                    } else {
                        strJoinToString$default = null;
                    }
                    sb.append(strJoinToString$default);
                    sb.append(')');
                    return StringBuilderCache.release(sb);
                }

                {
                    this.LIZ = str;
                    this.LIZIZ = list;
                }
            });
        }
    }

    public static final void onChanged$5(AObjectS291S0100000_37 aObjectS291S0100000_37, Object obj) {
        C723090SHw c723090SHw;
        InfiniPhotosMusicBeatStrategy infiniPhotosMusicBeatStrategy = (InfiniPhotosMusicBeatStrategy) aObjectS291S0100000_37.l0;
        int size = infiniPhotosMusicBeatStrategy.LIZIZ.Ae().LJJIJLIJ().size();
        C432510Gqs tag = C432510Gqs.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[InfiniPhotosMusicBeatStrategy:onItemSizeChanged] size: ");
        sb.append(size);
        sb.append(" cacheMusicInfo = ");
        sb.append(infiniPhotosMusicBeatStrategy.LJIILJJIL);
        StringBuilderCache.release(sb);
        int i = C1G59.LIZ;
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (size >= 2 && (c723090SHw = infiniPhotosMusicBeatStrategy.LJIILJJIL) != null) {
            infiniPhotosMusicBeatStrategy.LIZLLL(c723090SHw, false);
        }
        infiniPhotosMusicBeatStrategy.LJJ(infiniPhotosMusicBeatStrategy.LJIJJ(), infiniPhotosMusicBeatStrategy.LJIJI().LIZ());
    }

    public static final void onChanged$8(AObjectS291S0100000_37 aObjectS291S0100000_37, Object obj) {
        C694510R5y c694510R5yIh1;
        String uuid;
        InfiniPackData data;
        ImageGroupPrePublishComponent imageGroupPrePublishComponent = (ImageGroupPrePublishComponent) aObjectS291S0100000_37.l0;
        C0T8N c0t8n = (C0T8N) imageGroupPrePublishComponent.i.getValue(imageGroupPrePublishComponent, ImageGroupPrePublishComponent.k[4]);
        if (c0t8n != null && (c694510R5yIh1 = c0t8n.Ih1()) != null && Intrinsics.areEqual(c694510R5yIh1.LIZLLL(), Boolean.TRUE)) {
            C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("startPrePublish after HDPhoto Replace with pack uuid ");
            InterfaceC741680SwN interfaceC741680SwN = (InterfaceC741680SwN) CollectionsKt___CollectionsKt.firstOrNull((List) ((ImageGroupPrePublishComponent) aObjectS291S0100000_37.l0).s0().LJJIJLIJ());
            if (interfaceC741680SwN != null && (data = interfaceC741680SwN.getData()) != null) {
                uuid = data.getUuid();
            } else {
                uuid = null;
            }
            sb.append(uuid);
            C1G59.LJIILJJIL(c1776250wDM, "ImageGroupPrePublishComponent", StringBuilderCache.release(sb));
            ((ImageGroupPrePublishComponent) aObjectS291S0100000_37.l0).u0();
        }
    }

    public static final void onChanged$1(AObjectS291S0100000_37 aObjectS291S0100000_37, Object obj) {
        Map map = (Map) obj;
        Iterator it = ((ArrayList) ((InfiniSlideSlipBottomStickerComponent) aObjectS291S0100000_37.l0).H2.getValue()).iterator();
        while (it.hasNext()) {
            Asset asset = (Asset) it.next();
            asset.setDecodeImageBuffers((List) map.get(asset.getLocalId()));
            if (map.get(asset.getLocalId()) != null) {
                ToolsLogBusiness.PreProcessFrames preProcessFrames = ToolsLogBusiness.PreProcessFrames.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("set decodeImageBuffers to genericTemplateMaterials success, localId = ");
                sb.append(asset.getLocalId());
                sb.append('\n');
                ToolsLogUtil.i(preProcessFrames, StringBuilderCache.release(sb));
                List<ILAImageBuffer> decodeImageBuffers = asset.getDecodeImageBuffers();
                Intrinsics.checkNotNullExpressionValue(decodeImageBuffers, "getDecodeImageBuffers(...)");
                int i = 0;
                for (Object obj2 : decodeImageBuffers) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    ILAImageBuffer iLAImageBuffer = (ILAImageBuffer) obj2;
                    ToolsLogBusiness.PreProcessFrames preProcessFrames2 = ToolsLogBusiness.PreProcessFrames.INSTANCE;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("buffers[");
                    sb2.append(i);
                    sb2.append("]: frameTimeStamp = ");
                    sb2.append(iLAImageBuffer.getFrame());
                    sb2.append(", [");
                    sb2.append(iLAImageBuffer.getWidth());
                    sb2.append(", ");
                    sb2.append(iLAImageBuffer.getHeight());
                    sb2.append(']');
                    ToolsLogUtil.i(preProcessFrames2, StringBuilderCache.release(sb2));
                    i = i2;
                }
            }
        }
    }

    public static final void onChanged$2(AObjectS291S0100000_37 aObjectS291S0100000_37, Object obj) {
        Map map = (Map) obj;
        Iterator<Asset> it = ((InfiniSlideGenericTemplateComponent) aObjectS291S0100000_37.l0).O0().PM().iterator();
        while (it.hasNext()) {
            Asset next = it.next();
            next.setDecodeImageBuffers((List) map.get(next.getLocalId()));
            if (map.get(next.getLocalId()) != null) {
                ToolsLogBusiness.PreProcessFrames preProcessFrames = ToolsLogBusiness.PreProcessFrames.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("set decodeImageBuffers to genericTemplateMaterials success, localId = ");
                sb.append(next.getLocalId());
                sb.append('\n');
                ToolsLogUtil.i(preProcessFrames, StringBuilderCache.release(sb));
                List<ILAImageBuffer> decodeImageBuffers = next.getDecodeImageBuffers();
                Intrinsics.checkNotNullExpressionValue(decodeImageBuffers, "getDecodeImageBuffers(...)");
                int i = 0;
                for (Object obj2 : decodeImageBuffers) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    ILAImageBuffer iLAImageBuffer = (ILAImageBuffer) obj2;
                    ToolsLogBusiness.PreProcessFrames preProcessFrames2 = ToolsLogBusiness.PreProcessFrames.INSTANCE;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("buffers[");
                    sb2.append(i);
                    sb2.append("]: frameTimeStamp = ");
                    sb2.append(iLAImageBuffer.getFrame());
                    sb2.append(", [");
                    sb2.append(iLAImageBuffer.getWidth());
                    sb2.append(", ");
                    sb2.append(iLAImageBuffer.getHeight());
                    sb2.append(']');
                    ToolsLogUtil.i(preProcessFrames2, StringBuilderCache.release(sb2));
                    i = i2;
                }
            }
        }
    }
}
