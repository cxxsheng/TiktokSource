package X;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.teen.TeenAlbumInfo;
import com.ss.android.ugc.aweme.teen.profile.awemelist.collection.ui.TeenCollectTabFragment;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jzL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1306280jzL extends RecyclerView.ViewHolder implements InterfaceC1306300jzN, InterfaceC1304240jw3, InterfaceC1304990jxG, InterfaceC1304460jwP {
    public final View a;
    public final TeenCollectTabFragment b;
    public final TextView c;
    public final SmartImageView d;
    public TeenAlbumInfo e;
    public boolean f;
    public boolean g;
    public LightenImageRequestBuilder h;
    public boolean i;
    public int j;

    @Override // X.InterfaceC1306300jzN
    public final void onDetached() {
        this.f = false;
    }

    @Override // X.InterfaceC1304460jwP
    public final void y1() {
        this.g = false;
    }

    @Override // X.InterfaceC1306300jzN
    public final void LLJILJIL() {
        this.f = true;
        this.g = true;
        if (this.b.d) {
            C1298460jmj.LIZ.onEvent("teen_album_show", h2());
        }
    }

    public final Map<String, String> h2() {
        String albumId;
        String title;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        TeenAlbumInfo teenAlbumInfo = this.e;
        String strLJIIIIZZ = null;
        if (teenAlbumInfo != null) {
            albumId = teenAlbumInfo.getAlbumId();
        } else {
            albumId = null;
        }
        eventMapBuilderNewBuilder.appendParam("album_id", albumId);
        TeenAlbumInfo teenAlbumInfo2 = this.e;
        if (teenAlbumInfo2 != null) {
            title = teenAlbumInfo2.getTitle();
        } else {
            title = null;
        }
        eventMapBuilderNewBuilder.appendParam("album_title", title);
        eventMapBuilderNewBuilder.appendParam("show_type", "");
        TeenAlbumInfo teenAlbumInfo3 = this.e;
        if (teenAlbumInfo3 != null) {
            strLJIIIIZZ = C1309370k4K.LJIIIIZZ(teenAlbumInfo3);
        }
        eventMapBuilderNewBuilder.appendParam("source", strLJIIIIZZ);
        eventMapBuilderNewBuilder.appendParam("rank", this.j);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        TeenAlbumInfo teenAlbumInfo4 = this.e;
        if (teenAlbumInfo4 != null) {
            Intrinsics.checkNotNull(mapBuilder);
            mapBuilder.put("album_cover_type", C1306370jzU.LIZ(teenAlbumInfo4));
            mapBuilder.put("album_label_type", C1306370jzU.LIZIZ(teenAlbumInfo4));
        }
        EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder2.appendParam("event_page", "");
        eventMapBuilderNewBuilder2.appendParam("enter_from", "personal_homepage_favourite");
        eventMapBuilderNewBuilder2.appendParam("previous_page", "");
        eventMapBuilderNewBuilder2.appendParam("enter_position", "favourite_album");
        Map<String, String> mapBuilder2 = eventMapBuilderNewBuilder2.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder2, "builder(...)");
        mapBuilder.putAll(mapBuilder2);
        Intrinsics.checkNotNull(mapBuilder);
        return mapBuilder;
    }

    @Override // X.InterfaceC1304990jxG
    public final void p(TeenAlbumInfo album) {
        Intrinsics.checkNotNullParameter(album, "album");
        this.e = album;
    }

    @Override // X.InterfaceC1304240jw3
    public final void LJIILJJIL(boolean z) {
        if (z && this.f && this.g) {
            C1298460jmj.LIZ.onEvent("teen_album_show", h2());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1306280jzL(View view, TeenCollectTabFragment fragment) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = view;
        this.b = fragment;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.aim);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.c = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.agi);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.d = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.g = true;
        this.i = true;
        this.j = -1;
    }
}
