package X;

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

/* renamed from: X.1D9l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2255421D9l implements Function1<C747690TEm, Unit> {
    public static final C2255421D9l a = new C2255421D9l();
    public static WeakReference<PrivacySettingDialogHolderFragment> b;

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(C747690TEm c747690TEm) throws JSONException {
        PrivacySettingDialogHolderFragment privacySettingDialogHolderFragment;
        PrivacySettingDialogHolderFragment privacySettingDialogHolderFragment2;
        PrivacySettingDialogHolderFragment privacySettingDialogHolderFragment3;
        PrivacySettingDialogHolderFragment privacySettingDialogHolderFragment4;
        PrivacySettingDialogHolderFragment privacySettingDialogHolderFragment5;
        PrivacySettingDialogHolderFragment privacySettingDialogHolderFragment6;
        WeakReference<PrivacySettingDialogHolderFragment> weakReference;
        PrivacySettingDialogHolderFragment privacySettingDialogHolderFragment7;
        PrivacySettingDialogHolderFragment privacySettingDialogHolderFragment8;
        PrivacySettingDialogHolderFragment privacySettingDialogHolderFragment9;
        PrivacySettingDialogHolderFragment privacySettingDialogHolderFragment10;
        C747690TEm result = c747690TEm;
        Intrinsics.checkNotNullParameter(result, "result");
        WeakReference<PrivacySettingDialogHolderFragment> weakReference2 = b;
        if (weakReference2 != null && (privacySettingDialogHolderFragment10 = weakReference2.get()) != null) {
            int i = result.LIZ;
            boolean z = true;
            IAVSettingsService iAVSettingsServiceAvsettingsConfig = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).configService().avsettingsConfig();
            if (i != 2 ? i != 1 || !iAVSettingsServiceAvsettingsConfig.shouldShowPrivateDialog() : !iAVSettingsServiceAvsettingsConfig.shouldShowFriendDialog()) {
                z = false;
            }
            privacySettingDialogHolderFragment10.g = z;
        }
        WeakReference<PrivacySettingDialogHolderFragment> weakReference3 = b;
        if (weakReference3 != null && (privacySettingDialogHolderFragment9 = weakReference3.get()) != null) {
            int i2 = result.LIZ;
            WeakReference<PrivacySettingDialogHolderFragment> weakReference4 = b;
            if (weakReference4 != null) {
                weakReference4.get();
            }
            privacySettingDialogHolderFragment9.onSelectPrivacySettingEvent(i2, result.LIZLLL);
        }
        WeakReference<PrivacySettingDialogHolderFragment> weakReference5 = b;
        if (weakReference5 != null && (privacySettingDialogHolderFragment8 = weakReference5.get()) != null) {
            privacySettingDialogHolderFragment8.c = result.LIZ;
        }
        List<User> list = result.LIZIZ;
        if (list != null && (weakReference = b) != null && (privacySettingDialogHolderFragment7 = weakReference.get()) != null) {
            privacySettingDialogHolderFragment7.o = new ArrayList(list);
        }
        WeakReference<PrivacySettingDialogHolderFragment> weakReference6 = b;
        if (weakReference6 != null && (privacySettingDialogHolderFragment6 = weakReference6.get()) != null) {
            privacySettingDialogHolderFragment6.p = result.LJI;
        }
        WeakReference<PrivacySettingDialogHolderFragment> weakReference7 = b;
        if (weakReference7 != null && (privacySettingDialogHolderFragment5 = weakReference7.get()) != null) {
            privacySettingDialogHolderFragment5.q = result.LJIIJJI;
        }
        WeakReference<PrivacySettingDialogHolderFragment> weakReference8 = b;
        if (weakReference8 != null) {
            weakReference8.get();
        }
        WeakReference<PrivacySettingDialogHolderFragment> weakReference9 = b;
        if (weakReference9 != null && (privacySettingDialogHolderFragment4 = weakReference9.get()) != null) {
            privacySettingDialogHolderFragment4.r = result.LJIIIIZZ;
        }
        WeakReference<PrivacySettingDialogHolderFragment> weakReference10 = b;
        if (weakReference10 != null && (privacySettingDialogHolderFragment3 = weakReference10.get()) != null) {
            privacySettingDialogHolderFragment3.s = result.LJIIL;
        }
        WeakReference<PrivacySettingDialogHolderFragment> weakReference11 = b;
        if (weakReference11 != null && (privacySettingDialogHolderFragment2 = weakReference11.get()) != null) {
            privacySettingDialogHolderFragment2.d = result.LJIIIZ;
        }
        WeakReference<PrivacySettingDialogHolderFragment> weakReference12 = b;
        if (weakReference12 != null && (privacySettingDialogHolderFragment = weakReference12.get()) != null) {
            privacySettingDialogHolderFragment.uV(result.LIZ, Intrinsics.areEqual(result.LIZLLL, "click_confirm"));
        }
        return Unit.INSTANCE;
    }
}
