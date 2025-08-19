package X;

import Y.ACListenerS71S0100000_34;
import Y.ASListenerS23S0100000_34;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.widget.AutoRTLImageView;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.views.InterceptTouchLinearLayout;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS971S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* renamed from: X.0uZ5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public class C1712840uZ5 {
    public final View LIZ;
    public final SessionInfo LIZIZ;
    public View LIZJ;
    public DmtTextView LIZLLL;
    public RecyclerView LJ;
    public DmtTextView LJFF;
    public List<? extends Emoji> LJI;
    public AutoRTLImageView LJII;
    public InterceptTouchLinearLayout LJIIIIZZ;
    public C1730810v24 LJIIIZ;
    public C1712920uZD LJIIJ;
    public int LJIIJJI;
    public String LJIIL;

    public Function0<Unit> LIZIZ() {
        return null;
    }

    public void LIZJ() {
        EventBusWrapper.unregister(this);
    }

    @Subscribe
    public final void onDismissEvent(C1712850uZ6 event) {
        AutoRTLImageView autoRTLImageView;
        Intrinsics.checkNotNullParameter(event, "event");
        SessionInfo sessionInfo = this.LIZIZ;
        if (sessionInfo != null && sessionInfo.isSameConversation(event.LIZ) && (autoRTLImageView = this.LJII) != null) {
            autoRTLImageView.performClick();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x013d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void LIZ(X.C1712920uZD r10) {
        /*
            Method dump skipped, instructions count: 340
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1712840uZ5.LIZ(X.0uZD):void");
    }

    public C1712840uZ5(View itemView, SessionInfo sessionInfo) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.LIZ = itemView;
        this.LIZIZ = sessionInfo;
        this.LJIIJJI = -1;
        this.LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.f_f_res_0x7f0a2cea);
        this.LJIIIIZZ = (InterceptTouchLinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.root_view);
        this.LIZLLL = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.j8i);
        this.LJII = (AutoRTLImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.cjk);
        this.LJ = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.j8g);
        this.LJFF = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.y_9_res_0x7f0aa4a6);
        this.LJIIIZ = new C1730810v24();
        RecyclerView recyclerView = this.LJ;
        C1730810v24 c1730810v24 = null;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(itemView.getContext(), 0, false));
            C1730810v24 c1730810v242 = this.LJIIIZ;
            if (c1730810v242 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                c1730810v242 = null;
            }
            recyclerView.setAdapter(c1730810v242);
        }
        RecyclerView recyclerView2 = this.LJ;
        if (recyclerView2 != null) {
            recyclerView2.addOnScrollListener(new ASListenerS23S0100000_34(this, 6));
        }
        AutoRTLImageView autoRTLImageView = this.LJII;
        if (autoRTLImageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(autoRTLImageView, new ACListenerS71S0100000_34(this, 16));
        }
        C1730810v24 c1730810v243 = this.LJIIIZ;
        if (c1730810v243 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        } else {
            c1730810v24 = c1730810v243;
        }
        c1730810v24.y = new ALambdaS971S0100000_34(this, 19);
    }
}
