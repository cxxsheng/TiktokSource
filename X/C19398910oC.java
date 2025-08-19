package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.profile.ui.ProfileSetSchoolFragment;

/* renamed from: X.10oC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public class C19398910oC implements C0X4N {
    public final /* synthetic */ ProfileSetSchoolFragment LIZ;

    public C19398910oC(ProfileSetSchoolFragment profileSetSchoolFragment) {
        this.LIZ = profileSetSchoolFragment;
    }

    public final void LIZ(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(i);
        sb.append("");
        String strRelease = StringBuilderCache.release(sb);
        if (TextUtils.equals(this.LIZ.mNewEnrollYear, strRelease)) {
            return;
        }
        ProfileSetSchoolFragment profileSetSchoolFragment = this.LIZ;
        profileSetSchoolFragment.mNewEnrollYear = strRelease;
        profileSetSchoolFragment.setText(profileSetSchoolFragment.mEnrollYearText, strRelease);
        this.LIZ.updateSaveState();
    }
}
