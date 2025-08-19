package X;

import Y.ACListenerS9S0301000_26;
import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.SearchSugEntity;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gJA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public class C1164810gJA extends C1165090gJc {
    public static final /* synthetic */ int u = 0;

    /* renamed from: t, reason: collision with root package name */
    public final RecyclerView.Adapter<RecyclerView.ViewHolder> f2966t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1164810gJA(View view, RecyclerView.Adapter adapter, InterfaceC1164900gJJ interfaceC1164900gJJ, C1163790gHW c1163790gHW) {
        super(view, interfaceC1164900gJJ, c1163790gHW);
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        this.f2966t = adapter;
    }

    @Override // X.C1165090gJc, X.InterfaceC1165160gJj
    public final void LLFZ(int i, SearchSugEntity searchSugEntity, String str, String str2) {
        super.LLFZ(i, searchSugEntity, str, str2);
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.kbl);
        if (q2()) {
            imageView.setImageResource(R.drawable.__res_0x7f083060);
        } else {
            imageView.setImageResource(R.drawable.__res_0x7f08305f);
        }
        ImageView imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.nm3);
        if (q2()) {
            imageView2.setImageResource(R.drawable.__res_0x7f08305e);
        } else {
            imageView2.setImageResource(R.drawable.__res_0x7f08305d);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView2, new ACListenerS9S0301000_26(this, searchSugEntity, imageView2, i, 0));
    }
}
