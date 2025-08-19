package X;

import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.videoview.urlselector.Output;
import com.ss.android.ugc.playerkit.videoview.urlselector.VideoUrlHook;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ceS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1024250ceS implements VideoUrlHook {
    public VideoUrlHook a;

    @Override // com.ss.android.ugc.playerkit.videoview.urlselector.VideoUrlHook
    public final /* synthetic */ boolean LIZIZ() {
        return VideoUrlHook.CC.$default$isEnableOnRetry(this);
    }

    @Override // com.ss.android.ugc.playerkit.videoview.urlselector.VideoUrlHook
    public final /* synthetic */ boolean hookBeforeSelect() {
        return VideoUrlHook.CC.$default$hookBeforeSelect(this);
    }

    @Override // com.ss.android.ugc.playerkit.videoview.urlselector.VideoUrlHook
    public final String getName() {
        String name;
        VideoUrlHook videoUrlHook = this.a;
        if (videoUrlHook == null || (name = videoUrlHook.getName()) == null) {
            return "VideoLocalUrlHookProxy";
        }
        return name;
    }

    @Override // com.ss.android.ugc.playerkit.videoview.urlselector.VideoUrlHook
    public final boolean isValid() {
        VideoUrlHook videoUrlHook = this.a;
        if (videoUrlHook != null) {
            return videoUrlHook.isValid();
        }
        return true;
    }

    @Override // com.ss.android.ugc.playerkit.videoview.urlselector.VideoUrlHook
    public final Output process(VideoUrlHook.Chain chain) {
        Output outputProcess;
        Intrinsics.checkNotNullParameter(chain, "chain");
        if (PlayerSettingCenter.getVideoLocalUrlHookProxyOpt().booleanValue()) {
            VideoUrlHook videoUrlHook = this.a;
            if (videoUrlHook == null) {
                return chain.proceed(chain.input());
            }
            return videoUrlHook.process(chain);
        }
        VideoUrlHook videoUrlHook2 = this.a;
        if (videoUrlHook2 == null || (outputProcess = videoUrlHook2.process(chain)) == null) {
            return chain.proceed(chain.input());
        }
        return outputProcess;
    }
}
