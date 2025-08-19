package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.c2feed.exp.C2RecommendExp;
import com.ss.android.ugc.aweme.c2page.common.C2Scene;
import com.ss.android.ugc.aweme.c2page.impl.helper.RouterUtils;
import com.ss.android.ugc.aweme.c2page.impl.ui.C2RecBaseCard;
import com.ss.android.ugc.aweme.c2page.impl.ui.ClickPreloadExp;
import com.ss.android.ugc.aweme.feed.experiment.ClickVideoPreOptConfig;
import com.ss.android.ugc.aweme.feed.experiment.ClickVideoPreOptExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.hotsoon.feed.ab.HotsoonC2ReplaceExp;
import com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BCC, reason: invalid class name */
/* loaded from: classes42.dex */
public class C1BCC extends C2RecBaseCard {
    @Override // com.ss.android.ugc.aweme.c2page.impl.ui.C2RecBaseCard, X.C1B9W
    public final String LJIIZILJ() {
        return "0";
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard
    public final int getMaxRecycledViews() {
        return 12;
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard
    public String getMobCardName() {
        return "C2RecVideoCard";
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard
    public final boolean getNeedShowQuestionnaire() {
        return true;
    }

    @Override // X.C1B9W, com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
    public boolean isMeetCondition(C2Model c2Model) {
        C1B9D c1b9d;
        Aweme aweme = null;
        if ((c2Model instanceof C1B9D) && (c1b9d = (C1B9D) c2Model) != null) {
            aweme = c1b9d.b;
        }
        if (LJJIII(c2Model, aweme)) {
            if (!HotsoonC2ReplaceExp.LIZIZ() || !C1975207hj.LIZ(aweme)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.c2page.impl.ui.C2RecBaseCard, com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard
    public final void onCreateCard(View itemView) throws Throwable {
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        super.onCreateCard(itemView);
        C2204931BBg c2204931BBg = this.i;
        if ((c2204931BBg.LIZJ || c2204931BBg.LIZLLL) && (viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.cxb)) != null) {
            C2204931BBg c2204931BBg2 = this.i;
            if (c2204931BBg2.LIZJ) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.d), R.layout.__res_0x7f0d1130, viewGroup, true);
            } else {
                if (!c2204931BBg2.LIZLLL) {
                    return;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.d), R.layout.__res_0x7f0d1131, viewGroup, true);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1BCC(InterfaceC2205021BBp c2Context, C2204931BBg c2CardConfiguration) {
        super(c2Context, c2CardConfiguration);
        Intrinsics.checkNotNullParameter(c2Context, "c2Context");
        Intrinsics.checkNotNullParameter(c2CardConfiguration, "c2CardConfiguration");
    }

    public final boolean LJJIII(C2Model c2Model, Aweme aweme) {
        C1BCI c1bciLIZIZ;
        if (!(c2Model instanceof C1B9D) || ((aweme != null && (aweme.getAwemeType() == 101 || aweme.getAwemeType() == 68)) || (((c1bciLIZIZ = ((C1BCH) this.h.getPageConfig().LIZIZ(this.h)).LIZIZ()) != null && c1bciLIZIZ.LIZLLL && aweme != null && C1BCM.LJI(aweme)) || C1BKR.LIZIZ.LJIIZILJ(aweme)))) {
            return false;
        }
        if (aweme != null && aweme.getAwemeType() == 145) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.c2page.impl.ui.C2RecBaseCard, X.C1B9W, com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
    public void onBindData(C2Model c2Model, C2ItemViewHolder c2ItemViewHolder) {
        Aweme aweme;
        Integer num;
        String strRelease;
        Object objValueOf;
        Object objValueOf2;
        C1B9D c1b9d;
        super.onBindData(c2Model, c2ItemViewHolder);
        TextView textView = null;
        if ((c2Model instanceof C1B9D) && (c1b9d = (C1B9D) c2Model) != null) {
            aweme = c1b9d.b;
        } else {
            aweme = null;
        }
        if (!C2RecommendExp.LIZ().LJIIIIZZ()) {
            return;
        }
        if (c2ItemViewHolder != null) {
            textView = (TextView) c2ItemViewHolder.getView(R.id.cyx);
        }
        if (aweme != null && (num = aweme.duration) != null && num.intValue() >= 0) {
            if (textView != null) {
                textView.setVisibility(0);
            }
            int iIntValue = ((num.intValue() / 1000) / 60) / 60;
            int iIntValue2 = ((num.intValue() / 1000) / 60) % 60;
            int iIntValue3 = (num.intValue() / 1000) % 60;
            StringBuilder sb = StringBuilderCache.get();
            if (iIntValue <= 0) {
                strRelease = "";
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                if (iIntValue < 10) {
                    sb2.append('0');
                }
                sb2.append(iIntValue);
                sb2.append(':');
                strRelease = StringBuilderCache.release(sb2);
            }
            sb.append(strRelease);
            if (iIntValue2 < 10) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append('0');
                sb3.append(iIntValue2);
                objValueOf = StringBuilderCache.release(sb3);
            } else {
                objValueOf = Integer.valueOf(iIntValue2);
            }
            sb.append(objValueOf);
            sb.append(':');
            if (iIntValue3 < 10) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append('0');
                sb4.append(iIntValue3);
                objValueOf2 = StringBuilderCache.release(sb4);
            } else {
                objValueOf2 = Integer.valueOf(iIntValue3);
            }
            sb.append(objValueOf2);
            String strRelease2 = StringBuilderCache.release(sb);
            if (textView != null) {
                textView.setText(strRelease2);
                return;
            }
            return;
        }
        if (textView == null) {
            return;
        }
        textView.setVisibility(8);
    }

    @Override // com.ss.android.ugc.aweme.c2page.impl.ui.C2RecBaseCard, X.C1B9W, com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard, com.ss.android.ugc.aweme.o.c2feed.core.callback.IC2ClickListener
    public final void onClick(C2Model c2Model, C2ItemViewHolder holder) {
        Aweme aweme;
        FragmentActivity fragmentActivity;
        C1B9D c1b9d;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onClick(c2Model, holder);
        if ((c2Model instanceof C1B9D) && (c1b9d = (C1B9D) c2Model) != null) {
            aweme = c1b9d.b;
        } else {
            aweme = null;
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
        if (context == null) {
            return;
        }
        if (!NetworkUtils.isNetworkAvailable(context)) {
            DmtToast.makeNegativeToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.network_unavailable).show();
            return;
        }
        if (ClickPreloadExp.LIZ()) {
            ClickVideoPreOptConfig clickVideoPreOptConfig = ClickVideoPreOptExperiment.LIZ;
            if (!ClickVideoPreOptExperiment.LIZIZ(this.l)) {
                C13S7.LJIIJJI(aweme);
            }
        }
        C20073913Zm.LIZLLL(aweme, this.l, null);
        Context context2 = this.d;
        if ((context2 instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context2) != null) {
            SmartImageView smartImageView = (SmartImageView) holder.getView(R.id.cw__res_0x7f0a1738);
            if (C1231890i3M.LIZ(aweme) != null && aweme != null) {
                aweme.appendMobParam("current_position", String.valueOf(holder.getAdapterPosition() + 1));
            }
            LJJII(fragmentActivity, aweme, smartImageView);
        }
    }

    public void LJJII(FragmentActivity activity, Aweme aweme, SmartImageView smartImageView) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        RouterUtils.LIZLLL(activity, aweme, smartImageView, -1L);
    }
}
