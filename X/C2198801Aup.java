package X;

import com.ss.android.ugc.aweme.minilunaplayer.views.base.FadingEdgeFrameLayout;
import com.ss.android.ugc.aweme.minilunaplayer.views.lyrics.longlyrics.theme.LongLyricsTheme;

/* renamed from: X.1Aup, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2198801Aup {
    public FadingEdgeFrameLayout LIZ;
    public LongLyricsTheme LIZIZ;
    public final C2198661Aub LIZJ = new InterfaceC2255908lu() { // from class: X.1Aub
        @Override // X.InterfaceC2255908lu
        public void onReceiveFirstMoveEvent() {
            C2198841Aut.onReceiveFirstMoveEvent(this);
        }

        @Override // X.InterfaceC2255908lu
        public void onReceiveUpEvent() {
            C2198841Aut.onReceiveUpEvent(this);
        }

        @Override // X.InterfaceC2255908lu
        public final void y70(Integer num, Integer num2) {
            C2198801Aup c2198801Aup = this.a;
            LongLyricsTheme longLyricsTheme = c2198801Aup.LIZIZ;
            if (longLyricsTheme != null && num != null) {
                num.intValue();
                if (num2 != null) {
                    num2.intValue();
                    FadingEdgeFrameLayout fadingEdgeFrameLayout = c2198801Aup.LIZ;
                    if (fadingEdgeFrameLayout != null) {
                        fadingEdgeFrameLayout.setDrawPosition(longLyricsTheme.G);
                        fadingEdgeFrameLayout.setTopEdgeWidth(longLyricsTheme.C * num2.intValue());
                        fadingEdgeFrameLayout.setBottomEdgeWidth(longLyricsTheme.D * num2.intValue());
                        fadingEdgeFrameLayout.setLeftEdgeWidth(longLyricsTheme.E * num.intValue());
                        fadingEdgeFrameLayout.setRightEdgeWith(longLyricsTheme.F * num.intValue());
                    }
                }
            }
        }
    };
}
