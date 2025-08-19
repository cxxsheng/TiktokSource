package X;

import Y.ACListenerS41S0100000_3;
import Y.AObjectS154S0100000_16;
import android.content.Context;
import android.view.View;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.gamora.editor.toolbar.EditToolbarViewModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0R3d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C693780R3d {
    public final View LIZ;
    public final InterfaceC1641506Oc LIZIZ;

    public C693780R3d(View rootParentView, InterfaceC1641506Oc editListener) {
        Intrinsics.checkNotNullParameter(rootParentView, "rootParentView");
        Intrinsics.checkNotNullParameter(editListener, "editListener");
        this.LIZ = rootParentView;
        this.LIZIZ = editListener;
        Context context = rootParentView.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        LiveData liveData = (LiveData) ((EditToolbarViewModel) C1AO0.LIZ((FragmentActivity) context).LIZ(EditToolbarViewModel.class)).r.getValue();
        Context context2 = rootParentView.getContext();
        Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        liveData.observe((ComponentActivity) context2, new AObjectS154S0100000_16(this, 38));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootParentView, R.id._1_f_res_0x7f0ab7f3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS41S0100000_3(this, 436));
    }
}
