package X;

import com.ss.android.ugc.aweme.services.composer.common.InspireEffectAlbumModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GeE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C424670GeE {
    public static final boolean LIZ(InspireEffectAlbumModel inspireEffectAlbumModel) {
        if (inspireEffectAlbumModel == null) {
            return false;
        }
        if (!Intrinsics.areEqual(inspireEffectAlbumModel.getEnterFrom(), "record_inspire_card") && !Intrinsics.areEqual(inspireEffectAlbumModel.getEnterFrom(), "inspiration_page") && !Intrinsics.areEqual(inspireEffectAlbumModel.getEnterFrom(), "card_detail_page")) {
            return false;
        }
        return true;
    }
}
