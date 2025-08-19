package X;

import Y.ACListenerS16S0200000_2;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.teen.profile.api.model.TeenUserSelf;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cs8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1032730cs8 extends BaseAdapter<UrlModel> {
    public InterfaceC1277604sV x;

    @Override // X.AbstractC1334170kiK
    public final int LLLLIL(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        return (int) UIUtils.dip2Px(view.getContext(), 24.0f);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new C1032740cs9(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d36bd, parent, false));
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder holder, int i) {
        List<UrlModel> coverUrls;
        boolean zEquals;
        int i2;
        String uri;
        List<UrlModel> coverUrls2;
        UrlModel urlModel;
        Intrinsics.checkNotNullParameter(holder, "holder");
        TeenUserSelf curUser = C1305620jyH.LIZIZ.getCurUser();
        String uri2 = null;
        if (curUser != null) {
            coverUrls = curUser.getCoverUrls();
        } else {
            coverUrls = null;
        }
        int i3 = 0;
        if (!CollectionUtils.isEmpty(coverUrls)) {
            UrlModel urlModel2 = (UrlModel) this.mItems.get(i);
            if (urlModel2 != null) {
                uri = urlModel2.getUri();
            } else {
                uri = null;
            }
            if (curUser != null && (coverUrls2 = curUser.getCoverUrls()) != null && (urlModel = coverUrls2.get(0)) != null) {
                uri2 = urlModel.getUri();
            }
            zEquals = TextUtils.equals(uri, uri2);
        } else {
            zEquals = false;
        }
        C1032740cs9 c1032740cs9 = (C1032740cs9) holder;
        UrlModel urlModel3 = (UrlModel) this.mItems.get(i);
        InterfaceC1277604sV interfaceC1277604sV = this.x;
        FrescoHelper.LJIIJJI(urlModel3, c1032740cs9.a);
        ImageView imageView = c1032740cs9.d;
        Intrinsics.checkNotNull(imageView);
        if (zEquals) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        imageView.setVisibility(i2);
        TextView textView = c1032740cs9.c;
        Intrinsics.checkNotNull(textView);
        if (zEquals) {
            i3 = 8;
        }
        textView.setVisibility(i3);
        View view = c1032740cs9.b;
        Intrinsics.checkNotNull(view);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view, new ViewOnTouchListenerC1362880lSd());
        View view2 = c1032740cs9.b;
        Intrinsics.checkNotNull(view2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS16S0200000_2(interfaceC1277604sV, urlModel3, 1260));
    }
}
