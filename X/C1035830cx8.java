package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.comment.api.bravo.config.BravoCommengLongPanelConfig;
import com.ss.android.ugc.aweme.comment.api.bravo.config.BravoInputConfig;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.FeedMedia;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0cx8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1035830cx8 {
    public String LIZ;
    public boolean LIZIZ;
    public List<? extends Comment> LIZLLL;
    public List<FeedMedia> LJ;
    public String LJFF;
    public CommentRoot<?> LJI;
    public String LJII;
    public VideoCommentPageParam LJIIIIZZ;
    public int LJIIIZ;
    public int LJIIJ;
    public int LJIIJJI;
    public boolean LJIIL;
    public boolean LJIILJJIL;
    public boolean LJIILL;
    public boolean LJIILLIIL;
    public boolean LJIIZILJ;
    public boolean LJIJ;
    public boolean LJIJI;
    public BravoInputConfig LJIJJ;
    public boolean LJIJJLI;
    public boolean LJJ;
    public String LJJIFFI;
    public boolean LJJII;
    public String LJJIII;
    public boolean LJJIIJ;
    public BravoCommengLongPanelConfig LJJIIJZLJL;
    public String LIZJ = "flow_image_comment";
    public boolean LJIILIIL = true;
    public boolean LJIL = true;
    public boolean LJJI = true;

    public final Map<String, Object> LIZ() {
        boolean z;
        String str = this.LJJIFFI;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return null;
        }
        try {
            String str2 = this.LJJIFFI;
            if (str2 == null) {
                str2 = "";
            }
            JSONObject jSONObject = new JSONObject(str2);
            HashMap map = new HashMap();
            Iterator<String> itKeys = jSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                map.put(next, jSONObject.opt(next));
            }
            return map;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com49.CommentFeedParam", "getExtraTrackMap", "org/json/JSONException", ProfileManager.VERSION);
            return null;
        }
    }
}
