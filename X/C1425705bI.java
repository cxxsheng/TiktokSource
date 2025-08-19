package X;

import android.text.TextUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05bI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1425705bI {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(UrlModel urlModel) {
        if (urlModel == null || CollectionUtils.isEmpty(urlModel.getUrlList())) {
            return false;
        }
        Intrinsics.checkNotNull(urlModel.getUrlList());
        return !TextUtils.isEmpty(r0.get(0));
    }
}
