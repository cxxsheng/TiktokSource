package X;

import android.text.TextUtils;
import com.ss.ugc.aweme.ImageUrlStruct;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ff2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C399690Ff2 {
    public static final Pair<Integer, String> LIZ(ImageUrlStruct imageUrlStruct) {
        String str;
        String str2 = null;
        if (imageUrlStruct != null) {
            str = imageUrlStruct.imageStickerId;
        } else {
            str = null;
        }
        if (!TextUtils.isEmpty(str)) {
            if (imageUrlStruct != null) {
                str2 = imageUrlStruct.imageStickerId;
            }
            Intrinsics.checkNotNull(str2);
            return new Pair<>(0, str2);
        }
        if (imageUrlStruct == null || imageUrlStruct.templateType != 14 || TextUtils.isEmpty(imageUrlStruct.imageTemplateId)) {
            return null;
        }
        if (imageUrlStruct != null) {
            str2 = imageUrlStruct.imageTemplateId;
        }
        Intrinsics.checkNotNull(str2);
        return new Pair<>(14, str2);
    }
}
