package X;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.beauty.ComposerBeautyBuriedInfo;
import com.ss.android.ugc.aweme.dependence.beauty.data.ComposerBeautyBuriedInfoCopy;
import com.ss.android.ugc.aweme.shootmode.CameraShootMode;
import kotlin.UninitializedPropertyAccessException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RJ2, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RJ2 {
    public static final ComposerBeautyBuriedInfo LIZJ(ComposerBeautyBuriedInfoCopy copy) {
        Intrinsics.checkNotNullParameter(copy, "copy");
        Object objLIZ = C2325508x8.LIZ(C2325508x8.LIZJ(copy), ComposerBeautyBuriedInfo.class);
        Intrinsics.checkNotNullExpressionValue(objLIZ, "fromJson(...)");
        return (ComposerBeautyBuriedInfo) objLIZ;
    }

    public static final C705760RfX LIZLLL(C705770RfY copy) {
        Intrinsics.checkNotNullParameter(copy, "copy");
        Object objLIZ = C2325508x8.LIZ(C2325508x8.LIZJ(copy), C705760RfX.class);
        Intrinsics.checkNotNullExpressionValue(objLIZ, "fromJson(...)");
        return (C705760RfX) objLIZ;
    }

    public static final void LIZ(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.width = (int) UIUtils.dip2Px(view.getContext(), 50.0f);
        layoutParams.height = (int) UIUtils.dip2Px(view.getContext(), 50.0f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
    }

    public static final boolean LIZIZ(Activity activity, ObjectContainer objectContainer) {
        CameraShootMode cameraShootModeD2;
        String strP1;
        Intrinsics.checkNotNullParameter(objectContainer, "<this>");
        if (activity == null) {
            return false;
        }
        try {
            String uiTag = null;
            InterfaceC689590QuY interfaceC689590QuY = (InterfaceC689590QuY) objectContainer.LJIILIIL(null, InterfaceC689590QuY.class);
            if (interfaceC689590QuY != null && (strP1 = interfaceC689590QuY.P1()) != null) {
                uiTag = strP1;
            } else {
                InterfaceC687510QrC interfaceC687510QrC = (InterfaceC687510QrC) objectContainer.LJIILIIL(null, InterfaceC687510QrC.class);
                if (interfaceC687510QrC != null && (cameraShootModeD2 = interfaceC687510QrC.d2()) != null) {
                    uiTag = cameraShootModeD2.getUiTag();
                }
            }
            if (!TextUtils.equals(uiTag, activity.getString(R.string.__res_0x7f117428)) && !TextUtils.equals(uiTag, activity.getString(R.string.__res_0x7f11742a)) && !TextUtils.equals(uiTag, activity.getString(R.string.__res_0x7f117429))) {
                if (!TextUtils.equals(uiTag, activity.getString(R.string.__res_0x7f11742b))) {
                    return false;
                }
            }
            return true;
        } catch (UninitializedPropertyAccessException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.rec1.doc1.ut.rec111", "cansuphinonlinsho4mod1", "kotlin/UninitializedPropertyAccessException", ProfileManager.VERSION);
            return false;
        }
    }
}
