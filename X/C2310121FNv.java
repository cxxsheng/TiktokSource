package X;

import android.content.Context;
import android.content.res.Configuration;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.luckydog.api.LuckyDogSDK;
import com.bytedance.ug.sdk.luckyhost.api.api.ILuckyBaseService;
import com.ss.android.ugc.aweme.specact.xtab.container.FeedTabCampaignHelper;
import com.ss.android.ugc.aweme.specact.xtab.container.FlowerBulletCampaignView;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FNv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public class C2310121FNv implements InterfaceC2310091FNs {
    public String a;
    public final C1FO4 b;
    public BulletContainerView c;
    public String d;
    public boolean e;

    @Override // X.InterfaceC2310091FNs
    public void LIZ() {
    }

    @Override // X.InterfaceC2310091FNs
    public void LJI(String from) {
        Intrinsics.checkNotNullParameter(from, "from");
    }

    @Override // X.InterfaceC2310091FNs
    public void LJII(FeedTabCampaignHelper loadHelper) {
        Intrinsics.checkNotNullParameter(loadHelper, "loadHelper");
    }

    @Override // X.InterfaceC2310091FNs
    public void LJIIJ() {
    }

    @Override // X.InterfaceC2310091FNs
    public BulletContainerView LJIIZILJ() {
        return null;
    }

    @Override // X.InterfaceC2310091FNs
    public void k1(String newSchema) {
        Intrinsics.checkNotNullParameter(newSchema, "newSchema");
    }

    @Override // X.InterfaceC2310091FNs
    public void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
    }

    @Override // X.InterfaceC2310091FNs
    public void onPageSelected() {
    }

    @Override // X.InterfaceC2310091FNs
    public AtomicBoolean LIZIZ() {
        return new AtomicBoolean(false);
    }

    public final void LJIJJ() {
        String string;
        String path;
        final BulletContainerView bulletContainerView = this.c;
        if (bulletContainerView != null) {
            Uri currentUri = bulletContainerView.getCurrentUri();
            if (currentUri != null) {
                string = currentUri.toString();
            } else {
                string = null;
            }
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tryRebuildView schema=");
            sb.append(string);
            campaignLogger.i("BaseContainer", LJIJ(StringBuilderCache.release(sb)));
            ILuckyBaseService iLuckyBaseServiceLIZ = C1157360g79.LIZ();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("snssdk");
            sb2.append(AppContextManager.INSTANCE.getAppId());
            if (iLuckyBaseServiceLIZ.isLuckySchema(string, StringBuilderCache.release(sb2))) {
                Uri currentUri2 = bulletContainerView.getCurrentUri();
                String str = "";
                if (currentUri2 != null) {
                    String queryParameter = currentUri2.getQueryParameter("surl");
                    if (queryParameter == null) {
                        queryParameter = "";
                    }
                    if (queryParameter.length() != 0 ? (path = Uri.parse(queryParameter).getPath()) != null : (path = currentUri2.getPath()) != null) {
                        str = path;
                    }
                }
                if (str.length() == 0) {
                    return;
                }
                if (!bulletContainerView.hasKitView()) {
                    LJIJJLI(bulletContainerView);
                    return;
                } else {
                    if (LuckyDogSDK.isPageReleasing(str)) {
                        campaignLogger.i("BaseContainer", LJIJ("kitView is releasing."));
                        final FlowerBulletCampaignView flowerBulletCampaignView = (FlowerBulletCampaignView) this;
                        LuckyDogSDK.addReleaseIngPageObserve(str, new InterfaceC205015153y() { // from class: X.1FNw
                            @Override // X.InterfaceC205015153y
                            public final void LIZ() {
                                CampaignLogger.INSTANCE.i("BaseContainer", flowerBulletCampaignView.LJIJ("kitView notifyReload"));
                                flowerBulletCampaignView.LJIJJLI(bulletContainerView);
                            }
                        });
                        return;
                    }
                    campaignLogger.i("BaseContainer", LJIJ("kitView is exist. needn't rebuild."));
                    return;
                }
            }
            if (bulletContainerView.hasKitView()) {
                campaignLogger.i("BaseContainer", LJIJ("kitView is exist. needn't rebuild."));
            } else {
                LJIJJLI(bulletContainerView);
            }
        }
    }

    public final String LJIJ(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("##");
        sb.append(this.d);
        sb.append("## ");
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public final void LJIJJLI(BulletContainerView bulletContainerView) {
        if (this.e) {
            CampaignLogger.INSTANCE.d("BaseContainer", LJIJ("rebuild kitView success"));
            bulletContainerView.reLoadUri();
            C1FO3.LIZ(this.d);
        }
    }

    public C2310121FNv(String str, C1FO4 campaignContainer) {
        Intrinsics.checkNotNullParameter(campaignContainer, "campaignContainer");
        this.a = str;
        this.b = campaignContainer;
        this.d = "";
    }

    public static View LJIJI(Context context, View view) {
        Intrinsics.checkNotNullParameter(context, "context");
        int i = C14HE.LJIIL;
        C920003bv.LIZ.getClass();
        int iLJFF = C14HE.LJFF(context);
        RelativeLayout relativeLayout = new RelativeLayout(context);
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new RelativeLayout.LayoutParams(-1, -1));
            view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), iLJFF);
        }
        relativeLayout.addView(view);
        View view2 = new View(context);
        view2.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF000000"));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, new RelativeLayout.LayoutParams(-1, -2));
        ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
        layoutParams2.height = iLJFF;
        layoutParams2.addRule(12);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams2);
        relativeLayout.addView(view2);
        return relativeLayout;
    }
}
