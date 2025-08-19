package X;

import Y.ACListenerS13S0300000_12;
import Y.ACListenerS3S1101000_2;
import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.android.rifle.xbridge.utils.upload.MediaModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.common.ResizeOptions;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0L5e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C541430L5e extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public List<Integer> b;
    public List<Integer> c;
    public List<String> d;
    public final int e;
    public boolean f;
    public Function2<? super View, ? super String, Unit> g;
    public Function1<? super List<String>, Unit> h;
    public final Context i;
    public final int j;
    public final double k = 1.0d;
    public final ArrayList<MediaModel> a = new ArrayList<>();

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final long getItemId(int i) {
        return i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.size();
    }

    public final void LLLLIL(View view) {
        ViewGroup.LayoutParams layoutParams;
        if (view != null && (layoutParams = view.getLayoutParams()) != null) {
            int i = layoutParams.width;
            int i2 = this.e;
            if (i != i2) {
                int i3 = layoutParams.height;
                double d = this.k;
                if (i3 != ((int) (i2 * d))) {
                    layoutParams.width = i2;
                    layoutParams.height = (int) (i2 * d);
                }
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) throws Throwable {
        View convertView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.i), R.layout.__res_0x7f0d2ce5, viewGroup, false);
        Intrinsics.checkExpressionValueIsNotNull(convertView, "convertView");
        C541440L5f c541440L5f = new C541440L5f(convertView);
        c541440L5f.a = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(convertView, R.id.qo2);
        c541440L5f.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(convertView, R.id.lhq);
        c541440L5f.c = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(convertView, R.id.i0m);
        c541440L5f.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(convertView, R.id.tj__res_0x7f0a80b7);
        return c541440L5f;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        float f;
        ResizeOptions resizeOptions;
        C541440L5f c541440L5f = (C541440L5f) viewHolder;
        LLLLIL(c541440L5f.a);
        LLLLIL(c541440L5f.d);
        MediaModel mediaModel = this.a.get(i);
        Intrinsics.checkExpressionValueIsNotNull(mediaModel, "mMediaTotal[position]");
        MediaModel mediaModel2 = mediaModel;
        List<Integer> list = this.b;
        if (list == null) {
            Intrinsics.throwNpe();
        }
        int iIntValue = ((Number) ((ArrayList) list).get(i)).intValue();
        int size = 0;
        float f2 = 1.0f;
        if (iIntValue >= 0) {
            TextView textView = c541440L5f.b;
            if (textView != null) {
                textView.setText(String.valueOf(iIntValue + 1));
            }
            TextView textView2 = c541440L5f.b;
            if (textView2 != null) {
                textView2.setBackgroundResource(R.drawable.__res_0x7f0852d5);
            }
            View view = c541440L5f.d;
            if (view != null) {
                view.setVisibility(0);
            }
            f = 1.1f;
        } else {
            TextView textView3 = c541440L5f.b;
            if (textView3 != null) {
                textView3.setText("");
            }
            TextView textView4 = c541440L5f.b;
            if (textView4 != null) {
                textView4.setBackgroundResource(R.drawable.__res_0x7f0852d4);
            }
            View view2 = c541440L5f.d;
            if (view2 != null) {
                view2.setVisibility(4);
            }
            List<Integer> list2 = this.c;
            if (list2 != null) {
                size = ((ArrayList) list2).size();
            }
            if (size >= this.j) {
                f2 = 0.5f;
            } else {
                f2 = 1.0f;
            }
            f = 1.0f;
        }
        SimpleDraweeView simpleDraweeView = c541440L5f.a;
        if (simpleDraweeView != null) {
            if (simpleDraweeView.getAlpha() != f2) {
                simpleDraweeView.setAlpha(f2);
            }
            if (simpleDraweeView.getScaleX() != f) {
                simpleDraweeView.setScaleX(f);
                simpleDraweeView.setScaleY(f);
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("file://");
        sb.append(mediaModel2.b);
        String strRelease = StringBuilderCache.release(sb);
        if (!TextUtils.equals(c541440L5f.e, strRelease)) {
            c541440L5f.e = strRelease;
            SimpleDraweeView simpleDraweeView2 = c541440L5f.a;
            int i2 = this.e;
            if (simpleDraweeView2 != null && !TextUtils.isEmpty(strRelease)) {
                if (i2 > 0) {
                    resizeOptions = new ResizeOptions(i2, i2);
                } else {
                    resizeOptions = null;
                }
                ImageRequestBuilder builder = ImageRequestBuilder.newBuilderWithSource(Uri.parse(strRelease));
                if (resizeOptions != null) {
                    Intrinsics.checkExpressionValueIsNotNull(builder, "builder");
                    builder.setResizeOptions(resizeOptions);
                }
                ImageRequest imageRequestBuild = builder.build();
                PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(simpleDraweeView2.getController());
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setImageRequest(imageRequestBuild);
                AbstractDraweeController abstractDraweeControllerBuild = pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build();
                Intrinsics.checkExpressionValueIsNotNull(abstractDraweeControllerBuild, "Fresco.newDraweeControll…est(imageRequest).build()");
                simpleDraweeView2.setController(abstractDraweeControllerBuild);
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c541440L5f.itemView, new ACListenerS3S1101000_2(this, iIntValue, strRelease, 0));
        FrameLayout frameLayout = c541440L5f.c;
        if (frameLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, new ACListenerS13S0300000_12(this, c541440L5f, mediaModel2, 1));
        }
    }

    public C541430L5e(Context context, int i, int i2) throws Resources.NotFoundException {
        this.i = context;
        this.j = i2;
        context.getResources().getDimensionPixelOffset(R.dimen.__res_0x7f070766);
        this.e = (UIUtils.getScreenWidth(context) - ((i - 1) * ((int) UIUtils.dip2Px(context, 1.5f)))) / i;
    }
}
