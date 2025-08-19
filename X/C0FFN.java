package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.mate.matelist.MateListUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FFN, reason: invalid class name */
/* loaded from: classes54.dex */
public abstract class C0FFN implements C0FFK {
    public final Fragment a;
    public C0FFQ b;
    public LifecycleOwner c;
    public boolean d;

    public C0FFN(Fragment fragment) {
        this.a = fragment;
    }

    public final void LIZJ(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("life, callCreateOnce:");
        sb.append(scene);
        sb.append(", ");
        sb.append(this.d);
        LIZLLL(StringBuilderCache.release(sb));
        if (!this.d) {
            this.d = true;
            C0FFQ c0ffq = this.b;
            if (c0ffq != null) {
                c0ffq.LIZ();
            }
        }
    }

    public final void LIZLLL(String msg) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(hashCode());
        sb.append(", fragment:");
        Fragment fragment = this.a;
        if (fragment != null) {
            numValueOf = Integer.valueOf(fragment.hashCode());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(", ");
        sb.append(msg);
        MateListUtils.LJI("mate_list_life", StringBuilderCache.release(sb));
    }

    @Override // X.C0FFK
    public final void LIZ(LifecycleOwner lifecycleOwner, C0FFF listener) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.b = listener;
        this.c = lifecycleOwner;
    }
}
