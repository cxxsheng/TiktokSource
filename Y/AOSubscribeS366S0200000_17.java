package Y;

import X.C0S1H;
import X.C1900550zRq;
import X.C1900580zRt;
import X.C2274291DtI;
import X.C429940Gmj;
import X.C721050SAa;
import com.bytedance.creativex.stickpoint.core.CXStickPointMusic;
import com.ss.android.ugc.aweme.shortvideo.cut.model.VideoSegment;
import com.ss.android.ugc.aweme.text.NativeTextTemplateModel;
import com.ss.android.ugc.aweme.tools.infini.nativetext.InfiniNativeTextEditComponent;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.android.vesdk.VETimelineParams;
import com.ss.android.vesdk.clipparam.VEClipAlgorithmParam;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public class AOSubscribeS366S0200000_17 implements ObservableOnSubscribe {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter<Unit> observableEmitter) throws Throwable {
        switch (this.$t) {
            case 0:
                subscribe$0(this, observableEmitter);
                break;
            case 1:
                subscribe$1(this, observableEmitter);
                break;
        }
    }

    public static final void subscribe$1(AOSubscribeS366S0200000_17 aOSubscribeS366S0200000_17, ObservableEmitter emitter) throws Throwable {
        String localPath;
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        NativeTextTemplateModel nativeTextTemplateModel = (NativeTextTemplateModel) aOSubscribeS366S0200000_17.l0;
        if (nativeTextTemplateModel == null) {
            localPath = C429940Gmj.LIZ(C2274291DtI.LJFF((InfiniNativeTextEditComponent) aOSubscribeS366S0200000_17.l1), ((InfiniNativeTextEditComponent) aOSubscribeS366S0200000_17.l1).getCreationData().getEditContextModel().getCreationId());
        } else {
            localPath = nativeTextTemplateModel.getLocalPath();
            Intrinsics.checkNotNull(localPath);
        }
        if (localPath.length() > 0) {
            emitter.onNext(localPath);
        } else {
            emitter.onError(new IOException("Failed to copy empty image asset to cache"));
        }
    }

    public static final void subscribe$0(AOSubscribeS366S0200000_17 aOSubscribeS366S0200000_17, ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        String strLIZIZ = C1900550zRq.LIZIZ((CXStickPointMusic) aOSubscribeS366S0200000_17.l0, ((C1900580zRt) aOSubscribeS366S0200000_17.l1).LIZJ);
        if (strLIZIZ != null && FileUtils.LIZJ(strLIZIZ)) {
            C0S1H c0s1h = ((C1900580zRt) aOSubscribeS366S0200000_17.l1).LJIIL;
            if (c0s1h == null) {
                Intrinsics.throwUninitializedPropertyAccessException("veEditor");
                c0s1h = null;
            }
            c0s1h.LIZJ();
            int iLIZ = C721050SAa.LIZ(strLIZIZ);
            if (iLIZ <= 0) {
                emitter.onError(new IllegalStateException("invalid music duration"));
                return;
            }
            C0S1H c0s1h2 = ((C1900580zRt) aOSubscribeS366S0200000_17.l1).LJIIL;
            if (c0s1h2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("veEditor");
                c0s1h2 = null;
            }
            VETimelineParams vETimelineParams = ((C1900580zRt) aOSubscribeS366S0200000_17.l1).LJIILIIL;
            if (vETimelineParams == null) {
                Intrinsics.throwUninitializedPropertyAccessException("veTimelineParams");
                vETimelineParams = null;
            }
            c0s1h2.LLFF(vETimelineParams);
            C0S1H c0s1h3 = ((C1900580zRt) aOSubscribeS366S0200000_17.l1).LJIIL;
            if (c0s1h3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("veEditor");
                c0s1h3 = null;
            }
            c0s1h3.LLIIZ(strLIZIZ, iLIZ);
            C0S1H c0s1h4 = ((C1900580zRt) aOSubscribeS366S0200000_17.l1).LJIIL;
            if (c0s1h4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("veEditor");
                c0s1h4 = null;
            }
            List<VEClipAlgorithmParam> listLJI = c0s1h4.LJI();
            if (listLJI != null) {
                C1900580zRt c1900580zRt = (C1900580zRt) aOSubscribeS366S0200000_17.l1;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJI, 10));
                int i = 0;
                for (Object obj : listLJI) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    VEClipAlgorithmParam vEClipAlgorithmParam = (VEClipAlgorithmParam) obj;
                    VETimelineParams vETimelineParams2 = c1900580zRt.LJIILIIL;
                    if (vETimelineParams2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("veTimelineParams");
                        vETimelineParams2 = null;
                    }
                    VideoSegment videoSegment = new VideoSegment(vETimelineParams2.videoFilePaths[i], 0, 0, 0);
                    videoSegment.LJIIL(vEClipAlgorithmParam.trimIn);
                    videoSegment.LJIIJ(vEClipAlgorithmParam.trimOut);
                    arrayList.add(videoSegment);
                    i = i2;
                }
                ((ArrayList) ((C1900580zRt) aOSubscribeS366S0200000_17.l1).LJIILL).addAll(arrayList);
            }
            emitter.onNext(Unit.INSTANCE);
            emitter.onComplete();
            return;
        }
        emitter.onError(new IllegalStateException("music path not exist"));
    }

    public AOSubscribeS366S0200000_17(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj2;
        this.l1 = obj;
    }
}
