package X;

import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.album.MvChoosePhotoActivity;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.shortvideo.cut.VECutVideoActivity;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Qvl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C690340Qvl implements C1FD5 {
    @Override // X.C1FD5
    public final Intent LIZIZ(FragmentActivity activity, Intent intent) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(intent, "intent");
        intent.setClass(activity, VECutVideoActivity.class);
        return intent;
    }

    @Override // X.C1FD5
    public final Creation LIZJ(FragmentActivity activity, Bundle bundle, int i) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        return C677060QaL.LIZ(activity, bundle, Integer.valueOf(i));
    }

    @Override // X.C1FD5
    public final Intent LIZ(FragmentActivity activity, Bundle bundle, int i) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Integer numValueOf = Integer.valueOf(i);
        Intent intent = new Intent(activity, (Class<?>) MvChoosePhotoActivity.class);
        intent.putExtras(bundle);
        if (numValueOf != null) {
            intent.putExtra("key_start_activity_request_code", numValueOf.intValue());
        }
        return intent;
    }
}
