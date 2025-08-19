package X;

import Y.ACListenerS20S0300000_19;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.uikit.recyclerview.RecyclerViewWithFooterAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.openplatform.entity.SwitchUserInfo;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0Vin, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C809700Vin extends RecyclerViewWithFooterAdapter {
    public int a;
    public final Function2<C801500VPl, Integer, Unit> b;
    public final boolean c;
    public List<SwitchUserInfo> d;
    public C801500VPl e;

    @Override // com.bytedance.ies.uikit.recyclerview.RecyclerViewWithFooterAdapter
    public final int getBasicItemCount() {
        return this.a;
    }

    @Override // com.bytedance.ies.uikit.recyclerview.RecyclerViewWithFooterAdapter
    public final void onBindFooterViewHolder(RecyclerView.ViewHolder viewHolder) {
        int i;
        if (!(viewHolder instanceof C809750Vis)) {
            return;
        }
        View view = viewHolder.itemView;
        if (this.c) {
            i = 0;
        } else {
            i = 8;
        }
        view.setVisibility(i);
    }

    public final void LLLLIL(List<SwitchUserInfo> users) {
        Intrinsics.checkNotNullParameter(users, "users");
        this.d = users;
        this.a = users.size();
        this.e = AccountProxyService.userService().findSignificanUserInfo(AccountProxyService.userService().getCurUserId());
        notifyDataSetChanged();
        if (users.size() >= 6 && this.mShowFooter) {
            this.mShowFooter = false;
            notifyItemRemoved(getItemCount());
        }
    }

    @Override // com.bytedance.ies.uikit.recyclerview.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateFooterViewHolder(ViewGroup viewGroup) throws Throwable {
        Context context;
        if (viewGroup != null && (context = viewGroup.getContext()) != null) {
            final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2747, viewGroup, false);
            FrescoHelper.bindDrawableResource((SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._3z5_res_0x7f0ac27a), R.drawable.__res_0x7f084ac4);
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._32p_res_0x7f0ac2e2);
            if (textView != null) {
                textView.setText("添加账号");
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#99161823"));
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new ACListenerS40S0100000_2(this, 4662));
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            return new RecyclerView.ViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate) { // from class: X.0Vis
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "itemView");
                }
            };
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C809700Vin(int i, Function2<? super C801500VPl, ? super Integer, Unit> onClickSwitchAccount) {
        boolean z;
        Intrinsics.checkNotNullParameter(onClickSwitchAccount, "onClickSwitchAccount");
        this.a = i;
        this.b = onClickSwitchAccount;
        if (i < 6) {
            z = true;
        } else {
            z = false;
        }
        this.c = z;
    }

    @Override // com.bytedance.ies.uikit.recyclerview.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup viewGroup, int i) throws Throwable {
        Context context;
        if (viewGroup != null && (context = viewGroup.getContext()) != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2747, viewGroup, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            return new C809710Vio(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        }
        return null;
    }

    @Override // com.bytedance.ies.uikit.recyclerview.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        SwitchUserInfo switchUserInfo;
        String strLJII;
        if (!(viewHolder instanceof C809710Vio)) {
            return;
        }
        C809710Vio c809710Vio = (C809710Vio) viewHolder;
        List<SwitchUserInfo> list = this.d;
        if (list != null && (switchUserInfo = list.get(i)) != null) {
            String secUserId = switchUserInfo.getSecUserId();
            C801500VPl c801500VPl = this.e;
            if (c801500VPl != null) {
                strLJII = c801500VPl.LJII();
            } else {
                strLJII = null;
            }
            if (Intrinsics.areEqual(secUserId, strLJII)) {
                c809710Vio.a.setChecked(true);
            }
            c809710Vio.a.setClickable(false);
            c809710Vio.a.setVisibility(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c809710Vio.itemView, new ACListenerS20S0300000_19(switchUserInfo, c809710Vio, this, 5));
            FrescoHelper.bindImage((RemoteImageView) c809710Vio.b, switchUserInfo.getAvatar());
            c809710Vio.c.setText(switchUserInfo.getName());
            if (switchUserInfo.getBindPhone() != null && (!StringsKt__StringsKt.isBlank(r0))) {
                TextView textView = c809710Vio.d;
                String bindPhone = switchUserInfo.getBindPhone();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("手机 ");
                sb.append(bindPhone);
                textView.setText(StringBuilderCache.release(sb));
                c809710Vio.d.setVisibility(0);
                return;
            }
            c809710Vio.d.setVisibility(8);
        }
    }
}
