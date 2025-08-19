package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.components.media.SearchVideoDataProvider;
import org.json.JSONObject;

/* renamed from: X.0Y2t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public interface InterfaceC872040Y2t extends C0Y3F, InterfaceC873680Y9b, C0YD3 {
    boolean We();

    void bind(Aweme aweme);

    long getCurrentPosition();

    SearchVideoDataProvider getDataProvider();

    void hf(String str);

    void muteVideo(boolean z);

    @Override // X.C0Y3F, X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    /* synthetic */ void onPlayerInternalEvent(String str, int i, JSONObject jSONObject);

    void setCurrentPosition(long j);

    void setDisplayFitType(int i);

    void setInitialStartTime(int i);

    void setUnSharePlayerManager(boolean z);

    void wI();
}
