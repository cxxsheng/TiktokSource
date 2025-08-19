package X;

import Y.ACListenerS26S0200000_13;
import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.drawable.ScalingUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.group.impl.business.setting.item.sharedalbum.SharedAlbumMediaEntranceViewHolder;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMFixTalkBackDetailPageSetting;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.group.sharedalbum.SharedAlbumMediaBanStatusView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Lja, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C555390Lja extends RecyclerView.Adapter<SharedAlbumMediaEntranceViewHolder> {
    public final C555400Ljb a;
    public final List<C556930Lm4> b;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return ((ArrayList) this.b).size();
    }

    public C555390Lja(C555400Ljb config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.a = config;
        this.b = new ArrayList();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1c4d, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new SharedAlbumMediaEntranceViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.a);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C1752090vaO c1752090vaOLJIIIZ;
        Double dLIZ;
        String str;
        SharedAlbumMediaEntranceViewHolder holder = (SharedAlbumMediaEntranceViewHolder) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        C556930Lm4 c556930Lm4 = (C556930Lm4) CollectionsKt___CollectionsKt.getOrNull(this.b, i);
        if (c556930Lm4 != null) {
            holder.getClass();
            SmartImageView smartImageView = holder.c;
            if (smartImageView != null) {
                ViewExtensionsKt.makeGone(smartImageView);
            }
            DmtTextView dmtTextView = holder.d;
            if (dmtTextView != null) {
                ViewExtensionsKt.makeGone(dmtTextView);
            }
            SharedAlbumMediaBanStatusView sharedAlbumMediaBanStatusView = holder.e;
            if (sharedAlbumMediaBanStatusView != null) {
                ViewExtensionsKt.makeGone(sharedAlbumMediaBanStatusView);
            }
            if (c556930Lm4.LJIIJ()) {
                SharedAlbumMediaBanStatusView sharedAlbumMediaBanStatusView2 = holder.e;
                if (sharedAlbumMediaBanStatusView2 != null) {
                    ViewExtensionsKt.LJIIIIZZ(sharedAlbumMediaBanStatusView2);
                }
            } else {
                SmartImageView smartImageView2 = holder.c;
                if (smartImageView2 != null) {
                    ViewExtensionsKt.LJIIIIZZ(smartImageView2);
                }
                FrescoLoadParams frescoLoadParams = new FrescoLoadParams(holder.c);
                C558590Lok c558590LokLJII = c556930Lm4.LJII();
                UrlModel urlModelLIZIZ = null;
                if (c558590LokLJII != null) {
                    urlModelLIZIZ = C558580Loj.LIZIZ(c558590LokLJII);
                }
                frescoLoadParams.setUrlModel(urlModelLIZIZ);
                frescoLoadParams.LJ = R.drawable.im_chat_detail_history_media_fail_drawable;
                Object value = holder.b.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                frescoLoadParams.LJJ = (CircleOptions) value;
                frescoLoadParams.setConfig(Bitmap.Config.ARGB_8888);
                frescoLoadParams.setCallerId("SharedAlbumMediaViewHolder");
                frescoLoadParams.LJJIJIIJIL = ScalingUtils.ScaleType.CENTER_CROP;
                frescoLoadParams.setUseEncrypt(C1754270vdu.LIZ().getProxy().userFrescoImEncryptCache());
                frescoLoadParams.setUsePrivate(C1754270vdu.LIZ().getProxy().userFrescoImPrivateCache());
                frescoLoadParams.LJJIIZ = ContextCompat.getDrawable(holder.itemView.getContext(), R.drawable.im_chat_detail_history_media_fail_drawable);
                frescoLoadParams.LJJIIJ = ContextCompat.getDrawable(holder.itemView.getContext(), R.color.BGInput);
                ImFrescoHelper.loadFresco(frescoLoadParams);
                if (c556930Lm4.LJIIL() && (c1752090vaOLJIIIZ = c556930Lm4.LJIIIZ()) != null && (dLIZ = c1752090vaOLJIIIZ.LIZ()) != null && dLIZ.doubleValue() >= 0.0d) {
                    DmtTextView dmtTextView2 = holder.d;
                    if (dmtTextView2 != null) {
                        dmtTextView2.setVisibility(0);
                    }
                    DmtTextView dmtTextView3 = holder.d;
                    if (dmtTextView3 != null) {
                        dmtTextView3.setShadowLayer(2.0f, 0.0f, 1.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#66000000"));
                    }
                    int iDoubleValue = (int) (dLIZ.doubleValue() / 3600);
                    double d = iDoubleValue * 3600;
                    int iDoubleValue2 = (int) ((dLIZ.doubleValue() - d) / 60);
                    int iDoubleValue3 = (int) ((dLIZ.doubleValue() - d) - (iDoubleValue2 * 60));
                    DmtTextView dmtTextView4 = holder.d;
                    if (dmtTextView4 != null) {
                        if (iDoubleValue > 0) {
                            str = String.format("%02d:%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(iDoubleValue), Integer.valueOf(iDoubleValue2), Integer.valueOf(iDoubleValue3)}, 3));
                            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                        } else {
                            str = String.format("%02d:%02d", Arrays.copyOf(new Object[]{Integer.valueOf(iDoubleValue2), Integer.valueOf(iDoubleValue3)}, 2));
                            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                        }
                        dmtTextView4.setText(str);
                    }
                } else {
                    DmtTextView dmtTextView5 = holder.d;
                    if (dmtTextView5 != null) {
                        dmtTextView5.setVisibility(8);
                    }
                    DmtTextView dmtTextView6 = holder.d;
                    if (dmtTextView6 != null) {
                        dmtTextView6.setText("");
                    }
                }
            }
            View itemView = holder.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS26S0200000_13(holder, c556930Lm4, 49));
            if (IMFixTalkBackDetailPageSetting.LIZ()) {
                View view = holder.itemView;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("图片,");
                sb.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f113a90));
                C1435805cv.LIZIZ(view, StringBuilderCache.release(sb));
            }
        }
    }
}
