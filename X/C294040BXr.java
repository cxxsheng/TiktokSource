package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.livepkaudience.list.PkNormalApplyTitleViewHolder;
import com.bytedance.android.live.livepkaudience.presenter.PkAudienceApplyListPresenter;
import com.bytedance.android.live.utils.HostEnv;
import com.ss.android.ugc.aweme.R;
import java.util.LinkedList;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BXr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C294040BXr extends C0XF0<C293930BXg, PkNormalApplyTitleViewHolder> {
    public final PkAudienceApplyListPresenter b;
    public final LinkedList<?> c;

    public C294040BXr(PkAudienceApplyListPresenter pkAudienceApplyListPresenter, LinkedList<?> linkedList) {
        this.b = pkAudienceApplyListPresenter;
        this.c = linkedList;
    }

    @Override // X.C0XF0
    public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3d04, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new PkNormalApplyTitleViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.b, this.c);
    }

    @Override // X.C0XF0
    public final void LIZIZ(RecyclerView.ViewHolder viewHolder, C293930BXg c293930BXg) {
        int i;
        int i2;
        PkNormalApplyTitleViewHolder holder = (PkNormalApplyTitleViewHolder) viewHolder;
        C293930BXg item = c293930BXg;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.LIZ == 2) {
            holder.itemView.setBackgroundColor(C1621630sBy.LJ(R.color.__res_0x7f061e26));
            if (holder.g) {
                if (!HostEnv.LIZJ() && !HostEnv.LIZ()) {
                    Object value = holder.d.getValue();
                    Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) value, C05F3.LIZ(500L, new ALambdaS890S0100000_6(holder, 490)));
                } else {
                    Object value2 = holder.f.getValue();
                    Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
                    ((ImageView) value2).setVisibility(8);
                    LayoutParamExtensionsKt.LJIILIIL(holder.h2(), C1621630sBy.LIZJ(0.0f));
                }
                Object value3 = holder.c.getValue();
                Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
                ((TextView) value3).setText(R.string.__res_0x7f11227c);
                TextView textViewH2 = holder.h2();
                Integer numLIZ = C0C07.LLJJJJJIL.LIZ();
                if (numLIZ != null && numLIZ.intValue() == 41) {
                    i2 = R.string.__res_0x7f11659b;
                } else {
                    i2 = R.string.__res_0x7f11659f;
                }
                textViewH2.setText(i2);
                return;
            }
            Object value4 = holder.f.getValue();
            Intrinsics.checkNotNullExpressionValue(value4, "getValue(...)");
            ((ImageView) value4).setVisibility(8);
            LayoutParamExtensionsKt.LJIILIIL(holder.h2(), C1621630sBy.LIZJ(0.0f));
            Object value5 = holder.c.getValue();
            Intrinsics.checkNotNullExpressionValue(value5, "getValue(...)");
            ((TextView) value5).setText(R.string.__res_0x7f1106a3);
            TextView textViewH22 = holder.h2();
            Integer numLIZ2 = C0C07.LLJJJJJIL.LIZ();
            if (numLIZ2 != null && numLIZ2.intValue() == 41) {
                i = R.string.__res_0x7f113611;
            } else {
                i = R.string.__res_0x7f11b81d;
            }
            textViewH22.setText(i);
            return;
        }
        holder.getClass();
    }
}
