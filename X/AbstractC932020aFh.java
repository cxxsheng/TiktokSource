package X;

import Y.ACListenerS40S0100000_2;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.xtab.newtab.view.LiveMultiTabScene;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aFh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public abstract class AbstractC932020aFh extends RecyclerView.ViewHolder {
    public C0APH a;
    public InterfaceC931920aFX b;
    public LiveMultiTabScene c;

    public void LLJLL() {
    }

    public void bind() {
    }

    public abstract void h2(C0APH c0aph);

    public void i2() {
    }

    public void onCellShow() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC932020aFh(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS40S0100000_2(this, 4411));
    }
}
