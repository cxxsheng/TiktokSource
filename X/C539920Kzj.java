package X;

import android.content.Context;
import android.content.Intent;
import com.ss.android.ugc.aweme.profile.ui.ProfileCoverCropActivity;

/* renamed from: X.0Kzj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C539920Kzj {
    public static Intent LIZ(Context context, int i, String str, String str2, String str3, String str4) {
        Intent intent = new Intent(context, (Class<?>) ProfileCoverCropActivity.class);
        intent.putExtra("cover_url", str);
        intent.putExtra("cover_uri", str2);
        intent.putExtra("cover_source", i);
        intent.putExtra("photo_from", str3);
        intent.putExtra("enter_from", str4);
        return intent;
    }
}
