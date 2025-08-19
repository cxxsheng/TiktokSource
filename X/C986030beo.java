package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder;
import com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.android.ugc.aweme.o.oseekbar.util.ExtKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0beo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C986030beo extends AbsCard implements InterfaceC986930bgG {
    public static final /* synthetic */ int e = 0;
    public final int d;

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
    public final int layoutId() {
        return R.layout.__res_0x7f0d2690;
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
    public final boolean isMeetCondition(C2Model c2Model) {
        return c2Model instanceof C985050bdE;
    }

    public C986030beo(Context context, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = (int) Math.floor((UIUtils.getScreenWidth(context) - ExtKt.LJ(i)) / 2.0f);
    }

    @Override // X.InterfaceC986930bgG
    public final View LIZJ(Context context, ViewGroup parent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        C990190blW.LIZLLL.getClass();
        return C990190blW.LJIIIZ(context, R.layout.__res_0x7f0d2690, parent);
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
    public final void onBindData(C2Model c2Model, C2ItemViewHolder c2ItemViewHolder) {
        float f;
        View view;
        C985050bdE c985050bdE;
        if ((c2Model instanceof C985050bdE) && (c985050bdE = (C985050bdE) c2Model) != null) {
            f = c985050bdE.a;
        } else {
            f = 1.0f;
        }
        float f2 = f * this.d;
        if (f2 > 0.0f && c2ItemViewHolder != null && (view = c2ItemViewHolder.getView(R.id.i23)) != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.height = (int) f2;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        }
    }
}
