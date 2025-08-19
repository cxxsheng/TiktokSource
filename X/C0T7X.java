package X;

import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.model.SlidesDurationInfo;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniPackMode;
import java.util.Iterator;

/* renamed from: X.0T7X, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0T7X {
    public static SlidesDurationInfo LIZ(BaseShortVideoContext baseShortVideoContext) {
        double dLIZ = C703410Rbk.LIZ() * 1000.0d;
        double size = 0.0d;
        if (baseShortVideoContext instanceof CreationData) {
            Iterator<T> it = ((CreationData) baseShortVideoContext).getEditorData().getPackData().iterator();
            double dIntValue = 0.0d;
            while (true) {
                if (it.hasNext()) {
                    InfiniPackData infiniPackData = (InfiniPackData) it.next();
                    if (infiniPackData.getMode() != InfiniPackMode.SINGLE_VIDEO && infiniPackData.getMode() != InfiniPackMode.MULTI) {
                        if (infiniPackData.getMode() == InfiniPackMode.SINGLE_IMAGE) {
                            dIntValue += dLIZ;
                        }
                    } else {
                        if (infiniPackData.getSyntheticData().getVideoUploadData().getDuration() == null) {
                            break;
                        }
                        dIntValue += r0.intValue();
                    }
                } else {
                    size = dIntValue;
                    break;
                }
            }
        } else if (baseShortVideoContext instanceof VideoPublishEditModel) {
            size = dLIZ * ((VideoPublishEditModel) baseShortVideoContext).getImageAlbumData().getImageAlbumItems().size();
        }
        return new SlidesDurationInfo(size / 1000.0d, dLIZ / 1000.0d);
    }
}
