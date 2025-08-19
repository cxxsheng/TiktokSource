package X;

import com.bytedance.apm.ApmAgent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0dQr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1054260dQr {
    public final CommentRoot<?> LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final boolean LIZLLL;
    public final String LJ;
    public Boolean LJFF;
    public Integer LJI;
    public String LJII;
    public final String LJIIIIZZ;
    public final long LJIIIZ;
    public boolean LJIIJ;
    public String LJIIJJI;
    public int LJIIL;
    public String LJIILIIL;
    public boolean LJIILJJIL;
    public boolean LJIILL;
    public long LJIILLIIL;
    public long LJIIZILJ;
    public long LJIJ;
    public long LJIJI;
    public long LJIJJ;
    public long LJIJJLI;
    public long LJIL;
    public long LJJ;

    public C1054260dQr() {
        throw null;
    }

    public static long LIZIZ(long j, long j2) {
        if (j <= 0 || j2 <= 0 || j2 < j) {
            return -1L;
        }
        return j2 - j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1054260dQr)) {
            return false;
        }
        C1054260dQr c1054260dQr = (C1054260dQr) obj;
        return Intrinsics.areEqual(this.LIZ, c1054260dQr.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1054260dQr.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1054260dQr.LIZJ) && this.LIZLLL == c1054260dQr.LIZLLL && Intrinsics.areEqual(this.LJ, c1054260dQr.LJ) && Intrinsics.areEqual(this.LJFF, c1054260dQr.LJFF) && Intrinsics.areEqual(this.LJI, c1054260dQr.LJI) && Intrinsics.areEqual(this.LJII, c1054260dQr.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1054260dQr.LJIIIIZZ);
    }

    public final int hashCode() {
        CommentRoot<?> commentRoot = this.LIZ;
        int iHashCode = (commentRoot == null ? 0 : commentRoot.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31;
        String str3 = this.LJ;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool = this.LJFF;
        int iHashCode5 = (iHashCode4 + (bool == null ? 0 : bool.hashCode())) * 31;
        Integer num = this.LJI;
        int iHashCode6 = (iHashCode5 + (num == null ? 0 : num.hashCode())) * 31;
        String str4 = this.LJII;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJIIIIZZ;
        return iHashCode7 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentPublishMonitor(group=");
        sb.append(this.LIZ);
        sb.append(", eventType=");
        sb.append(this.LIZIZ);
        sb.append(", publishScene=");
        sb.append(this.LIZJ);
        sb.append(", isRetry=");
        sb.append(this.LIZLLL);
        sb.append(", category=");
        sb.append(this.LJ);
        sb.append(", isSuccess=");
        sb.append(this.LJFF);
        sb.append(", errorStatus=");
        sb.append(this.LJI);
        sb.append(", errorMsg=");
        sb.append(this.LJII);
        sb.append(", commentBravoScene=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void LIZ() {
        String str;
        Aweme awemeLIZIZ;
        String str2;
        int awemeType;
        Object obj;
        Aweme awemeLIZIZ2;
        Aweme awemeLIZIZ3;
        if (!this.LJIIJ) {
            return;
        }
        if (Intrinsics.areEqual(this.LJFF, Boolean.TRUE)) {
            str = "success";
        } else {
            str = "fail";
        }
        long jLIZIZ = LIZIZ(this.LJIIIZ, System.currentTimeMillis());
        long jLIZIZ2 = LIZIZ(this.LJIIZILJ, this.LJIILLIIL);
        long jLIZIZ3 = LIZIZ(this.LJIJ, this.LJIJI);
        long jLIZIZ4 = LIZIZ(this.LJIJJ, this.LJIJJLI);
        long jLIZIZ5 = LIZIZ(this.LJIL, this.LJJ);
        CommentRoot<?> commentRoot = this.LIZ;
        if (commentRoot != null) {
            awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot);
        } else {
            awemeLIZIZ = null;
        }
        List listListOf = CollectionsKt__CollectionsJVMKt.listOf(new C03CW(awemeLIZIZ, this.LIZIZ));
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", this.LIZIZ);
        eventMapBuilderNewBuilder.appendParam("duration", jLIZIZ);
        eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, this.LIZJ);
        eventMapBuilderNewBuilder.appendParam("result", str);
        CommentRoot<?> commentRoot2 = this.LIZ;
        if (commentRoot2 != null) {
            str2 = commentRoot2.LIZ;
        } else {
            str2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", str2);
        CommentRoot<?> commentRoot3 = this.LIZ;
        int awemeType2 = -2;
        if (commentRoot3 != null && (awemeLIZIZ3 = C1052020dNF.LIZIZ(commentRoot3)) != null) {
            awemeType = awemeLIZIZ3.getAwemeType();
        } else {
            awemeType = -2;
        }
        eventMapBuilderNewBuilder.appendParam("aweme_type", awemeType);
        eventMapBuilderNewBuilder.appendParam("comment_category", this.LJ);
        eventMapBuilderNewBuilder.appendParam("error_code", this.LJI);
        eventMapBuilderNewBuilder.appendParam(PushMessageHelper.ERROR_MESSAGE, this.LJII);
        eventMapBuilderNewBuilder.appendParam("comment_bravo_scene", this.LJIIIIZZ);
        eventMapBuilderNewBuilder.appendParam("is_retry", Boolean.valueOf(this.LIZLLL));
        eventMapBuilderNewBuilder.appendParam("duration_auth", jLIZIZ2);
        eventMapBuilderNewBuilder.appendParam("duration_compress", jLIZIZ3);
        eventMapBuilderNewBuilder.appendParam("duration_upload", jLIZIZ4);
        eventMapBuilderNewBuilder.appendParam("duration_load", jLIZIZ5);
        eventMapBuilderNewBuilder.appendParam("upload_type", this.LJIIJJI);
        eventMapBuilderNewBuilder.appendParam("image_count", this.LJIIL);
        eventMapBuilderNewBuilder.appendParam(PushMessageHelper.ERROR_TYPE, this.LJIILIIL);
        eventMapBuilderNewBuilder.appendParam("contain_gif", this.LJIILJJIL ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("contain_group_chat", this.LJIILL ? 1 : 0);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1053230dPC.LIZ("comment_publish_sli", mapBuilder, listListOf);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("enter_from", this.LIZIZ);
        jSONObject.put("duration", jLIZIZ);
        jSONObject.put(Scene.SCENE_SERVICE, this.LIZJ);
        jSONObject.put("result", str);
        CommentRoot<?> commentRoot4 = this.LIZ;
        if (commentRoot4 != null) {
            obj = commentRoot4.LIZ;
        } else {
            obj = null;
        }
        jSONObject.put("group_id", obj);
        CommentRoot<?> commentRoot5 = this.LIZ;
        if (commentRoot5 != null && (awemeLIZIZ2 = C1052020dNF.LIZIZ(commentRoot5)) != null) {
            awemeType2 = awemeLIZIZ2.getAwemeType();
        }
        jSONObject.put("aweme_type", awemeType2);
        jSONObject.put("comment_category", this.LJ);
        jSONObject.put("error_code", this.LJI);
        jSONObject.put(PushMessageHelper.ERROR_MESSAGE, this.LJII);
        jSONObject.put("is_retry", this.LIZLLL);
        ApmAgent.monitorEvent("comment_publish_sli", jSONObject, null, null);
        this.LJIIJ = false;
    }

    public C1054260dQr(CommentRoot commentRoot, String str, String str2, boolean z, String str3, String str4) {
        this.LIZ = commentRoot;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = z;
        this.LJ = str3;
        this.LJFF = null;
        this.LJI = null;
        this.LJII = null;
        this.LJIIIIZZ = str4;
        this.LJIIJ = true;
        this.LJIIIZ = System.currentTimeMillis();
    }
}
