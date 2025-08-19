package X;

import android.content.Context;
import android.os.Bundle;
import com.ss.android.ugc.aweme.live_ad.model.LiveAdItem;
import org.json.JSONObject;

/* renamed from: X.19FI, reason: invalid class name */
/* loaded from: classes40.dex */
public interface C19FI {
    C19EI getAdLogService();

    InterfaceC21543919Cw getAdTrackService();

    Context getApplicationContext();

    Bundle getCommonAdWebBundle(C19FP c19fp);

    Bundle getDownloadAdWebBundle(JSONObject jSONObject, C19FP c19fp);

    Bundle getDownloadGamePromoteBundle(Bundle bundle);

    C19FM getLiveAdCardWebViewHolder();

    C19EV getLiveWindowSessionHolder();

    boolean isDigHole(Context context);

    boolean open(Context context, String str);

    Boolean openMiniApp(Context context, String str, boolean z, C19G7 c19g7);

    void sendSuccessfulParticipationRequest(Context context, long j, LiveAdItem liveAdItem, boolean z);

    boolean startAdsAppActivity(Context context, String str);
}
