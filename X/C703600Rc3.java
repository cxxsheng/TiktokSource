package X;

import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rc3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C703600Rc3 {
    public static final C703610Rc4 LIZ(MediaModel mediaModel) {
        Intrinsics.checkNotNullParameter(mediaModel, "<this>");
        C703610Rc4 c703610Rc4 = new C703610Rc4();
        mediaModel.getId();
        c703610Rc4.LIZ = mediaModel.getAudio().b;
        c703610Rc4.LIZIZ = mediaModel.getAudio().c;
        c703610Rc4.LIZJ = mediaModel.getAudio().d;
        c703610Rc4.LIZLLL = mediaModel.getAudio().a;
        c703610Rc4.LJ = mediaModel.getFileName();
        c703610Rc4.LJFF = mediaModel.getDuration();
        c703610Rc4.LJI = mediaModel.getFileSize();
        c703610Rc4.LJII = mediaModel.getFileLocalUriPath();
        return c703610Rc4;
    }
}
