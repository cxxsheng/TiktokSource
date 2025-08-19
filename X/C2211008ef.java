package X;

import android.content.res.Resources;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;

/* renamed from: X.08ef, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2211008ef extends C21607219aV {
    @Override // X.C21607219aV
    public final void LJJJJL(VideoItemParams videoItemParams) throws Resources.NotFoundException {
        super.LJJJJL(videoItemParams);
        if (LargeFontModeService.LIZ().isLargeFontMode()) {
            getQuery().LJIIJ(R.id.x1__res_0x7f0a9cee).LJJIJ(12 * LargeFontModeService.LIZ().getCurrentFontScale(), 1);
        } else {
            getQuery().LJIIJ(R.id.x1__res_0x7f0a9cee).LJJIJ(12.0f, 1);
        }
        getQuery().LJIIJ(R.id.x1__res_0x7f0a9cee).LJJIJLIJ(0);
    }
}
