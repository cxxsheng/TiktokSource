package X;

import Y.ACListenerS13S0300000_12;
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
import com.bytedance.android.sif.container.upload.MediaModel;
import com.bytedance.common.utility.UIUtils;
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

/* renamed from: X.0L5Z, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0L5Z extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final Context a;
    public final int b;
    public final double c;
    public final ArrayList<MediaModel> d;
    public List<Integer> e;
    public List<Integer> f;
    public List<String> g;
    public final int h;
    public boolean i;
    public Function2<? super View, ? super String, Unit> j;
    public Function1<? super List<String>, Unit> k;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final long getItemId(int i) {
        return i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.d.size();
    }

    public final void LLLLIL(View view) {
        ViewGroup.LayoutParams layoutParams;
        if (view != null && (layoutParams = view.getLayoutParams()) != null) {
            int i = layoutParams.width;
            int i2 = this.h;
            if (i != i2) {
                int i3 = layoutParams.height;
                double d = this.c;
                if (i3 != ((int) (i2 * d))) {
                    layoutParams.width = i2;
                    layoutParams.height = (int) (i2 * d);
                }
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View convertView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a), R.layout.__res_0x7f0d3506, parent, false);
        Intrinsics.checkNotNullExpressionValue(convertView, "convertView");
        C541400L5b c541400L5b = new C541400L5b(convertView);
        c541400L5b.a = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(convertView, R.id.qo2);
        c541400L5b.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(convertView, R.id.lhq);
        c541400L5b.c = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(convertView, R.id.i0m);
        c541400L5b.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(convertView, R.id.tj__res_0x7f0a80b7);
        return c541400L5b;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        final int iIntValue;
        int size;
        float f;
        ResizeOptions resizeOptions;
        Intrinsics.checkNotNullParameter(holder, "holder");
        C541400L5b c541400L5b = (C541400L5b) holder;
        LLLLIL(c541400L5b.a);
        LLLLIL(c541400L5b.d);
        MediaModel mediaModel = this.d.get(i);
        Intrinsics.checkNotNullExpressionValue(mediaModel, "mediaModels[position]");
        MediaModel mediaModel2 = mediaModel;
        List<Integer> list = this.e;
        if (list != null) {
            iIntValue = ((Number) ((ArrayList) list).get(i)).intValue();
        } else {
            iIntValue = 0;
        }
        float f2 = 1.0f;
        if (iIntValue >= 0) {
            TextView textView = c541400L5b.b;
            if (textView != null) {
                textView.setText(String.valueOf(iIntValue + 1));
            }
            TextView textView2 = c541400L5b.b;
            if (textView2 != null) {
                textView2.setBackgroundResource(R.drawable.__res_0x7f085ba7);
            }
            View view = c541400L5b.d;
            if (view != null) {
                view.setVisibility(0);
            }
            f = 1.1f;
        } else {
            TextView textView3 = c541400L5b.b;
            if (textView3 != null) {
                textView3.setText("");
            }
            TextView textView4 = c541400L5b.b;
            if (textView4 != null) {
                textView4.setBackgroundResource(R.drawable.__res_0x7f085ba6);
            }
            View view2 = c541400L5b.d;
            if (view2 != null) {
                view2.setVisibility(4);
            }
            List<Integer> list2 = this.f;
            if (list2 != null) {
                size = ((ArrayList) list2).size();
            } else {
                size = 0;
            }
            if (size >= this.b) {
                f2 = 0.5f;
            } else {
                f2 = 1.0f;
            }
            f = 1.0f;
        }
        SimpleDraweeView simpleDraweeView = c541400L5b.a;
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
        final String strRelease = StringBuilderCache.release(sb);
        if (!TextUtils.equals(c541400L5b.e, strRelease)) {
            c541400L5b.e = strRelease;
            SimpleDraweeView simpleDraweeView2 = c541400L5b.a;
            int i2 = this.h;
            if (simpleDraweeView2 != null && !TextUtils.isEmpty(strRelease)) {
                if (i2 > 0) {
                    resizeOptions = new ResizeOptions(i2, i2);
                } else {
                    resizeOptions = null;
                }
                ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(Uri.parse(strRelease));
                if (resizeOptions != null) {
                    imageRequestBuilderNewBuilderWithSource.setResizeOptions(resizeOptions);
                }
                ImageRequest imageRequestBuild = imageRequestBuilderNewBuilderWithSource.build();
                PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(simpleDraweeView2.getController());
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setImageRequest(imageRequestBuild);
                AbstractDraweeController abstractDraweeControllerBuild = pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build();
                Intrinsics.checkNotNullExpressionValue(abstractDraweeControllerBuild, "newDraweeControllerBuild…est(imageRequest).build()");
                simpleDraweeView2.setController(abstractDraweeControllerBuild);
            }
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c541400L5b.itemView, new View.OnClickListener() { // from class: X.0L3V
            @Override // android.view.View.OnClickListener
            public final void onClick(View v) {
                int size2;
                C0L5Z this$0 = this.a;
                int i3 = iIntValue;
                String url = strRelease;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(url, "$url");
                if (!this$0.i) {
                    if (i3 < 0) {
                        List<Integer> list3 = this$0.f;
                        if (list3 != null) {
                            size2 = ((ArrayList) list3).size();
                        } else {
                            size2 = 0;
                        }
                        if (size2 >= this$0.b) {
                            return;
                        }
                    }
                    Function2<? super View, ? super String, Unit> function2 = this$0.j;
                    if (function2 == null) {
                        return;
                    }
                    Intrinsics.checkNotNullExpressionValue(v, "v");
                    function2.invoke(v, url);
                }
            }
        });
        FrameLayout frameLayout = c541400L5b.c;
        if (frameLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, new ACListenerS13S0300000_12(this, c541400L5b, mediaModel2, 0));
        }
    }

    public C0L5Z(Context context, int i, int i2) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        this.b = i2;
        this.c = 1.0d;
        this.d = new ArrayList<>();
        context.getResources().getDimensionPixelOffset(R.dimen.__res_0x7f070766);
        this.h = (UIUtils.getScreenWidth(context) - ((i - 1) * ((int) UIUtils.dip2Px(context, 1.5f)))) / i;
    }
}
