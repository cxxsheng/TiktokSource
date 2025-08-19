package X;

import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.services.composer.flow.result.CommentAlbumFlowResult;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0dSp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1055480dSp {
    public static final boolean LIZ(CommentAlbumFlowResult commentAlbumFlowResult) {
        List<MediaModel> result;
        if (commentAlbumFlowResult != null && (result = commentAlbumFlowResult.getResult()) != null && (!(result instanceof Collection) || !result.isEmpty())) {
            Iterator<T> it = result.iterator();
            while (it.hasNext()) {
                if (((MediaModel) it.next()).isLivePhotoType()) {
                    return true;
                }
            }
        }
        return false;
    }
}
