package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import kotlin.jvm.functions.Function0;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0tMl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final /* synthetic */ class C1666760tMl implements Function0 {
    public final /* synthetic */ C1666750tMk a;
    public final /* synthetic */ VideoItemParams b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ boolean e;

    public /* synthetic */ C1666760tMl(C1666750tMk c1666750tMk, VideoItemParams videoItemParams, int i, int i2, boolean z) {
        this.a = c1666750tMk;
        this.b = videoItemParams;
        this.c = i;
        this.d = i2;
        this.e = z;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws JSONException {
        C21615119bm c21615119bmLJ;
        boolean z;
        C1666750tMk c1666750tMk = this.a;
        VideoItemParams videoItemParams = this.b;
        int i = this.c;
        int i2 = this.d;
        boolean z2 = this.e;
        c1666750tMk.getClass();
        InterfaceC1668730tPw interfaceC1668730tPw = videoItemParams.commerceDelegate;
        if (interfaceC1668730tPw != null) {
            c21615119bmLJ = interfaceC1668730tPw.LIZLLL();
        } else {
            c21615119bmLJ = videoItemParams.LJ();
        }
        if (c21615119bmLJ != null) {
            int i3 = i + 1;
            if (CommonAdDataBaseUtils.LJJJJJL(videoItemParams.getEventType())) {
                i3 = C0Y1L.LIZIZ().LJFF + 1;
            }
            c21615119bmLJ.LJII(i2, i3);
        }
        Aweme aweme = videoItemParams.getAweme();
        if (z2 && aweme != null && AwemeRawAdExtensions.LIZIZ(aweme) != null) {
            if (aweme.getVideo() != null && aweme.getVideo().getPlayAddr() != null) {
                z = !TextUtils.isEmpty(aweme.getVideo().getPlayAddr().getaK());
            } else {
                z = false;
            }
            boolean zLJJJ = CommonAdDataBaseUtils.LJJJ(aweme);
            if (z && zLJJJ) {
                long jCurrentTimeMillis = System.currentTimeMillis() - c1666750tMk.p;
                if (!TextUtils.isEmpty(c1666750tMk.o) && c1666750tMk.o.equals(aweme.getAid()) && c1666750tMk.p > 0 && jCurrentTimeMillis >= 0 && jCurrentTimeMillis <= 200 && AwemeRawAdExtensions.LIZIZ(aweme) != null) {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("ad_id", AwemeRawAdExtensions.LIZIZ(aweme).getAdId());
                        jSONObject.put("cid", AwemeRawAdExtensions.LIZIZ(aweme).getCreativeIdStr());
                        jSONObject.put("play_times", i);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla10.fee243", "motopvenc1pltwi1", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    TerminalMonitor.monitorStatusRate("topview_encrypt_video_play_twice", 1, jSONObject);
                }
                c1666750tMk.p = System.currentTimeMillis();
                c1666750tMk.o = aweme.getAid();
                return null;
            }
        }
        c1666750tMk.o = "";
        c1666750tMk.p = 0L;
        return null;
    }
}
