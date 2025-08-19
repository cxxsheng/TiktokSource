package X;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.api.PadMultiScreenApi;
import com.ss.android.ugc.aweme.profile.pad.PadMultiScreenProfileImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19de, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21626719de implements PadMultiScreenApi {
    public static final C21626719de LIZIZ = new C21626719de();
    public final /* synthetic */ PadMultiScreenApi LIZ;

    @Override // com.ss.android.ugc.aweme.profile.api.PadMultiScreenApi
    public final Fragment LIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return this.LIZ.LIZ(activity);
    }

    @Override // com.ss.android.ugc.aweme.profile.api.PadMultiScreenApi
    public final int LIZIZ(Fragment fragment) {
        return this.LIZ.LIZIZ(fragment);
    }

    @Override // com.ss.android.ugc.aweme.profile.api.PadMultiScreenApi
    public final long LIZJ(Fragment fragment) {
        return this.LIZ.LIZJ(fragment);
    }

    @Override // com.ss.android.ugc.aweme.profile.api.PadMultiScreenApi
    public final boolean LIZLLL(Context context, Aweme aweme) {
        return this.LIZ.LIZLLL(context, aweme);
    }

    @Override // com.ss.android.ugc.aweme.profile.api.PadMultiScreenApi
    public final long LJ(Fragment fragment) {
        return this.LIZ.LJ(fragment);
    }

    @Override // com.ss.android.ugc.aweme.profile.api.PadMultiScreenApi
    public final boolean LJFF(Context context, String str, String str2) {
        return this.LIZ.LJFF(context, str, str2);
    }

    @Override // com.ss.android.ugc.aweme.profile.api.PadMultiScreenApi
    public final boolean LJI(Fragment fragment) {
        return this.LIZ.LJI(fragment);
    }

    @Override // com.ss.android.ugc.aweme.profile.api.PadMultiScreenApi
    public final Fragment LJII(FragmentActivity activity, Bundle bundle, String str, String str2) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return this.LIZ.LJII(activity, bundle, str, str2);
    }

    public C21626719de() {
        PadMultiScreenApi padMultiScreenApiLJIIIIZZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(PadMultiScreenApi.class, false);
        if (serviceFromMap != null) {
            padMultiScreenApiLJIIIIZZ = (PadMultiScreenApi) serviceFromMap;
        } else {
            padMultiScreenApiLJIIIIZZ = PadMultiScreenProfileImpl.LJIIIIZZ();
        }
        this.LIZ = padMultiScreenApiLJIIIIZZ;
    }
}
