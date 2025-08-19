package X;

import com.ss.android.ugc.aweme.friends.AddFriendsPageParams;
import java.util.HashMap;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.ReplaceWith;

@Deprecated(message = "不要直接拿 Builder 构建", replaceWith = @ReplaceWith(expression = "RelationItemViewMobParams.build()", imports = {""}))
/* renamed from: X.0XYb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C854700XYb {
    public int LIZ;
    public int LIZIZ;
    public String LJFF;
    public String LJI;
    public String LIZJ = "";
    public String LIZLLL = "";
    public String LJ = "";
    public Map<String, String> LJII = new HashMap();

    public final AddFriendsPageParams LIZ() {
        return new AddFriendsPageParams(this, null);
    }
}
