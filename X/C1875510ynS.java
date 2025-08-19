package X;

import com.ss.android.ugc.aweme.property.EnableMultiPhotoC300Feature;
import com.ss.android.ugc.aweme.property.EnableMultiPhotoClip128Feature;
import com.ss.android.ugc.aweme.property.EnableSlideBarMultiC300Feature;
import com.ss.android.ugc.aweme.property.EnableSlideBarMultiClip128Feature;
import com.ss.android.ugc.aweme.property.EnableSlideBarSinglePicC300Feature;
import com.ss.android.ugc.aweme.property.EnableSlideBarSinglePicClip128Feature;
import com.ss.android.ugc.aweme.property.EnableSlideBarSingleVideoC300Feature;
import com.ss.android.ugc.aweme.property.EnableSlideBarSingleVideoClip128Feature;
import com.ss.android.ugc.aweme.property.ExtractFeatureOptV2;

/* renamed from: X.0ynS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1875510ynS {
    public static final boolean LIZ() {
        if (!EnableMultiPhotoC300Feature.LIZ() && !EnableSlideBarMultiC300Feature.LIZ() && !EnableSlideBarSingleVideoC300Feature.LIZ() && !EnableSlideBarSinglePicC300Feature.LIZ() && !EnableMultiPhotoClip128Feature.LIZ() && !EnableSlideBarMultiClip128Feature.LIZ() && !EnableSlideBarSingleVideoClip128Feature.LIZ() && !EnableSlideBarSinglePicClip128Feature.LIZ() && !ExtractFeatureOptV2.LIZ()) {
            return false;
        }
        return true;
    }
}
