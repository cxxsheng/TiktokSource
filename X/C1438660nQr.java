package X;

import Y.ACListenerS67S0100000_30;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcastgame.api.model.response.MiniAppEntrancePermissionResponse;
import com.bytedance.android.live.openplatform.impl.miniappanchor.choose.scope.MiniAppChooseScope;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nQr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1438660nQr extends C04YA {
    public static final /* synthetic */ int h = 0;
    public Map<Integer, View> c = new LinkedHashMap();
    public MiniAppChooseScope d;
    public final MiniAppEntrancePermissionResponse e;
    public String f;
    public String g;

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/live/openplatform/impl/miniappanchor/choose/page/intro/MiniAppChooseIntroFragment";
    }

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "MiniAppChooseIntroFragment";
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.c.clear();
    }

    public C1438660nQr() {
        MiniAppEntrancePermissionResponse value;
        InterfaceC1162704Zy<MiniAppEntrancePermissionResponse> interfaceC1162704ZyAl1;
        C1462200o2p.o.getClass();
        C1462200o2p c1462200o2pLIZ = C1461930o2O.LIZ();
        if (c1462200o2pLIZ != null && (interfaceC1162704ZyAl1 = c1462200o2pLIZ.al1()) != null) {
            value = interfaceC1162704ZyAl1.getValue();
        } else {
            value = null;
        }
        this.e = value;
        this.f = "";
        this.g = "0";
    }

    public final Map<String, String> uV() {
        String str;
        String str2;
        HashMap map = new HashMap();
        map.put("_param_for_special", "micro_app");
        MiniAppEntrancePermissionResponse miniAppEntrancePermissionResponse = this.e;
        if (miniAppEntrancePermissionResponse != null && miniAppEntrancePermissionResponse.permit) {
            str = "satisfied";
        } else {
            str = "not";
        }
        map.put("panel_type", str);
        map.put("live_type", this.f);
        map.put("anchor_id", this.g);
        map.put("is_partner", "0");
        if (C1468990oDm.LIZLLL(this.d)) {
            str2 = "in_live";
        } else {
            str2 = "before_live";
        }
        map.put("live_status", str2);
        return map;
    }

    public final View _$_findCachedViewById(int i) {
        if (this.c == null) {
            this.c = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.c.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.c.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        String str;
        Object objCreateFailure;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        Object obj = "0";
        super.onCreate(bundle);
        C1333790khi c1333790khiLIZJ = C1468990oDm.LIZJ(this.d);
        if (c1333790khiLIZJ == null || (str = c1333790khiLIZJ.LIZIZ) == null) {
            str = "";
        }
        this.f = str;
        try {
            IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
            if (iUserService == null || (interfaceC1485280oe3User = iUserService.user()) == null || (objCreateFailure = interfaceC1485280oe3User.getCurrentUserIdStr()) == null) {
                objCreateFailure = "0";
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.o.im.min6.cho1.pag.int14.min152", "oc", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        this.g = (String) obj;
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        String str;
        boolean z;
        int size;
        int i;
        String str2;
        String str3;
        List<MiniAppEntrancePermissionResponse.PermissionThresholdInfo> list;
        MiniAppEntrancePermissionResponse.PermissionThresholdInfo permissionThresholdInfo;
        List<MiniAppEntrancePermissionResponse.PermissionThresholdInfo> list2;
        MiniAppEntrancePermissionResponse.PermissionThresholdInfo permissionThresholdInfo2;
        List<MiniAppEntrancePermissionResponse.PermissionThresholdInfo> list3;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        SimpleDraweeView simpleDraweeView = (SimpleDraweeView) _$_findCachedViewById(R.id.lkv);
        MiniAppEntrancePermissionResponse miniAppEntrancePermissionResponse = this.e;
        if (miniAppEntrancePermissionResponse != null) {
            str = miniAppEntrancePermissionResponse.introImgUrl;
        } else {
            str = null;
        }
        simpleDraweeView.setImageURI(str);
        MiniAppEntrancePermissionResponse miniAppEntrancePermissionResponse2 = this.e;
        if (miniAppEntrancePermissionResponse2 != null && miniAppEntrancePermissionResponse2.permit) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            _$_findCachedViewById(R.id.cky).setVisibility(8);
            _$_findCachedViewById(R.id.ckz).setVisibility(0);
        }
        MiniAppEntrancePermissionResponse miniAppEntrancePermissionResponse3 = this.e;
        if (miniAppEntrancePermissionResponse3 != null && (list3 = miniAppEntrancePermissionResponse3.introInfo) != null) {
            size = list3.size();
        } else {
            size = 0;
        }
        if (1 <= size) {
            int i2 = 1;
            while (true) {
                TextView textView = new TextView(getContext());
                StringBuilder sb = StringBuilderCache.get();
                sb.append(i2);
                sb.append(".   ");
                textView.setText(StringBuilderCache.release(sb));
                textView.setId(i2);
                SceneContextHookUtil.setViewInvokePoint(textView, "com.bytedance.android.live.openplatform.impl.miniappanchor.choose.page.intro.MiniAppChooseIntroFragment.initView()");
                textView.setTextSize(12.0f);
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"));
                textView.setAlpha(0.75f);
                if (i2 == size) {
                    textView.setPadding(C1621630sBy.LIZJ(12.0f), 0, 0, C1621630sBy.LIZJ(18.0f));
                } else {
                    textView.setPadding(C1621630sBy.LIZJ(12.0f), 0, 0, C1621630sBy.LIZJ(12.0f));
                }
                TextView textView2 = new TextView(getContext());
                MiniAppEntrancePermissionResponse miniAppEntrancePermissionResponse4 = this.e;
                if (miniAppEntrancePermissionResponse4 == null || (list2 = miniAppEntrancePermissionResponse4.introInfo) == null || (permissionThresholdInfo2 = list2.get(i2 - 1)) == null || (str2 = permissionThresholdInfo2.desc) == null) {
                    str2 = "";
                }
                textView2.setText(str2);
                textView2.setTextSize(12.0f);
                textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"));
                textView2.setAlpha(0.75f);
                if (i2 == size) {
                    textView2.setPadding(0, 0, 0, C1621630sBy.LIZJ(18.0f));
                } else {
                    textView2.setPadding(0, 0, 0, C1621630sBy.LIZJ(12.0f));
                }
                TextView textView3 = new TextView(getContext());
                MiniAppEntrancePermissionResponse miniAppEntrancePermissionResponse5 = this.e;
                if (miniAppEntrancePermissionResponse5 == null || (list = miniAppEntrancePermissionResponse5.introInfo) == null || (permissionThresholdInfo = list.get(i2 - 1)) == null || (str3 = permissionThresholdInfo.status) == null) {
                    str3 = "";
                }
                textView3.setText(str3);
                textView3.setTextSize(12.0f);
                textView3.setGravity(5);
                if (!Intrinsics.areEqual(textView3.getText(), "已满足")) {
                    textView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"));
                } else {
                    textView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"));
                }
                textView3.setAlpha(0.75f);
                if (i2 == size) {
                    textView3.setPadding(0, 0, C1621630sBy.LIZJ(12.0f), C1621630sBy.LIZJ(18.0f));
                } else {
                    textView3.setPadding(0, 0, C1621630sBy.LIZJ(12.0f), C1621630sBy.LIZJ(12.0f));
                }
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
                layoutParams.addRule(9, -1);
                layoutParams.addRule(10, -1);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams);
                RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -2);
                layoutParams2.width = C1621630sBy.LIZJ(216.0f);
                layoutParams2.addRule(1, textView.getId());
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView2, layoutParams2);
                RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, -2);
                layoutParams3.width = C1621630sBy.LIZJ(90.0f);
                layoutParams3.addRule(11, -1);
                layoutParams3.addRule(10, -1);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView3, layoutParams3);
                RelativeLayout relativeLayout = new RelativeLayout(getContext());
                relativeLayout.addView(textView);
                relativeLayout.addView(textView2);
                relativeLayout.addView(textView3);
                ViewGroup viewGroup = (ViewGroup) _$_findCachedViewById(R.id._3y__res_0x7f0ac257);
                if (viewGroup != null) {
                    viewGroup.addView(relativeLayout, new LinearLayout.LayoutParams(-1, -2));
                }
                if (i2 == size) {
                    break;
                } else {
                    i2++;
                }
            }
        }
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.ckz);
        if (view_$_findCachedViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById, new ACListenerS67S0100000_30(this, 59));
        }
        C2359291HGy.LIZLLL().sendLog("livesdk_live_introduce_panel_show", uV(), new Object[0]);
        if (C1468990oDm.LIZLLL(this.d)) {
            i = 2;
        } else {
            i = 1;
        }
        C1439540nSH.LIZLLL(1, i, 1, "", "introduce");
        C1469180oE5 c1469180oE5LIZ = C1468990oDm.LIZ(this.d);
        if (c1469180oE5LIZ != null) {
            C1469180oE5.LIZIZ(c1469180oE5LIZ, "success", null, "intro", 6);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3f65, viewGroup, false);
    }
}
