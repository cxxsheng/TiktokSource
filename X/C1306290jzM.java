package X;

import Y.ACListenerS16S0101000_28;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.teen.TeenAlbumInfo;
import com.ss.android.ugc.aweme.teen.profile.awemelist.collection.ui.TeenCollectTabFragment;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jzM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1306290jzM extends AbstractC1304430jwM<TeenAlbumInfo> implements InterfaceC1304240jw3 {
    public final TeenCollectTabFragment e;

    public C1306290jzM(TeenCollectTabFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.e = fragment;
    }

    @Override // X.InterfaceC1304240jw3
    public final void LJIILJJIL(boolean z) {
        InterfaceC1304240jw3 interfaceC1304240jw3;
        Iterator<RecyclerView.ViewHolder> it = this.d.iterator();
        while (it.hasNext()) {
            Object obj = (RecyclerView.ViewHolder) it.next();
            if ((obj instanceof InterfaceC1304240jw3) && (interfaceC1304240jw3 = (InterfaceC1304240jw3) obj) != null) {
                interfaceC1304240jw3.LJIILJJIL(z);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        if (!this.d.contains(holder)) {
            this.d.add(holder);
        }
        ((InterfaceC1306300jzN) holder).LLJILJIL();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        ((InterfaceC1306300jzN) holder).onDetached();
        if (this.d.contains(holder)) {
            this.d.remove(holder);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d36af, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return new C1306280jzL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.e);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
        LightenImageRequestBuilder lightenImageRequestBuilder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        C1306280jzL c1306280jzL = (C1306280jzL) holder;
        TeenAlbumInfo albumInfo = (TeenAlbumInfo) ((ArrayList) this.b).get(i);
        c1306280jzL.getClass();
        Intrinsics.checkNotNullParameter(albumInfo, "albumInfo");
        c1306280jzL.i = true;
        c1306280jzL.e = albumInfo;
        c1306280jzL.j = i;
        UrlModel clipCover = albumInfo.getClipCover();
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = c1306280jzL.h;
        if (lightenImageRequestBuilderLoad == null || c1306280jzL.i) {
            lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(clipCover));
        }
        c1306280jzL.h = lightenImageRequestBuilderLoad;
        int[] iArrLIZ = C10K4.LIZ(201);
        if (iArrLIZ != null && (lightenImageRequestBuilder = c1306280jzL.h) != null) {
            lightenImageRequestBuilder.LIZLLL(iArrLIZ);
        }
        LightenImageRequestBuilder lightenImageRequestBuilder2 = c1306280jzL.h;
        if (lightenImageRequestBuilder2 != null) {
            lightenImageRequestBuilder2.into(c1306280jzL.d);
            lightenImageRequestBuilder2.callerId("Vertical");
            lightenImageRequestBuilder2.actualImageScaleType(ScaleType.FIT_XY);
            lightenImageRequestBuilder2.display(new C555670Lk2("teen_collect"));
        }
        c1306280jzL.c.setText(albumInfo.getTitle());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1306280jzL.a, new ACListenerS16S0101000_28(c1306280jzL, i, 1));
    }
}
