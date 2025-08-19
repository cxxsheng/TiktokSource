package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.group.interestgroup.view.LoadingPopWindow;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* renamed from: X.0Fd7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C398500Fd7 {
    public static void LIZ(final FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        TimonTransmit.android_view_View_post(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow()), new Runnable() { // from class: X.0Fd9
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                LoadingPopWindow loadingPopWindowRemove = LoadingPopWindow.c.getValue().remove(activity);
                if (loadingPopWindowRemove != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(loadingPopWindowRemove);
                }
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [T, com.ss.android.ugc.aweme.im.sdk.group.interestgroup.view.LoadingPopWindow] */
    /* JADX WARN: Type inference failed for: r0v4, types: [T, java.lang.Object] */
    public static void LIZIZ(final FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ?? r0 = LoadingPopWindow.c.getValue().get(activity);
        objectRef.element = r0;
        PopupWindow popupWindow = (PopupWindow) r0;
        if (popupWindow != null && popupWindow.isShowing()) {
            return;
        }
        PopupWindow popupWindow2 = (PopupWindow) objectRef.element;
        if (popupWindow2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(popupWindow2);
        }
        final View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow());
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "getDecorView(...)");
        View viewInflate = LayoutInflater.from(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getContext()).inflate(R.layout.__res_0x7f0d1aeb, (ViewGroup) null);
        Intrinsics.checkNotNull(viewInflate);
        objectRef.element = new LoadingPopWindow(activity, viewInflate);
        TimonTransmit.android_view_View_post(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, new Runnable() { // from class: X.0Fd8
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(objectRef.element, viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, 0, 0, 0);
                LoadingPopWindow.c.getValue().put(activity, objectRef.element);
            }
        });
    }
}
