package X;

import android.view.View;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0boQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public abstract class AbstractC991990boQ extends AbstractC988070bi6 {
    public C991920boJ q;

    @Override // X.AbstractC988250biO
    public final void LJJIL() {
        NearbyC2CardData nearbyC2CardData;
        Aweme aweme;
        C2Model mCurrentData = getMCurrentData();
        String desc = null;
        if (mCurrentData instanceof NearbyC2CardData) {
            nearbyC2CardData = (NearbyC2CardData) mCurrentData;
        } else {
            nearbyC2CardData = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mob show(");
        if (nearbyC2CardData != null && (aweme = nearbyC2CardData.getAweme()) != null) {
            desc = aweme.getDesc();
        }
        sb.append(desc);
        sb.append(')');
        StringBuilderCache.release(sb);
        C991920boJ c991920boJ = this.q;
        if (c991920boJ != null) {
            c991920boJ.LJJ(nearbyC2CardData);
        }
    }

    @Override // X.AbstractC988070bi6
    public void o2(C988080bi7 group) {
        Intrinsics.checkNotNullParameter(group, "group");
        C991920boJ c991920boJ = new C991920boJ(this, this);
        this.q = c991920boJ;
        group.LIZLLL(c991920boJ);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC991990boQ(View itemView, C985910bec vhContext, AbsCard mDisplayListener) {
        super(itemView, vhContext, mDisplayListener);
        Intrinsics.checkNotNullParameter(mDisplayListener, "mDisplayListener");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(vhContext, "vhContext");
    }
}
