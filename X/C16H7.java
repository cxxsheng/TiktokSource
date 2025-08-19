package X;

import Y.ACListenerS2S0201000_3;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.locallife.core.service.LifeServiceManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.locallife.ability.model.AbilityEnum;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.model.album.AlbumPageInfo;
import com.bytedance.locallife.model.album.PhotoData;
import com.bytedance.locallife.model.album.PoiAlbumParams;
import com.bytedance.locallife.model.album.TabInfo;
import com.bytedance.locallife.pdp.album.model.CustomAlbumViewModel;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16H7, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16H7 extends C16HL<C0WZJ> {
    public final CustomAlbumViewModel k;
    public final int l;

    /* renamed from: m, reason: collision with root package name */
    public final String f4275m;
    public final C16H6 n;

    @Override // X.C16HJ
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup viewGroup, int i) throws Throwable {
        Context context;
        if (viewGroup != null) {
            context = viewGroup.getContext();
        } else {
            context = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2cfe, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "from(parent?.context).in…hoto_item, parent, false)");
        return new C1872907Fc(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // X.C16HJ
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        int size;
        PhotoData photoData;
        String tabName;
        List<PhotoData> photoData2;
        List<PhotoData> photoData3;
        if (viewHolder instanceof C1872907Fc) {
            AlbumPageInfo albumPageInfo = this.k.h.get(this.f4275m);
            if (albumPageInfo != null && (photoData3 = albumPageInfo.getPhotoData()) != null) {
                size = photoData3.size();
            } else {
                size = 0;
            }
            if (i >= 0 && i < size) {
                AlbumPageInfo albumPageInfo2 = this.k.h.get(this.f4275m);
                if (albumPageInfo2 != null && (photoData2 = albumPageInfo2.getPhotoData()) != null) {
                    photoData = photoData2.get(i);
                    if (photoData != null) {
                        photoData.setTabId(this.f4275m);
                        photoData.setIndex(Integer.valueOf(i));
                    }
                } else {
                    photoData = null;
                }
                C1872907Fc c1872907Fc = (C1872907Fc) viewHolder;
                C16H6 c16h6 = this.n;
                if (photoData == null) {
                    c1872907Fc.getClass();
                    return;
                }
                C677520Qb5.LIZIZ(c1872907Fc.b, photoData.getUrl(), -1, -1);
                DuxTextView duxTextView = c1872907Fc.c;
                if (!TextUtils.isEmpty(photoData.getNameForShow())) {
                    tabName = photoData.getNameForShow();
                } else {
                    tabName = photoData.getTabName();
                }
                duxTextView.setText(tabName);
                c1872907Fc.a.setRadius((int) UIUtils.dip2Px(c1872907Fc.itemView.getContext(), 4.0f));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1872907Fc.a, new ACListenerS2S0201000_3(c16h6, i, c1872907Fc, 8));
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.16H6] */
    public C16H7(int i, CustomAlbumViewModel viewModel, String tabId) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        this.k = viewModel;
        this.l = i;
        this.f4275m = tabId;
        if (true != this.a) {
            this.a = true;
            onShowFooterChanged(true);
        }
        this.c = ViewCompat.MEASURED_STATE_MASK;
        this.d = ViewCompat.MEASURED_STATE_MASK;
        TextView textView = this.f;
        if (textView != null) {
            textView.setText(R.string.__res_0x7f118d21);
        }
        this.e = R.string.__res_0x7f118d21;
        this.n = new InterfaceC1652706Sk() { // from class: X.16H6
            @Override // X.InterfaceC1652706Sk
            public final void LIZ(SimpleDraweeView anchorView, int i2) {
                String traceSessionId;
                String extraParams;
                int iIntValue;
                String tabName;
                TabInfo tabInfo;
                Intrinsics.checkNotNullParameter(anchorView, "anchorView");
                ConcurrentHashMap<Class<?>, Object> concurrentHashMap = LifeServiceManager.LIZ;
                if (!((InterfaceC1492840oqF) LifeServiceManager.LIZ(InterfaceC1492840oqF.class)).LIZ(AbilityEnum.ALBUM_SERVICE)) {
                    return;
                }
                C16H7 c16h7 = this.LIZ;
                AlbumPageInfo albumPageInfo = c16h7.k.h.get(c16h7.f4275m);
                if (albumPageInfo != null) {
                    C16H7 c16h72 = this.LIZ;
                    InterfaceC1493690orc interfaceC1493690orcLJJJ = HostServiceUtilsKt.LJJJ();
                    PoiAlbumParams poiAlbumParams = c16h72.k.f8023m;
                    if (poiAlbumParams != null) {
                        traceSessionId = poiAlbumParams.getTraceSessionId();
                    } else {
                        traceSessionId = null;
                    }
                    HashMap map = new HashMap();
                    map.put("poi_name", c16h72.k.a);
                    PoiAlbumParams poiAlbumParams2 = c16h72.k.f8023m;
                    if (poiAlbumParams2 == null || (extraParams = poiAlbumParams2.getExtraParams()) == null) {
                        extraParams = "{}";
                    }
                    map.put("extra_params", extraParams);
                    Integer tabCount = albumPageInfo.getTabCount();
                    if (tabCount != null) {
                        iIntValue = tabCount.intValue();
                    } else {
                        iIntValue = 20;
                    }
                    Pair[] pairArr = new Pair[2];
                    List<TabInfo> value = c16h72.k.g.getValue();
                    if (value == null || (tabInfo = value.get(c16h72.l)) == null || (tabName = tabInfo.getTabName()) == null) {
                        tabName = "";
                    }
                    pairArr[0] = TuplesKt.to("tab_name", tabName);
                    pairArr[1] = TuplesKt.to("tab_order", String.valueOf(c16h72.l));
                    HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(pairArr);
                    String str = c16h72.f4275m;
                    CustomAlbumViewModel customAlbumViewModel = c16h72.k;
                    interfaceC1493690orcLJJJ.LJII(traceSessionId, map, iIntValue, mapHashMapOf, albumPageInfo, str, i2, customAlbumViewModel.p, customAlbumViewModel.q, anchorView);
                }
            }
        };
    }
}
