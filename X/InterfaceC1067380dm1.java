package X;

import android.content.Context;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feedliveshare.model.FeedLiveShareParams;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.0dm1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public interface InterfaceC1067380dm1 {
    EventJsonBuilder LIZ(EventJsonBuilder eventJsonBuilder, Aweme aweme, String str);

    JSONObject LIZIZ(Aweme aweme, String str, JSONObject jSONObject);

    void LIZJ();

    EventJsonBuilder LIZLLL(EventJsonBuilder eventJsonBuilder, Aweme aweme, String str);

    HashMap<String, String> LJ(Aweme aweme, String str);

    void LJFF(String str, Aweme aweme, boolean z, FeedLiveShareParams feedLiveShareParams);

    Map<String, String> LJI(Aweme aweme);

    HashMap<String, String> LJII(Aweme aweme, String str);

    String LJIIIIZZ(Aweme aweme);

    void LJIIIZ(String str, Aweme aweme, String str2, String str3, boolean z, boolean z2);

    HashMap LJIIJ(Aweme aweme, String str);

    void LJIIJJI(Aweme aweme, String str);

    void cacheMob(Context context, Map map);
}
