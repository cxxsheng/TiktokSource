package X;

import Y.ACListenerS25S0200000_12;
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
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.profile.model.User;

/* renamed from: X.0cs6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1032710cs6 extends BaseAdapter<UrlModel> {
    public InterfaceC540420L1h x;

    @Override // X.AbstractC1334170kiK
    public final int LLLLIL(View view) {
        return (int) UIUtils.dip2Px(view.getContext(), 24.0f);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup viewGroup, int i) {
        return new C1032720cs7(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d2b11, viewGroup, false));
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        boolean zEquals;
        int i2;
        User curUser = AccountProxyService.userService().getCurUser();
        int i3 = 0;
        if (!CollectionUtils.isEmpty(C19297110Us.LIZIZ(curUser))) {
            zEquals = TextUtils.equals(((UrlModel) this.mItems.get(i)).getUri(), C19297110Us.LIZIZ(curUser).get(0).getUri());
        } else {
            zEquals = false;
        }
        C1032720cs7 c1032720cs7 = (C1032720cs7) viewHolder;
        UrlModel urlModel = (UrlModel) this.mItems.get(i);
        InterfaceC540420L1h interfaceC540420L1h = this.x;
        FrescoHelper.LJIIJJI(urlModel, c1032720cs7.a);
        ImageView imageView = c1032720cs7.d;
        if (zEquals) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        imageView.setVisibility(i2);
        TextView textView = c1032720cs7.c;
        if (zEquals) {
            i3 = 8;
        }
        textView.setVisibility(i3);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(c1032720cs7.b, new ViewOnTouchListenerC1362880lSd());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1032720cs7.b, new ACListenerS25S0200000_12(interfaceC540420L1h, urlModel, 25));
    }
}
