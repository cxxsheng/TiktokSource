package X;

import android.R;
import android.app.Activity;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.ies.android.rifle.Rifle;
import com.bytedance.ies.android.rifle.container.ContainerViewStrategy;
import com.bytedance.ies.android.rifle.initializer.depend.business.BaseUriLoadDelegate;
import com.bytedance.ies.android.rifle.loader.RifleLoaderBuilder;
import com.bytedance.ies.bullet.ui.common.BaseBulletActivityDelegate;
import com.ss.android.ugc.aweme.ad.hybrid.api.AdHybridServiceProvider;
import com.ss.android.ugc.aweme.ad.hybrid.api.IAdHybridService;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.log.IAdLogService;
import com.ss.android.ugc.aweme.commercialize.model.feed.model.AdLynxContainerModel;
import com.ss.android.ugc.aweme.commercialize.utils.FeedAdLynxOptScene;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qkD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1565980qkD extends BaseBulletActivityDelegate {
    public boolean a;
    public long b;
    public long c;
    public final /* synthetic */ C1566260qkf d;

    public C1565980qkD(C1566260qkf c1566260qkf) {
        this.d = c1566260qkf;
    }

    @Override // com.bytedance.ies.bullet.ui.common.BaseBulletActivityDelegate, com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
    public final void onPause(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.b = System.currentTimeMillis() - this.c;
    }

    @Override // com.bytedance.ies.bullet.ui.common.BaseBulletActivityDelegate, com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
    public final void onDestroy(Activity activity) {
        Long creativeId;
        String logExtra;
        AwemeRawAd awemeRawAd;
        AwemeRawAd awemeRawAd2;
        AwemeRawAd awemeRawAd3;
        Intrinsics.checkNotNullParameter(activity, "activity");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("duration", Long.valueOf(this.b));
        C1566260qkf c1566260qkf = this.d;
        int i = 0;
        if (c1566260qkf != null) {
            int i2 = c1566260qkf.q;
            if (i2 != 1) {
                if (i2 == 2) {
                    i = 4;
                }
            } else {
                i = 3;
            }
        }
        linkedHashMap.put("enter_from", Integer.valueOf(i));
        linkedHashMap.put("event", "interactive_assistant_card");
        IAdLogService iAdLogServiceLJI = AdLogService.LJI();
        C1566260qkf c1566260qkf2 = this.d;
        Long groupId = null;
        if (c1566260qkf2 != null && (awemeRawAd3 = c1566260qkf2.s) != null) {
            creativeId = awemeRawAd3.getCreativeId();
        } else {
            creativeId = null;
        }
        String strValueOf = String.valueOf(creativeId);
        C1566260qkf c1566260qkf3 = this.d;
        if (c1566260qkf3 != null && (awemeRawAd2 = c1566260qkf3.s) != null) {
            logExtra = awemeRawAd2.getLogExtra();
        } else {
            logExtra = null;
        }
        C1566260qkf c1566260qkf4 = this.d;
        if (c1566260qkf4 != null && (awemeRawAd = c1566260qkf4.s) != null) {
            groupId = awemeRawAd.getGroupId();
        }
        C19818112Zc c19818112ZcLIZ = iAdLogServiceLJI.LIZ("landing_ad", "exit", strValueOf, logExtra, String.valueOf(groupId), null);
        c19818112ZcLIZ.LIZ(linkedHashMap);
        c19818112ZcLIZ.LJIIIZ();
    }

    @Override // com.bytedance.ies.bullet.ui.common.BaseBulletActivityDelegate, com.bytedance.ies.bullet.core.container.IBulletActivityDelegate
    public final void onResume(Activity activity) {
        AdLynxContainerModel adLynxContainerModel;
        AdLynxContainerModel adLynxContainerModel2;
        String templateUrl;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (!this.a) {
            final FrameLayout frameLayout = new FrameLayout(activity);
            ViewGroup viewGroup = (ViewGroup) activity.findViewById(R.id.content);
            if (viewGroup != null) {
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
                layoutParams.gravity = 80;
                viewGroup.addView(frameLayout, layoutParams);
            }
            C1566260qkf c1566260qkf = this.d;
            if (c1566260qkf != null) {
                AdLynxContainerModel adLynxContainerModel3 = c1566260qkf.i;
                int i = 4;
                if (((adLynxContainerModel3 != null && adLynxContainerModel3.getSceneType() == 4) || ((adLynxContainerModel = c1566260qkf.i) != null && adLynxContainerModel.getLynxType() == 13)) && (adLynxContainerModel2 = c1566260qkf.i) != null && (templateUrl = adLynxContainerModel2.getTemplateUrl()) != null) {
                    Bundle bundle = null;
                    Map<String, ? extends Object> mapLIZJ = C1570630qri.LIZJ(c1566260qkf, null, null);
                    int i2 = c1566260qkf.q;
                    if (i2 != 1) {
                        if (i2 != 2) {
                            i = 0;
                        }
                    } else {
                        i = 3;
                    }
                    mapLIZJ.put("ai_card_scene", Integer.valueOf(i));
                    RifleLoaderBuilder rifleLoaderBuilderWith = Rifle.Companion.with(templateUrl, new ContainerViewStrategy() { // from class: X.0qkE
                        @Override // com.bytedance.ies.android.rifle.container.ContainerViewStrategy
                        public final boolean needAutoReleaseWhenDetached() {
                            return true;
                        }

                        @Override // com.bytedance.ies.android.rifle.container.ContainerViewStrategy
                        public final ViewGroup getContainerView() {
                            return frameLayout;
                        }

                        @Override // com.bytedance.ies.android.rifle.container.ContainerViewStrategy
                        public final ViewGroup.LayoutParams getLayoutParams() {
                            return new ViewGroup.LayoutParams(-1, -1);
                        }
                    });
                    Bundle bundle2 = c1566260qkf.k;
                    if (bundle2 != null) {
                        bundle2.putInt("lynx_preset_height_spec", View.MeasureSpec.makeMeasureSpec(1073741823, Integer.MIN_VALUE));
                        bundle = bundle2;
                    }
                    C1552850qP2 c1552850qP2 = new C1552850qP2(templateUrl, bundle, FeedAdLynxOptScene.AD_RIFLE_MIX_CARD);
                    c1552850qP2.LIZLLL();
                    Bundle bundleLIZIZ = c1552850qP2.LIZIZ();
                    bundleLIZIZ.remove("__x_session_id");
                    rifleLoaderBuilderWith.params(bundleLIZIZ);
                    rifleLoaderBuilderWith.lynxGlobalPropsMap(mapLIZJ);
                    rifleLoaderBuilderWith.LJJIIJZLJL = "cp_mix_card";
                    final C1566250qke c1566250qke = c1566260qkf.g.LIZ;
                    final Integer numValueOf = Integer.valueOf(c1566260qkf.q);
                    rifleLoaderBuilderWith.uriLoadDelegate(new BaseUriLoadDelegate() { // from class: X.0qkF
                        public boolean a;

                        @Override // com.bytedance.ies.android.rifle.initializer.depend.business.BaseUriLoadDelegate, com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                        public final void onLoadFail(Uri uri, Throwable e) {
                            int iIntValue;
                            Intrinsics.checkNotNullParameter(uri, "uri");
                            Intrinsics.checkNotNullParameter(e, "e");
                            if (c1566250qke == null || this.a) {
                                return;
                            }
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            int i3 = 0;
                            linkedHashMap.put(MiPushCommandMessage.KEY_REASON, 0);
                            Integer num = numValueOf;
                            if (num != null) {
                                iIntValue = num.intValue();
                            } else {
                                iIntValue = 0;
                            }
                            if (iIntValue != 1) {
                                if (iIntValue == 2) {
                                    i3 = 4;
                                }
                            } else {
                                i3 = 3;
                            }
                            linkedHashMap.put("enter_from", Integer.valueOf(i3));
                            linkedHashMap.put("event", "interactive_assistant_card");
                            IAdLogService iAdLogServiceLJI = AdLogService.LJI();
                            C1566250qke c1566250qke2 = c1566250qke;
                            C19818112Zc c19818112ZcLIZ = iAdLogServiceLJI.LIZ("landing_ad", "othershow_fail", c1566250qke2.LIZJ, c1566250qke2.LIZLLL, String.valueOf(c1566250qke2.LJ), null);
                            c19818112ZcLIZ.LIZLLL("interactive_assistant_card", "refer");
                            c19818112ZcLIZ.LIZ(linkedHashMap);
                            c19818112ZcLIZ.LJIIIZ();
                            this.a = true;
                        }
                    });
                    IAdHybridService iAdHybridServiceLIZ = AdHybridServiceProvider.LIZ();
                    if (iAdHybridServiceLIZ != null) {
                        iAdHybridServiceLIZ.LJI(rifleLoaderBuilderWith);
                        rifleLoaderBuilderWith.load();
                    }
                }
            }
            this.a = true;
            this.c = System.currentTimeMillis();
        }
    }
}
