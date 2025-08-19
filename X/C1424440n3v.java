package X;

import android.os.Handler;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.FileUtils;
import com.bytedance.android.live.core.utils.GlobalHandler;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.LiveAnchorMusicEffectTaskManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0n3v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1424440n3v implements InterfaceC1424080n3L {
    public final String LIZ;
    public final String LIZIZ;
    public boolean LIZJ;
    public JSONObject LIZLLL;

    @Override // X.InterfaceC1424080n3L
    public final boolean isFinished() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC1424080n3L
    public final Map<String, Object> getResult() {
        Map<String, Object> mapMutableMapOf;
        JSONObject jSONObject = this.LIZLLL;
        if (jSONObject == null || (mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to(this.LIZIZ, jSONObject))) == null) {
            return new LinkedHashMap();
        }
        return mapMutableMapOf;
    }

    public C1424440n3v(String urlPath) {
        Intrinsics.checkNotNullParameter(urlPath, "urlPath");
        this.LIZ = urlPath;
        this.LIZIZ = "beats";
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.0n3x] */
    @Override // X.InterfaceC1424080n3L
    public final void LIZ(final C1424090n3M callBack) {
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        C0POS.LIZ(this.LIZ, new C0POV() { // from class: X.0n3x
            @Override // X.C0POV
            public final void onFail(String fileName, String path) {
                Intrinsics.checkNotNullParameter(fileName, "fileName");
                Intrinsics.checkNotNullParameter(path, "path");
                this.LIZ.LIZJ = true;
                callBack.onFinish();
            }

            @Override // X.C0POV
            public final void LIZ(String fileName, final String path) throws Throwable {
                Intrinsics.checkNotNullParameter(fileName, "fileName");
                Intrinsics.checkNotNullParameter(path, "path");
                String fromFile = FileUtils.readFromFile(new File(path));
                try {
                    this.LIZ.LIZLLL = new JSONObject(fromFile);
                    Handler handlerLIZIZ = GlobalHandler.LIZIZ();
                    final C1424440n3v c1424440n3v = this.LIZ;
                    final InterfaceC1424100n3N interfaceC1424100n3N = callBack;
                    handlerLIZIZ.post(new Runnable() { // from class: X.0n3u
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C1424440n3v c1424440n3v2 = c1424440n3v;
                            c1424440n3v2.LIZJ = true;
                            c1424440n3v2.getClass();
                            interfaceC1424100n3N.onFinish();
                            ((ArrayList) LiveAnchorMusicEffectTaskManager.LIZLLL).add(path);
                        }
                    });
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.li.ch.vie2.to.LiveAnchorMusicEffectTaskManager$BeatTask$run$1", "onSucceed", "java/lang/Throwable", ProfileManager.VERSION);
                    ALogger.e("LiveAnchorMusicEffect", th);
                }
            }
        }, null, 4);
    }
}
