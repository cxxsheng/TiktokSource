package X;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.privacy.AdvanceSettingType;
import com.ss.android.ugc.aweme.privacy.PrivacyPermissionAlertDialog;
import com.ss.android.ugc.aweme.privacy.experminent.PrivacyDecoupleGuideTextSetting;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TFV, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TFV {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v21, types: [android.graphics.drawable.Drawable] */
    /* JADX WARN: Type inference failed for: r0v31, types: [android.graphics.drawable.Drawable] */
    /* JADX WARN: Type inference failed for: r0v42, types: [android.graphics.drawable.Drawable] */
    /* JADX WARN: Type inference failed for: r0v5, types: [android.graphics.drawable.Drawable] */
    @JvmStatic
    public static C0TFS LIZ(Context context, AdvanceSettingType type) {
        String privacyDecouplingForPrivateAccountPopupTitle;
        String string;
        int i;
        String string2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(type, "type");
        ColorDrawable colorDrawable = new ColorDrawable();
        int i2 = C0TFU.LIZ[type.ordinal()];
        String str = "";
        if (i2 != 1 && i2 != 2) {
            if (i2 != 3) {
                if (i2 != 4) {
                    if (i2 == 5) {
                        ?? drawable = AppCompatResources.getDrawable(context, R.drawable.__res_0x7f081e15);
                        if (drawable != 0) {
                            colorDrawable = drawable;
                        }
                        privacyDecouplingForPrivateAccountPopupTitle = PrivacyDecoupleGuideTextSetting.LIZ().getDuetDecouplingPopupTitle();
                        if (privacyDecouplingForPrivateAccountPopupTitle == null && (privacyDecouplingForPrivateAccountPopupTitle = PrivacyDecoupleGuideTextSetting.LIZ.getDuetDecouplingPopupTitle()) == null) {
                            privacyDecouplingForPrivateAccountPopupTitle = "";
                        }
                        String duetDecouplingPopupContent = PrivacyDecoupleGuideTextSetting.LIZ().getDuetDecouplingPopupContent();
                        if (duetDecouplingPopupContent != null || (duetDecouplingPopupContent = PrivacyDecoupleGuideTextSetting.LIZ.getDuetDecouplingPopupContent()) != null) {
                            str = duetDecouplingPopupContent;
                        }
                        string = context.getString(R.string.__res_0x7f116c38);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        string2 = context.getString(R.string.__res_0x7f116c37);
                        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    ?? drawable2 = AppCompatResources.getDrawable(context, R.drawable.__res_0x7f081e14);
                    if (drawable2 != 0) {
                        colorDrawable = drawable2;
                    }
                    privacyDecouplingForPrivateAccountPopupTitle = PrivacyDecoupleGuideTextSetting.LIZ().getDownloadDecouplingPopupTitle();
                    if (privacyDecouplingForPrivateAccountPopupTitle == null && (privacyDecouplingForPrivateAccountPopupTitle = PrivacyDecoupleGuideTextSetting.LIZ.getDownloadDecouplingPopupTitle()) == null) {
                        privacyDecouplingForPrivateAccountPopupTitle = "";
                    }
                    String downloadDecouplingPopupContent = PrivacyDecoupleGuideTextSetting.LIZ().getDownloadDecouplingPopupContent();
                    if (downloadDecouplingPopupContent != null || (downloadDecouplingPopupContent = PrivacyDecoupleGuideTextSetting.LIZ.getDownloadDecouplingPopupContent()) != null) {
                        str = downloadDecouplingPopupContent;
                    }
                    string = context.getString(R.string.__res_0x7f116c38);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    string2 = context.getString(R.string.__res_0x7f116c37);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                }
            } else {
                ?? drawable3 = AppCompatResources.getDrawable(context, R.drawable.__res_0x7f081e13);
                if (drawable3 != 0) {
                    colorDrawable = drawable3;
                }
                privacyDecouplingForPrivateAccountPopupTitle = PrivacyDecoupleGuideTextSetting.LIZ().getStoryShareDecouplingPopupTitle();
                if (privacyDecouplingForPrivateAccountPopupTitle == null && (privacyDecouplingForPrivateAccountPopupTitle = PrivacyDecoupleGuideTextSetting.LIZ.getStoryShareDecouplingPopupTitle()) == null) {
                    privacyDecouplingForPrivateAccountPopupTitle = "";
                }
                String storyShareDecouplingPopupContent = PrivacyDecoupleGuideTextSetting.LIZ().getStoryShareDecouplingPopupContent();
                if (storyShareDecouplingPopupContent != null || (storyShareDecouplingPopupContent = PrivacyDecoupleGuideTextSetting.LIZ.getStoryShareDecouplingPopupContent()) != null) {
                    str = storyShareDecouplingPopupContent;
                }
                string = context.getString(R.string.__res_0x7f116c38);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                string2 = context.getString(R.string.__res_0x7f116c37);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            }
        } else {
            ?? drawable4 = AppCompatResources.getDrawable(context, R.drawable.__res_0x7f081e12);
            if (drawable4 != 0) {
                colorDrawable = drawable4;
            }
            privacyDecouplingForPrivateAccountPopupTitle = PrivacyDecoupleGuideTextSetting.LIZ().getPrivacyDecouplingForPrivateAccountPopupTitle();
            if (privacyDecouplingForPrivateAccountPopupTitle == null && (privacyDecouplingForPrivateAccountPopupTitle = PrivacyDecoupleGuideTextSetting.LIZ.getPrivacyDecouplingForPrivateAccountPopupTitle()) == null) {
                privacyDecouplingForPrivateAccountPopupTitle = "";
            }
            String privacyDecouplingForPrivateAccountPopupContent = PrivacyDecoupleGuideTextSetting.LIZ().getPrivacyDecouplingForPrivateAccountPopupContent();
            if (privacyDecouplingForPrivateAccountPopupContent != null || (privacyDecouplingForPrivateAccountPopupContent = PrivacyDecoupleGuideTextSetting.LIZ.getPrivacyDecouplingForPrivateAccountPopupContent()) != null) {
                str = privacyDecouplingForPrivateAccountPopupContent;
            }
            string = context.getString(R.string.__res_0x7f116c42);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            if (type == AdvanceSettingType.SECRET_PUBLISH_GUIDE) {
                i = R.string.__res_0x7f116c3a;
            } else {
                i = R.string.__res_0x7f116c39;
            }
            string2 = context.getString(i);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        }
        return new C0TFS(colorDrawable, privacyDecouplingForPrivateAccountPopupTitle, str, string, string2);
    }

    @JvmStatic
    public static void LIZIZ(FragmentManager fragmentManager, C0TFS c0tfs, Function1 function1) {
        Fragment fragmentFindFragmentByTag;
        if (fragmentManager != null && (fragmentFindFragmentByTag = fragmentManager.findFragmentByTag("PrivacyPermissionAlertDialog")) != null) {
            fragmentManager.getFragments().remove(fragmentFindFragmentByTag);
        }
        PrivacyPermissionAlertDialog privacyPermissionAlertDialog = new PrivacyPermissionAlertDialog();
        privacyPermissionAlertDialog.param = c0tfs;
        privacyPermissionAlertDialog.dismissAction = function1;
        if (fragmentManager != null) {
            privacyPermissionAlertDialog.show(fragmentManager, "PrivacyPermissionAlertDialog");
        }
    }
}
