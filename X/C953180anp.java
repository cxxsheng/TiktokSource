package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.LiveGroupData;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0anp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C953180anp extends C1441220nUz {
    public final LiveGroupData LIZLLL;

    @Override // X.C1441220nUz
    public final String LIZIZ() {
        return this.LIZLLL.getName();
    }

    @Override // X.C1441220nUz
    public final ImageModel LIZ() {
        ImageModel imageModelGenBy = ImageModel.genBy(this.LIZLLL.getAvatarUrl());
        Intrinsics.checkNotNullExpressionValue(imageModelGenBy, "genBy(...)");
        return imageModelGenBy;
    }

    @Override // X.C1441220nUz
    public final int hashCode() {
        return this.LIZLLL.getGroupId().hashCode();
    }

    @Override // X.C1441220nUz
    public final String LIZJ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZLLL.getName());
        sb.append('(');
        sb.append(this.LIZLLL.getMemberCount());
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // X.C1441220nUz
    public final boolean equals(Object obj) {
        if (!(obj instanceof C953180anp)) {
            return false;
        }
        return Intrinsics.areEqual(this.LIZLLL.getGroupId(), ((C953180anp) obj).LIZLLL.getGroupId());
    }

    public C953180anp(LiveGroupData group) {
        Intrinsics.checkNotNullParameter(group, "group");
        User user = new User();
        user.setIdStr(group.getGroupId());
        user.setAvatarThumb((IImageModel) ImageModel.genBy(group.getAvatarUrl()));
        user.setAvatarMedium(ImageModel.genBy(group.getAvatarUrl()));
        super(user);
        this.LIZLLL = group;
    }
}
