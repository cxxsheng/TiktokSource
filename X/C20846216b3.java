package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorListTip;
import com.ss.android.ugc.aweme.commercialize.anchor.AnchorPublishStruct;
import com.ss.android.ugc.aweme.feed.service.ICommonFeedService;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16b3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20846216b3 {
    public boolean LIZ;
    public ICommonFeedService.ItemSignature LIZIZ;
    public String LIZJ = "";
    public List<AnchorPublishStruct> LIZLLL = CollectionsKt__CollectionsKt.emptyList();
    public AnchorListTip LJ;

    public final synchronized ICommonFeedService.ItemSignature LIZJ() {
        return this.LIZIZ;
    }

    public final synchronized void LJFF() {
        this.LIZ = false;
        this.LIZIZ = null;
        this.LIZJ = "";
        this.LIZLLL = CollectionsKt__CollectionsKt.emptyList();
        this.LJ = null;
    }

    public final synchronized void LJII(AnchorListTip anchorListTip) {
        this.LJ = anchorListTip;
    }

    public final synchronized List<AnchorPublishStruct> LIZ(String targetUserId) {
        List<AnchorPublishStruct> listEmptyList;
        Intrinsics.checkNotNullParameter(targetUserId, "targetUserId");
        if (LJ(targetUserId)) {
            listEmptyList = this.LIZLLL;
        } else {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        return listEmptyList;
    }

    public final synchronized AnchorListTip LIZLLL(String targetUserId) {
        AnchorListTip anchorListTip;
        Intrinsics.checkNotNullParameter(targetUserId, "targetUserId");
        if (this.LIZJ.length() > 0 && TextUtils.equals(this.LIZJ, targetUserId)) {
            anchorListTip = this.LJ;
        } else {
            anchorListTip = null;
        }
        return anchorListTip;
    }

    public final boolean LJ(String str) {
        if (this.LIZJ.length() <= 0 || !(!this.LIZLLL.isEmpty()) || !TextUtils.equals(this.LIZJ, str)) {
            return false;
        }
        return true;
    }

    public final synchronized List<AnchorPublishStruct> LIZIZ(String targetUserId, ICommonFeedService.ItemSignature itemSignature) {
        List<AnchorPublishStruct> listEmptyList;
        Intrinsics.checkNotNullParameter(targetUserId, "targetUserId");
        if (LJ(targetUserId) && itemSignature != null && Intrinsics.areEqual(itemSignature, this.LIZIZ)) {
            listEmptyList = this.LIZLLL;
        } else {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        return listEmptyList;
    }

    public final synchronized void LJI(String userId, ICommonFeedService.ItemSignature itemSignature, List<AnchorPublishStruct> anchors) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(itemSignature, "itemSignature");
        Intrinsics.checkNotNullParameter(anchors, "anchors");
        this.LIZ = true;
        this.LIZIZ = itemSignature;
        this.LIZJ = userId;
        this.LIZLLL = anchors;
    }
}
