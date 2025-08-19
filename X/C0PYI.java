package X;

import android.graphics.Paint;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.ktv.common.util.KtvSettingHelper;
import com.bytedance.android.livesdk.ktvimpl.base.lyrics.KtvBaseLyricPresenter;
import com.bytedance.android.livesdk.ktvimpl.base.lyrics.KtvSingAndListenerLyricViewV2;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.view.singer.KtvComponentCountDownView;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0PYI, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PYI extends KtvBaseLyricPresenter {
    public long b;
    public final int c;
    public final int d;
    public KtvComponentCountDownView e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0PYI(KtvSingAndListenerLyricViewV2 lyricView) {
        super(lyricView);
        Intrinsics.checkNotNullParameter(lyricView, "lyricView");
        this.c = ((Number) KtvSettingHelper.LJIILL.getValue()).intValue();
        this.d = C1621630sBy.LIZJ(5.0f);
    }

    @Override // com.bytedance.android.livesdk.ktvimpl.base.lyrics.KtvBaseLyricPresenter
    public final void LIZ(C0PYK lyricsChangeEvent) throws JSONException {
        C652880PcR c652880PcR;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Intrinsics.checkNotNullParameter(lyricsChangeEvent, "lyricsChangeEvent");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("singer-onLyricsChange:");
        sb.append(lyricsChangeEvent.LIZ);
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(C269880Ab9.LIZIZ());
        sb2.append("-lyric");
        String strRelease2 = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(strRelease);
        sb3.append(", invoke class :");
        sb3.append(C0PYI.class.getSimpleName());
        ALogger.i(strRelease2, StringBuilderCache.release(sb3));
        super.LIZ(lyricsChangeEvent);
        if (lyricsChangeEvent instanceof C0PYL) {
            List<C652880PcR> listLIZ = lyricsChangeEvent.LIZ();
            if (listLIZ != null) {
                ViewGroup.LayoutParams layoutParams = null;
                if ((!listLIZ.isEmpty()) && (c652880PcR = listLIZ.get(0)) != null) {
                    KtvComponentCountDownView ktvComponentCountDownView = this.e;
                    if (ktvComponentCountDownView != null) {
                        ktvComponentCountDownView.setStartTime(c652880PcR.LIZIZ);
                    }
                    KtvComponentCountDownView ktvComponentCountDownView2 = this.e;
                    if (ktvComponentCountDownView2 != null) {
                        layoutParams = ktvComponentCountDownView2.getLayoutParams();
                    }
                    if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                        Paint paint = this.a.getDisplayConfig().LJIIJ;
                        String str = c652880PcR.LIZLLL;
                        if (str == null) {
                            str = "";
                        }
                        marginLayoutParams.rightMargin = (int) paint.measureText(str);
                        KtvComponentCountDownView ktvComponentCountDownView3 = this.e;
                        if (ktvComponentCountDownView3 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(ktvComponentCountDownView3, marginLayoutParams);
                        }
                        marginLayoutParams.topMargin = this.d;
                    }
                }
            }
            long j = lyricsChangeEvent.LIZ;
            C0PYL c0pyl = (C0PYL) lyricsChangeEvent;
            C0PQD.LJFF(c0pyl.LIZJ, c0pyl.LIZIZ.size(), j);
            return;
        }
        KtvComponentCountDownView ktvComponentCountDownView4 = this.e;
        if (ktvComponentCountDownView4 == null) {
            return;
        }
        ktvComponentCountDownView4.setVisibility(8);
    }
}
