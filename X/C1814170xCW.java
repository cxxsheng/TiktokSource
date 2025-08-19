package X;

import Y.ACListenerS73S0100000_36;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.lighten.loader.SmartCircleImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.infra.utils.ImFrescoUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.zoom.XrPageZoomLargeExp;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xCW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1814170xCW extends RecyclerView.Adapter<AbstractC1814210xCa> {
    public final int a;
    public final Function0<Unit> b;
    public CopyOnWriteArrayList<C1811430x86> c;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.c.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return this.c.get(i).LIZ;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        AbstractC1814210xCa holder = (AbstractC1814210xCa) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        C1811430x86 c1811430x86 = this.c.get(i);
        Intrinsics.checkNotNull(c1811430x86);
        holder.h2(c1811430x86, i, this.a);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        C1828640xZr c1828640xZr = XrPageZoomLargeExp.LIZ;
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(XrPageZoomLargeExp.LIZIZ(context)), R.layout.__res_0x7f0d455f, parent, false);
        if (i != 1) {
            if (i != 2) {
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                return new AbstractC1814210xCa(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate) { // from class: X.0xCX
                    public final View e;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                        Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "view");
                        this.e = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                    }

                    @Override // X.AbstractC1814210xCa
                    public final void h2(C1811430x86 model, int i2, int i3) {
                        String strLIZJ;
                        Intrinsics.checkNotNullParameter(model, "model");
                        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("XrDefaultViewHolder bind ");
                        C1824700xTV c1824700xTV = model.LIZIZ;
                        if (c1824700xTV != null) {
                            strLIZJ = c1824700xTV.LIZJ();
                        } else {
                            strLIZJ = null;
                        }
                        sb.append(strLIZJ);
                        sb.append(" itemDecoration: ");
                        sb.append(i3);
                        C1822560xQ3.LIZLLL(xrRtcLogger, "XrParticipantListViewHolder", StringBuilderCache.release(sb), null, 4);
                        ViewGroup.LayoutParams layoutParams = this.a.getLayoutParams();
                        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager.LayoutParams");
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                        marginLayoutParams.setMarginStart(i3);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.a, marginLayoutParams);
                    }
                };
            }
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            return new C1814200xCZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.b);
        }
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new AbstractC1814210xCa(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate) { // from class: X.0xCY
            public final View e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "view");
                this.e = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            }

            @Override // X.AbstractC1814210xCa
            public final void h2(C1811430x86 model, int i2, int i3) {
                String strLIZJ;
                Intrinsics.checkNotNullParameter(model, "model");
                XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("XrParticipantViewHolder bind ");
                C1824700xTV c1824700xTV = model.LIZIZ;
                String strLIZ = null;
                if (c1824700xTV != null) {
                    strLIZJ = c1824700xTV.LIZJ();
                } else {
                    strLIZJ = null;
                }
                sb.append(strLIZJ);
                sb.append(" isRing ");
                sb.append(model.LIZJ);
                sb.append(" position%4: ");
                sb.append(i2 % 4);
                sb.append(" itemDecoration: ");
                sb.append(i3);
                C1822560xQ3.LIZLLL(xrRtcLogger, "XrParticipantListViewHolder", StringBuilderCache.release(sb), null, 4);
                C1824700xTV c1824700xTV2 = model.LIZIZ;
                if (c1824700xTV2 == null) {
                    return;
                }
                this.b.setText(c1824700xTV2.LIZJ());
                if (model.LIZJ < 30) {
                    this.d.setVisibility(4);
                } else {
                    this.d.setVisibility(0);
                }
                ImFrescoUtils imFrescoUtils = ImFrescoUtils.INSTANCE;
                SmartCircleImageView smartCircleImageView = this.c;
                C20956082t c20956082tLIZ = c1824700xTV2.LIZ();
                if (c20956082tLIZ != null) {
                    strLIZ = c20956082tLIZ.LIZ();
                }
                imFrescoUtils.bindImage(smartCircleImageView, strLIZ, "XrParticipantViewHolder");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.c, new ACListenerS73S0100000_36(model, 12));
                ViewGroup.LayoutParams layoutParams = this.a.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.recyclerview.widget.GridLayoutManager.LayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                marginLayoutParams.setMarginStart(i3);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.a, marginLayoutParams);
            }
        };
    }

    public C1814170xCW(Context context, int i, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = i;
        this.b = function0;
        this.c = new CopyOnWriteArrayList<>();
    }
}
