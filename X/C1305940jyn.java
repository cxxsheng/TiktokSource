package X;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.teen.commonfeed.api.mob.MobParams;
import com.ss.android.ugc.aweme.teen.commonfeed.core.TeenFeedViewHolder;
import com.ss.android.ugc.aweme.teen.commonfeed.core.TeenPhotosViewHolder;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jyn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1305940jyn extends AbstractC1305930jym {
    public final Fragment b;
    public final MobParams c;
    public final C1308400k2l d;
    public final int e;

    @Override // X.AbstractC1305930jym
    public final int LJJII() {
        return R.layout.__res_0x7f0d3652;
    }

    @Override // X.AbstractC1305930jym
    public final InterfaceC1306000jyt LJJI(int i, View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        if (this.a.size() > i && this.a.get(i).getAwemeType() == 68) {
            return new TeenPhotosViewHolder(itemView, this.b, this.c, this.d, this.e);
        }
        return new TeenFeedViewHolder(itemView, this.b, this.c, this.d, this.e);
    }

    @Override // X.AbstractC1305930jym
    public final boolean LJJIFFI(int i, InterfaceC1306000jyt interfaceC1306000jyt) {
        int iLJJIIZI;
        int i2;
        TeenFeedViewHolder teenFeedViewHolder;
        if (interfaceC1306000jyt == null) {
            return true;
        }
        if ((interfaceC1306000jyt instanceof TeenFeedViewHolder) && (teenFeedViewHolder = (TeenFeedViewHolder) interfaceC1306000jyt) != null) {
            iLJJIIZI = teenFeedViewHolder.LJJIIZI();
        } else {
            iLJJIIZI = 0;
        }
        if (this.a.size() > i && this.a.get(i).getAwemeType() == 68) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        if (i2 != iLJJIIZI) {
            return true;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1305940jyn(Context context, Fragment fragment, MobParams mobParams, C1308400k2l feedAdaptationHelper, int i) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        Intrinsics.checkNotNullParameter(feedAdaptationHelper, "feedAdaptationHelper");
        this.b = fragment;
        this.c = mobParams;
        this.d = feedAdaptationHelper;
        this.e = i;
    }
}
