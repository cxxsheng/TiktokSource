package X;

import com.ss.android.ugc.aweme.feed.widget.pageguide.PreviewLiveTabGuideScene;

/* renamed from: X.0a4Q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C925030a4Q {
    public static final PreviewLiveTabGuideScene LIZ(String str) {
        int iHashCode = str.hashCode();
        if (iHashCode != -1067826686) {
            if (iHashCode != 870354892) {
                if (iHashCode == 915957218 && str.equals("live_cell_watch_dialog")) {
                    return PreviewLiveTabGuideScene.DIALOG_WITH_ICON_STYLE;
                }
                return null;
            }
            if (str.equals("live_cell_watch_button")) {
                return PreviewLiveTabGuideScene.BOTTOM_BUTTON_STYLE;
            }
            return null;
        }
        if (str.equals("room_exit")) {
            return PreviewLiveTabGuideScene.DIALOG_WITH_TEXT_STYLE;
        }
        return null;
    }
}
