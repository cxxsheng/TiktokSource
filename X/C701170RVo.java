package X;

import Y.ACListenerS40S0100000_2;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.ViewStubCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RVo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C701170RVo {
    public final InterfaceC701260RVx LIZ;
    public final View LIZIZ;
    public final View LIZJ;
    public final C1FCB LIZLLL;

    public C701170RVo(ViewStubCompat faceViewStub, C701240RVv listener) throws Throwable {
        Intrinsics.checkNotNullParameter(faceViewStub, "faceViewStub");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ = listener;
        View viewLIZ = faceViewStub.LIZ();
        Intrinsics.checkNotNullExpressionValue(viewLIZ, "inflate(...)");
        this.LIZIZ = viewLIZ;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id.ogi);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id.nhy);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.LIZJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        C1FCB c1fcb = new C1FCB(listener);
        this.LIZLLL = c1fcb;
        recyclerView.setAdapter(c1fcb);
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 0, false));
        RecyclerView.ItemAnimator itemAnimator = recyclerView.getItemAnimator();
        Intrinsics.checkNotNull(itemAnimator, "null cannot be cast to non-null type androidx.recyclerview.widget.SimpleItemAnimator");
        ((SimpleItemAnimator) itemAnimator).setSupportsChangeAnimations(false);
        viewLIZ.setVisibility(8);
        ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZ, R.id.xo0)).setColorFilter(-1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS40S0100000_2(this, 4334));
    }
}
