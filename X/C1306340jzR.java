package X;

import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.ui.SmartRoundImageView;
import com.ss.android.ugc.aweme.teen.TeenAlbumInfo;
import com.ss.android.ugc.aweme.teen.TeenBlockItem;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jzR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1306340jzR extends AbstractC1306360jzT implements InterfaceC1304990jxG {
    public final View d;
    public final SmartRoundImageView e;
    public TeenAlbumInfo f;
    public final ProgressBar g;
    public final TextView h;
    public TeenBlockItem i;

    @Override // X.AbstractC1306360jzT
    public final void LJJIL() {
        C1298460jmj.LIZ.onEvent("teen_album_show", h2());
    }

    public final int getRank() {
        String albumId;
        TeenAlbumInfo teenAlbumInfo;
        TeenBlockItem teenBlockItem = this.i;
        if (teenBlockItem != null) {
            int size = C0G0D.LIZIZ(teenBlockItem.getAlbums()).size();
            for (int i = 0; i < size; i++) {
                List<TeenAlbumInfo> albums = teenBlockItem.getAlbums();
                String albumId2 = null;
                if (albums != null && (teenAlbumInfo = albums.get(i)) != null) {
                    albumId = teenAlbumInfo.getAlbumId();
                } else {
                    albumId = null;
                }
                TeenAlbumInfo teenAlbumInfo2 = this.f;
                if (teenAlbumInfo2 != null) {
                    albumId2 = teenAlbumInfo2.getAlbumId();
                }
                if (Intrinsics.areEqual(albumId, albumId2)) {
                    return i;
                }
            }
            return -1;
        }
        return -1;
    }

    public final Map<String, String> h2() {
        String blockId;
        String title;
        String albumId;
        String title2;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        TeenBlockItem teenBlockItem = this.i;
        String strLJIIIIZZ = null;
        if (teenBlockItem != null) {
            blockId = teenBlockItem.getBlockId();
        } else {
            blockId = null;
        }
        eventMapBuilderNewBuilder.appendParam("column_id", blockId);
        TeenBlockItem teenBlockItem2 = this.i;
        if (teenBlockItem2 != null) {
            title = teenBlockItem2.getTitle();
        } else {
            title = null;
        }
        eventMapBuilderNewBuilder.appendParam("column_title", title);
        TeenAlbumInfo teenAlbumInfo = this.f;
        if (teenAlbumInfo != null) {
            albumId = teenAlbumInfo.getAlbumId();
        } else {
            albumId = null;
        }
        eventMapBuilderNewBuilder.appendParam("album_id", albumId);
        TeenAlbumInfo teenAlbumInfo2 = this.f;
        if (teenAlbumInfo2 != null) {
            title2 = teenAlbumInfo2.getTitle();
        } else {
            title2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("album_title", title2);
        TeenAlbumInfo teenAlbumInfo3 = this.f;
        if (teenAlbumInfo3 != null) {
            strLJIIIIZZ = C1309370k4K.LJIIIIZZ(teenAlbumInfo3);
        }
        eventMapBuilderNewBuilder.appendParam("source", strLJIIIIZZ);
        eventMapBuilderNewBuilder.appendParam("rank", getRank());
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        TeenAlbumInfo teenAlbumInfo4 = this.f;
        if (teenAlbumInfo4 != null) {
            Intrinsics.checkNotNull(mapBuilder);
            mapBuilder.put("album_cover_type", C1306370jzU.LIZ(teenAlbumInfo4));
            mapBuilder.put("album_label_type", C1306370jzU.LIZIZ(teenAlbumInfo4));
        }
        if (this.a.getEnterMethod().length() > 0) {
            Intrinsics.checkNotNull(mapBuilder);
            mapBuilder.put("enter_method", this.a.getEnterMethod());
        }
        HashMap map = new HashMap();
        map.putAll(this.a.LLIIZ());
        map.put("enter_position", "last_viewed");
        mapBuilder.putAll(map);
        Intrinsics.checkNotNull(mapBuilder);
        return mapBuilder;
    }

    @Override // X.InterfaceC1304990jxG
    public final void p(TeenAlbumInfo album) {
        Intrinsics.checkNotNullParameter(album, "album");
        this.f = album;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1306340jzR(View view, InterfaceC1306350jzS fragmentContext) {
        super(view, fragmentContext);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(fragmentContext, "fragmentContext");
        this.d = view;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fdt);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.e = (SmartRoundImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.progress_bar);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.g = (ProgressBar) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.e8);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.h = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
    }
}
