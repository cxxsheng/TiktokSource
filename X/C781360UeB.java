package X;

import com.bytedance.locallife.aweme.groupon.bizmodule.guide.pin.TopGuideType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UeB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C781360UeB implements InterfaceC983030bZy {

    @SerializedName(Scene.SCENE_SERVICE)
    public final String LIZ;

    @SerializedName("component_id")
    public final String LIZIZ;

    @SerializedName("text")
    public final String LIZJ;

    @SerializedName("priority")
    public final int LIZLLL;

    @SerializedName("duration")
    public final int LJ;

    @SerializedName("page_type")
    public final int LJFF;

    @SerializedName("guide_type")
    public final TopGuideType LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C781360UeB)) {
            return false;
        }
        C781360UeB c781360UeB = (C781360UeB) obj;
        return Intrinsics.areEqual(this.LIZ, c781360UeB.LIZ) && Intrinsics.areEqual(this.LIZIZ, c781360UeB.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c781360UeB.LIZJ) && this.LIZLLL == c781360UeB.LIZLLL && this.LJ == c781360UeB.LJ && this.LJFF == c781360UeB.LJFF && this.LJI == c781360UeB.LJI;
    }

    public final int hashCode() {
        int iHashCode = ((((((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL) * 31) + this.LJ) * 31) + this.LJFF) * 31;
        TopGuideType topGuideType = this.LJI;
        return iHashCode + (topGuideType == null ? 0 : topGuideType.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DurationConfig(scene=");
        sb.append(this.LIZ);
        sb.append(", componentId=");
        sb.append(this.LIZIZ);
        sb.append(", text=");
        sb.append(this.LIZJ);
        sb.append(", priority=");
        sb.append(this.LIZLLL);
        sb.append(", duration=");
        sb.append(this.LJ);
        sb.append(", pageType=");
        sb.append(this.LJFF);
        sb.append(", guideType=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LJ;
    }

    public final int LIZIZ() {
        return this.LJFF;
    }

    @Override // X.InterfaceC983030bZy
    public final String getComponentId() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC983030bZy
    public final TopGuideType getGuideType() {
        return this.LJI;
    }

    @Override // X.InterfaceC983030bZy
    public final int getPriority() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC983030bZy
    public final String getScene() {
        return this.LIZ;
    }

    @Override // X.InterfaceC983030bZy
    public final String getText() {
        return this.LIZJ;
    }

    public C781360UeB() {
        this("", "", "", 0, 30, 1, TopGuideType.GuideTypeSnackBar);
    }

    public C781360UeB(String scene, String componentId, String text, int i, int i2, int i3, TopGuideType topGuideType) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(text, "text");
        this.LIZ = scene;
        this.LIZIZ = componentId;
        this.LIZJ = text;
        this.LIZLLL = i;
        this.LJ = i2;
        this.LJFF = i3;
        this.LJI = topGuideType;
    }
}
