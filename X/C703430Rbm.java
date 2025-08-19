package X;

import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.ugc.aweme.services.composer.editor.ClipComposer;
import com.ss.android.ugc.aweme.shortvideo.infini.AlbumData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rbm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C703430Rbm {
    public static final void LIZIZ(ClipComposer clipComposer, C1879630yu6 c1879630yu6) {
        AlbumData albumData;
        Intrinsics.checkNotNullParameter(clipComposer, "<this>");
        if (c1879630yu6 != null && (albumData = c1879630yu6.LJIIIZ) != null) {
            clipComposer.setAlbumData(albumData);
        }
    }

    public static final void LIZ(ClipComposer clipComposer, MyMediaModel myMediaModel) {
        AlbumData albumData;
        AlbumData albumDataCopy;
        Intrinsics.checkNotNullParameter(clipComposer, "<this>");
        Boolean bool = myMediaModel.f8574t;
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            if (clipComposer.getAlbumData() == null) {
                clipComposer.setAlbumData(new AlbumData(Boolean.valueOf(zBooleanValue)));
                return;
            }
            Object albumData2 = clipComposer.getAlbumData();
            if (!(albumData2 instanceof AlbumData) || (albumData = (AlbumData) albumData2) == null || (albumDataCopy = albumData.copy(Boolean.valueOf(zBooleanValue))) == null) {
                return;
            }
            clipComposer.setAlbumData(albumDataCopy);
        }
    }
}
