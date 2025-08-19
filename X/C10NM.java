package X;

import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.ies.uikit.viewpager.AbsPagerAdapter;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10NM, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10NM extends AbsPagerAdapter {
    public List<? extends LightenImageRequestBuilder> a;
    public View.OnClickListener b;

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getItemPosition(Object object) {
        Intrinsics.checkNotNullParameter(object, "object");
        return -2;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        List<? extends LightenImageRequestBuilder> list = this.a;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10NM(Context context, LayoutInflater inflater) {
        super(context, inflater);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(inflater, "inflater");
    }

    @Override // com.bytedance.ies.uikit.viewpager.AbsPagerAdapter
    public final View getView(int i, View view, ViewGroup viewGroup) {
        C10NN c10nn;
        View view2;
        LightenImageRequestBuilder lightenImageRequestBuilder;
        if (view == null) {
            SmartImageView smartImageView = new SmartImageView(this.mContext);
            smartImageView.setContentDescription(C19308710Ze.LIZ.getString(R.string.__res_0x7f116d2f));
            c10nn = new C10NN(smartImageView);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(smartImageView, new ACListenerS40S0100000_2(this, 3463));
            smartImageView.setTag(c10nn);
            view2 = smartImageView;
        } else {
            Object tag = view.getTag();
            Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type com.ss.android.ugc.aweme.profile.adapter.ProfileEditCoverBannerAdapter.CoverBannerViewHolder");
            c10nn = (C10NN) tag;
            view2 = view;
        }
        List<? extends LightenImageRequestBuilder> list = this.a;
        if (list != null && (lightenImageRequestBuilder = list.get(i)) != null) {
            lightenImageRequestBuilder.callerId(c10nn.LIZIZ);
            lightenImageRequestBuilder.into(c10nn.LIZ);
            lightenImageRequestBuilder.LIZLLL(C10K4.LIZ(700));
            lightenImageRequestBuilder.display(new DummyImageDisplayListener() { // from class: X.0csX
                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onComplete(Uri uri, View view3, ImageInfo imageInfo, Animatable animatable) {
                }

                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onFailed(Uri uri, View view3, Throwable th) {
                }
            });
            return view2;
        }
        c10nn.getClass();
        return view2;
    }
}
