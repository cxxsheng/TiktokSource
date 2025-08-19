package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.ConfigurationCallbacks;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.annotations.NoCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.profile.settings.ProfileCoverSettingStruct;
import kotlin.jvm.internal.Intrinsics;

@NoCache
@ABKey("profile_default_cover_setting")
/* renamed from: X.10Ut, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19297210Ut {

    @Group
    public static final ProfileCoverSettingStruct LIZ = new ProfileCoverSettingStruct(null, null, "#FF263850", "#FF717180", "#FF333333", "#FF000000", "#FFE2E2E2", "#FFCFDDE6", "##FF252840");
    public static ProfileCoverSettingStruct LIZIZ = LIZ();

    static {
        SettingsManager.getInstance().registerConfigurationCallbacks(new ConfigurationCallbacks() { // from class: X.10Uu
            @Override // com.bytedance.ies.abmock.ConfigurationCallbacks
            public final void onChanged() {
                ProfileCoverSettingStruct profileCoverSettingStructLIZ = C19297210Ut.LIZ();
                Intrinsics.checkNotNullParameter(profileCoverSettingStructLIZ, "<set-?>");
                C19297210Ut.LIZIZ = profileCoverSettingStructLIZ;
                C19297410Uv.LIZ = null;
                C19297410Uv.LIZIZ = null;
            }
        });
    }

    public static ProfileCoverSettingStruct LIZ() {
        try {
            ABManager aBManager = ABManager.getInstance();
            ProfileCoverSettingStruct profileCoverSettingStruct = LIZ;
            ProfileCoverSettingStruct profileCoverSettingStruct2 = (ProfileCoverSettingStruct) aBManager.getValueSafely(false, "profile_default_cover_setting", 31744, ProfileCoverSettingStruct.class, profileCoverSettingStruct);
            if (profileCoverSettingStruct2 != null) {
                return profileCoverSettingStruct2;
            }
            return profileCoverSettingStruct;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.set1.pro188", "gconfdis3", "java/lang/Throwable", ProfileManager.VERSION);
            return LIZ;
        }
    }
}
