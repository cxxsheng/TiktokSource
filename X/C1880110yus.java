package X;

import com.ss.android.ugc.aweme.frame_extract.model.FrameExtractParams;
import com.ss.android.ugc.aweme.frame_extract.model.MediaInfo;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yus, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1880110yus {
    public static final boolean LIZ(FrameExtractParams frameExtractParams) {
        Intrinsics.checkNotNullParameter(frameExtractParams, "<this>");
        ArrayList<MediaInfo> mediaInfoList = frameExtractParams.getMediaInfoList();
        boolean z = false;
        if (!(mediaInfoList instanceof Collection) || !mediaInfoList.isEmpty()) {
            Iterator<MediaInfo> it = mediaInfoList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (it.next().getMediaType() != 1) {
                    z = true;
                    break;
                }
            }
        }
        return !z;
    }
}
