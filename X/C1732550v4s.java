package X;

import android.view.View;
import android.widget.RelativeLayout;
import com.aweme.im.platform.host.business.relation.wrapper.RPTypeStub;
import com.bytedance.im.core.model.Message;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharevideo.pineapple.PineappleVideoRedPacketViewModel;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent;
import com.ss.android.ugc.aweme.im.sdk.view.RecyclerViewGradualItemLayout;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.Pair;
import kotlin.collections.ArraysKt___ArraysKt;

/* renamed from: X.0v4s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1732550v4s {
    public static final /* synthetic */ int LJIILLIIL = 0;
    public View LIZ;
    public RecyclerViewGradualItemLayout LIZIZ;
    public SmartImageView LIZJ;
    public RelativeLayout LIZLLL;
    public SessionInfo LJ;
    public Message LJFF;
    public ShareAwemeContent LJI;
    public C1732780v5F LJII;
    public C581960MlL LJIIIIZZ;
    public C1732800v5H LJIIIZ;
    public C1732580v4v LJIIJ;
    public Integer LJIIJJI = Integer.MIN_VALUE;
    public int LJIIL;
    public float LJIILIIL;
    public PineappleVideoRedPacketViewModel LJIILJJIL;
    public Pair<C1732720v59, ? extends RPTypeStub> LJIILL;

    public final void LIZ() {
        IMLog iMLog = IMLog.LIZ;
        C1732780v5F c1732780v5F = this.LJII;
        if (c1732780v5F != null) {
            c1732780v5F.setVisibility(8);
        }
        C581960MlL c581960MlL = this.LJIIIIZZ;
        if (c581960MlL != null) {
            c581960MlL.setVisibility(8);
        }
        C1732800v5H c1732800v5H = this.LJIIIZ;
        if (c1732800v5H != null) {
            c1732800v5H.setVisibility(8);
        }
        C1732580v4v c1732580v4v = this.LJIIJ;
        if (c1732580v4v != null) {
            c1732580v4v.setVisibility(8);
        }
    }

    public final boolean LIZIZ(ShareAwemeContent shareAwemeContent) {
        ShareAwemeContent.ContentAnchorInfo anchorInfo;
        String[] anchorId;
        String str;
        String str2;
        String[] anchorId2;
        if (shareAwemeContent.getAnchorInfo() == null || (anchorInfo = shareAwemeContent.getAnchorInfo()) == null || (anchorId = anchorInfo.getAnchorId()) == null || (str = (String) ArraysKt___ArraysKt.firstOrNull(anchorId)) == null || !IMExtensionsKt.isNonNullOrEmpty(str)) {
            return false;
        }
        ShareAwemeContent.ContentAnchorInfo anchorInfo2 = shareAwemeContent.getAnchorInfo();
        if (anchorInfo2 != null && (anchorId2 = anchorInfo2.getAnchorId()) != null) {
            str2 = (String) ArraysKt___ArraysKt.firstOrNull(anchorId2);
        } else {
            str2 = null;
        }
        return !C1731300v2r.LIZ(this.LJFF, str2);
    }
}
