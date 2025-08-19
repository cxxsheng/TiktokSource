package X;

import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.internal.IChatRoomService;
import com.ss.android.ugc.aweme.im.proto.TipsTemplate;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vYA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1750710vYA extends RecyclerView.Adapter<C1750720vYB> {
    public final ArrayList<C1750730vYC> a = new ArrayList<>();

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1b3f, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C1750720vYB(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        String strLIZIZ;
        String strLIZ;
        C1750720vYB holder = (C1750720vYB) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        C1750730vYC c1750730vYC = this.a.get(i);
        Intrinsics.checkNotNullExpressionValue(c1750730vYC, "get(...)");
        C1750730vYC c1750730vYC2 = c1750730vYC;
        C555440Ljf c555440Ljf = new C555440Ljf(holder.c);
        c555440Ljf.LIZ("cause_ItemAdapter3");
        if (TiktokSkinHelper.isNightMode()) {
            strLIZIZ = c1750730vYC2.LIZ();
        } else {
            strLIZIZ = c1750730vYC2.LIZIZ();
        }
        c555440Ljf.LIZ.LIZLLL = strLIZIZ;
        Drawable drawable = ContextCompat.getDrawable(holder.b.getContext(), R.drawable.im_ic_service_security);
        FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
        frescoLoadParams.LJJIIZ = drawable;
        ImFrescoHelper.loadFresco(frescoLoadParams);
        DuxTextView duxTextView = holder.a;
        if (duxTextView != null) {
            duxTextView.setText(c1750730vYC2.LIZLLL());
        }
        IChatRoomService iChatRoomServiceLIZIZ = C1754270vdu.LIZIZ();
        DuxTextView duxTextView2 = holder.b;
        C1750740vYD c1750740vYDLIZJ = c1750730vYC2.LIZJ();
        List<TipsTemplate> listLIZIZ = null;
        if (c1750740vYDLIZJ != null) {
            strLIZ = c1750740vYDLIZJ.LIZ();
        } else {
            strLIZ = null;
        }
        C1750740vYD c1750740vYDLIZJ2 = c1750730vYC2.LIZJ();
        if (c1750740vYDLIZJ2 != null) {
            listLIZIZ = c1750740vYDLIZJ2.LIZIZ();
        }
        iChatRoomServiceLIZIZ.LLI(duxTextView2, strLIZ, listLIZIZ);
    }
}
