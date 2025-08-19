package X;

import Y.ACListenerS16S0200000_2;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.widget.DuxCircleImageView;
import com.bytedance.lighten.core.ImagePiplinePriority;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.ImageLoadListener;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aicreation.lora.AiPortraitTaskStatusEnum;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelStruct;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.extension.ViewExtensionKt;
import com.ss.android.ugc.aweme.share.command.UrlStruct;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.ALambdaS482S0200000_9;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GRc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C419730GRc extends RecyclerView.Adapter<C419750GRe> {
    public final C0GRR a;
    public final Context b;
    public List<C0GRV> c;
    public boolean d;
    public final int e;
    public final int f;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.c.size();
    }

    public C419730GRc(C0GRR viewModel, Context context) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = viewModel;
        this.b = context;
        this.c = new ArrayList();
        this.e = 3;
        this.f = 12;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d1dbe, viewGroup, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C419750GRe(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        String uriImpl;
        int i2;
        float f;
        C419750GRe holder = (C419750GRe) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (i / this.e == 0) {
            C1072340du1.LJ(holder.f, Math.round(this.f * this.b.getResources().getDisplayMetrics().density));
        } else {
            C1072340du1.LJ(holder.f, 0);
        }
        final DuxCircleImageView duxCircleImageView = holder.a;
        View view = holder.b;
        AiPortraitModelStruct aiPortraitModelStruct = this.c.get(i).LIZJ;
        float f2 = 1.0f;
        if (aiPortraitModelStruct.getModeIdImpl() == null) {
            holder.c.setText(this.b.getString(R.string.__res_0x7f115e92));
            TextView textView = holder.c;
            if (this.d) {
                f = 0.5f;
            } else {
                f = 1.0f;
            }
            textView.setAlpha(f);
            view.setVisibility(0);
            if (this.d) {
                f2 = 0.5f;
            }
            view.setAlpha(f2);
            duxCircleImageView.setVisibility(8);
            holder.d.setVisibility(4);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS16S0200000_2(view, this, 975));
            return;
        }
        List<String> urlListImpl = null;
        duxCircleImageView.setImageDrawable(null);
        UrlModel urlModel = new UrlModel();
        UrlStruct coverImpl = aiPortraitModelStruct.getCoverImpl();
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
        if (aiPortraitModelStruct.getTaskStatusImpl() == AiPortraitTaskStatusEnum.AiPortraitFinished.getValue()) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(urlModel));
            lightenImageRequestBuilderLoad.callerId("multi_lora_list");
            lightenImageRequestBuilderLoad.LJJIIJZLJL = ImagePiplinePriority.IMMEDIATE;
            lightenImageRequestBuilderLoad.loadBitmap(new ImageLoadListener() { // from class: X.04GQ
                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onCanceled() {
                }

                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onFailed(Throwable th) {
                }

                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onProgress(float f3) {
                }

                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onCompleted(Bitmap bitmap) {
                    C1275970jCS.LIZ(bitmap);
                    if (bitmap != null) {
                        duxCircleImageView.setImageBitmap(bitmap);
                    }
                }
            });
        } else {
            int modelUserTypeImpl = aiPortraitModelStruct.getModelUserTypeImpl();
            if (modelUserTypeImpl != 0) {
                if (modelUserTypeImpl != 1) {
                    i2 = R.drawable.__res_0x7f08036c;
                } else {
                    i2 = R.drawable.__res_0x7f08036a;
                }
            } else {
                i2 = R.drawable.__res_0x7f08036b;
            }
            duxCircleImageView.setImageResource(i2);
        }
        duxCircleImageView.setVisibility(0);
        ViewExtensionKt.LIZJ(holder.e, new ALambdaS482S0200000_9(holder, this, 71));
        view.setVisibility(8);
        StringBuilder sb = new StringBuilder(this.b.getString(R.string.__res_0x7f115e9d));
        sb.append(" ");
        sb.append(i + 1);
        holder.c.setText(sb);
        holder.c.setAlpha(1.0f);
        if (aiPortraitModelStruct.getTaskStatusImpl() == AiPortraitTaskStatusEnum.AiPortraitRunning.getValue()) {
            holder.d.setText(this.b.getString(R.string.__res_0x7f115e96));
            holder.d.setVisibility(0);
        } else {
            holder.d.setVisibility(4);
        }
    }
}
