package X;

import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.liveinteract.plantform.model.MicPosTagInfo;
import com.bytedance.android.live.liveinteract.plantform.model.WaitingListUser;
import com.ss.android.ugc.aweme.R;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Bav, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C295220Bav implements InterfaceC295390BbC<AbstractC295240Bax, WaitingListUser> {
    public static final C295220Bav LIZ = new C295220Bav();
    public static final C295230Baw LIZIZ = C295230Baw.LIZ;
    public static WeakReference<WaitingListUser> LIZJ;

    @Override // X.InterfaceC295390BbC
    public final AbstractC295400BbD LIZIZ() {
        return LIZIZ;
    }

    @Override // X.InterfaceC295390BbC
    public final void LIZJ(View view) {
        MicPosTagInfo micPosTag;
        Intrinsics.checkNotNullParameter(view, "view");
        WeakReference<WaitingListUser> weakReference = LIZJ;
        if (weakReference == null) {
            Intrinsics.throwUninitializedPropertyAccessException("data");
            weakReference = null;
        }
        WaitingListUser waitingListUser = weakReference.get();
        if (waitingListUser == null || (micPosTag = waitingListUser.getMicPosTag()) == null) {
            return;
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xxj);
        if (textView != null) {
            textView.setText(micPosTag.getPositionTagName());
        }
        C297250BeC.LIZ(textView);
        if (textView != null) {
            if (textView.getVisibility() != 0) {
                textView.setVisibility(0);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS40S0100000_2(443));
        }
    }

    @Override // X.InterfaceC295390BbC
    public final View LIZ(Context context, ViewGroup parent) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d37fd, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
