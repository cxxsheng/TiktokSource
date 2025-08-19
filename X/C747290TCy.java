package X;

import androidx.lifecycle.LifecycleOwner;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.social.camera.component.QuickStoryPublishScene;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TCy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C747290TCy {
    public final QuickStoryPublishScene LIZ;
    public final ObjectContainer LIZIZ;
    public final LifecycleOwner LIZJ;
    public final Function1<C0TD1, Unit> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C747290TCy)) {
            return false;
        }
        C747290TCy c747290TCy = (C747290TCy) obj;
        return this.LIZ == c747290TCy.LIZ && Intrinsics.areEqual(this.LIZIZ, c747290TCy.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c747290TCy.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c747290TCy.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31;
        Function1<C0TD1, Unit> function1 = this.LIZLLL;
        return iHashCode + (function1 == null ? 0 : function1.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("QuickStoryPublishStrategyParam(scene=");
        sb.append(this.LIZ);
        sb.append(", diContainer=");
        sb.append(this.LIZIZ);
        sb.append(", lifeCycleOwner=");
        sb.append(this.LIZJ);
        sb.append(", eventDispatcher=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C747290TCy(QuickStoryPublishScene scene, ObjectContainer diContainer, LifecycleOwner lifeCycleOwner, Function1<? super C0TD1, Unit> function1) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(lifeCycleOwner, "lifeCycleOwner");
        this.LIZ = scene;
        this.LIZIZ = diContainer;
        this.LIZJ = lifeCycleOwner;
        this.LIZLLL = function1;
    }
}
