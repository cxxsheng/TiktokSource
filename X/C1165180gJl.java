package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.SearchSugEntity;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gJl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1165180gJl extends RecyclerView.ViewHolder implements InterfaceC1165160gJj {
    public static final /* synthetic */ int b = 0;
    public final ViewGroup a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1165180gJl(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.w_4_res_0x7f0a9848);
    }

    @Override // X.InterfaceC1165160gJj
    public final void LLFZ(int i, SearchSugEntity searchSugEntity, String str, String str2) {
        ViewGroup viewGroup;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.a);
        Context context = this.a.getContext();
        if (C1166950gMc.LIZIZ == null) {
            C1166950gMc.LIZJ(context);
        }
        AnnieXLynxView annieXLynxView = C1166950gMc.LIZIZ;
        if (annieXLynxView != null) {
            if (annieXLynxView.getParent() != null) {
                ViewParent parent = annieXLynxView.getParent();
                if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, annieXLynxView);
                }
            }
            this.a.addView(annieXLynxView);
        }
    }
}
