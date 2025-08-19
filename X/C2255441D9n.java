package X;

import com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionDialogExitWay;
import com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionPanelResult;
import com.ss.android.ugc.aweme.privatestatussetting.privacysettingdialog.PrivacySettingDialogHolderFragment;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.settings.IAVSettingsService;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.1D9n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2255441D9n implements Function1<PermissionPanelResult, Unit> {
    public static final C2255441D9n a = new C2255441D9n();
    public static WeakReference<PrivacySettingDialogHolderFragment> b;

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(PermissionPanelResult permissionPanelResult) throws JSONException {
        PrivacySettingDialogHolderFragment privacySettingDialogHolderFragment;
        PrivacySettingDialogHolderFragment privacySettingDialogHolderFragment2;
        PrivacySettingDialogHolderFragment privacySettingDialogHolderFragment3;
        PrivacySettingDialogHolderFragment privacySettingDialogHolderFragment4;
        PrivacySettingDialogHolderFragment privacySettingDialogHolderFragment5;
        WeakReference<PrivacySettingDialogHolderFragment> weakReference;
        PrivacySettingDialogHolderFragment privacySettingDialogHolderFragment6;
        PrivacySettingDialogHolderFragment privacySettingDialogHolderFragment7;
        PrivacySettingDialogHolderFragment privacySettingDialogHolderFragment8;
        PrivacySettingDialogHolderFragment privacySettingDialogHolderFragment9;
        boolean z;
        PermissionPanelResult result = permissionPanelResult;
        Intrinsics.checkNotNullParameter(result, "result");
        WeakReference<PrivacySettingDialogHolderFragment> weakReference2 = b;
        boolean z2 = false;
        if (weakReference2 != null && (privacySettingDialogHolderFragment9 = weakReference2.get()) != null) {
            int i = result.LIZ;
            IAVSettingsService iAVSettingsServiceAvsettingsConfig = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).configService().avsettingsConfig();
            if (i != 2 ? i != 1 || !iAVSettingsServiceAvsettingsConfig.shouldShowPrivateDialog() : !iAVSettingsServiceAvsettingsConfig.shouldShowFriendDialog()) {
                z = false;
            } else {
                z = true;
            }
            privacySettingDialogHolderFragment9.g = z;
        }
        WeakReference<PrivacySettingDialogHolderFragment> weakReference3 = b;
        if (weakReference3 != null && (privacySettingDialogHolderFragment8 = weakReference3.get()) != null) {
            privacySettingDialogHolderFragment8.onSelectPrivacySettingEvent(result.LIZ, result.LJFF.getValue());
        }
        WeakReference<PrivacySettingDialogHolderFragment> weakReference4 = b;
        if (weakReference4 != null && (privacySettingDialogHolderFragment7 = weakReference4.get()) != null) {
            privacySettingDialogHolderFragment7.c = result.LIZ;
        }
        List<? extends User> list = result.LIZJ;
        if (list != null && (weakReference = b) != null && (privacySettingDialogHolderFragment6 = weakReference.get()) != null) {
            privacySettingDialogHolderFragment6.o = new ArrayList(list);
        }
        WeakReference<PrivacySettingDialogHolderFragment> weakReference5 = b;
        if (weakReference5 != null && (privacySettingDialogHolderFragment5 = weakReference5.get()) != null) {
            privacySettingDialogHolderFragment5.p = result.LJ;
        }
        WeakReference<PrivacySettingDialogHolderFragment> weakReference6 = b;
        if (weakReference6 != null && (privacySettingDialogHolderFragment4 = weakReference6.get()) != null) {
            privacySettingDialogHolderFragment4.q = result.LIZLLL;
        }
        WeakReference<PrivacySettingDialogHolderFragment> weakReference7 = b;
        if (weakReference7 != null) {
            weakReference7.get();
        }
        WeakReference<PrivacySettingDialogHolderFragment> weakReference8 = b;
        if (weakReference8 != null && (privacySettingDialogHolderFragment3 = weakReference8.get()) != null) {
            privacySettingDialogHolderFragment3.r = result.LJII;
        }
        WeakReference<PrivacySettingDialogHolderFragment> weakReference9 = b;
        if (weakReference9 != null && (privacySettingDialogHolderFragment2 = weakReference9.get()) != null) {
            privacySettingDialogHolderFragment2.s = result.LJIIIIZZ;
        }
        WeakReference<PrivacySettingDialogHolderFragment> weakReference10 = b;
        if (weakReference10 != null && (privacySettingDialogHolderFragment = weakReference10.get()) != null) {
            int i2 = result.LIZ;
            if (result.LJFF == PermissionDialogExitWay.CLICK_CONFIRM) {
                z2 = true;
            }
            privacySettingDialogHolderFragment.uV(i2, z2);
        }
        return Unit.INSTANCE;
    }
}
