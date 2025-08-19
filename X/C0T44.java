package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.wave.core.WaveException;
import com.ss.android.ugc.aweme.shortvideo.SynthetiseResult;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.model.VideoFileInfo;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishModel;
import com.ss.android.ugc.aweme.videoquality.watch.VideoQualityWatchDog;
import com.ss.android.ugc.aweme.wavepublish.PublishNodeTag;
import com.ss.ugc.aweme.creative.PublishStageVideoSceneParams;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.ExecutorService;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0T44, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0T44 extends C0T6T {
    public final Object LJ;
    public InterfaceC744940T3x LJFF;
    public C0T40 LJI;

    @Override // X.C0T6T
    public final void LIZIZ(Object sourceTag, AbstractC745160T4t cause, int i, int i2) {
        Intrinsics.checkNotNullParameter(sourceTag, "sourceTag");
        Intrinsics.checkNotNullParameter(cause, "cause");
    }

    @Override // X.C0T6T
    public final void LIZJ(Object sourceTag, WaveException error, int i, int i2) {
        Intrinsics.checkNotNullParameter(sourceTag, "sourceTag");
        Intrinsics.checkNotNullParameter(error, "error");
    }

    public /* synthetic */ C0T44() {
        this(PublishNodeTag.UPLOAD);
    }

    public C0T44(Object obj) {
        super(obj, CollectionsKt__CollectionsJVMKt.listOf(PublishNodeTag.COMPILE));
        this.LJ = obj;
    }

    @Override // X.C0T6T
    public final void LIZLLL(Object sourceTag, C0T42 args) {
        VideoPublishEditModel videoPublishEditModel;
        Object next;
        Object next2;
        CreationData creationData;
        Object next3;
        Intrinsics.checkNotNullParameter(sourceTag, "sourceTag");
        Intrinsics.checkNotNullParameter(args, "args");
        Iterator<T> it = args.LIZ.iterator();
        while (true) {
            videoPublishEditModel = null;
            if (it.hasNext()) {
                next = it.next();
                if (next == null || (next instanceof C0T40)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof C0T40)) {
            next = null;
        }
        C0T40 c0t40 = (C0T40) next;
        this.LJI = c0t40;
        if (C744990T4c.LIZJ(c0t40, this.LJ)) {
            return;
        }
        Iterator<T> it2 = args.LIZ.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Object next4 = it2.next();
            if (next4 instanceof PublishModel) {
                if (next4 != null) {
                    Iterator<T> it3 = args.LIZ.iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            next2 = it3.next();
                            if (next2 instanceof C744950T3y) {
                                break;
                            }
                        } else {
                            next2 = null;
                            break;
                        }
                    }
                    if (!(next2 instanceof C744950T3y)) {
                        next2 = null;
                    }
                    C744950T3y c744950T3y = (C744950T3y) next2;
                    if (c744950T3y != null) {
                        creationData = c744950T3y.LIZ;
                    } else {
                        creationData = null;
                    }
                    Iterator<T> it4 = args.LIZ.iterator();
                    while (true) {
                        if (it4.hasNext()) {
                            next3 = it4.next();
                            if (next3 instanceof C0T41) {
                                break;
                            }
                        } else {
                            next3 = null;
                            break;
                        }
                    }
                    if (!(next3 instanceof C0T41)) {
                        next3 = null;
                    }
                    C0T41 c0t41 = (C0T41) next3;
                    if (c0t41 != null) {
                        videoPublishEditModel = c0t41.LIZ;
                    }
                    this.LJFF = new C0TEP(videoPublishEditModel, creationData).LIZIZ(0);
                    return;
                }
            }
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.publish.PublishModel");
    }

    @Override // X.C0T6T
    public final void LJ(int i, int i2, Object sourceTag, Object obj, boolean z) {
        SynthetiseResult synthetiseResult;
        String resolution;
        String resolution2;
        VideoFileInfo videoFileInfo;
        Intrinsics.checkNotNullParameter(sourceTag, "sourceTag");
        if (C744990T4c.LIZJ(this.LJI, this.LJ)) {
            return;
        }
        boolean z2 = true;
        if (!SettingsManager.getInstance().getBooleanValue("enable_publish_video_quality_check", true)) {
            return;
        }
        Object obj2 = ((LinkedHashMap) this.LIZIZ).get(PublishNodeTag.COMPILE);
        if (obj2 instanceof SynthetiseResult) {
            synthetiseResult = (SynthetiseResult) obj2;
        } else {
            synthetiseResult = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("publish ==> fileResolution: ");
        Object objValueOf = "";
        if (synthetiseResult == null || (videoFileInfo = synthetiseResult.outputVideoFileInfo) == null || (resolution = videoFileInfo.getResolution()) == null) {
            resolution = "";
        }
        sb.append(resolution);
        sb.append(" fps: ");
        if (synthetiseResult != null) {
            objValueOf = Integer.valueOf(synthetiseResult.getFps());
        }
        sb.append(objValueOf);
        StringBuilderCache.release(sb);
        ExecutorService executorService = VideoQualityWatchDog.LIZ;
        InterfaceC744940T3x interfaceC744940T3x = this.LJFF;
        if (interfaceC744940T3x == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dataProvider");
            return;
        }
        if (synthetiseResult == null) {
            return;
        }
        PublishStageVideoSceneParams publishStageVideoSceneParamsLJI = VideoQualityWatchDog.LJI(interfaceC744940T3x.Ri());
        if (synthetiseResult.unableRemuxCode != 0) {
            z2 = false;
        }
        publishStageVideoSceneParamsLJI.setRuntimeEnableRemux(z2);
        VideoFileInfo videoFileInfo2 = synthetiseResult.outputVideoFileInfo;
        if (videoFileInfo2 == null || (resolution2 = videoFileInfo2.getResolution()) == null) {
            return;
        }
        publishStageVideoSceneParamsLJI.setFileResolution(resolution2);
    }
}
