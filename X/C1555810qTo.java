package X;

import android.os.Bundle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qTo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1555810qTo {
    public final String LIZ;
    public final LifecycleOwner LIZIZ;
    public final int LIZJ;
    public final Bundle LIZLLL;
    public final AwemeRawAd LJ;

    public C1555810qTo(String url, LifecycleOwner lifecycleOwner, int i, String title, Bundle bundle, AwemeRawAd awemeRawAd) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZ = url;
        this.LIZIZ = lifecycleOwner;
        this.LIZJ = i;
        this.LIZLLL = bundle;
        this.LJ = awemeRawAd;
    }
}
