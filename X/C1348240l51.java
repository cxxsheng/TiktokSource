package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.sdk.webview.DMTJsBridge;
import com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0l51, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1348240l51 extends BaseCommonJavaMethod {
    public static final String a = C1348240l51.class.getSimpleName();

    @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public C1348240l51() {
        EventBusWrapper.register(this);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C1348240l51(DMTJsBridge dMTJsBridge) {
        IESJsBridge iesJsBridge;
        if (dMTJsBridge != null) {
            iesJsBridge = dMTJsBridge.getIesJsBridge();
        } else {
            iesJsBridge = null;
        }
        super(iesJsBridge);
        EventBusWrapper.register(this);
    }

    @Subscribe
    public final void onCollectStatusChanged(C1335550kkY event) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        String str = event.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(a);
        sb.append('_');
        sb.append(hashCode());
        if (Intrinsics.areEqual(str, StringBuilderCache.release(sb))) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("music_id", event.LIZIZ.getMusicId());
        jSONObject.put("collect_stat", event.LIZ);
        sendEvent("H5_musicCollectStatusChange", jSONObject, 3);
    }

    @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
    public final void handle(JSONObject jSONObject, BaseCommonJavaMethod.IReturn iReturn) {
        if (jSONObject == null) {
            if (iReturn != null) {
                iReturn.onFailed(-1, "get param fail");
                return;
            }
            return;
        }
        String strOptString = jSONObject.optString("music_id", "");
        int iOptInt = jSONObject.optInt("collect_stat", -1);
        Intrinsics.checkNotNull(strOptString);
        int i = 0;
        if (strOptString.length() != 0 && iOptInt != -1) {
            if (iOptInt == 1) {
                i = 1;
            }
            try {
                MusicModel musicModel = new MusicModel();
                musicModel.setMusicId(strOptString);
                Music music = new Music();
                music.setMid(strOptString);
                musicModel.setMusic(music);
                C1335550kkY c1335550kkY = new C1335550kkY(i, musicModel);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(a);
                sb.append('_');
                sb.append(hashCode());
                c1335550kkY.LIZJ = StringBuilderCache.release(sb);
                EventBusWrapper.post(c1335550kkY);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.web.j.onm", "nomucol1cha1", "java/lang/Throwable", ProfileManager.VERSION);
            }
            if (iReturn != null) {
                iReturn.onSuccess(null);
                return;
            }
            return;
        }
        if (iReturn != null) {
            iReturn.onFailed(-1, "param illegal");
        }
    }
}
