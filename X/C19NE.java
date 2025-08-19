package X;

import android.net.Uri;
import androidx.lifecycle.ViewModel;
import com.bytedance.ies.bullet.service.router.RouterServiceKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.ugc.aweme.XiguaRelatedBarStruct;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19NE, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19NE extends ViewModel {
    public static final /* synthetic */ int b = 0;
    public final Map<String, C776540URl> a = new LinkedHashMap();

    /* JADX WARN: Multi-variable type inference failed */
    public final void Yk1(Aweme aweme) {
        Uri uri;
        final String queryParameterSafely;
        Uri uri2;
        String queryParameterSafely2;
        Uri uri3;
        String str;
        String str2;
        Uri uri4;
        Uri uri5;
        String queryParameterSafely3;
        Uri uri6;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        XiguaRelatedBarStruct xiguaRelatedBarStruct = aweme.commentXiguaRelatedBar;
        if (xiguaRelatedBarStruct == null || ((((str = xiguaRelatedBarStruct.openUrl) == null || (uri5 = Uri.parse(str)) == null || (queryParameterSafely3 = RouterServiceKt.getQueryParameterSafely(uri5, "start_page")) == null || (uri6 = Uri.parse(queryParameterSafely3)) == null || (queryParameterSafely = RouterServiceKt.getQueryParameterSafely(uri6, "group_id")) == null) && ((str2 = xiguaRelatedBarStruct.openAppSchema) == null || (uri4 = Uri.parse(str2)) == null || (queryParameterSafely = RouterServiceKt.getQueryParameterSafely(uri4, "group_id")) == null)) || queryParameterSafely.length() == 0)) {
            if (xiguaRelatedBarStruct != null) {
                String str3 = xiguaRelatedBarStruct.openUrl;
                if (str3 == null || (uri2 = Uri.parse(str3)) == null || (queryParameterSafely2 = RouterServiceKt.getQueryParameterSafely(uri2, "start_page")) == null || (uri3 = Uri.parse(queryParameterSafely2)) == null || (queryParameterSafely = RouterServiceKt.getQueryParameterSafely(uri3, "album_id")) == null) {
                    String str4 = xiguaRelatedBarStruct.openAppSchema;
                    if (str4 != null && (uri = Uri.parse(str4)) != null) {
                        queryParameterSafely = RouterServiceKt.getQueryParameterSafely(uri, "album_id");
                    } else {
                        return;
                    }
                }
                if (queryParameterSafely == null) {
                    return;
                }
            } else {
                return;
            }
        }
        Map<String, C776540URl> map = this.a;
        String groupId = aweme.getGroupId();
        final String str5 = "";
        if (groupId == null) {
            groupId = "";
        }
        String groupId2 = aweme.getGroupId();
        if (groupId2 != null) {
            str5 = groupId2;
        }
        map.put(groupId, new Object(str5, queryParameterSafely) { // from class: X.0URl
            public final String LIZ;
            public final String LIZIZ;

            public final Object[] LIZ() {
                return new Object[]{this.LIZ, this.LIZIZ};
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj instanceof C776540URl) {
                    return CheckNpe.checkEqual(((C776540URl) obj).LIZ(), LIZ());
                }
                return false;
            }

            public final int hashCode() {
                return Objects.hash(LIZ());
            }

            public final String toString() {
                return CheckNpe.toStringFormat("XiguaRelatedBarVM$RelatedVideoInfo:%s,%s", LIZ());
            }

            {
                Intrinsics.checkNotNullParameter(str5, "awemeGroupId");
                Intrinsics.checkNotNullParameter(queryParameterSafely, "xiguaResourceId");
                this.LIZ = str5;
                this.LIZIZ = queryParameterSafely;
            }
        });
    }
}
