package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.c2page.common.C2Scene;
import com.ss.android.ugc.aweme.c2page.impl.helper.RouterUtils;
import com.ss.android.ugc.aweme.c2page.impl.ui.C2RecBaseCard;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.hotsoon.feed.ab.HotsoonC2ReplaceExp;
import com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BCB, reason: invalid class name */
/* loaded from: classes42.dex */
public class C1BCB extends C2RecBaseCard {
    @Override // com.ss.android.ugc.aweme.c2page.impl.ui.C2RecBaseCard, X.C1B9W
    public final String LJIIZILJ() {
        return ProfileManager.VERSION;
    }

    public int LJJII(C2ItemViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard
    public final int getMaxRecycledViews() {
        return 16;
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard
    public String getMobCardName() {
        return "C2RecPhotosCard";
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard
    public final boolean getNeedShowQuestionnaire() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.c2page.impl.ui.C2RecBaseCard, com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard
    public final void onCreateCard(View itemView) throws Throwable {
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        super.onCreateCard(itemView);
        if (this.i.LJ && (viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.cxb)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.d), R.layout.__res_0x7f0d111e, viewGroup, true);
        }
    }

    @Override // X.C1B9W, com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
    public boolean isMeetCondition(C2Model c2Model) {
        C1B9D c1b9d;
        Aweme aweme;
        C1BCI c1bciLIZIZ;
        if ((c2Model instanceof C1B9D) && (c1b9d = (C1B9D) c2Model) != null && (aweme = c1b9d.b) != null && aweme.getAwemeType() == 68 && ((!HotsoonC2ReplaceExp.LIZIZ() || !C1975207hj.LIZ(aweme)) && ((c1bciLIZIZ = ((C1BCH) this.h.getPageConfig().LIZIZ(this.h)).LIZIZ()) == null || !c1bciLIZIZ.LJI || aweme == null || !C1BCM.LJI(aweme)))) {
            return true;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1BCB(InterfaceC2205021BBp c2Context, C2204931BBg c2CardConfiguration) {
        super(c2Context, c2CardConfiguration);
        Intrinsics.checkNotNullParameter(c2Context, "c2Context");
        Intrinsics.checkNotNullParameter(c2CardConfiguration, "c2CardConfiguration");
    }

    @Override // com.ss.android.ugc.aweme.c2page.impl.ui.C2RecBaseCard, X.C1B9W, com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard, com.ss.android.ugc.aweme.o.c2feed.core.callback.IC2ClickListener
    public final void onClick(C2Model c2Model, C2ItemViewHolder holder) {
        FragmentActivity fragmentActivity;
        C1B9D c1b9d;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onClick(c2Model, holder);
        Aweme aweme = null;
        if ((c2Model instanceof C1B9D) && (c1b9d = (C1B9D) c2Model) != null) {
            aweme = c1b9d.b;
        }
        if (this.i.LJIIJ != null) {
            if (aweme != null) {
                C2Scene scene = this.h.getScene();
                Integer num = holder.c;
                if (num != null) {
                    num.intValue();
                }
                C2204431B9i c2204431B9i = new C2204431B9i(scene, aweme, holder.itemView);
                Function1<C2204431B9i, Unit> function1 = this.i.LJIIJ;
                if (function1 != null) {
                    function1.invoke(c2204431B9i);
                    return;
                }
                return;
            }
            return;
        }
        Context context = this.d;
        if (context == null || !(context instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) context) == null || aweme == null) {
            return;
        }
        if (C1BJZ.LIZ()) {
            C1BJX.LIZ(fragmentActivity, aweme);
        }
        RouterUtils.LIZIZ(aweme, fragmentActivity, holder.getView(R.id.cw__res_0x7f0a1738), LJJII(holder), null, null);
    }

    @Override // com.ss.android.ugc.aweme.c2page.impl.ui.C2RecBaseCard, X.C1B9W, com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
    public void onBindData(C2Model c2Model, C2ItemViewHolder c2ItemViewHolder) throws Throwable {
        Aweme aweme;
        C1B9D c1b9d;
        super.onBindData(c2Model, c2ItemViewHolder);
        AppCompatImageView appCompatImageView = null;
        if ((c2Model instanceof C1B9D) && (c1b9d = (C1B9D) c2Model) != null) {
            aweme = c1b9d.b;
        } else {
            aweme = null;
        }
        if (c2ItemViewHolder != null) {
            appCompatImageView = (AppCompatImageView) c2ItemViewHolder.getView(R.id.cys);
        }
        if (this.i.LJJI && C21629519e6.LJJJLL(aweme)) {
            if (this.i.LIZJ) {
                if (appCompatImageView == null) {
                    if (c2ItemViewHolder != null) {
                        View view = c2ItemViewHolder.itemView;
                        if (view != null) {
                            ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cxb);
                            if (viewGroup != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.d), R.layout.__res_0x7f0d111e, viewGroup, true);
                            }
                            if (c2ItemViewHolder == null) {
                                return;
                            }
                        }
                        appCompatImageView = (AppCompatImageView) c2ItemViewHolder.getView(R.id.cys);
                        if (appCompatImageView == null) {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                appCompatImageView.setVisibility(0);
                appCompatImageView.setImageResource(R.drawable.__res_0x7f081eb2);
                return;
            }
            if (appCompatImageView == null) {
                return;
            }
            appCompatImageView.setVisibility(8);
            return;
        }
        if (this.i.LJ) {
            if (appCompatImageView == null) {
                return;
            }
            appCompatImageView.setVisibility(0);
            appCompatImageView.setImageResource(R.drawable.__res_0x7f081eb1);
            return;
        }
        if (appCompatImageView == null) {
            return;
        }
        appCompatImageView.setVisibility(8);
        appCompatImageView.setImageResource(R.drawable.__res_0x7f081eb1);
    }
}
