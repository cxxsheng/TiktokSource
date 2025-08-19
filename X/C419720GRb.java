package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.android.ttcjpaysdk.base.ktextension.CJPayBasicExtensionKt;
import com.bytedance.lighten.core.ImagePiplinePriority;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aicreation.lora.AiPortraitTaskStatusEnum;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.extension.ViewExtensionKt;
import com.ss.android.ugc.aweme.share.command.UrlStruct;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.ALambdaS114S0101000_9;
import kotlin.jvm.internal.ALambdaS33S0301000_9;
import kotlin.jvm.internal.ALambdaS482S0200000_9;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GRb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C419720GRb extends RecyclerView.Adapter<C419740GRd> {
    public final C0GRR a;
    public ArrayList<C0GRV> b;
    public boolean c;
    public boolean d;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.b.size();
    }

    public C419720GRb(C0GRR viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.a = viewModel;
        this.b = new ArrayList<>();
        this.d = true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d1dbd, viewGroup, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C419740GRd(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        String uriImpl;
        int i2;
        int i3;
        String string;
        C419740GRd holder = (C419740GRd) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        C0GRV c0grv = this.b.get(i);
        Intrinsics.checkNotNullExpressionValue(c0grv, "get(...)");
        C0GRV c0grv2 = c0grv;
        SmartImageView smartImageView = holder.a;
        if (c0grv2.LIZJ.getModeIdImpl() == null) {
            View view = holder.d;
            view.setVisibility(0);
            ViewExtensionKt.LIZJ(view, new ALambdaS482S0200000_9(this, view, 70));
            holder.c.setVisibility(8);
            if (this.d && !this.c) {
                holder.f.setAlpha(1.0f);
                return;
            } else {
                holder.f.setAlpha(0.5f);
                return;
            }
        }
        holder.d.setVisibility(8);
        holder.c.setVisibility(0);
        UrlModel urlModel = new UrlModel();
        AiPortraitModelStruct aiPortraitModelStruct = this.b.get(i).LIZJ;
        UrlStruct coverImpl = aiPortraitModelStruct.getCoverImpl();
        List<String> urlListImpl = null;
        if (coverImpl != null) {
            uriImpl = coverImpl.getUriImpl();
        } else {
            uriImpl = null;
        }
        urlModel.setUri(uriImpl);
        UrlStruct coverImpl2 = aiPortraitModelStruct.getCoverImpl();
        if (coverImpl2 != null) {
            urlListImpl = coverImpl2.getUrlListImpl();
        }
        urlModel.setUrlList(urlListImpl);
        int taskStatusImpl = c0grv2.LIZJ.getTaskStatusImpl();
        AiPortraitTaskStatusEnum aiPortraitTaskStatusEnum = AiPortraitTaskStatusEnum.AiPortraitFinished;
        if (taskStatusImpl == aiPortraitTaskStatusEnum.getValue()) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(urlModel));
            lightenImageRequestBuilderLoad.callerId("LoraMultiPortraitManagerUIAdapter");
            lightenImageRequestBuilderLoad.LJJIIJZLJL = ImagePiplinePriority.IMMEDIATE;
            lightenImageRequestBuilderLoad.into(smartImageView);
            lightenImageRequestBuilderLoad.display();
        } else {
            int modelUserTypeImpl = c0grv2.LIZJ.getModelUserTypeImpl();
            if (modelUserTypeImpl != 0) {
                if (modelUserTypeImpl != 1) {
                    i2 = R.drawable.__res_0x7f08036c;
                } else {
                    i2 = R.drawable.__res_0x7f08036a;
                }
            } else {
                i2 = R.drawable.__res_0x7f08036b;
            }
            smartImageView.setImageResource(i2);
        }
        ViewExtensionKt.LIZJ(smartImageView, new ALambdaS33S0301000_9(this, i, holder, c0grv2, 2));
        if (this.c && !c0grv2.LIZ) {
            holder.g.setVisibility(0);
            ViewExtensionKt.LIZJ(holder.g, new ALambdaS114S0101000_9(this, i, 11));
        } else {
            holder.g.setVisibility(8);
        }
        if (c0grv2.LIZJ.getTaskStatusImpl() != aiPortraitTaskStatusEnum.getValue()) {
            StringBuilder sb = new StringBuilder(CJPayBasicExtensionKt.getContext().getString(R.string.__res_0x7f115ea0));
            sb.append(" ");
            Integer numValueOf = Integer.valueOf(c0grv2.LIZJ.getWaitingMinutesImpl());
            if (numValueOf == null) {
                string = "1 小时";
            } else {
                int iIntValue = numValueOf.intValue() % 60;
                int iIntValue2 = (numValueOf.intValue() / 60) % 24;
                int iIntValue3 = numValueOf.intValue() / 1440;
                StringBuilder sb2 = new StringBuilder();
                if (iIntValue3 > 0) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(iIntValue3);
                    sb3.append(" 天 ");
                    sb3.append(iIntValue2);
                    sb3.append(" 小时");
                    sb2.append(StringBuilderCache.release(sb3));
                } else if (iIntValue2 > 0) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(iIntValue2);
                    sb4.append(" 小时");
                    sb2.append(StringBuilderCache.release(sb4));
                } else if (iIntValue > 0) {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append(iIntValue);
                    sb5.append(" 分钟");
                    sb2.append(StringBuilderCache.release(sb5));
                }
                string = sb2.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            }
            sb.append(string);
            TextView textView = holder.e;
            String waitTimeTipImpl = c0grv2.LIZJ.getWaitTimeTipImpl();
            if (waitTimeTipImpl == null) {
                waitTimeTipImpl = sb.toString();
                Intrinsics.checkNotNullExpressionValue(waitTimeTipImpl, "toString(...)");
            }
            textView.setText(waitTimeTipImpl);
            holder.e.setVisibility(0);
        } else {
            holder.e.setVisibility(8);
        }
        ImageView imageView = holder.b;
        if (c0grv2.LIZ) {
            i3 = R.drawable.__res_0x7f0803e0;
        } else {
            i3 = R.drawable.__res_0x7f084937;
        }
        imageView.setImageResource(i3);
        holder.b.setVisibility(0);
    }
}
