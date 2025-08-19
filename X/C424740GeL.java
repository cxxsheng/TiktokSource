package X;

import com.ss.android.ugc.aweme.shortvideo.model.NoteAlbumModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GeL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C424740GeL {
    public static final boolean LIZ(NoteAlbumModel noteAlbumModel) {
        if (noteAlbumModel == null) {
            return false;
        }
        if (!Intrinsics.areEqual(noteAlbumModel.getEnterFrom(), "record_inspire_card") && !Intrinsics.areEqual(noteAlbumModel.getEnterFrom(), "inspiration_page") && !Intrinsics.areEqual(noteAlbumModel.getEnterFrom(), "card_detail_page")) {
            return false;
        }
        return true;
    }
}
