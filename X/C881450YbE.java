package X;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.detail.model.VideoViewLocation;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YbE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C881450YbE {
    public static final /* synthetic */ int LIZ = 0;

    public static VideoViewLocation LIZIZ(C0YD0 c0yd0, Aweme aweme) {
        WeakReference<View> weakReference;
        View view;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (C013N.LIZ && c0yd0 != null && (weakReference = c0yd0.LJ) != null && (view = weakReference.get()) != null) {
            return LIZ(view, aweme, false);
        }
        return null;
    }

    public static VideoViewLocation LIZ(View view, Aweme aweme, boolean z) {
        int width;
        int height;
        FragmentActivity fragmentActivity;
        int i;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (!C013N.LIZ || aweme.isLive() || aweme.isImage() || aweme.isMultiImage()) {
            return null;
        }
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
        Video video = aweme.getVideo();
        boolean z2 = false;
        if (video != null) {
            width = video.getWidth();
        } else {
            width = 0;
        }
        Video video2 = aweme.getVideo();
        if (video2 != null) {
            height = video2.getHeight();
        } else {
            height = 0;
        }
        float height2 = view.getHeight() / view.getWidth();
        if (height / width < 1.0f && height2 > 1.0f) {
            return null;
        }
        VideoViewLocation videoViewLocation = new VideoViewLocation();
        videoViewLocation.x = iArr[0];
        videoViewLocation.y = iArr[1];
        videoViewLocation.width = view.getWidth();
        videoViewLocation.height = view.getHeight();
        videoViewLocation.aid = aweme.getAid();
        int screenWidth = UIUtils.getScreenWidth(view.getContext());
        if (!C013O.LIZ || !z || (i = iArr[0]) < 0 || i + view.getWidth() > screenWidth) {
            z2 = true;
        }
        videoViewLocation.oneOff = z2;
        videoViewLocation.transitionDuration = C179000fh.LIZ;
        VideoViewLocation.aweme = aweme;
        videoViewLocation.token = System.currentTimeMillis();
        Context context = view.getContext();
        if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
            ((C880960YaR) ViewModelProviders.of(fragmentActivity).get(C880960YaR.class)).a = videoViewLocation.token;
        }
        return videoViewLocation;
    }
}
