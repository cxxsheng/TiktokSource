package X;

import Y.ACListenerS40S0100000_2;
import Y.ADListenerS712S0100000_28;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowInsets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import com.GlobalProxyLancet;
import com.bytedance.photodraweeview.OnPageSelectedListener;
import com.bytedance.photodraweeview.PhotoViewerDialog;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.16Hr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20792016Hr {
    public static final C20792016Hr LIZ = new C20792016Hr();

    public static void LIZ(Context context, List data, final int i, final Function0 function0, Function0 function02, final Map commonParams) {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        WindowInsetsControllerCompat windowInsetsController;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(commonParams, "commonParams");
        C20792216Ht c20792216Ht = new C20792216Ht();
        c20792216Ht.k = data;
        PhotoViewerDialog photoViewerDialog = new PhotoViewerDialog(context, c20792216Ht);
        photoViewerDialog.setDismissAnimationType(1);
        final Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = i;
        Window window = photoViewerDialog.getWindow();
        if (window != null && Build.VERSION.SDK_INT >= 30 && (windowInsetsController = ViewCompat.getWindowInsetsController(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window))) != null) {
            windowInsetsController.hide(WindowInsets.Type.navigationBars());
            windowInsetsController.hide(WindowInsets.Type.statusBars());
        }
        photoViewerDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.0jrf
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                Function0<Unit> function03 = function0;
                if (function03 != null) {
                    function03.invoke();
                }
            }
        });
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(photoViewerDialog, new ADListenerS712S0100000_28(function02, 2));
        photoViewerDialog.setOnPageSelectedListener(new OnPageSelectedListener() { // from class: X.0eBT
            @Override // com.bytedance.photodraweeview.OnPageSelectedListener
            public final void onPageSelected(int i2) {
                OnPageSelectedListener.DefaultImpls.onPageSelected(this, i2);
            }

            @Override // com.bytedance.photodraweeview.OnPageSelectedListener
            public final void onPageUnselected(int i2) {
                OnPageSelectedListener.DefaultImpls.onPageUnselected(this, i2);
            }

            @Override // com.bytedance.photodraweeview.OnPageSelectedListener
            public final void onPageSelected(int i2, boolean z) {
                OnPageSelectedListener.DefaultImpls.onPageSelected(this, i2, z);
                int i3 = intRef.element;
                if (i2 > i3) {
                    C844120WxD.LJIIJJI("left", commonParams);
                } else if (i < i3) {
                    C844120WxD.LJIIJJI("right", commonParams);
                }
                intRef.element = i2;
            }
        });
        photoViewerDialog.addIndicatorView(new C1083140eBR(context));
        C1083150eBS c1083150eBS = new C1083150eBS(context, null, 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1083150eBS, new ACListenerS40S0100000_2(photoViewerDialog, 1105));
        photoViewerDialog.addIndicatorView(c1083150eBS);
        Window window2 = photoViewerDialog.getWindow();
        if (window2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setFlags(window2, 8, 8);
        }
        photoViewerDialog.show(i);
        Window window3 = photoViewerDialog.getWindow();
        if (window3 != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window3)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, 4871);
        }
        Window window4 = photoViewerDialog.getWindow();
        if (window4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window4, 8);
        }
    }
}
