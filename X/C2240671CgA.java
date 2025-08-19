package X;

import android.net.Uri;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.socialnotice.bean.AtMe;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.1CgA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2240671CgA {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(BaseNotice baseNotice) {
        String strLJIIIIZZ;
        String path;
        AtMe atMe;
        C2242301Cin c2242301Cin;
        if (baseNotice == null || (((atMe = baseNotice.getAtMe()) == null || (strLJIIIIZZ = atMe.getSchemaUrl()) == null) && ((c2242301Cin = baseNotice.interactiveGeneralNoticeStruct) == null || (strLJIIIIZZ = c2242301Cin.LJIIIIZZ()) == null))) {
            strLJIIIIZZ = "";
        }
        Uri uri = Uri.parse(strLJIIIIZZ);
        if (!TextUtils.equals(uri.getScheme(), "aweme") || (path = uri.getPath()) == null || !StringsKt__StringsKt.contains$default((CharSequence) path, (CharSequence) "detail/", false, 2, (Object) null)) {
            return "";
        }
        String queryParameter = uri.getQueryParameter("id");
        if (!TextUtils.isEmpty(queryParameter)) {
            return queryParameter;
        }
        String path2 = uri.getPath();
        if (path2 == null) {
            return null;
        }
        return StringsKt__StringsKt.substringAfterLast$default(path2, "detail/", (String) null, 2, (Object) null);
    }
}
