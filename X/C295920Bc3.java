package X;

import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.liveinteract.linkpanel.util.LinkPanelUtilKt;
import com.bytedance.android.live.liveinteract.plantform.model.IMicPosTagInfo;
import com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUser;
import com.ss.android.ugc.aweme.R;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Bc3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C295920Bc3 implements InterfaceC295990BcA<AbstractC296070BcI, IWaitingListUser> {
    public static final C295920Bc3 LIZ = new C295920Bc3();
    public static WeakReference<IWaitingListUser> LIZIZ;

    @Override // X.InterfaceC295990BcA
    public final /* synthetic */ String LIZLLL() {
        return "";
    }

    @Override // X.InterfaceC295990BcA
    public final AbstractC296050BcG LIZIZ() {
        C295890Bc0.LIZ.getClass();
        return C295890Bc0.LIZIZ;
    }

    @Override // X.InterfaceC295990BcA
    public final View LIZ(Context context, ViewGroup parent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        return C295890Bc0.LIZ.LIZ(context, parent);
    }

    @Override // X.InterfaceC295990BcA
    public final void LIZJ(View view, Function1<? super View, Unit> function1) {
        IMicPosTagInfo micPosTagFlex;
        Intrinsics.checkNotNullParameter(view, "view");
        WeakReference<IWaitingListUser> weakReference = LIZIZ;
        if (weakReference == null) {
            Intrinsics.throwUninitializedPropertyAccessException("data");
            weakReference = null;
        }
        IWaitingListUser iWaitingListUser = weakReference.get();
        if (iWaitingListUser == null || (micPosTagFlex = iWaitingListUser.getMicPosTagFlex()) == null) {
            return;
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xxj);
        if (textView != null) {
            if (textView.getVisibility() != 0) {
                textView.setVisibility(0);
                C295180Bar.LJIILJJIL("waiting_list", micPosTagFlex);
                if (textView != null) {
                }
            }
            textView.setText(micPosTagFlex.getPositionTagName());
        } else {
            C295180Bar.LJIILJJIL("waiting_list", micPosTagFlex);
            if (textView != null) {
                textView.setText(micPosTagFlex.getPositionTagName());
            }
        }
        LinkPanelUtilKt.LIZ(textView, micPosTagFlex);
        if (!TextUtils.isEmpty(micPosTagFlex.getTextColor())) {
            if (textView != null) {
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(micPosTagFlex.getTextColor()));
            } else {
                return;
            }
        } else if (textView == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS40S0100000_2(function1, (Function1<? super View, Unit>) 399));
    }
}
