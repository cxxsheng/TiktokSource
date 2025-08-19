package com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.display.view;

import X.AbstractC1461890o2K;
import X.C0XF0;
import X.C13340053v;
import X.C1461940o2P;
import X.C1471630oI2;
import X.C1471650oI4;
import X.C1471800oIJ;
import X.C775690UOe;
import X.C782600UgB;
import X.C849740XEz;
import X.InterfaceC13338053t;
import Y.ACListenerS40S0100000_2;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfCardInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfMicroAppInfo;
import com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext;
import com.bytedance.android.live.openplatform.impl.miniappanchor.applog.AnchorMiniAppAppLogContextService;
import com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.AnchorShelfContextService;
import com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.display.view.CoexistAnchorShelfDisplayDialog;
import com.bytedance.android.livesdk.chatroom.utils.OfflineImageUtils;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class CoexistAnchorShelfDisplayDialog extends BaseAnchorShelfDisplayDialog {
    public final C1471630oI2 bannerCallback = new InterfaceC13338053t() { // from class: X.0oI2
        @Override // X.InterfaceC13338053t
        public final void onClose() {
            String str;
            C849740XEz shelfDisplayAdapter = this.LIZ.getShelfDisplayAdapter();
            CoexistAnchorShelfDisplayDialog coexistAnchorShelfDisplayDialog = this.LIZ;
            List<?> list = shelfDisplayAdapter.a;
            Intrinsics.checkNotNullExpressionValue(list, "getItems(...)");
            Iterator<?> it = list.iterator();
            int i = 0;
            while (it.hasNext()) {
                if (it.next() instanceof C1471800oIJ) {
                    if (i != -1) {
                        list.remove(i);
                        shelfDisplayAdapter.notifyItemRemoved(i);
                        PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_OPEN_PLATFORM_ANCHOR_COEXIST_GUIDE_SHOW;
                        Boolean bool = Boolean.FALSE;
                        pluginProperty.getClass();
                        C289910BHu.LJ(pluginProperty, bool);
                        OpenPlatformContext openPlatformContextLIZ = coexistAnchorShelfDisplayDialog.getMiniAppAnchorService().LIZ();
                        if (openPlatformContextLIZ != null) {
                            AnchorMiniAppAppLogContextService anchorMiniAppAppLogContextService = (AnchorMiniAppAppLogContextService) openPlatformContextLIZ.LIZIZ(AnchorMiniAppAppLogContextService.class);
                            ShelfMicroAppInfo value = coexistAnchorShelfDisplayDialog.getShelfDisplayViewModel().b.getValue();
                            if (value == null || (str = value.a) == null) {
                                str = "";
                            }
                            anchorMiniAppAppLogContextService.reportCoexistShelfDisplayDialogBannerClick(str);
                            return;
                        }
                        return;
                    }
                    return;
                }
                i++;
            }
        }
    };

    @Override // com.bytedance.android.live.openplatform.impl.miniappcommon.shelf.view.CommonShelfDisplayDialog
    public C1471650oI4 initViewModel() {
        return (C1471650oI4) ViewModelProviders.of(this).get(C1471650oI4.class);
    }

    @Override // com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.display.view.BaseAnchorShelfDisplayDialog
    public void initListView() {
        super.initListView();
        C849740XEz shelfDisplayAdapter = getShelfDisplayAdapter();
        final C1471630oI2 c1471630oI2 = this.bannerCallback;
        shelfDisplayAdapter.LLLLJI(C1471800oIJ.class, new C0XF0<C1471800oIJ, C13340053v>(c1471630oI2) { // from class: X.053u
            public final InterfaceC13338053t b;

            {
                Intrinsics.checkNotNullParameter(c1471630oI2, "callback");
                this.b = c1471630oI2;
            }

            @Override // X.C0XF0
            public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
                Intrinsics.checkNotNullParameter(inflater, "inflater");
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3f84, parent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                return new C13340053v(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.b);
            }

            @Override // X.C0XF0
            public final void LIZIZ(RecyclerView.ViewHolder viewHolder, C1471800oIJ data) {
                C13340053v vh = (C13340053v) viewHolder;
                Intrinsics.checkNotNullParameter(vh, "vh");
                Intrinsics.checkNotNullParameter(data, "data");
                vh.getClass();
                OfflineImageUtils offlineImageUtils = OfflineImageUtils.INSTANCE;
                HSImageView bannerCover = vh.c;
                Intrinsics.checkNotNullExpressionValue(bannerCover, "bannerCover");
                offlineImageUtils.loadOfflineImg(bannerCover, "/openplatform/ttlive_mini_app_shelf_page_anchor_banner.png");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(vh.d, new ACListenerS40S0100000_2(vh, 4676));
            }
        });
        getShelfDisplayAdapter().LLLLJI(C775690UOe.class, new C0XF0<C775690UOe, C782600UgB>() { // from class: X.0Uub
            @Override // X.C0XF0
            public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) throws Throwable {
                Intrinsics.checkNotNullParameter(inflater, "inflater");
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3f85, parent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                return new C782600UgB(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            }

            @Override // X.C0XF0
            public final void LIZIZ(RecyclerView.ViewHolder viewHolder, C775690UOe c775690UOe) {
                ViewGroup.MarginLayoutParams marginLayoutParams;
                C782600UgB vh = (C782600UgB) viewHolder;
                C775690UOe groupTitle = c775690UOe;
                Intrinsics.checkNotNullParameter(vh, "vh");
                Intrinsics.checkNotNullParameter(groupTitle, "groupTitle");
                vh.getClass();
                ViewGroup.LayoutParams layoutParams = vh.itemView.getLayoutParams();
                if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                    int i = marginLayoutParams.topMargin;
                    int i2 = groupTitle.LIZIZ;
                    if (i != i2) {
                        marginLayoutParams.topMargin = i2;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(vh.itemView, marginLayoutParams);
                    }
                }
                vh.a.setText(groupTitle.LIZ);
            }
        });
    }

    @Override // com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.display.view.BaseAnchorShelfDisplayDialog, X.InterfaceC2168208Ur
    public void onExplainButtonClick(int i, long j) {
        ArrayList arrayList;
        super.onExplainButtonClick(i, j);
        if (i == 3) {
            AbstractC1461890o2K.d.getClass();
            ShelfInfo shelfInfoLIZIZ = C1461940o2P.LIZIZ();
            if (shelfInfoLIZIZ != null) {
                List<ShelfCardInfo> list = shelfInfoLIZIZ.b;
                if (list != null) {
                    arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                    for (ShelfCardInfo shelfCardInfoLJFF : list) {
                        if (shelfCardInfoLJFF.getCardId() == j) {
                            shelfCardInfoLJFF = ShelfCardInfo.LJFF(shelfCardInfoLJFF, null, null, null, null, false, null, 0L, 0, null, null, null, 2, null, null, null, null, null, 0, 0, -33554433, 7);
                        } else if (shelfCardInfoLJFF.LJJIJL() != 0) {
                            shelfCardInfoLJFF = ShelfCardInfo.LJFF(shelfCardInfoLJFF, null, null, null, null, false, null, 0L, 0, null, null, null, 0, null, null, null, null, null, 0, 0, -33562625, 7);
                        }
                        arrayList.add(shelfCardInfoLJFF);
                    }
                } else {
                    arrayList = null;
                }
                ShelfInfo shelfInfoLIZ = ShelfInfo.LIZ(shelfInfoLIZIZ, null, arrayList, false, null, null, null, 1048573);
                OpenPlatformContext openPlatformContextLIZ = getMiniAppAnchorService().LIZ();
                if (openPlatformContextLIZ != null) {
                    AnchorShelfContextService.modifyShelf$default((AnchorShelfContextService) openPlatformContextLIZ.LIZIZ(AnchorShelfContextService.class), shelfInfoLIZ, false, null, new ALambdaS861S0100000_30(this, 600), 4, null);
                }
                OpenPlatformContext openPlatformContextLIZ2 = getMiniAppAnchorService().LIZ();
                if (openPlatformContextLIZ2 != null) {
                    ((AnchorMiniAppAppLogContextService) openPlatformContextLIZ2.LIZIZ(AnchorMiniAppAppLogContextService.class)).reportAnchorStartExplain(true);
                }
            }
        }
    }
}
