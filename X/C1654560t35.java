package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.OcrLocation;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.plato.core.FeedViewPagerContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0t35, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1654560t35 implements InterfaceC1654620t3B {
    public final Context LIZ;
    public final Aweme LIZIZ;
    public final C20279914Gs LIZJ;
    public final OcrLocation LIZLLL;
    public final String LJ;
    public final InterfaceC1659530tB6 LJFF;

    @Override // X.InterfaceC1654620t3B
    public final C1665370tKW LIZ() {
        Video video;
        int height;
        int width;
        FeedViewPagerContext feedViewPagerContext;
        Aweme aweme = this.LIZIZ;
        C1665370tKW c1665370tKW = null;
        if (aweme != null) {
            video = aweme.getVideo();
        } else {
            video = null;
        }
        if (video == null) {
            return new C1665370tKW(0, 0);
        }
        InterfaceC1659530tB6 interfaceC1659530tB6 = this.LJFF;
        if (interfaceC1659530tB6 != null && (feedViewPagerContext = interfaceC1659530tB6.feedViewPagerContext()) != null && feedViewPagerContext.LJFF() != null) {
            InterfaceC1659530tB6 interfaceC1659530tB62 = this.LJFF;
            Intrinsics.checkNotNull(interfaceC1659530tB62);
            VerticalViewPager verticalViewPagerLJFF = interfaceC1659530tB62.feedViewPagerContext().LJFF();
            Intrinsics.checkNotNull(verticalViewPagerLJFF);
            height = verticalViewPagerLJFF.getHeight();
            InterfaceC1659530tB6 interfaceC1659530tB63 = this.LJFF;
            Intrinsics.checkNotNull(interfaceC1659530tB63);
            VerticalViewPager verticalViewPagerLJFF2 = interfaceC1659530tB63.feedViewPagerContext().LJFF();
            Intrinsics.checkNotNull(verticalViewPagerLJFF2);
            width = verticalViewPagerLJFF2.getWidth();
        } else {
            height = -1;
            width = -1;
        }
        C20279914Gs c20279914Gs = this.LIZJ;
        Context context = this.LIZ;
        Aweme aweme2 = this.LIZIZ;
        OcrLocation ocrLocation = this.LIZLLL;
        String str = this.LJ;
        c20279914Gs.getClass();
        if (aweme2 != null && aweme2.getVideo() != null) {
            Video video2 = aweme2.getVideo();
            c1665370tKW = new C1665370tKW(video2.getWidth(), video2.getHeight());
            View view = new View(context);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new ViewGroup.MarginLayoutParams(0, 0));
            c20279914Gs.LJIIZILJ(context, view, aweme2, null, video2.getWidth(), video2.getHeight(), c1665370tKW, ocrLocation, height, width, str);
        }
        Intrinsics.checkNotNullExpressionValue(c1665370tKW, "doVideoAdaption(...)");
        return c1665370tKW;
    }

    public C1654560t35(Context context, Aweme aweme, C20279914Gs feedAllScreenHelper, OcrLocation ocrLocation, String str, InterfaceC1659530tB6 interfaceC1659530tB6) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(feedAllScreenHelper, "feedAllScreenHelper");
        this.LIZ = context;
        this.LIZIZ = aweme;
        this.LIZJ = feedAllScreenHelper;
        this.LIZLLL = ocrLocation;
        this.LJ = str;
        this.LJFF = interfaceC1659530tB6;
    }
}
