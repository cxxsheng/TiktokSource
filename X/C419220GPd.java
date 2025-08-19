package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiGenerationTaskQueryScene;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GPd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C419220GPd {

    @SerializedName("task_queries")
    public final List<C0GGG> LIZ;

    @SerializedName("query_source")
    public final String LIZIZ;

    @SerializedName("use_new")
    public final boolean LIZJ;

    @SerializedName("query_scene")
    public final AiGenerationTaskQueryScene LIZLLL;

    @SerializedName("conversation_short_id")
    public final String LJ;

    @SerializedName("server_msg_id")
    public final String LJFF;

    public final String LIZ() {
        return this.LJ;
    }

    public final AiGenerationTaskQueryScene LIZIZ() {
        return this.LIZLLL;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final String LIZLLL() {
        return this.LJFF;
    }

    public final List<C0GGG> LJ() {
        return this.LIZ;
    }

    public final boolean LJFF() {
        return this.LIZJ;
    }

    public C419220GPd(List<C0GGG> taskQuery, String str, boolean z, AiGenerationTaskQueryScene aiGenerationTaskQueryScene, String str2, String str3) {
        Intrinsics.checkNotNullParameter(taskQuery, "taskQuery");
        this.LIZ = taskQuery;
        this.LIZIZ = str;
        this.LIZJ = z;
        this.LIZLLL = aiGenerationTaskQueryScene;
        this.LJ = str2;
        this.LJFF = str3;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C419220GPd(List<C0GGG> list, Boolean bool, String str, Boolean bool2, List<String> list2, Integer num, Long l, Long l2) {
        boolean zBooleanValue;
        AiGenerationTaskQueryScene aiGenerationTaskQueryScene;
        String string;
        List<C0GGG> listEmptyList = list;
        listEmptyList = listEmptyList == null ? CollectionsKt__CollectionsKt.emptyList() : listEmptyList;
        if (bool2 != null) {
            zBooleanValue = bool2.booleanValue();
        } else {
            zBooleanValue = false;
        }
        if (num != null && num.intValue() == 0) {
            aiGenerationTaskQueryScene = AiGenerationTaskQueryScene.AiGenerationTaskQuerySceneDefault;
        } else {
            aiGenerationTaskQueryScene = AiGenerationTaskQueryScene.AiGenerationTaskQuerySceneMultiPerson;
        }
        if (l != null) {
            string = l.toString();
        } else {
            string = null;
        }
        this(listEmptyList, str, zBooleanValue, aiGenerationTaskQueryScene, string, l2 != null ? l2.toString() : null);
    }
}
