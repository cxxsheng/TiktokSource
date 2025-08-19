package X;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.PopupWindow;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.chatroom.ui.QuickShotPopupWindow;
import com.bytedance.android.livesdk.chatroom.ui.QuickShotPresenter;
import com.bytedance.android.livesdk.chatroom.ui.VideoViewParams;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.IToolbarManager$IToolbarBehavior$CC;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.vs_base.util.DataCenterExtensionsKt;
import com.bytedance.android.livesdk.chatroom.widget.quickshot.QuickShotParam;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.reddot.RedDot;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSToolbarConfigData;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.utility.SharedPrefHelper;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06pF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1767006pF implements C078W, InterfaceC1767806pN {
    public final Context a;
    public final IRoom b;
    public final boolean c;
    public DataCenter d;
    public boolean e;
    public SharedPrefHelper f;
    public QuickShotPresenter g;
    public View h;

    @Override // X.C078W
    public final /* synthetic */ void KC(C1888507Lc c1888507Lc) {
        IToolbarManager$IToolbarBehavior$CC.$default$onBehaviorUpdate(c1888507Lc, this);
    }

    @Override // X.C078W
    public final /* synthetic */ void j0(View view, DataCenter dataCenter) {
        IToolbarManager$IToolbarBehavior$CC.$default$onUnload(this, view, dataCenter);
    }

    @Override // X.C078W
    public final /* synthetic */ void onDialogClose() {
        IToolbarManager$IToolbarBehavior$CC.$default$onDialogClose(this);
    }

    @Override // X.C078W
    public final /* synthetic */ void onHide(boolean z) {
        IToolbarManager$IToolbarBehavior$CC.$default$onHide(this, z);
    }

    @Override // X.C078W
    public final /* synthetic */ RedDot q() {
        return IToolbarManager$IToolbarBehavior$CC.$default$configRedDot(this);
    }

    @Override // X.C078W
    public final /* synthetic */ void qd(AbstractC1128204Mr abstractC1128204Mr) {
        IToolbarManager$IToolbarBehavior$CC.$default$onCommand(this, abstractC1128204Mr);
    }

    @Override // X.C078W
    public final /* synthetic */ void ry(ToolbarButton toolbarButton) {
        IToolbarManager$IToolbarBehavior$CC.$default$setCurToolbarButton(this, toolbarButton);
    }

    @Override // X.C078W
    public final /* synthetic */ void setAlpha(float f) {
        IToolbarManager$IToolbarBehavior$CC.$default$setAlpha(this, f);
    }

    @Override // X.C078W
    public final /* synthetic */ boolean showRedDot() {
        return IToolbarManager$IToolbarBehavior$CC.$default$showRedDot(this);
    }

    public final DataCenter LIZIZ() {
        DataCenter dataCenter = this.d;
        if (dataCenter != null) {
            return dataCenter;
        }
        Intrinsics.throwUninitializedPropertyAccessException("currentDataCenter");
        return null;
    }

    public final boolean LIZJ() {
        if (DataCenterExtensionsKt.LJ(LIZIZ()).isMergeVSRoom() && !PadConfigUtils.LIZJ()) {
            return true;
        }
        return false;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, C1767006pF.class.getName());
            LIZ(this, view);
        }
    }

    @Override // X.C078W
    public final void Fq(C1888507Lc c1888507Lc) {
        SimpleDraweeView simpleDraweeView;
        int i;
        List<String> urls;
        IToolbarManager$IToolbarBehavior$CC.$default$onShow(c1888507Lc, this);
        if (this.c) {
            ImageView imageView = null;
            if (c1888507Lc != null && c1888507Lc.LIZJ != null) {
                IImageModel iImageModel = c1888507Lc.LIZJ;
                if (iImageModel != null) {
                    urls = iImageModel.getUrls();
                } else {
                    urls = null;
                }
                if (!C1767106pG.LIZ(urls)) {
                    View view = this.h;
                    if (view != null) {
                        imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.yz7);
                    }
                    ImageUtil.LJ(imageView, c1888507Lc.LIZJ, 0);
                    return;
                }
            }
        }
        View view2 = this.h;
        if (view2 == null || (simpleDraweeView = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.yz7)) == null) {
            return;
        }
        if (this.e) {
            i = R.drawable.__res_0x7f087174;
        } else {
            i = R.drawable.__res_0x7f087173;
        }
        simpleDraweeView.setImageResource(i);
    }

    public static void LIZ(C1767006pF c1767006pF, View view) {
        String simpleName;
        if (c1767006pF.LIZIZ() != null) {
            InterfaceC18484075r interfaceC18484075rLJIIJJI = AnonymousClass0701.LJIIJJI();
            Map<String, String> mapEmptyMap = MapsKt__MapsKt.emptyMap();
            C274780Aj3 c274780Aj3 = new C274780Aj3();
            c274780Aj3.LIZ = "live";
            c274780Aj3.LJFF = "click";
            c274780Aj3.LIZIZ = "live_detail";
            interfaceC18484075rLJIIJJI.sendLog("livesdk_screen_shot_icon_click", mapEmptyMap, c274780Aj3, IRoom.class);
        }
        QuickShotPresenter quickShotPresenter = c1767006pF.g;
        if (quickShotPresenter != null) {
            quickShotPresenter.LIZIZ(System.currentTimeMillis());
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(c1767006pF.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ui.beh.ToolbarQuickScreenshotBehavior", "com_bytedance_android_livesdk_chatroom_ui_behavior_ToolbarQuickScreenshotBehavior_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // X.C078W
    public final void LLLLLLIL(View view, DataCenter dataCenter) {
        boolean zBooleanValue;
        EpisodeExtraInfo episodeExtraInfo;
        List<VSToolbarConfigData> list;
        int i;
        int i2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        IToolbarManager$IToolbarBehavior$CC.$default$onLoad(this, view, dataCenter);
        this.h = view;
        SharedPrefHelper sharedPrefHelperLIZJ = SharedPrefHelper.LIZJ(C1621630sBy.LJI(), "douyin_quick_screenshot");
        Intrinsics.checkNotNullExpressionValue(sharedPrefHelperLIZJ, "from(...)");
        this.f = sharedPrefHelperLIZJ;
        this.d = dataCenter;
        IRoom iRoom = DataCenterExtensionsKt.LIZ;
        Boolean bool = (Boolean) dataCenter.get("data_is_anchor", (String) Boolean.FALSE);
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        boolean z = !zBooleanValue;
        this.e = z;
        if (z) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.yz7);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                int iLJIIJ = UtilityKotlinExtentionsKt.LJIIJ(38);
                UIUtils.setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, iLJIIJ, iLJIIJ);
            }
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null) {
                i2 = layoutParams.width;
            } else {
                i2 = 0;
            }
            if (i2 == UtilityKotlinExtentionsKt.LJIIJ(36)) {
                C1669806Yz.LJFF(view, UtilityKotlinExtentionsKt.LJIIJ(38));
            }
        }
        this.g = new QuickShotPresenter(this.a, LIZIZ(), this.b, this);
        AnonymousClass0701.LJIIJJI().LIZIZ(dataCenter);
        IEpisodeExtraInfo episodeExtra = this.b.getEpisodeExtra();
        Object obj = null;
        if ((episodeExtra instanceof EpisodeExtraInfo) && (episodeExtraInfo = (EpisodeExtraInfo) episodeExtra) != null && (list = episodeExtraInfo.pannelToolbarList) != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (((VSToolbarConfigData) next).getToolbarType() == 11) {
                    obj = next;
                    break;
                }
            }
            VSToolbarConfigData vSToolbarConfigData = (VSToolbarConfigData) obj;
            if (vSToolbarConfigData != null) {
                if (!this.c) {
                    if (vSToolbarConfigData.getIcon() != null) {
                        IImageModel icon = vSToolbarConfigData.getIcon();
                        Intrinsics.checkNotNull(icon);
                        if (icon.getUrls() != null) {
                            IImageModel icon2 = vSToolbarConfigData.getIcon();
                            Intrinsics.checkNotNull(icon2);
                            Intrinsics.checkNotNullExpressionValue(icon2.getUrls(), "<get-urls>(...)");
                            if (!r1.isEmpty()) {
                                ImageUtil.LJ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.yz7), vSToolbarConfigData.getIcon(), R.drawable.__res_0x7f087172);
                                return;
                            }
                        }
                    }
                    ((SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.yz7)).setImageResource(R.drawable.__res_0x7f087172);
                    return;
                }
                SimpleDraweeView simpleDraweeView = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.yz7);
                if (simpleDraweeView == null) {
                    return;
                }
                if (this.e) {
                    if (C07NY.LIZ.getValue().booleanValue()) {
                        i = R.drawable.__res_0x7f087175;
                    } else {
                        i = R.drawable.__res_0x7f087174;
                    }
                } else {
                    i = R.drawable.__res_0x7f087173;
                }
                simpleDraweeView.setImageResource(i);
            }
        }
    }

    public C1767006pF(IRoom mRoom, Context context, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mRoom, "mRoom");
        this.a = context;
        this.b = mRoom;
        this.c = z;
    }

    @Override // X.InterfaceC1767806pN
    public final void i0(int i, long j, String failReason) {
        Intrinsics.checkNotNullParameter(failReason, "failReason");
        if (LIZJ()) {
            C07NJ.LIZIZ(i, j, failReason);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("generate ScreenShot Fail:");
        sb.append(failReason);
        ALogger.e("ToolbarQuickScreenshotBehavior", StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC1767806pN
    public final PopupWindow Ga(long j, Bitmap bitmap, VideoViewParams videoParam) {
        int iLJFF;
        int iLJIILLIIL;
        float f;
        float f2;
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(videoParam, "videoParam");
        if (LIZJ()) {
            QuickShotParam quickShotParam = new QuickShotParam(null, bitmap, "", j);
            DataCenter dataCenter = LIZIZ();
            Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
            dataCenter.lambda$put$1("data_live_quick_shot_bitmap", quickShotParam);
            return null;
        }
        String currentUserId = C1696306dq.LIZ().getCurrentUserId();
        SharedPrefHelper sharedPrefHelper = this.f;
        if (sharedPrefHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("spHelper");
            sharedPrefHelper = null;
        }
        if (sharedPrefHelper != null) {
            iLJFF = sharedPrefHelper.LJFF(currentUserId, 0);
        } else {
            iLJFF = 0;
        }
        if (iLJFF < 3) {
            C1741306l6.LIZIZ("快拍海报保存成功", 0);
            SharedPrefHelper sharedPrefHelper2 = this.f;
            if (sharedPrefHelper2 != null) {
                sharedPrefHelper2.LJIIJ(Integer.valueOf(iLJFF + 1), currentUserId);
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("spHelper");
            }
        }
        if (this.c) {
            iLJIILLIIL = C1621630sBy.LJIILLIIL();
            f = 28.0f;
        } else {
            iLJIILLIIL = C1621630sBy.LJIILLIIL();
            f = 32.0f;
        }
        int iLIZJ = iLJIILLIIL - C1621630sBy.LIZJ(f);
        if (this.c) {
            f2 = 24.0f;
        } else {
            f2 = 61.0f;
        }
        int iLIZJ2 = C1621630sBy.LIZJ(f2);
        Context context = this.a;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        QuickShotPopupWindow quickShotPopupWindow = new QuickShotPopupWindow((Activity) context, bitmap, iLIZJ2, iLIZJ, j, C1621630sBy.LIZIZ(175.0f), videoParam);
        Context context2 = this.a;
        Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type android.app.Activity");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(quickShotPopupWindow, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(((Activity) context2).getWindow()), 0, 0, videoParam.c);
        LIZIZ();
        InterfaceC18484075r interfaceC18484075rLJIIJJI = AnonymousClass0701.LJIIJJI();
        Map<String, String> mapEmptyMap = MapsKt__MapsKt.emptyMap();
        C274780Aj3 c274780Aj3 = new C274780Aj3();
        c274780Aj3.LIZ = "live";
        c274780Aj3.LJFF = "show";
        c274780Aj3.LIZIZ = "live_detail";
        interfaceC18484075rLJIIJJI.sendLog("livesdk_screen_shot_photo_show", mapEmptyMap, c274780Aj3, IRoom.class);
        return quickShotPopupWindow;
    }

    @Override // X.InterfaceC1767806pN
    public final void r9(String path, long j, Bitmap bitmap, VideoViewParams videoParam) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(videoParam, "videoParam");
        if (LIZJ()) {
            C07NJ.LIZJ(LIZIZ(), new QuickShotParam(null, bitmap, path, j));
        } else {
            ALogger.i("ToolbarQuickScreenshotBehavior", "screenShot saved");
        }
    }
}
