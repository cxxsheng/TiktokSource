package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import com.ss.android.ugc.aweme.shortvideo.SynthetiseResult;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.vesdk.VECommonCallback;
import com.ss.android.vesdk.VEVideoEncodeSettings;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TXg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C752570TXg implements LifecycleOwner {
    public VideoPublishEditModel a;
    public InterfaceC753490TaK b;
    public VECommonCallback d;
    public VECommonCallback e;
    public VEVideoEncodeSettings f;
    public C0S1E i;
    public final LifecycleRegistry c = new LifecycleRegistry(this);
    public final ArrayList<String> g = new ArrayList<>();
    public final SynthetiseResult h = new SynthetiseResult();

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return this.c;
    }

    public final VideoPublishEditModel LIZ() {
        VideoPublishEditModel videoPublishEditModel = this.a;
        if (videoPublishEditModel != null) {
            return videoPublishEditModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("editModel");
        return null;
    }

    public final C0S1E LIZIZ() {
        C0S1E c0s1e = this.i;
        if (c0s1e != null) {
            return c0s1e;
        }
        Intrinsics.throwUninitializedPropertyAccessException("presenter");
        return null;
    }
}
