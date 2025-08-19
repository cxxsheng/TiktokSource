package com.bytedance.android.live.profile.ui.component.descriptioncomponent;

import X.AbstractC954790aqQ;
import X.C0BOU;
import X.C1621630sBy;
import X.C1926407Zr;
import X.C953280anz;
import X.C954840aqV;
import X.C955080aqt;
import X.InterfaceC954800aqR;
import X.InterfaceC954850aqW;
import X.InterfaceC954870aqY;
import Y.ACListenerS19S0200000_6;
import Y.ACListenerS7S0300000_6;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.monitor.CommonLifecycle;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.CarouselItem;
import com.bytedance.android.live.base.model.user.LynxContainer;
import com.bytedance.android.live.base.model.user.MyLiveCarouselItem;
import com.bytedance.android.live.base.model.user.NewProfileUser;
import com.bytedance.android.live.base.model.user.ProfileUpperArea;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.UriUtils;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.profile.model.EnterExitStateType;
import com.bytedance.android.live.profile.ui.base.ComponentType;
import com.bytedance.android.live.profile.ui.base.ProfileContextKt;
import com.bytedance.android.live.room.api.view.SimpleIndicatorTextSwitcher2;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.LynxView;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS100S0400000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class ProfileMyLiveTopRightEntranceComponent extends AbstractC954790aqQ {
    public final InterfaceC954850aqW LIZIZ;
    public HSImageView LIZJ;
    public SimpleIndicatorTextSwitcher2 LIZLLL;
    public Context LJ;
    public Disposable LJFF;
    public boolean LJI;
    public final HashMap<String, Integer> LJII;

    @Override // X.AbstractC954790aqQ, X.InterfaceC955240ar9
    public final void LJFF(NewProfileUser user) {
        Intrinsics.checkNotNullParameter(user, "user");
    }

    @Override // X.InterfaceC955240ar9
    public final void LJIIIIZZ(NewProfileUser newUser) {
        Intrinsics.checkNotNullParameter(newUser, "newUser");
    }

    @Override // X.InterfaceC955240ar9
    public final ComponentType getComponentType() {
        return ComponentType.MyLiveTopRightArea.INSTANCE;
    }

    @Override // X.AbstractC954790aqQ, X.InterfaceC955240ar9
    public final void LIZJ() {
        Disposable disposable = this.LJFF;
        if (disposable != null && (!disposable.isDisposed())) {
            disposable.dispose();
        }
    }

    public ProfileMyLiveTopRightEntranceComponent(C954840aqV profileContext) {
        Intrinsics.checkNotNullParameter(profileContext, "profileContext");
        this.LIZIZ = profileContext;
        this.LJII = new HashMap<>();
    }

    @Override // X.AbstractC954790aqQ, X.InterfaceC955240ar9
    public final void LJ(InterfaceC954800aqR interfaceC954800aqR) {
        HSImageView hSImageView;
        this.LJ = ((C955080aqt) interfaceC954800aqR).getContext();
        View viewLIZIZ = ((C955080aqt) interfaceC954800aqR).LIZIZ(R.layout.__res_0x7f0d406e, true);
        SimpleIndicatorTextSwitcher2 simpleIndicatorTextSwitcher2 = null;
        if (viewLIZIZ != null) {
            hSImageView = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ, R.id._1cf_res_0x7f0ab223);
        } else {
            hSImageView = null;
        }
        this.LIZJ = hSImageView;
        if (viewLIZIZ != null) {
            simpleIndicatorTextSwitcher2 = (SimpleIndicatorTextSwitcher2) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ, R.id._1cd_res_0x7f0ab221);
        }
        this.LIZLLL = simpleIndicatorTextSwitcher2;
        if (simpleIndicatorTextSwitcher2 != null) {
            simpleIndicatorTextSwitcher2.a = new C0BOU();
        }
    }

    @Override // X.InterfaceC955240ar9
    public final void LIZLLL(NewProfileUser user) {
        MyLiveCarouselItem myLiveCarouselItem;
        boolean z;
        HSImageView hSImageView;
        Intrinsics.checkNotNullParameter(user, "user");
        ProfileUpperArea profileUpperArea = user.upperArea;
        if (profileUpperArea != null && (myLiveCarouselItem = profileUpperArea.carousel) != null) {
            IImageModel iImageModel = myLiveCarouselItem.icon;
            if (iImageModel != null && iImageModel.getWidth() > 0 && (hSImageView = this.LIZJ) != null) {
                LayoutParamExtensionsKt.LJIILL(hSImageView, UtilityKotlinExtentionsKt.LJIIJ(myLiveCarouselItem.icon.getWidth()));
            }
            ImageUtil.LJ(this.LIZJ, myLiveCarouselItem.icon, 0);
            List<CarouselItem> list = myLiveCarouselItem.items;
            if (list != null && list.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                HSImageView hSImageView2 = this.LIZJ;
                if (hSImageView2 != null) {
                    LayoutParamExtensionsKt.LJIILIIL(hSImageView2, 0);
                }
                HSImageView hSImageView3 = this.LIZJ;
                if (hSImageView3 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(hSImageView3, new ACListenerS19S0200000_6(this, user, 28));
                }
                String idStr = user.baseProfileInfo.getIdStr();
                Intrinsics.checkNotNullExpressionValue(idStr, "<get-idStr>(...)");
                LJIIL(idStr, null);
                return;
            }
            HSImageView hSImageView4 = this.LIZJ;
            if (hSImageView4 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(hSImageView4, new ACListenerS7S0300000_6(this, user, myLiveCarouselItem, 16));
            }
            List<CarouselItem> list2 = myLiveCarouselItem.items;
            if (list2 != null) {
                ArrayList arrayList = new ArrayList();
                for (CarouselItem carouselItem : list2) {
                    String str = carouselItem.text;
                    if (str != null) {
                        arrayList.add(new C1926407Zr(str, new ACListenerS7S0300000_6(this, user, carouselItem, 17)));
                    }
                }
                if (!arrayList.isEmpty()) {
                    Disposable disposable = this.LJFF;
                    if (disposable != null && (true ^ disposable.isDisposed())) {
                        disposable.dispose();
                    }
                    this.LJFF = ProfileContextKt.LJII(this.LIZIZ, EnterExitStateType.ENTER_END, new ALambdaS100S0400000_22(this, (ProfileMyLiveTopRightEntranceComponent) arrayList, (List<C1926407Zr>) myLiveCarouselItem, (MyLiveCarouselItem) user, (NewProfileUser) 5));
                }
            }
        }
    }

    public final void LJIIL(String str, CarouselItem carouselItem) {
        if (carouselItem != null) {
            Integer num = this.LJII.get(carouselItem.scene);
            if (num != null && num.intValue() == 1) {
                return;
            }
            String str2 = carouselItem.scene;
            if (str2 != null) {
                this.LJII.put(str2, 1);
            }
        }
        LJIILIIL("livesdk_my_live_page_message_show", str, carouselItem);
    }

    public static void LJIILIIL(String str, String str2, CarouselItem carouselItem) {
        String str3;
        String str4;
        Pair[] pairArr = new Pair[4];
        str2.toString();
        pairArr[0] = TuplesKt.to("user_id", str2);
        if (carouselItem == null || (str3 = carouselItem.scene) == null) {
            str3 = "";
        }
        pairArr[1] = TuplesKt.to("message_content", str3);
        if (carouselItem != null) {
            str4 = "have_message_notification";
        } else {
            str4 = "no_message_notification";
        }
        pairArr[2] = TuplesKt.to("message_status", str4);
        pairArr[3] = TuplesKt.to("previous_page", "my_live");
        MiddlewareLiveLogger.inst().sendLog(str, MapsKt__MapsKt.mapOf(pairArr), new Object[0]);
    }

    public final void LJIIJJI(Context context, NewProfileUser newProfileUser, CarouselItem carouselItem) {
        ProfileUpperArea profileUpperArea;
        MyLiveCarouselItem myLiveCarouselItem;
        LynxContainer lynxContainer;
        String str;
        ProfileUpperArea profileUpperArea2;
        String str2;
        MyLiveCarouselItem myLiveCarouselItem2;
        int iLJI;
        if (context != null && (profileUpperArea = newProfileUser.upperArea) != null && (myLiveCarouselItem = profileUpperArea.carousel) != null && (lynxContainer = myLiveCarouselItem.jumpContainer) != null && (str = lynxContainer.scheme) != null) {
            final String str3 = lynxContainer.extraJson;
            if (str3 == null) {
                str3 = "";
            }
            Uri uri = Uri.parse(str);
            String queryParameter = uri.getQueryParameter("url");
            if (queryParameter == null) {
                queryParameter = "";
            }
            Uri.Builder builderBuildUpon = Uri.parse(queryParameter).buildUpon();
            if ((carouselItem == null || (str2 = carouselItem.scene) == null) && ((profileUpperArea2 = newProfileUser.upperArea) == null || (myLiveCarouselItem2 = profileUpperArea2.carousel) == null || (str2 = myLiveCarouselItem2.backupScene) == null)) {
                str2 = "";
            }
            builderBuildUpon.appendQueryParameter("default_scene", str2);
            String string = builderBuildUpon.build().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            Uri.Builder builderBuildUpon2 = UriUtils.removeQueryParameter(uri, "url").buildUpon();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("");
            InterfaceC954870aqY interfaceC954870aqYLJIILIIL = ProfileContextKt.LJIILIIL(this.LIZIZ);
            if (interfaceC954870aqYLJIILIIL != null) {
                iLJI = interfaceC954870aqYLJIILIIL.LJI();
            } else {
                iLJI = 0;
            }
            sb.append((int) C1621630sBy.LJJIJ(iLJI));
            String string2 = builderBuildUpon2.appendQueryParameter("height", StringBuilderCache.release(sb)).appendQueryParameter("url", string).build().toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            IBaseBrowserService iBaseBrowserService = (IBaseBrowserService) ServiceManager.LJIIJ(IBaseBrowserService.class);
            Uri uri2 = Uri.parse(string2);
            Intrinsics.checkNotNullExpressionValue(uri2, "parse(...)");
            iBaseBrowserService.showHybridDialog(context, uri2, new CommonLifecycle() { // from class: X.0as8
                @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                public final void onBeforeCreateRenderData(View hybridView) {
                    Intrinsics.checkNotNullParameter(hybridView, "hybridView");
                    super.onBeforeCreateRenderData(hybridView);
                    if (hybridView instanceof LynxView) {
                        ((LynxView) hybridView).updateGlobalProps(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("my_live_extra", str3)));
                    }
                }
            });
            String idStr = newProfileUser.baseProfileInfo.getIdStr();
            Intrinsics.checkNotNullExpressionValue(idStr, "<get-idStr>(...)");
            LJIILIIL("livesdk_my_live_page_message_click", idStr, carouselItem);
            if (!C953280anz.LIZ.getValue().booleanValue()) {
                this.LIZIZ.dismiss();
            }
        }
    }
}
