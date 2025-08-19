package X;

import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.publish.PublishPagePreLoadCoverConfig;
import com.ss.android.ugc.aweme.publish.SkipExtractCoverPreLoadSwitch;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tdk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C755610Tdk {
    public final String LIZ;
    public final MutableLiveData<String> LIZIZ;
    public final long LIZJ;

    public C755610Tdk(String creationId) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        this.LIZ = creationId;
        this.LIZIZ = new MutableLiveData<>();
        this.LIZJ = System.currentTimeMillis() + ((PublishPagePreLoadCoverConfig) SkipExtractCoverPreLoadSwitch.LIZIZ.getValue()).getPreLoadValidTime();
    }
}
