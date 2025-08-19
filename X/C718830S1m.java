package X;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0S1m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C718830S1m {
    public final LifecycleOwner LIZ;
    public final VideoPublishEditModel LIZIZ;
    public final boolean LIZJ;
    public MutableLiveData<C713010RrE> LIZLLL;

    public C718830S1m(LifecycleOwner owner, VideoPublishEditModel model, boolean z) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ = owner;
        this.LIZIZ = model;
        this.LIZJ = z;
    }
}
