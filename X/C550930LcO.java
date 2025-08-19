package X;

import Y.ACListenerS4S0201000_6;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.widget.DuxCheckBox;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.ISmartImageView;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* renamed from: X.0LcO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C550930LcO extends RecyclerView.Adapter<C0BJ1> {
    public final Activity a;
    public final ArrayList<C550950LcQ> b;
    public final PublishSubject<Integer> c;
    public final PublishSubject d;
    public final CircleOptions e;
    public final MutableStateFlow<Integer> f;
    public final MutableStateFlow g;
    public final Set<Integer> h;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.b.size();
    }

    public final void LLLLIL(int i) {
        if (this.h.contains(Integer.valueOf(i))) {
            this.h.remove(Integer.valueOf(i));
        } else {
            this.h.add(Integer.valueOf(i));
            this.f.setValue(Integer.valueOf(i));
        }
        this.c.onNext(Integer.valueOf(this.h.size()));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(this.a.getLayoutInflater(), R.layout.__res_0x7f0d0b8f, parent, false);
        ((DuxCheckBox) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.rm__res_0x7f0a74ac)).setButtonDrawable(this.a.getResources().getDrawable(R.drawable.__res_0x7f080705));
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new RecyclerView.ViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate) { // from class: X.0BJ1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "itemView");
            }
        };
    }

    public C550930LcO(Activity activity, List<C550950LcQ> imageUrls) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(imageUrls, "imageUrls");
        this.a = activity;
        this.b = new ArrayList<>(imageUrls);
        PublishSubject<Integer> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.c = publishSubjectCreate;
        this.d = publishSubjectCreate;
        CircleOptions.Builder builder = new CircleOptions.Builder();
        builder.cornersRadius(UIUtils.dip2Px(activity, 4.0f));
        this.e = builder.build();
        MutableStateFlow<Integer> MutableStateFlow = StateFlowKt.MutableStateFlow(0);
        this.f = MutableStateFlow;
        this.g = MutableStateFlow;
        this.h = new LinkedHashSet();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        String string;
        C0BJ1 holder = (C0BJ1) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        ((DuxCheckBox) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.rm__res_0x7f0a74ac)).setChecked(this.h.contains(Integer.valueOf(i)));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.rm__res_0x7f0a74ac), new ACListenerS4S0201000_6(i, this, holder, 10));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.itemView, new ACListenerS4S0201000_6(i, this, holder, 11));
        View view = holder.itemView;
        Context context = view.getContext();
        if (context != null) {
            string = context.getString(R.string.__res_0x7f11670d, Integer.valueOf(i + 1));
        } else {
            string = null;
        }
        view.setContentDescription(string);
        String str = this.b.get(i).LIZ;
        if (!Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.rm9).getTag(), str)) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.rm9).setTag(str);
            LightenImageRequestBuilder lightenImageRequestBuilderLIZJ = Lighten.LIZJ(FileAdapterUtils.LJII(str));
            lightenImageRequestBuilderLIZJ.callerId("MultiImage");
            lightenImageRequestBuilderLIZJ.into((ISmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.rm9));
            lightenImageRequestBuilderLIZJ.circle(this.e);
            lightenImageRequestBuilderLIZJ.display(new DummyImageDisplayListener() { // from class: X.0L5u
                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onComplete(Uri uri, View view2, ImageInfo imageInfo, Animatable animatable) {
                    Intrinsics.checkNotNullParameter(uri, "uri");
                }

                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onFailed(Uri uri, View view2, Throwable th) {
                    String message;
                    Intrinsics.checkNotNullParameter(uri, "uri");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("load ");
                    sb.append(uri);
                    sb.append(", failed: ");
                    if (th != null) {
                        message = th.getMessage();
                    } else {
                        message = null;
                    }
                    sb.append(message);
                    StringBuilderCache.release(sb);
                    if (th != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    }
                }
            });
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews((ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.rm_));
        int i2 = C550940LcP.LIZ[this.b.get(i).LIZIZ.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 3) {
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(C719500S4b.LIZ(20), C719500S4b.LIZ(20));
                    layoutParams.rightMargin = C719500S4b.LIZ(3);
                    layoutParams.topMargin = C719500S4b.LIZ(3);
                    layoutParams.bottomMargin = C719500S4b.LIZ(3);
                    ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.rm_);
                    ImageView imageView = new ImageView(this.a);
                    imageView.setImageResource(R.drawable.__res_0x7f0833a5);
                    viewGroup.addView(imageView, layoutParams);
                    return;
                }
                throw new NoWhenBranchMatchedException();
            }
            return;
        }
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, C719500S4b.LIZ(16));
        layoutParams2.rightMargin = C719500S4b.LIZ(8);
        layoutParams2.topMargin = C719500S4b.LIZ(6);
        layoutParams2.bottomMargin = C719500S4b.LIZ(6);
        ViewGroup viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.rm_);
        DuxTextView duxTextView = new DuxTextView(this.a, null, 0);
        duxTextView.setText(C568550MBm.LIZJ(this.b.get(i).LIZJ));
        duxTextView.setTextColor(-1);
        viewGroup2.addView(duxTextView, layoutParams2);
    }
}
