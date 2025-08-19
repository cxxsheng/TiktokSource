package X;

import com.ss.android.ugc.aweme.video.config.EventPlayType;
import com.ss.android.ugc.playerkit.config.BusinessType;
import java.util.HashMap;
import org.json.JSONObject;

/* renamed from: X.0txm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public interface InterfaceC1689710txm {
    boolean LIZJ();

    boolean LJ();

    boolean LJFF();

    boolean LJIJJ();

    boolean LJJIII();

    boolean LJJIIJZLJL();

    boolean LJJIIZ();

    EventPlayType LJJIJIIJI();

    HashMap<String, Object> LJJIJIIJIL(String str, JSONObject jSONObject);

    boolean LJJIJLIJ();

    boolean LJJIZ();

    HashMap<String, Object> LJJJI(String str, boolean z);

    BusinessType businessType();

    boolean canUseSimReport();

    HashMap onReportPlayFailed(int i, String str);

    HashMap<String, Object> onReportPlayResponse(String str);

    HashMap<String, Object> onReportPreparePlay(String str);

    HashMap<String, Object> onReportVideoBuffering(String str, boolean z);
}
