package X;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13ts, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20198513ts {
    public final LiveData<List<C1231190i2E>> LIZ;

    public C20198513ts(NextLiveData success, NextLiveData fail, MutableLiveData data, MutableLiveData loading) {
        Intrinsics.checkNotNullParameter(success, "success");
        Intrinsics.checkNotNullParameter(fail, "fail");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(loading, "loading");
        this.LIZ = data;
    }
}
