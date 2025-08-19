package X;

import android.text.TextUtils;
import com.bytedance.android.live.ktv.common.model.api.PlayListTabTitleFont;
import com.bytedance.android.live.ktv.common.model.api.PlaylistLabel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0A5j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C261200A5j {
    public static final void LIZ(C270860Acj c270860Acj, PlaylistLabel playlistLabel) {
        Intrinsics.checkNotNullParameter(c270860Acj, "<this>");
        Intrinsics.checkNotNullParameter(playlistLabel, "playlistLabel");
        String name = playlistLabel.getName();
        Intrinsics.checkNotNullParameter(name, "<set-?>");
        c270860Acj.LIZ = name;
        if (playlistLabel.isGroupLabel() && TextUtils.isEmpty(playlistLabel.getName())) {
            String description = playlistLabel.getDescription();
            Intrinsics.checkNotNullParameter(description, "<set-?>");
            c270860Acj.LIZ = description;
        }
        String description2 = playlistLabel.getDescription();
        Intrinsics.checkNotNullParameter(description2, "<set-?>");
        c270860Acj.LIZIZ = description2;
        playlistLabel.getWithStyle();
        c270860Acj.LIZJ = playlistLabel.getExtra();
        C261220A5l c261220A5l = c270860Acj.LIZLLL;
        PlayListTabTitleFont titleFont = playlistLabel.getTitleFont();
        if (titleFont != null) {
            titleFont.getStartColor();
        }
        c261220A5l.getClass();
        PlayListTabTitleFont titleFont2 = playlistLabel.getTitleFont();
        if (titleFont2 != null) {
            titleFont2.getEndColor();
        }
        PlayListTabTitleFont titleFont3 = playlistLabel.getTitleFont();
        if (titleFont3 != null) {
            titleFont3.getAngle();
        }
        PlayListTabTitleFont titleFont4 = playlistLabel.getTitleFont();
        if (titleFont4 != null) {
            titleFont4.getTextSizeSelected();
        }
        PlayListTabTitleFont titleFont5 = playlistLabel.getTitleFont();
        if (titleFont5 != null) {
            titleFont5.getTextSizeUnselect();
        }
        playlistLabel.getIconUrl();
        c270860Acj.LJ = playlistLabel.getTabType();
    }
}
