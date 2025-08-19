package X;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.livesdk.chatroom.vs_base.base.model.ReplayRoomState;
import com.bytedance.android.livesdk.chatroom.vs_base.base.util.ReplayRoomFragmentScopeUtil;
import com.bytedance.android.livesdk.chatroom.vs_base.base.view.dialog.ReplayDialog;
import com.bytedance.android.livesdk.chatroom.vs_base.session.video.ReplayVideoMetrics;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.071I, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C071I {
    public final Context LIZ;
    public long LIZIZ;
    public String LIZJ;
    public final DataCenter LIZLLL;
    public final LifecycleOwner LJ;
    public Bundle LJFF;
    public Function0<? extends Fragment> LJI;
    public ReplayRoomState LJII;
    public C071J LJIIIIZZ;
    public final C18365071c LJIIIZ;
    public final ReplayVideoMetrics LJIIJ;
    public Episode LJIIJJI;
    public boolean LJIIL;
    public final List<String> LJIILIIL;
    public final List<String> LJIILJJIL;
    public int LJIILL;
    public boolean LJIILLIIL;
    public boolean LJIIZILJ;
    public boolean LJIJ;
    public boolean LJIJI;
    public boolean LJIJJ;
    public String LJIJJLI;
    public String LJIL;
    public String LJJ;
    public C071U LJJI;
    public C071U LJJIFFI;
    public ReplayDialog LJJII;

    public final void LIZ(ReplayRoomState replayRoomState) {
        Intrinsics.checkNotNullParameter(replayRoomState, "<set-?>");
        this.LJII = replayRoomState;
    }

    public final void LIZIZ(Episode episode) {
        String playVideoModel;
        boolean z;
        InterfaceC1711406gH interfaceC1711406gHLIZIZ = ReplayRoomFragmentScopeUtil.LIZIZ();
        if (interfaceC1711406gHLIZIZ != null) {
            if (episode != null && episode.style == 2) {
                z = true;
            } else {
                z = false;
            }
            interfaceC1711406gHLIZIZ.LJII(true ^ z);
        }
        Episode episode2 = this.LJIIJJI;
        if (episode2 != null) {
            playVideoModel = episode2.getPlayVideoModel();
        } else {
            playVideoModel = null;
        }
        this.LJIL = playVideoModel;
        this.LJIIJJI = episode;
    }

    public final boolean LIZJ(Bundle bundle) {
        if (this.LIZIZ <= 0 && !C280530AsK.LIZIZ(this.LIZJ) && bundle != null) {
            if (bundle.containsKey("live.intent.extra.ITEM_ID")) {
                this.LIZIZ = bundle.getLong("live.intent.extra.ITEM_ID", 0L);
            }
            if (bundle.containsKey("live.intent.extra.USER_ID")) {
                this.LIZJ = UserIdCompat.Companion.readUidStrFromBundle(bundle, "live.intent.extra.USER_ID", "0");
            }
            if (bundle.containsKey("enter_from_user_id")) {
                C071J c071j = this.LJIIIIZZ;
                bundle.getLong("enter_from_user_id", 0L);
                c071j.getClass();
            }
            if (bundle.containsKey("live.SCREEN_ORIENTATION")) {
                this.LJIILL = bundle.getInt("live.SCREEN_ORIENTATION");
            }
            this.LJFF = bundle;
            return true;
        }
        return false;
    }

    public C071I(Context context, long j, String userId, DataCenter dataCenter, LifecycleOwner lifecycleOwner, Bundle extra) {
        ReplayRoomState replayRoomState;
        String cachedVideoId;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(extra, "extra");
        this.LIZ = context;
        this.LIZIZ = j;
        this.LIZJ = userId;
        this.LIZLLL = dataCenter;
        this.LJ = lifecycleOwner;
        this.LJFF = extra;
        if (j == 0 && !C280530AsK.LIZIZ(userId)) {
            replayRoomState = ReplayRoomState.IDLE;
        } else {
            replayRoomState = ReplayRoomState.INITIALIZED;
        }
        this.LJII = replayRoomState;
        this.LJIIIIZZ = new C071J(this.LJFF);
        C18365071c c18365071c = new C18365071c();
        this.LJIIIZ = c18365071c;
        this.LJIIJ = new ReplayVideoMetrics(this, c18365071c);
        List<String> stringArrayList = this.LJFF.getStringArrayList("live.intent.extra.BG_URLS");
        this.LJIILIIL = stringArrayList == null ? CollectionsKt__CollectionsKt.emptyList() : stringArrayList;
        List<String> stringArrayList2 = this.LJFF.getStringArrayList("live.intent.extra.VS_EPISODE_COVER_URL");
        this.LJIILJJIL = stringArrayList2 == null ? CollectionsKt__CollectionsKt.emptyList() : stringArrayList2;
        this.LJIILL = this.LJFF.getInt("live.intent.extra.SCREEN_ORIENTATION", 1);
        this.LJIILLIIL = this.LJFF.getBoolean("live.intent.extra.VS_SHARE_VIDEO_VIEW");
        InterfaceC1725306iW interfaceC1725306iWLIZ = C1739306km.LIZ();
        if (interfaceC1725306iWLIZ != null) {
            cachedVideoId = interfaceC1725306iWLIZ.getCachedVideoId(this.LIZIZ);
        } else {
            cachedVideoId = null;
        }
        this.LJIJJLI = cachedVideoId;
        this.LJIL = this.LJFF.getString("live.intent.extra.VIDEO_MODEL");
        this.LJJ = this.LJFF.getString("live.intent.extra.VS_VIDEO_ID");
        if (this.LJIIIIZZ.LJIIL && C280530AsK.LIZIZ(this.LIZJ)) {
            this.LIZIZ = 0L;
        }
    }
}
