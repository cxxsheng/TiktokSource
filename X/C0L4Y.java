package X;

import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import io.reactivex.disposables.Disposable;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0L4Y, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0L4Y extends C1363370lTQ {
    public final String c;
    public int d;
    public Disposable e;
    public Disposable f;
    public String g;
    public String h;
    public int i;
    public int j;
    public Integer k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public long f1642m;
    public final MutableLiveData<Boolean> n;
    public final MutableLiveData<Integer> o;
    public final MutableLiveData<C519850KKe> p;

    public C0L4Y() {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.c = string;
        this.n = new MutableLiveData<>();
        this.o = new MutableLiveData<>();
        this.p = new MutableLiveData<>();
    }

    public final void Yk1(String method) {
        Intrinsics.checkNotNullParameter(method, "method");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("exit_method", method);
        String str = this.g;
        if (str == null) {
            str = "";
        }
        eventMapBuilderNewBuilder.appendParam("from_playlist_id", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("playlist_video_auto_produce_exit", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.dsp.playlist.detail.MusicPlaylistVideoDownloadViewModel", "com.ss.android.ugc.aweme.dsp.playlist.detail.MusicPlaylistVideoDownloadViewModel", "logPlaylistProductExit", "(Ljava/lang/String;)V", "0");
    }
}
