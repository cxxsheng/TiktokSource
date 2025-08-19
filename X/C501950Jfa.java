package X;

import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;

/* renamed from: X.0Jfa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C501950Jfa {
    public static final UrlModel LIZ(String str) {
        if ((str == null || str.length() == 0) && (!(!true) || str == null)) {
            return null;
        }
        UrlModel urlModel = new UrlModel();
        urlModel.setUrlList(CollectionsKt__CollectionsJVMKt.listOf(str));
        return urlModel;
    }
}
