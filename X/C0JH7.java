package X;

import android.content.Context;
import com.ss.android.excitingvideo.model.BaseAd;

/* renamed from: X.0JH7, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JH7 implements C0JH8 {
    public C0JH8 LIZ;

    @Override // com.ss.android.excitingvideo.IOpenWebListener
    public final void openWebUrl(Context context, String str, String str2, String str3, String str4, BaseAd baseAd) {
        C0JH8 c0jh8 = this.LIZ;
        if (c0jh8 != null) {
            c0jh8.openWebUrl(context, str, str2, str3, str4, baseAd);
        }
    }
}
