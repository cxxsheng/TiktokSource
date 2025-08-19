package X;

import Y.ACListenerS3S0201000_4;
import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.google.common.base.Strings;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.poi.album.model.CustomAlbumViewModel;
import com.ss.android.ugc.aweme.poi.photopage.model.AlbumPageInfo;
import com.ss.android.ugc.aweme.poi.photopage.model.PhotoData;
import com.ss.android.ugc.aweme.poi.photopage.model.PoiAlbumParams;
import com.ss.android.ugc.aweme.poi.photopage.model.TabInfo;
import java.util.HashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WZB, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WZB extends BaseAdapter<C0WZD> {
    public final C0WZC A;
    public final CustomAlbumViewModel x;
    public final int y;
    public final String z;

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup viewGroup, int i) throws Throwable {
        Context context;
        if (viewGroup != null) {
            context = viewGroup.getContext();
        } else {
            context = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d290c, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C2149708No(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        PhotoData photoData;
        String tabName;
        List<PhotoData> photoData2;
        if (viewHolder instanceof C2149708No) {
            AlbumPageInfo albumPageInfo = this.x.h.get(this.z);
            if (albumPageInfo != null && (photoData2 = albumPageInfo.getPhotoData()) != null) {
                photoData = photoData2.get(i);
                if (photoData != null) {
                    photoData.setTabId(this.z);
                    photoData.setIndex(Integer.valueOf(i));
                }
            } else {
                photoData = null;
            }
            C2149708No c2149708No = (C2149708No) viewHolder;
            C0WZC c0wzc = this.A;
            if (photoData == null) {
                c2149708No.getClass();
                return;
            }
            FrescoHelper.bindImage(c2149708No.b, photoData.getUrl());
            DuxTextView duxTextView = c2149708No.c;
            if (!Strings.isNullOrEmpty(photoData.getNameForShow())) {
                tabName = photoData.getNameForShow();
            } else {
                tabName = photoData.getTabName();
            }
            duxTextView.setText(tabName);
            c2149708No.a.setBorderRadius((int) UIUtils.dip2Px(c2149708No.itemView.getContext(), 4.0f));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c2149708No.a, new ACListenerS3S0201000_4(i, c0wzc, c2149708No, 17));
        }
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0WZC] */
    public C0WZB(CustomAlbumViewModel viewModel, String tabId, int i) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        this.x = viewModel;
        this.y = i;
        this.z = tabId;
        setShowFooter(true);
        this.b = ViewCompat.MEASURED_STATE_MASK;
        this.c = ViewCompat.MEASURED_STATE_MASK;
        LLLLLJIL(R.string.__res_0x7f11226e);
        this.A = new C08NA() { // from class: X.0WZC
            @Override // X.C08NA
            public final void LIZ(RemoteImageView anchorView, int i2) {
                String extraParams;
                int iIntValue;
                String tabName;
                TabInfo tabInfo;
                Intrinsics.checkNotNullParameter(anchorView, "anchorView");
                C0WZB c0wzb = this.LIZ;
                AlbumPageInfo albumPageInfo = c0wzb.x.h.get(c0wzb.z);
                if (albumPageInfo != null) {
                    C0WZB c0wzb2 = this.LIZ;
                    Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                    PoiAlbumParams poiAlbumParams = c0wzb2.x.f11658m;
                    String traceSessionId = null;
                    if (poiAlbumParams != null) {
                        traceSessionId = poiAlbumParams.getTraceSessionId();
                    }
                    HashMap map = new HashMap();
                    map.put("poi_name", c0wzb2.x.a);
                    PoiAlbumParams poiAlbumParams2 = c0wzb2.x.f11658m;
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
                    List<TabInfo> value = c0wzb2.x.g.getValue();
                    if (value == null || (tabInfo = value.get(c0wzb2.y)) == null || (tabName = tabInfo.getTabName()) == null) {
                        tabName = "";
                    }
                    pairArr[0] = TuplesKt.to("tab_name", tabName);
                    pairArr[1] = TuplesKt.to("tab_order", String.valueOf(c0wzb2.y));
                    HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(pairArr);
                    String str = c0wzb2.z;
                    CustomAlbumViewModel customAlbumViewModel = c0wzb2.x;
                    C16GY.LIZIZ(currentActivity, 1, new C20787716Ga(traceSessionId, null, null, map, null, i2, false, null, null, false, mapHashMapOf, 1, false, iIntValue, albumPageInfo, str, null, null, customAlbumViewModel.q, customAlbumViewModel.p, null, null, null, false, false, false, false, null, null, false, false, false, -1693778, 1), anchorView, null);
                }
            }
        };
    }
}
