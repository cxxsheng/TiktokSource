package X;

import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.bizlogic.relationtag.TagType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10si, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19426910si {
    public final LifecycleOwner LIZ;
    public TagType LIZIZ;
    public TagType LIZJ;
    public TagType LIZLLL;

    public final void LIZ(TagType tagType) {
        Intrinsics.checkNotNullParameter(tagType, "<set-?>");
        this.LIZLLL = tagType;
    }

    public final void LIZIZ(TagType tagType) {
        Intrinsics.checkNotNullParameter(tagType, "<set-?>");
        this.LIZIZ = tagType;
    }

    public final void LIZJ(TagType tagType) {
        Intrinsics.checkNotNullParameter(tagType, "<set-?>");
        this.LIZJ = tagType;
    }

    public C19426910si(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.LIZ = lifecycleOwner;
        TagType tagType = TagType.INVISIBLE;
        this.LIZIZ = tagType;
        this.LIZJ = tagType;
        this.LIZLLL = tagType;
    }
}
