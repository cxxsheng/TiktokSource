package X;

import android.content.Context;
import android.graphics.Point;
import com.GlobalProxyLancet;
import com.bytedance.ies.cutsame.util.FileUtils;
import com.ss.android.ugc.cut_ui_impl.process.clip.view.VideoFrameHelper$loadVideoCache$1;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;

/* renamed from: X.0bLl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C974220bLl implements CoroutineScope {
    public final String a;
    public final int b;
    public final int c;
    public final int d;
    public final Point e;
    public final Point f;
    public final C974170bLg g;
    public final Function1<Boolean, Unit> h;
    public final CoroutineDispatcher i;

    @Override // kotlinx.coroutines.CoroutineScope
    public final CoroutineContext getCoroutineContext() {
        return this.i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C974220bLl(Context context, String mediaPath, int i, int i2, int i3, Point frameSize, Point videoSize, C974170bLg frameCache, Function1<? super Boolean, Unit> needRefresh) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mediaPath, "mediaPath");
        Intrinsics.checkNotNullParameter(frameSize, "frameSize");
        Intrinsics.checkNotNullParameter(videoSize, "videoSize");
        Intrinsics.checkNotNullParameter(frameCache, "frameCache");
        Intrinsics.checkNotNullParameter(needRefresh, "needRefresh");
        this.a = mediaPath;
        this.b = i;
        this.c = i2;
        this.d = i3;
        this.e = frameSize;
        this.f = videoSize;
        this.g = frameCache;
        this.h = needRefresh;
        this.i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
        C1113830eyw.LIZ("VideoFrameHelper", "init");
        FileUtils.LIZ.getClass();
        if (FileUtils.LJFF(context, mediaPath)) {
            BuildersKt__Builders_commonKt.launch$default(this, null, null, new VideoFrameHelper$loadVideoCache$1(this, null), 3, null);
        }
    }
}
