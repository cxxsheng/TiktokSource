package X;

import com.bytedance.classroom.hostapi.ClassroomSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KfJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C527260KfJ {

    @SerializedName("material")
    public final C527250KfI LIZ;

    @SerializedName("knowledge_schema")
    public final ClassroomSettings.KnowledgeSchema LIZIZ;

    @SerializedName("ai_subtitle")
    public final ClassroomSettings.AiSubtitle LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C527260KfJ)) {
            return false;
        }
        C527260KfJ c527260KfJ = (C527260KfJ) obj;
        return Intrinsics.areEqual(this.LIZ, c527260KfJ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c527260KfJ.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c527260KfJ.LIZJ);
    }

    public final int hashCode() {
        C527250KfI c527250KfI = this.LIZ;
        int iHashCode = (c527250KfI == null ? 0 : c527250KfI.hashCode()) * 31;
        ClassroomSettings.KnowledgeSchema knowledgeSchema = this.LIZIZ;
        int iHashCode2 = (iHashCode + (knowledgeSchema == null ? 0 : knowledgeSchema.hashCode())) * 31;
        ClassroomSettings.AiSubtitle aiSubtitle = this.LIZJ;
        return iHashCode2 + (aiSubtitle != null ? aiSubtitle.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ClassroomSettingsType(material=");
        sb.append(this.LIZ);
        sb.append(", knowledgeSchema=");
        sb.append(this.LIZIZ);
        sb.append(", aiSubtitle=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ClassroomSettings.AiSubtitle LIZ() {
        return this.LIZJ;
    }

    public final ClassroomSettings.KnowledgeSchema LIZIZ() {
        return this.LIZIZ;
    }

    public final C527250KfI LIZJ() {
        return this.LIZ;
    }

    public C527260KfJ() {
        this(null, null, null);
    }

    public C527260KfJ(C527250KfI c527250KfI, ClassroomSettings.KnowledgeSchema knowledgeSchema, ClassroomSettings.AiSubtitle aiSubtitle) {
        this.LIZ = c527250KfI;
        this.LIZIZ = knowledgeSchema;
        this.LIZJ = aiSubtitle;
    }
}
