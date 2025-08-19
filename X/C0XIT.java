package X;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.RelatedVideoEnterParams;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XIT, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XIT {
    public static final RelatedVideoEnterParams LIZ(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "<this>");
        Bundle extras = intent.getExtras();
        if (extras != null) {
            try {
                Parcelable parcelable = extras.getParcelable("enter_params");
                if (parcelable instanceof RelatedVideoEnterParams) {
                    return (RelatedVideoEnterParams) parcelable;
                }
            } catch (ClassNotFoundException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ro.RouterExtKt", "getRelatedVideoEnterParams", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
            }
        }
        return null;
    }
}
