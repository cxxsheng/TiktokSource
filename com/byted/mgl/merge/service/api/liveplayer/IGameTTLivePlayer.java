package com.byted.mgl.merge.service.api.liveplayer;

import android.graphics.Point;
import android.view.Surface;
import com.byted.mgl.merge.service.api.liveplayer.listener.IGameTTLivePlayerListener;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public interface IGameTTLivePlayer {

    public enum PlayerState {
        INIT,
        FETCHING,
        PREPARED,
        PLAYING,
        STALLING,
        STOPPED,
        COMPLETED,
        ERROR,
        STREAM_DRY_UP,
        REQUEST_PLAY_URL_ERROR
    }

    PlayerState getPlayState();

    Point getVideoSize();

    boolean isPlaying();

    void muted(boolean z);

    void pause();

    void play();

    void release();

    void reset();

    void setDataSource(String str, Map<String, String> map, JSONObject jSONObject);

    void setListener(IGameTTLivePlayerListener iGameTTLivePlayerListener);

    void setSurface(Surface surface);

    void stop();

    /* loaded from: classes43.dex */
    public static final class DisplayMode {
        public final Orientation displayOrientation;
        public final ObjectFit objectFit;

        public final Orientation getDisplayOrientation() {
            return this.displayOrientation;
        }

        public final ObjectFit getObjectFit() {
            return this.objectFit;
        }

        public DisplayMode(ObjectFit objectFit, Orientation displayOrientation) {
            Intrinsics.checkNotNullParameter(objectFit, "objectFit");
            Intrinsics.checkNotNullParameter(displayOrientation, "displayOrientation");
            this.objectFit = objectFit;
            this.displayOrientation = displayOrientation;
        }
    }

    public static final class LiveError {
        public final int code;
        public final String info;
        public final String message;

        public final int getCode() {
            return this.code;
        }

        public final String getInfo() {
            return this.info;
        }

        public final String getMessage() {
            return this.message;
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("LivePlayer_Error{code: ");
            sb.append(this.code);
            sb.append(", msg: ");
            sb.append(this.message);
            sb.append(", info: ");
            sb.append(this.info);
            sb.append("}.");
            return StringBuilderCache.release(sb);
        }

        public LiveError(int i, String str, String str2) {
            this.code = i;
            this.message = str;
            this.info = str2;
        }
    }

    /* loaded from: classes43.dex */
    public enum ObjectFit {
        CONTAIN("contain"),
        FILLCROP("fillCrop");

        public final String value;

        public final String getValue() {
            return this.value;
        }

        ObjectFit(String str) {
            this.value = str;
        }
    }

    /* loaded from: classes43.dex */
    public enum Orientation {
        VERTICAL("vertical"),
        HORIZONTAL("horizontal");

        public final String value;

        public final String getValue() {
            return this.value;
        }

        Orientation(String str) {
            this.value = str;
        }
    }
}
