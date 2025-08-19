package X;

import android.net.Uri;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.File;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Jfe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C501990Jfe {
    public final Keva LIZ = Keva.getRepo("repo_local_cover");

    public final UrlModel LIZ(String str) {
        boolean z;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return null;
        }
        String string = this.LIZ.getString(str, "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        if (!new File(string).exists()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        String string2 = Uri.fromFile(new File(string)).toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        arrayList.add(string2);
        UrlModel urlModel = new UrlModel();
        urlModel.setUrlList(arrayList);
        return urlModel;
    }
}
