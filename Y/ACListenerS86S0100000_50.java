package Y;

import X.C0LJD;
import X.C0XNL;
import X.C1776250wDM;
import X.C1G59;
import X.C1GKT;
import X.C2237981Cbp;
import X.C2312531FXc;
import X.C2334621GKb;
import X.C2334661GKf;
import X.InterfaceC2308161FGh;
import android.content.ComponentName;
import android.content.Intent;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.openplatform.auth.AuthParams;
import com.ss.android.ugc.aweme.openplatform.entity.auth.AuthInfoV4Response;
import com.ss.android.ugc.aweme.openplatform.ui.AuthCustomProfileActivity;
import com.ss.android.ugc.aweme.openplatform.ui.AwemeAuthFragment;
import com.ss.android.ugc.aweme.openplatform.viewmodel.AuthLevelViewModel;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoEditPageMobHelper;
import com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate;
import com.ss.android.ugc.gamora.editor.sticker.read.ReadTextEffectScene;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import org.json.JSONException;

/* loaded from: classes47.dex */
public class ACListenerS86S0100000_50 implements View.OnClickListener {
    public final int $t;
    public Object l0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException, SecurityException, IllegalArgumentException {
        switch (this.$t) {
            case 0:
                onClick$0(this, view);
                break;
            case 1:
                onClick$1(this, view);
                break;
            case 2:
                onClick$2(this, view);
                break;
        }
    }

    public ACListenerS86S0100000_50(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onClick$1(ACListenerS86S0100000_50 aCListenerS86S0100000_50, View view) throws JSONException, SecurityException, IllegalArgumentException {
        ((C2312531FXc) aCListenerS86S0100000_50.l0).k.run();
    }

    public static final void onClick$0(ACListenerS86S0100000_50 aCListenerS86S0100000_50, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS86S0100000_50, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS86S0100000_50.class.getName());
            LIZ$0(aCListenerS86S0100000_50, view);
        }
    }

    public static final void onClick$2(ACListenerS86S0100000_50 aCListenerS86S0100000_50, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS86S0100000_50, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS86S0100000_50.class.getName());
            LIZ$1(aCListenerS86S0100000_50, view);
        }
    }

    public static void LIZ$1(ACListenerS86S0100000_50 aCListenerS86S0100000_50, View view) {
        String simpleName;
        aCListenerS86S0100000_50.getClass();
        C1G59.LJIILIIL(C1776250wDM.LIZIZ, "[ReadText] done!");
        ((ReadTextEffectScene) aCListenerS86S0100000_50.l0).LLLLIILLL();
        InterfaceC2308161FGh interfaceC2308161FGh = ((ReadTextEffectScene) aCListenerS86S0100000_50.l0).p1;
        if (interfaceC2308161FGh != null) {
            interfaceC2308161FGh.O7();
        }
        IEditDataDelegate iEditDataDelegateLIZLLL = ((ReadTextEffectScene) aCListenerS86S0100000_50.l0).a.LIZLLL();
        C2237981Cbp c2237981CbpLLLILZ = ((ReadTextEffectScene) aCListenerS86S0100000_50.l0).LLLILZ();
        ReadTextEffectScene readTextEffectScene = (ReadTextEffectScene) aCListenerS86S0100000_50.l0;
        VideoEditPageMobHelper.LJLIIL(iEditDataDelegateLIZLLL, c2237981CbpLLLILZ, readTextEffectScene.C, readTextEffectScene.B, readTextEffectScene.i);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS86S0100000_50.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.st.rea4.ReadTextEffectScene$initView$4", "com_ss_android_ugc_gamora_editor_sticker_read_ReadTextEffectScene$initView$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$0(ACListenerS86S0100000_50 aCListenerS86S0100000_50, View view) {
        ComponentName componentName;
        String strLIZJ;
        String strLJ;
        Integer numValueOf;
        String str;
        String strLJ2;
        String str2;
        String str3;
        String str4;
        C0LJD c0ljd;
        C0LJD c0ljd2;
        C0LJD c0ljd3;
        AuthParams authParamsCl1;
        MutableLiveData<AuthInfoV4Response> mutableLiveData;
        AuthInfoV4Response value;
        C2334661GKf c2334661GKfLJJLIIIJLJLI;
        C2334621GKb c2334621GKbLIZJ;
        MutableLiveData<AuthInfoV4Response> mutableLiveData2;
        AuthInfoV4Response value2;
        C2334661GKf c2334661GKfLJJLIIIJLJLI2;
        C2334621GKb c2334621GKbLIZJ2;
        AuthParams authParamsCl12;
        String simpleName = null;
        if (!((AwemeAuthFragment) aCListenerS86S0100000_50.l0).isRestoreDelMenu && !NoDoubleClickUtils.isDoubleClick(view) && !((AwemeAuthFragment) aCListenerS86S0100000_50.l0).isSwitchingAccount()) {
            Intent intent = new Intent();
            FragmentActivity activity = ((AwemeAuthFragment) aCListenerS86S0100000_50.l0).getActivity();
            if (activity != null) {
                componentName = new ComponentName(activity, (Class<?>) AuthCustomProfileActivity.class);
            } else {
                componentName = null;
            }
            intent.setComponent(componentName);
            AuthLevelViewModel authLevelViewModel = ((AwemeAuthFragment) aCListenerS86S0100000_50.l0).authLevelViewModel;
            if (authLevelViewModel != null && (authParamsCl12 = authLevelViewModel.cl1()) != null) {
                strLIZJ = authParamsCl12.LIZJ();
            } else {
                strLIZJ = null;
            }
            intent.putExtra("client_key", strLIZJ);
            AuthLevelViewModel authLevelViewModel2 = ((AwemeAuthFragment) aCListenerS86S0100000_50.l0).authLevelViewModel;
            if (authLevelViewModel2 != null && (mutableLiveData2 = authLevelViewModel2.i) != null && (value2 = mutableLiveData2.getValue()) != null && (c2334661GKfLJJLIIIJLJLI2 = value2.LJJLIIIJLJLI()) != null && (c2334621GKbLIZJ2 = c2334661GKfLJJLIIIJLJLI2.LIZJ()) != null) {
                strLJ = c2334621GKbLIZJ2.LJ();
            } else {
                strLJ = null;
            }
            intent.putExtra("client_name", strLJ);
            AuthLevelViewModel authLevelViewModel3 = ((AwemeAuthFragment) aCListenerS86S0100000_50.l0).authLevelViewModel;
            if (authLevelViewModel3 != null && (mutableLiveData = authLevelViewModel3.i) != null && (value = mutableLiveData.getValue()) != null && (c2334661GKfLJJLIIIJLJLI = value.LJJLIIIJLJLI()) != null && (c2334621GKbLIZJ = c2334661GKfLJJLIIIJLJLI.LIZJ()) != null) {
                numValueOf = Integer.valueOf(c2334621GKbLIZJ.LIZLLL());
            } else {
                numValueOf = null;
            }
            intent.putExtra("client_type", numValueOf);
            AuthLevelViewModel authLevelViewModel4 = ((AwemeAuthFragment) aCListenerS86S0100000_50.l0).authLevelViewModel;
            if (authLevelViewModel4 != null && authLevelViewModel4.c == 1) {
                str = "half";
            } else {
                str = "full";
            }
            intent.putExtra("panel_type", str);
            AuthLevelViewModel authLevelViewModel5 = ((AwemeAuthFragment) aCListenerS86S0100000_50.l0).authLevelViewModel;
            if (authLevelViewModel5 != null && (authParamsCl1 = authLevelViewModel5.cl1()) != null) {
                strLJ2 = authParamsCl1.LJ();
            } else {
                strLJ2 = null;
            }
            intent.putExtra("enter_method", strLJ2);
            C1GKT c1gkt = ((AwemeAuthFragment) aCListenerS86S0100000_50.l0).randomIdentityData;
            if (c1gkt != null && (c0ljd3 = c1gkt.LJII) != null) {
                str2 = c0ljd3.LIZ;
            } else {
                str2 = null;
            }
            intent.putExtra("avatarUrl", str2);
            C1GKT c1gkt2 = ((AwemeAuthFragment) aCListenerS86S0100000_50.l0).randomIdentityData;
            if (c1gkt2 != null && (c0ljd2 = c1gkt2.LJII) != null) {
                str3 = c0ljd2.LIZIZ;
            } else {
                str3 = null;
            }
            intent.putExtra("avatarUri", str3);
            C1GKT c1gkt3 = ((AwemeAuthFragment) aCListenerS86S0100000_50.l0).randomIdentityData;
            if (c1gkt3 != null && (c0ljd = c1gkt3.LJII) != null) {
                str4 = c0ljd.LIZJ;
            } else {
                str4 = null;
            }
            intent.putExtra("nickName", str4);
            ((AwemeAuthFragment) aCListenerS86S0100000_50.l0).startActivityForResult(intent, 30001);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS86S0100000_50.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.ui.AwemeAuthFragment$bindUserPageRandomIdentity$4", "com_ss_android_ugc_aweme_openplatform_ui_AwemeAuthFragment$bindUserPageRandomIdentity$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
