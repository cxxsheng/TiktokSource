package X;

import android.view.View;
import android.widget.ImageView;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.radio.DuxRadio;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ahz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2190841Ahz extends RecyclerView.ViewHolder implements InterfaceC2191031AiI {
    public final InterfaceC2190961AiB a;
    public final InterfaceC2190991AiE b;
    public final InterfaceC2190951AiA c;
    public ImageView d;
    public DuxRadio e;

    @Override // X.InterfaceC2191031AiI
    public final void LJJIZ() {
        C559490LqC.LIZIZ(30L);
        View view = this.itemView;
        view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view.getContext(), R.color.__res_0x7f0612c7));
        if (TiktokSkinHelper.isNightMode()) {
            ViewCompat.setTranslationZ(this.itemView, 15.0f);
        } else {
            ViewCompat.setTranslationZ(this.itemView, 40.0f);
        }
    }

    @Override // X.InterfaceC2191031AiI
    public final void n0(RecyclerView recyclerView, RecyclerView.ViewHolder viewHolder) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        this.itemView.setBackground(null);
        ViewCompat.setTranslationZ(this.itemView, 0.0f);
        try {
            RecyclerView.Adapter adapter = recyclerView.getAdapter();
            if (adapter != null) {
                adapter.notifyItemChanged(viewHolder.getAdapterPosition());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.pla6.bat12.mus90", "oitcle", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere("After dragging updating failed");
        }
        InterfaceC2190991AiE interfaceC2190991AiE = this.b;
        if (interfaceC2190991AiE != null) {
            interfaceC2190991AiE.YQ();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2190841Ahz(View itemView, InterfaceC2190961AiB interfaceC2190961AiB, InterfaceC2190991AiE interfaceC2190991AiE, InterfaceC2190951AiA interfaceC2190951AiA) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = interfaceC2190961AiB;
        this.b = interfaceC2190991AiE;
        this.c = interfaceC2190951AiA;
    }
}
