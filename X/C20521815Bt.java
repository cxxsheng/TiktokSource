package X;

import android.graphics.RectF;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.15Bt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20521815Bt {
    public User LIZ;
    public int LIZIZ;
    public Room LJFF;
    public boolean LJI;
    public long LJII;
    public long LJIIIIZZ;
    public boolean LJIIIZ;
    public int LJIIJJI;
    public boolean LJIIZILJ;
    public String LIZJ = "";
    public int LIZLLL = 90000;
    public RectF LJ = new RectF(0.0f, 0.0f, 0.0f, 0.0f);
    public int LJIIJ = 1;
    public String LJIIL = "";
    public String LJIILIIL = "";
    public String LJIILJJIL = "";
    public Map<String, String> LJIILL = MapsKt__MapsKt.mapOf(TuplesKt.to("anchor_id", ""), TuplesKt.to("draft_item_id", ""), TuplesKt.to("draft_from_source", ""), TuplesKt.to("is_ecom", ""), TuplesKt.to("room_id", ""), TuplesKt.to("enter_from", ""), TuplesKt.to("shoot_way", ""), TuplesKt.to("content_type", ""), TuplesKt.to("content_source", ""));
    public String LJIILLIIL = "";

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LivePublishModel(anchor=");
        sb.append(this.LIZ);
        sb.append(", type=");
        sb.append(this.LIZIZ);
        sb.append(", videoPath='");
        sb.append(this.LIZJ);
        sb.append("', minDuration=");
        sb.append(1000);
        sb.append(", maxDuration=");
        sb.append(this.LIZLLL);
        sb.append(", userInfoRectF=");
        sb.append(this.LJ);
        sb.append(", room=");
        sb.append(this.LJFF);
        sb.append(", isAnchor=");
        sb.append(this.LJI);
        sb.append(", startTime=");
        sb.append(this.LJII);
        sb.append(", endTime=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
