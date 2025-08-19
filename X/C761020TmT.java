package X;

import android.app.Activity;
import com.bytedance.creationkit.domainservice.model.Asset;
import com.ss.android.ttve.nativePort.TEImageFactory;
import com.ss.android.ugc.aweme.aigc.AigcFusionVideoSupportMutilSlot;
import com.ss.android.ugc.aweme.services.composer.editor.ClipComposer;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceFrom;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TmT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C761020TmT {
    public final Activity LIZ;
    public final CreationData LIZIZ;

    public C761020TmT(Activity activity, CreationData creationData) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        this.LIZ = activity;
        this.LIZIZ = creationData;
    }

    public final ClipComposer LIZ(String path, List<? extends Asset> list) {
        Intrinsics.checkNotNullParameter(path, "path");
        if (!AigcFusionVideoSupportMutilSlot.LIZ()) {
            ClipComposer clipComposer = new ClipComposer();
            clipComposer.setFileUrl(path);
            clipComposer.setFileUri(path);
            TEImageFactory.ImageInfo imageInfo = TEImageFactory.getImageInfo(this.LIZ.getContentResolver(), path);
            clipComposer.setOriginWidth(imageInfo.getWidth());
            clipComposer.setOriginHeight(imageInfo.getHeight());
            clipComposer.setOriginMimeType(imageInfo.getMimeType());
            clipComposer.setOriginOrientation(imageInfo.getRotation());
            clipComposer.setFastImport(true);
            clipComposer.setFrom(InfiniResourceFrom.UPLOAD);
            clipComposer.setType(InfiniResourceMode.IMAGE);
            clipComposer.setAigcEffectId(this.LIZIZ.getRecordPropModel().getPropId());
            return clipComposer;
        }
        Asset asset = null;
        if (list != null) {
            Iterator<? extends Asset> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Asset next = it.next();
                if (Intrinsics.areEqual(next.getResourcePath(), path)) {
                    asset = next;
                    break;
                }
            }
            Asset asset2 = asset;
            if (asset2 != null && asset2.isVideo()) {
                ClipComposer clipComposer2 = new ClipComposer();
                String resourcePath = asset2.getResourcePath();
                Intrinsics.checkNotNull(resourcePath);
                clipComposer2.setFileUrl(resourcePath);
                clipComposer2.setFileUri(resourcePath);
                clipComposer2.setOriginWidth(asset2.getWidth());
                clipComposer2.setOriginHeight(asset2.getHeight());
                clipComposer2.setDuration(asset2.getVideoDuration());
                clipComposer2.setEndTime(asset2.getVideoDuration());
                clipComposer2.setFastImport(true);
                clipComposer2.setFrom(InfiniResourceFrom.UPLOAD);
                clipComposer2.setType(InfiniResourceMode.VIDEO);
                clipComposer2.setAigcEffectId(this.LIZIZ.getRecordPropModel().getPropId());
                return clipComposer2;
            }
        }
        ClipComposer clipComposer3 = new ClipComposer();
        clipComposer3.setFileUrl(path);
        clipComposer3.setFileUri(path);
        TEImageFactory.ImageInfo imageInfo2 = TEImageFactory.getImageInfo(this.LIZ.getContentResolver(), path);
        clipComposer3.setOriginWidth(imageInfo2.getWidth());
        clipComposer3.setOriginHeight(imageInfo2.getHeight());
        clipComposer3.setOriginMimeType(imageInfo2.getMimeType());
        clipComposer3.setOriginOrientation(imageInfo2.getRotation());
        clipComposer3.setFastImport(true);
        clipComposer3.setFrom(InfiniResourceFrom.UPLOAD);
        clipComposer3.setType(InfiniResourceMode.IMAGE);
        clipComposer3.setAigcEffectId(this.LIZIZ.getRecordPropModel().getPropId());
        return clipComposer3;
    }
}
