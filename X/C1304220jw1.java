package X;

import android.os.Bundle;
import android.view.View;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.teen.TeenAlbumInfo;
import com.ss.android.ugc.aweme.teen.profile.awemelist.collection.ui.TeenCollectTabFragment;
import com.ss.android.ugc.aweme.teen.profile.awemelist.collection.viewholder.TeenCollectBaseBlockViewHolder;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* renamed from: X.0jw1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1304220jw1 extends TeenCollectBaseBlockViewHolder<TeenAlbumInfo> {
    @Override // com.ss.android.ugc.aweme.teen.profile.awemelist.collection.viewholder.TeenCollectBaseBlockViewHolder
    public final int k2() {
        return R.drawable.__res_0x7f085e5b;
    }

    @Override // com.ss.android.ugc.aweme.teen.profile.awemelist.collection.viewholder.TeenCollectBaseBlockViewHolder
    public final int l2() {
        return R.string.__res_0x7f118966;
    }

    @Override // com.ss.android.ugc.aweme.teen.profile.awemelist.collection.viewholder.TeenCollectBaseBlockViewHolder
    public final AbstractC1304430jwM<TeenAlbumInfo> i2() {
        AbstractC1304430jwM abstractC1304430jwM = this.g;
        if (abstractC1304430jwM == null) {
            return new C1306290jzM(this.a);
        }
        Intrinsics.checkNotNull(abstractC1304430jwM, "null cannot be cast to non-null type com.ss.android.ugc.aweme.teen.profile.awemelist.collection.adapter.TeenCollectInnerAlbumAdapter");
        return abstractC1304430jwM;
    }

    @Override // com.ss.android.ugc.aweme.teen.profile.awemelist.collection.viewholder.TeenCollectBaseBlockViewHolder
    public final void m2() {
        if (this.f.getVisibility() == 0) {
            this.f.setVisibility(8);
            Keva.getRepo("teen_album_collect_dot_click").storeBoolean("has_clicked", true);
        }
        super.m2();
    }

    @Override // com.ss.android.ugc.aweme.teen.profile.awemelist.collection.viewholder.TeenCollectBaseBlockViewHolder
    public final HashMap<String, String> j2() {
        String string;
        Pair[] pairArr = new Pair[2];
        pairArr[0] = TuplesKt.to("page_type", "detail_album");
        Bundle arguments = this.a.getArguments();
        if (arguments == null || (string = arguments.getString("enter_from")) == null) {
            string = "";
        }
        pairArr[1] = TuplesKt.to("enter_from", string);
        return MapsKt__MapsKt.hashMapOf(pairArr);
    }

    @Override // com.ss.android.ugc.aweme.teen.profile.awemelist.collection.viewholder.TeenCollectBaseBlockViewHolder
    public final void o2() {
        super.o2();
        Keva repo = Keva.getRepo("repo_has_used_album_collect");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("has_collect_album");
        sb.append(C1305620jyH.LIZIZ.getCurUserId());
        if (repo.getInt(StringBuilderCache.release(sb), 0) > 0 && !Keva.getRepo("teen_album_collect_dot_click").getBoolean("has_clicked", false)) {
            this.f.setVisibility(0);
        }
        EventBusWrapper.register(this);
    }

    @Override // X.InterfaceC1304240jw3
    public final void LJIILJJIL(boolean z) {
        InterfaceC1304240jw3 interfaceC1304240jw3;
        Object obj = this.g;
        if ((obj instanceof InterfaceC1304240jw3) && (interfaceC1304240jw3 = (InterfaceC1304240jw3) obj) != null) {
            interfaceC1304240jw3.LJIILJJIL(z);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onAlbumClick(C1304250jw4 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.f.getVisibility() == 0) {
            this.f.setVisibility(8);
            Keva.getRepo("teen_album_collect_dot_click").storeBoolean("has_clicked", true);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1304220jw1(View itemView, TeenCollectTabFragment fragment) {
        super(itemView, fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }
}
