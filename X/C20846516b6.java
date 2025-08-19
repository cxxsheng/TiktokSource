package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorPublishStruct;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16b6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20846516b6 {
    public String LIZ = "";
    public List<AnchorPublishStruct> LIZIZ = CollectionsKt__CollectionsKt.emptyList();

    public final synchronized List<AnchorPublishStruct> LIZ(String targetUserId) {
        boolean z;
        List<AnchorPublishStruct> listEmptyList;
        Intrinsics.checkNotNullParameter(targetUserId, "targetUserId");
        boolean z2 = false;
        if (this.LIZ.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z && (!this.LIZIZ.isEmpty()) && TextUtils.equals(this.LIZ, targetUserId)) {
            z2 = true;
        }
        if (z2) {
            listEmptyList = this.LIZIZ;
        } else {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        return listEmptyList;
    }

    public final synchronized void LIZIZ(String userId, List<AnchorPublishStruct> anchors) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(anchors, "anchors");
        this.LIZ = userId;
        this.LIZIZ = anchors;
    }
}
