package X;

import Y.ACListenerS29S0200000_16;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.ViewStubCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import java.util.HashSet;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QhR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C681460QhR {
    public final InterfaceC681450QhQ LIZ;
    public final InterfaceC700130RRo LIZIZ;
    public final RecyclerView LIZJ;
    public final TextView LIZLLL;
    public final View LJ;
    public final View LJFF;
    public final C0RTL LJI;
    public final HashSet<String> LJII;

    public C681460QhR(View rootView, AppCompatActivity activity, C1827240xXb configure, InterfaceC700130RRo stickerDataManager, InterfaceC681450QhQ mobHelper, C0RTP c0rtp, InterfaceC681430QhO interfaceC681430QhO, String panel, Function0 gsonSupplier) throws Throwable {
        View viewLIZ;
        ViewStubCompat viewStubCompat;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(mobHelper, "mobHelper");
        Intrinsics.checkNotNullParameter(stickerDataManager, "stickerDataManager");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(configure, "configure");
        Intrinsics.checkNotNullParameter(gsonSupplier, "gsonSupplier");
        this.LIZ = mobHelper;
        this.LIZIZ = stickerDataManager;
        this.LJII = new HashSet<>();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.zaf);
        if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof ViewStubCompat) && (viewStubCompat = (ViewStubCompat) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById) != null) {
            viewLIZ = viewStubCompat.LIZ();
        } else {
            viewLIZ = null;
        }
        this.LJFF = viewLIZ;
        if (viewLIZ != null) {
            this.LIZJ = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id.s_m_res_0x7f0a7ee7);
            this.LIZLLL = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id.dbb);
            this.LJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id.dbc);
        }
        C0RTL c0rtl = new C0RTL(activity, mobHelper, panel, stickerDataManager, interfaceC681430QhO, c0rtp, configure, gsonSupplier);
        this.LJI = c0rtl;
        RecyclerView recyclerView = this.LIZJ;
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(recyclerView != null ? recyclerView.getContext() : null, 0, false);
        RecyclerView recyclerView2 = this.LIZJ;
        if (recyclerView2 != null) {
            recyclerView2.setLayoutManager(linearLayoutManager);
        }
        RecyclerView recyclerView3 = this.LIZJ;
        if (recyclerView3 != null) {
            recyclerView3.setAdapter(c0rtl);
        }
        TextView textView = this.LIZLLL;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS29S0200000_16(interfaceC681430QhO, this, 72));
        }
    }
}
