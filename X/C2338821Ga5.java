package X;

import android.content.Context;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.Surface;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.Forest;
import com.bytedance.forest.chain.fetchers.BuiltinFetcher;
import com.bytedance.forest.model.RequestOperation;
import com.bytedance.forest.model.RequestParams;
import com.bytedance.forest.model.Response;
import com.bytedance.forest.model.Scene;
import com.bytedance.ies.bullet.forest.ForestLoader;
import com.bytedance.ies.bullet.kit.web.SSWebView;
import com.bytedance.lynx.webview.glue.TTWebViewPlugin;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1Ga5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2338821Ga5 extends TTWebViewPlugin {
    public final Context LIZIZ;
    public MediaPlayer LIZJ;
    public final SSWebView LIZLLL;
    public String LJ;
    public long LJFF;
    public String LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;

    @Override // com.bytedance.lynx.webview.glue.TTWebViewPlugin
    public final Object get(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return null;
    }

    public C2338821Ga5(Object obj) {
        Context context;
        SSWebView sSWebView;
        String str;
        super(obj);
        Object objQuery = query("context");
        if (objQuery instanceof Context) {
            context = (Context) objQuery;
        } else {
            context = null;
        }
        this.LIZIZ = context;
        Object objQuery2 = query("containerView");
        if (objQuery2 instanceof SSWebView) {
            sSWebView = (SSWebView) objQuery2;
        } else {
            sSWebView = null;
        }
        this.LIZLLL = sSWebView;
        Object objQuery3 = query("attributes");
        if ((objQuery3 instanceof String) && (str = (String) objQuery3) != null) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                this.LJI = jSONObject.optString("src");
                this.LJII = jSONObject.optBoolean("loop");
                this.LJ = jSONObject.optString("tt-embed-id");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.ann.bu.abi.ext5.VideoPlugin", "parseAttributes", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public final void LIZLLL(String str, JSONObject jSONObject) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        if (jSONObject == null || (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)) == null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
        }
        SSWebView sSWebView = this.LIZLLL;
        if (sSWebView != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("window._mix_render_core_._event_delegate_.dispatchEvent('");
            sb.append(this.LJ);
            sb.append("', '");
            sb.append(str);
            sb.append("', ");
            sb.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            sb.append(')');
            sSWebView.evaluateJavascript(StringBuilderCache.release(sb), null);
        }
    }

    @Override // com.bytedance.lynx.webview.glue.TTWebViewPlugin
    public final boolean execute(String command, Bundle data) throws Throwable {
        Surface surface;
        Response responseExecute;
        Intrinsics.checkNotNullParameter(command, "command");
        Intrinsics.checkNotNullParameter(data, "data");
        int iHashCode = command.hashCode();
        if (iHashCode != 422260814) {
            if (iHashCode != 1120433643) {
                if (iHashCode != 1557372922 || !command.equals("destroy")) {
                    return false;
                }
                MediaPlayer mediaPlayer = this.LIZJ;
                if (mediaPlayer != null) {
                    mediaPlayer.reset();
                    mediaPlayer.release();
                }
                this.LIZJ = null;
            } else {
                if (!command.equals("setSurface")) {
                    return false;
                }
                Parcelable parcelable = data.getParcelable("surface");
                if ((parcelable instanceof Surface) && (surface = (Surface) parcelable) != null) {
                    this.LJFF = System.currentTimeMillis();
                    this.LJIIIIZZ = false;
                    MediaPlayer mediaPlayer2 = this.LIZJ;
                    if (mediaPlayer2 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_MediaPlayerLancet_stop(mediaPlayer2);
                    }
                    MediaPlayer mediaPlayer3 = this.LIZJ;
                    if (mediaPlayer3 == null) {
                        mediaPlayer3 = new MediaPlayer();
                    }
                    this.LIZJ = mediaPlayer3;
                    mediaPlayer3.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: X.1FI0
                        @Override // android.media.MediaPlayer.OnPreparedListener
                        public final void onPrepared(MediaPlayer mediaPlayer4) throws IllegalStateException {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_MediaPlayerLancet_start(mediaPlayer4);
                        }
                    });
                    mediaPlayer3.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: X.1Ga9
                        @Override // android.media.MediaPlayer.OnErrorListener
                        public final boolean onError(MediaPlayer mediaPlayer4, int i, int i2) throws JSONException {
                            C2338821Ga5 c2338821Ga5 = this.a;
                            c2338821Ga5.getClass();
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("what", i);
                            jSONObject.put(MiPushMessage.KEY_EXTRA, i2);
                            c2338821Ga5.LIZLLL("onVideoError", jSONObject);
                            return true;
                        }
                    });
                    mediaPlayer3.setOnInfoListener(new MediaPlayer.OnInfoListener() { // from class: X.1Ga7
                        @Override // android.media.MediaPlayer.OnInfoListener
                        public final boolean onInfo(MediaPlayer mediaPlayer4, int i, int i2) throws JSONException {
                            if (i == 3) {
                                C2338821Ga5 c2338821Ga5 = this.a;
                                c2338821Ga5.getClass();
                                JSONObject jSONObject = new JSONObject();
                                jSONObject.put(BuiltinFetcher.BUILTIN_DIR, c2338821Ga5.LJIIIIZZ);
                                jSONObject.put("first_frame", System.currentTimeMillis() - c2338821Ga5.LJFF);
                                c2338821Ga5.LIZLLL("onVideoStart", jSONObject);
                                return true;
                            }
                            return true;
                        }
                    });
                    mediaPlayer3.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: X.1GaA
                        @Override // android.media.MediaPlayer.OnCompletionListener
                        public final void onCompletion(MediaPlayer mediaPlayer4) {
                            this.a.LIZLLL("onVideoEnd", null);
                        }
                    });
                    try {
                        String str = this.LJI;
                        if (str != null) {
                            Forest forest = ForestLoader.INSTANCE.getDefault();
                            if (forest != null) {
                                RequestParams requestParams = new RequestParams(Scene.WEB_CHILD_RESOURCE);
                                requestParams.setDisableCdn(true);
                                requestParams.LIZLLL = false;
                                RequestOperation requestOperationCreateSyncRequest = forest.createSyncRequest(str, requestParams);
                                if (requestOperationCreateSyncRequest != null && (responseExecute = requestOperationCreateSyncRequest.execute()) != null) {
                                    if (responseExecute.isSucceed()) {
                                        this.LJIIIIZZ = true;
                                    }
                                    String filePath = responseExecute.getFilePath();
                                    if (filePath != null) {
                                        str = filePath;
                                    }
                                }
                            }
                            Context context = this.LIZIZ;
                            if (context != null) {
                                mediaPlayer3.setDataSource(context, Uri.parse(str));
                            }
                        }
                    } catch (IOException e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.ann.bu.abi.ext5.VideoPlugin", "st", "java/io/IOException", ProfileManager.VERSION);
                    }
                    mediaPlayer3.setLooping(this.LJII);
                    mediaPlayer3.setSurface(surface);
                    mediaPlayer3.prepareAsync();
                }
            }
            return true;
        }
        command.equals("needKeepPlugin");
        return false;
    }
}
