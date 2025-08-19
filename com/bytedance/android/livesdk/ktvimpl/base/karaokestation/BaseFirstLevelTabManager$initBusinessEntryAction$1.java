package com.bytedance.android.livesdk.ktvimpl.base.karaokestation;

import X.C1621630sBy;
import X.C269880Ab9;
import X.C270760AcZ;
import X.C668970Q5s;
import X.InterfaceC654820PfZ;
import android.view.View;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.ktv.common.karaokestation.model.FirstLevelTab;
import com.bytedance.android.live.ktv.common.model.KtvMode;
import com.bytedance.android.live.ktv.common.util.KtvSettingHelper;
import com.bytedance.android.live.room.IMiddlewareRoomService;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.BaseFirstLevelTabManager;
import com.bytedance.android.livesdk.ktvimpl.base.logger.KtvLoggerHelper;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.google.android.material.tabs.TabLayout;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class BaseFirstLevelTabManager$initBusinessEntryAction$1 extends Lambda implements Function5<HSImageView, Function0<? extends Unit>, FragmentActivity, List<? extends InterfaceC654820PfZ>, TabLayout, Unit> {
    public final /* synthetic */ BaseFirstLevelTabManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseFirstLevelTabManager$initBusinessEntryAction$1(BaseFirstLevelTabManager baseFirstLevelTabManager) {
        super(5);
        this.this$0 = baseFirstLevelTabManager;
    }

    @Override // kotlin.jvm.functions.Function5
    public /* bridge */ /* synthetic */ Unit invoke(HSImageView hSImageView, Function0<? extends Unit> function0, FragmentActivity fragmentActivity, List<? extends InterfaceC654820PfZ> list, TabLayout tabLayout) {
        HSImageView hSImageView2 = hSImageView;
        final Function0<? extends Unit> function02 = function0;
        final FragmentActivity fragmentActivity2 = fragmentActivity;
        final List<? extends InterfaceC654820PfZ> firstLevelTabFragmentList = list;
        final TabLayout tabLayout2 = tabLayout;
        Intrinsics.checkNotNullParameter(firstLevelTabFragmentList, "firstLevelTabFragmentList");
        final BaseFirstLevelTabManager baseFirstLevelTabManager = this.this$0;
        baseFirstLevelTabManager.getClass();
        if (C269880Ab9.LIZ() != KtvMode.SOLO_KTV && !C270760AcZ.LJIIIIZZ() && hSImageView2 != null) {
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("https://");
            sb.append("lf1-webcastcdn-tos.douyinstatic.com");
            sb.append("/obj/live-android/");
            sb.append((String) C668970Q5s.LJLJJL.getValue(null, C668970Q5s.LIZ[82]));
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setUri(StringBuilderCache.release(sb));
            AbstractDraweeController abstractDraweeControllerBuild = pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build();
            GenericDraweeHierarchy hierarchy = hSImageView2.getHierarchy();
            if (hierarchy != null) {
                hierarchy.setActualImageScaleType(ScalingUtils.ScaleType.FIT_XY);
            }
            hSImageView2.setController(abstractDraweeControllerBuild);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(hSImageView2, new LinearLayout.LayoutParams(-1, (int) (C1621630sBy.LJJI() / 9.375f)));
            if ((!firstLevelTabFragmentList.isEmpty()) && baseFirstLevelTabManager.LJI(0, firstLevelTabFragmentList)) {
                UtilityKotlinExtentionsKt.LJIL(hSImageView2);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(hSImageView2, new View.OnClickListener() { // from class: X.0PeU
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) throws JSONException {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, ViewOnClickListenerC654150PeU.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(ViewOnClickListenerC654150PeU viewOnClickListenerC654150PeU, View view) throws JSONException {
                    int value;
                    String simpleName;
                    String str;
                    TabLayout tabLayout3 = tabLayout2;
                    if (tabLayout3 != null) {
                        value = tabLayout3.getSelectedTabPosition();
                    } else {
                        value = FirstLevelTab.Unknown.getValue();
                    }
                    if (value < firstLevelTabFragmentList.size() && value >= 0) {
                        BaseFirstLevelTabManager baseFirstLevelTabManager2 = baseFirstLevelTabManager;
                        int value2 = firstLevelTabFragmentList.get(value).getFirstLevelTab().getValue();
                        baseFirstLevelTabManager2.getClass();
                        if (value2 == FirstLevelTab.OrderedSongTab.getValue()) {
                            str = "banner_ready";
                        } else if (value2 == FirstLevelTab.OrderSongTab.getValue()) {
                            str = "banner_order";
                        } else {
                            str = "";
                        }
                        String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
                        currentUserIdStr.toString();
                        currentUserIdStr.toString();
                        InterfaceC651360PZz interfaceC651360PZz = C651350PZy.LIZ;
                        if (interfaceC651360PZz != null) {
                            interfaceC651360PZz.LJIIIZ(currentUserIdStr, str);
                        }
                        String functionType = KtvLoggerHelper.LJJIJIIJI(C270760AcZ.LIZJ());
                        String str2 = C655520Pgh.LIZ;
                        String liveType = C270760AcZ.LIZLLL();
                        Intrinsics.checkNotNullParameter(liveType, "liveType");
                        Intrinsics.checkNotNullParameter(functionType, "functionType");
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("live_type", liveType);
                        jSONObject.put("function_type", functionType);
                        try {
                            if (KtvSettingHelper.LJIILL()) {
                                jSONObject.put("first_level_tab_ser", FirstLevelTab.RealTimeChorusTab.getValue());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.l.kt.com.uti.ktv33", "obtsolktschjstr", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("sslocal://webcast_enter_solo_ktv?source=");
                        sb2.append(str);
                        sb2.append("&source_params=");
                        sb2.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                        ((IMiddlewareRoomService) ServiceManager.LJIIJ(IMiddlewareRoomService.class)).actionHandler().handle(fragmentActivity2, StringBuilderCache.release(sb2));
                        Function0<Unit> function03 = function02;
                        if (function03 != null) {
                            function03.invoke();
                        }
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb3 = new StringBuilder();
                            sb3.append(System.currentTimeMillis());
                            sb3.append(",2,");
                            sb3.append(viewOnClickListenerC654150PeU.toString());
                            sb3.append(',');
                            if (view == null) {
                                simpleName = null;
                            } else {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb3.append(simpleName);
                            sb3.append(',');
                            sb3.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb3.toString());
                        }
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.a.li.ktv.ba.ka.BaseFirstLevelTabManager$initBusinessEntry$1$1", "com_bytedance_android_livesdk_ktvimpl_base_karaokestation_BaseFirstLevelTabManager$initBusinessEntry$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        return Unit.INSTANCE;
    }
}
