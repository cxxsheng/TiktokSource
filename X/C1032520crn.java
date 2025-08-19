package X;

import Y.ACListenerS61S0100000_24;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.privatemessagemanagement.model.PrivateMessageManagementFunction;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0crn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1032520crn extends RecyclerView.Adapter<C1032510crm> {
    public List<PrivateMessageManagementFunction> a;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        List<PrivateMessageManagementFunction> list = this.a;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = View.inflate(parent.getContext(), R.layout.__res_0x7f0d1a00, null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        C1032510crm c1032510crm = new C1032510crm(viewInflate);
        View itemView = c1032510crm.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS61S0100000_24(c1032510crm, 95));
        return c1032510crm;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        PrivateMessageManagementFunction privateMessageManagementFunction;
        String iconUrlLight;
        C1032510crm holder = (C1032510crm) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        List<PrivateMessageManagementFunction> list = this.a;
        if (list != null && (privateMessageManagementFunction = list.get(i)) != null) {
            holder.getClass();
            holder.a = privateMessageManagementFunction;
            ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.iv_icon);
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(holder.itemView, R.id.tv_name);
            C555440Ljf c555440Ljf = new C555440Ljf(imageView);
            c555440Ljf.LIZ("cause_FunctionViewHolder");
            c555440Ljf.LIZ.setConfig(Bitmap.Config.ARGB_8888);
            if (C1865790yXm.LJIILJJIL()) {
                iconUrlLight = privateMessageManagementFunction.getIconUrlDark();
            } else {
                iconUrlLight = privateMessageManagementFunction.getIconUrlLight();
            }
            FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
            frescoLoadParams.LIZLLL = iconUrlLight;
            ImFrescoHelper.loadFresco(frescoLoadParams);
            textView.setText(privateMessageManagementFunction.getName());
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("funcList=");
        sb.append(this.a);
        sb.append(", position=");
        sb.append(i);
        C559630LqQ.LJI(new NullPointerException(StringBuilderCache.release(sb)), false, false, 14);
    }
}
