package X;

import android.view.View;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.NearbyC2CardData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder;
import com.ss.android.ugc.aweme.o.c2feed.core.callback.IC2DisplayListener;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0biO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public abstract class AbstractC988250biO extends C2ItemViewHolder implements InterfaceC988140biD {
    public abstract void LJJIL();

    public void onViewAttachedToWindow() {
        String aid;
        NearbyC2CardData nearbyC2CardData;
        Aweme aweme;
        NearbyC2CardData nearbyC2CardData2;
        Aweme aweme2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("attach vh(");
        sb.append(System.identityHashCode(this));
        sb.append(") attach in vh data(");
        C2Model mCurrentData = getMCurrentData();
        String desc = null;
        if ((mCurrentData instanceof NearbyC2CardData) && (nearbyC2CardData2 = (NearbyC2CardData) mCurrentData) != null && (aweme2 = nearbyC2CardData2.getAweme()) != null) {
            aid = aweme2.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(", ");
        C2Model mCurrentData2 = getMCurrentData();
        if ((mCurrentData2 instanceof NearbyC2CardData) && (nearbyC2CardData = (NearbyC2CardData) mCurrentData2) != null && (aweme = nearbyC2CardData.getAweme()) != null) {
            desc = aweme.getDesc();
        }
        sb.append(desc);
        sb.append(')');
        StringBuilderCache.release(sb);
    }

    public void onViewDetachedFromWindow() {
        String aid;
        NearbyC2CardData nearbyC2CardData;
        Aweme aweme;
        NearbyC2CardData nearbyC2CardData2;
        Aweme aweme2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("detach vh(");
        sb.append(System.identityHashCode(this));
        sb.append(") detach in vh data(");
        C2Model mCurrentData = getMCurrentData();
        String desc = null;
        if ((mCurrentData instanceof NearbyC2CardData) && (nearbyC2CardData2 = (NearbyC2CardData) mCurrentData) != null && (aweme2 = nearbyC2CardData2.getAweme()) != null) {
            aid = aweme2.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(", ");
        C2Model mCurrentData2 = getMCurrentData();
        if ((mCurrentData2 instanceof NearbyC2CardData) && (nearbyC2CardData = (NearbyC2CardData) mCurrentData2) != null && (aweme = nearbyC2CardData.getAweme()) != null) {
            desc = aweme.getDesc();
        }
        sb.append(desc);
        sb.append(')');
        StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC988250biO(View itemView, IC2DisplayListener mDisplayListener) {
        super(itemView, mDisplayListener);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(mDisplayListener, "mDisplayListener");
    }
}
