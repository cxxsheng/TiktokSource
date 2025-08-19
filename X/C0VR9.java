package X;

import android.text.SpannableString;
import android.text.style.StyleSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.business.multiaccounts.ebusiness.EBusinessMultiAccountAddUserViewHolder;
import com.ss.android.ugc.aweme.account.business.multiaccounts.ebusiness.EBusinessMultiAccountsManagerActivity;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0VR9, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VR9 extends RecyclerView.Adapter<C0VRC> {
    public final AmeSSActivity a;
    public final C0VRF b;
    public String c;
    public String d;
    public final Lazy e;
    public C801500VPl f;

    public final List<C0VRI> getData() {
        return (List) this.e.getValue();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return getData().size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        return getData().get(i).LIZ;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C0VRC holder = (C0VRC) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.h2((C0VRI) CollectionsKt___CollectionsKt.getOrNull(getData(), i));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (i != 1) {
            if (i != 2) {
                final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d03b4, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                final AmeSSActivity ameSSActivity = this.a;
                final String str = this.c;
                final String str2 = this.d;
                return new C0VRC(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, ameSSActivity, str, str2) { // from class: X.0VRA
                    public final String a;
                    public final DmtTextView b;

                    @Override // X.C0VRC
                    public final void h2(C0VRI c0vri) {
                        if (!(c0vri instanceof C0VRE)) {
                            return;
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        C0VRE c0vre = (C0VRE) c0vri;
                        sb.append(c0vre.LIZIZ);
                        sb.append("使用的抖音账号为");
                        sb.append(c0vre.LIZJ);
                        sb.append("，可添加账号完成切换");
                        SpannableString spannableString = new SpannableString(StringBuilderCache.release(sb));
                        int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) spannableString, this.a, 0, false, 6, (Object) null);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new StyleSpan(1), iIndexOf$default, this.a.length() + iIndexOf$default, 18);
                        this.b.setText(spannableString);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, ameSSActivity);
                        Intrinsics.checkNotNullParameter(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "itemView");
                        Intrinsics.checkNotNullParameter(ameSSActivity, "activity");
                        Intrinsics.checkNotNullParameter(str, "appName");
                        Intrinsics.checkNotNullParameter(str2, "nickName");
                        this.a = str2;
                        this.b = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._0bz_res_0x7f0aabb1);
                    }
                };
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d03b6, parent, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "inflate(...)");
            return new EBusinessMultiAccountAddUserViewHolder(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, this.a, this.b);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d03b5, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, "inflate(...)");
        return new C0VRB(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate3, this.a, this.b, this, this.c);
    }

    public C0VR9(EBusinessMultiAccountsManagerActivity activity, EBusinessMultiAccountsManagerActivity clickListener, String appName) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        Intrinsics.checkNotNullParameter(appName, "appName");
        this.a = activity;
        this.b = clickListener;
        this.c = appName;
        this.d = "";
        this.e = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(223));
        User curUser = AccountProxyService.get().userService().getCurUser();
        Intrinsics.checkNotNullExpressionValue(curUser, "getCurUser(...)");
        this.f = C0VQS.LIZIZ(curUser);
    }
}
