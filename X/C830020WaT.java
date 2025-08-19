package X;

import Y.ACListenerS33S0200000_20;
import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.util.TypedValue;
import android.view.View;
import androidx.appcompat.widget.AppCompatSeekBar;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.ugc.aweme.PlayProgressStruct;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* renamed from: X.0WaT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public class C830020WaT extends RecyclerView.ViewHolder {
    public Aweme a;
    public final String b;
    public final SmartImageView c;
    public final AppCompatSeekBar d;
    public final DuxImageView e;
    public final String f;
    public final String g;
    public final /* synthetic */ C830070WaY h;

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onAddWatchLaterEvent(C565170LzM event) {
        String aid;
        Aweme aweme;
        long j;
        Intrinsics.checkNotNullParameter(event, "event");
        String str = this.b;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ViewHolder.onAddWatchLaterEvent(): event = ");
        sb.append(event);
        sb.append(", currentAweme aid = ");
        Aweme aweme2 = this.a;
        String aid2 = null;
        if (aweme2 != null) {
            aid = aweme2.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        CrashlyticsWrapper.log(str, StringBuilderCache.release(sb));
        String str2 = event.LIZ;
        Aweme aweme3 = this.a;
        if (aweme3 != null) {
            aid2 = aweme3.getAid();
        }
        if (Intrinsics.areEqual(str2, aid2) && event.LIZLLL && (aweme = this.a) != null) {
            PlayProgressStruct playProgressStruct = aweme.playProgress;
            if (playProgressStruct != null) {
                j = playProgressStruct.playProgress;
            } else {
                j = 0;
            }
            int i = (int) j;
            AppCompatSeekBar appCompatSeekBar = this.d;
            if (appCompatSeekBar != null) {
                appCompatSeekBar.setProgress(i);
            }
        }
    }

    public void bind(Aweme aweme) {
        UrlModel cover;
        String str;
        int duration;
        long j;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.a = aweme;
        Video video = aweme.getVideo();
        if (video != null) {
            cover = video.getCover();
        } else {
            cover = null;
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(cover));
        lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.RGB_565);
        CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
        builderNewBuilder.cornersRadius(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        lightenImageRequestBuilderLoad.circle(builderNewBuilder.build());
        lightenImageRequestBuilderLoad.intoImageView(this.c);
        String str2 = this.b;
        C849860XFl c849860XFl = this.h.c;
        if (c849860XFl == null || (str = c849860XFl.LIZJ) == null) {
            str = "watch_later";
        }
        C0WY7.LIZ(lightenImageRequestBuilderLoad, str2, str);
        lightenImageRequestBuilderLoad.display(new DummyImageDisplayListener() { // from class: X.0WaG
            @Override // com.bytedance.lighten.core.listener.DummyImageDisplayListener, com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onStart(Uri uri, View view) {
            }

            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onFailed(Uri uri, View view, Throwable th) {
                DuxImageView duxImageView = this.LIZIZ.e;
                if (duxImageView != null) {
                    duxImageView.setVisibility(8);
                }
            }

            @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
            public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
                DuxImageView duxImageView = this.LIZIZ.e;
                if (duxImageView != null) {
                    duxImageView.setVisibility(0);
                }
            }
        });
        Video video2 = aweme.getVideo();
        if (video2 != null) {
            duration = video2.getDuration();
        } else {
            duration = 0;
        }
        PlayProgressStruct playProgressStruct = aweme.playProgress;
        if (playProgressStruct != null) {
            j = playProgressStruct.playProgress;
        } else {
            j = 0;
        }
        int i = (int) j;
        AppCompatSeekBar appCompatSeekBar = this.d;
        if (appCompatSeekBar != null) {
            appCompatSeekBar.setMax(duration);
        }
        AppCompatSeekBar appCompatSeekBar2 = this.d;
        if (appCompatSeekBar2 != null) {
            appCompatSeekBar2.setProgress(i);
        }
        AppCompatSeekBar appCompatSeekBar3 = this.d;
        if (appCompatSeekBar3 != null) {
            appCompatSeekBar3.setEnabled(false);
        }
        AppCompatSeekBar appCompatSeekBar4 = this.d;
        if (appCompatSeekBar4 != null) {
            appCompatSeekBar4.setThumb(null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C830020WaT(C830070WaY c830070WaY, View itemView) {
        String str;
        Map<String, Object> map;
        String str2;
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.h = c830070WaY;
        this.b = "WatchLaterViewBinder";
        this.c = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.fca);
        this.d = (AppCompatSeekBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.fc1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.fc__res_0x7f0a2733);
        this.e = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.fc8);
        C849860XFl c849860XFl = c830070WaY.c;
        this.f = (c849860XFl == null || (str2 = c849860XFl.LIZJ) == null) ? "watch_later_plus" : str2;
        Object obj = null;
        if (c849860XFl != null && (map = c849860XFl.LJ) != null) {
            obj = map.get(MiPushMessage.KEY_TITLE);
        }
        this.g = (!(obj instanceof String) || (str = (String) obj) == null) ? "稍后再看" : str;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS33S0200000_20(c830070WaY, this, 88));
    }
}
