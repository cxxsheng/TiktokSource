package Y;

import X.AbstractC20793016Ib;
import X.C1311660k81;
import X.C1312800k9r;
import X.C1972707hK;
import X.InterfaceC1309030k3m;
import com.bytedance.ott.cast.entity.play.PlayInfo;
import com.bytedance.ott.cast.entity.play.PlayState;
import com.bytedance.ott.cast.entity.play.ResolutionInfo;
import com.bytedance.ott.sourceui.api.CastSourceUIManager;
import com.bytedance.ott.sourceui.api.common.interfaces.IGetPlayInfoCallback;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.metrics.EnterMusicDetailEvent;
import com.ss.android.ugc.aweme.metrics.LikeVideoEvent;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.teen.TeenAlbumInfo;
import com.ss.android.ugc.aweme.teen.commonfeed.api.mob.MobParams;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public class AObjectS746S0100000_28 implements Function2 {
    public final int $t;
    public Object l0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            default:
                return null;
        }
    }

    public AObjectS746S0100000_28(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final Object invoke$0(AObjectS746S0100000_28 aObjectS746S0100000_28, Object obj, Object obj2) {
        ((AbstractC20793016Ib) aObjectS746S0100000_28.l0).LIZLLL((String) obj, (String) obj2);
        return null;
    }

    public static final Object invoke$1(AObjectS746S0100000_28 aObjectS746S0100000_28, Object obj, Object obj2) {
        ((LikeVideoEvent) aObjectS746S0100000_28.l0).LIZLLL((String) obj, (String) obj2);
        return null;
    }

    public static final Object invoke$2(AObjectS746S0100000_28 aObjectS746S0100000_28, Object obj, Object obj2) {
        ((EnterMusicDetailEvent) aObjectS746S0100000_28.l0).LIZLLL((String) obj, (String) obj2);
        return Unit.INSTANCE;
    }

    public static final Object invoke$4(AObjectS746S0100000_28 aObjectS746S0100000_28, Object obj, Object obj2) {
        ((IGetPlayInfoCallback) aObjectS746S0100000_28.l0).error(((Number) obj).intValue(), (String) obj2);
        return Unit.INSTANCE;
    }

    public static final Object invoke$3(AObjectS746S0100000_28 aObjectS746S0100000_28, Object obj, Object obj2) throws JSONException {
        String desc;
        long jValueOf;
        String requestId;
        String albumId;
        int duration;
        HashMap<String, String> extraMob;
        User author;
        TeenAlbumInfo teenAlbumInfo;
        InterfaceC1309030k3m interfaceC1309030k3m;
        String url = (String) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(url, "url");
        String uid = null;
        PlayInfo playInfoLIZ = PlayInfo.Companion.LIZ(PlayInfo.LJIJJ, url, null, null, 30);
        C1312800k9r.a.getClass();
        playInfoLIZ.setVideoId(C1311660k81.LIZIZ(C1312800k9r.f));
        Aweme aweme = C1312800k9r.f;
        if (aweme != null) {
            desc = aweme.getDesc();
        } else {
            desc = null;
        }
        playInfoLIZ.setTitle(desc);
        WeakReference<InterfaceC1309030k3m> weakReference = C1312800k9r.d;
        if (weakReference != null && (interfaceC1309030k3m = weakReference.get()) != null) {
            jValueOf = Long.valueOf(interfaceC1309030k3m.getCurPosition());
        } else {
            jValueOf = 0L;
        }
        playInfoLIZ.setStartPosition(jValueOf);
        JSONObject jSONObject = new JSONObject();
        Aweme aweme2 = C1312800k9r.f;
        if (aweme2 != null) {
            requestId = aweme2.getRequestId();
        } else {
            requestId = null;
        }
        jSONObject.put("impr_id", requestId);
        jSONObject.put("log_pb", C1972707hK.LIZ.LIZIZ(requestId));
        jSONObject.put("enter_from", C1312800k9r.h);
        jSONObject.put("group_id", C1311660k81.LIZIZ(C1312800k9r.f));
        Aweme aweme3 = C1312800k9r.f;
        if (aweme3 != null && (teenAlbumInfo = aweme3.teenAlbumInfo) != null) {
            albumId = teenAlbumInfo.getAlbumId();
        } else {
            albumId = null;
        }
        jSONObject.put("album_id", albumId);
        Aweme aweme4 = C1312800k9r.f;
        if (aweme4 != null && (author = aweme4.getAuthor()) != null) {
            uid = author.getUid();
        }
        jSONObject.put("author_id", uid);
        jSONObject.put("is_screen_cast", CastSourceUIManager.INSTANCE.isCasting() ? 1 : 0);
        jSONObject.put("scene_id", 103);
        MobParams mobParams = C1312800k9r.i;
        if (mobParams != null && (extraMob = mobParams.getExtraMob()) != null) {
            for (Map.Entry<String, String> entry : extraMob.entrySet()) {
                jSONObject.put(entry.getKey(), entry.getValue());
            }
        }
        playInfoLIZ.setLogExtra(jSONObject);
        C1312800k9r.a.getClass();
        Video video = C1312800k9r.g;
        boolean z = false;
        if (video != null) {
            duration = video.getDuration();
        } else {
            duration = 0;
        }
        playInfoLIZ.setDuration(duration);
        if (CastSourceUIManager.INSTANCE.getPlayState() == PlayState.COMPLETE) {
            z = true;
        }
        playInfoLIZ.setAutoPlay(z);
        playInfoLIZ.setUrlExpire(iIntValue);
        Iterator<T> it = playInfoLIZ.getResolutionInfoList().iterator();
        while (it.hasNext()) {
            ((ResolutionInfo) it.next()).setUrlExpire(iIntValue);
        }
        ((IGetPlayInfoCallback) aObjectS746S0100000_28.l0).setPlayInfo(playInfoLIZ);
        return Unit.INSTANCE;
    }
}
