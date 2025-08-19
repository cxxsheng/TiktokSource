package Y;

import X.AbstractC1100010ece;
import X.AbstractViewOnClickListenerC1112490ewm;
import X.AbstractViewOnClickListenerC1112700ex7;
import X.C0MDU;
import X.C1095860eVx;
import X.C1096010eWC;
import X.C1096650eXE;
import X.C1096820eXV;
import X.C1098040eZT;
import X.C1100060ecj;
import X.C411810Fya;
import android.R;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.ies.nle.editor_jni.INLEListenerPlayerStatus;
import com.bytedance.ies.nle.editor_jni.INLEListenerSeek;
import com.bytedance.ies.nle.editor_jni.NLEMonitor;
import com.bytedance.ies.nle.editor_jni.NLEResourceNode;
import com.bytedance.ies.nle.editor_jni.NLESegmentComposerFilter;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.nle.editor_jni.NLETrackType;
import com.bytedance.ies.nlemediajava.nlesession.componentapiimpl.NLE2VEEditor;
import com.bytedance.ies.nlemediajava.nlesession.componentapiimpl.NLEPlayer$play$1$1;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.ug.sdk.luckydog.service.SettingsListener;
import com.ss.android.ecom.pigeon.BasePigeonSDKClient;
import com.ss.android.ecom.pigeon.conv.channel.IScopedPigeonMessageObserver;
import com.ss.android.ecom.pigeon.conv.model.IConversationBCModel;
import com.ss.android.ecom.pigeon.conv.model.impl.PigeonGroupConversation;
import com.ss.android.ecom.pigeon.message.datasource.impl.AbsMessageDataSource;
import com.ss.android.ecom.pigeon.message.datasource.impl.MessageDataSourceBC;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.downgradeimpl.DowngradePageWhitelistServiceImpl;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.hotsoon.flame.IFlamePendant;
import com.ss.android.ugc.aweme.profile.ui.UserProfileActivity;
import com.ss.android.ugc.aweme.specact.undertake.UnderTakeTaskManager;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import com.ss.android.ugc.pendant.IPendantConfig;
import com.ss.android.ugc.pendant_base.impl.PendantConfigImpl;
import com.ss.android.vesdk.VEEditor;
import com.ss.android.vesdk.filterparam.VEComposerFilterParam;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes19.dex */
public class ARunnableS361S0100000_25 implements Runnable {
    public final int $t;
    public Object l0;

    public static final void run$10(ARunnableS361S0100000_25 aRunnableS361S0100000_25) {
        BasePigeonSDKClient.runLogin$lambda$14((BasePigeonSDKClient) aRunnableS361S0100000_25.l0);
    }

    public static final void run$9(ARunnableS361S0100000_25 aRunnableS361S0100000_25) {
        BasePigeonSDKClient.runActivation$lambda$12((BasePigeonSDKClient) aRunnableS361S0100000_25.l0);
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
            case 3:
                run$3(this);
                break;
            case 4:
                run$4(this);
                break;
            case 5:
                run$5(this);
                break;
            case 6:
                run$6(this);
                break;
            case 7:
                run$7(this);
                break;
            case 8:
                run$8(this);
                break;
            case 9:
                run$9(this);
                break;
            case 10:
                run$10(this);
                break;
            case 11:
                run$11(this);
                break;
            case 12:
                run$12(this);
                break;
            case 13:
                run$13(this);
                break;
            case 14:
                run$14(this);
                break;
            case 15:
                run$15(this);
                break;
            case 16:
                run$16(this);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                run$17(this);
                break;
            case 18:
                run$18(this);
                break;
            case 19:
                run$19(this);
                break;
            case 20:
                run$20(this);
                break;
            case 21:
                run$21(this);
                break;
            case MotionEventCompat.AXIS_GAS /* 22 */:
                run$22(this);
                break;
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                run$23(this);
                break;
            case 24:
                run$24(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$22(ARunnableS361S0100000_25 aRunnableS361S0100000_25) {
        ((SettingsListener) aRunnableS361S0100000_25.l0).update();
    }

    public static final void run$20(ARunnableS361S0100000_25 aRunnableS361S0100000_25) {
        Function0 tmp0 = (Function0) aRunnableS361S0100000_25.l0;
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke();
    }

    public static final void run$23(ARunnableS361S0100000_25 aRunnableS361S0100000_25) {
        AbstractViewOnClickListenerC1112490ewm this$0 = (AbstractViewOnClickListenerC1112490ewm) aRunnableS361S0100000_25.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.b = true;
    }

    public static final void run$0(ARunnableS361S0100000_25 aRunnableS361S0100000_25) {
        Map map = (Map) aRunnableS361S0100000_25.l0;
        map.put("aid", "547599");
        map.put(Constants.APP_ID, "547599");
    }

    public static final void run$1(ARunnableS361S0100000_25 aRunnableS361S0100000_25) {
        Map.Entry it = (Map.Entry) aRunnableS361S0100000_25.l0;
        Intrinsics.checkNotNullParameter(it, "$it");
        ((INLEListenerSeek) it.getValue()).LIZ(0);
    }

    public static final void run$11(ARunnableS361S0100000_25 aRunnableS361S0100000_25) {
        AbsMessageDataSource this$0 = (AbsMessageDataSource) aRunnableS361S0100000_25.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.LIZLLL().initMessageList();
    }

    public static final void run$12(ARunnableS361S0100000_25 aRunnableS361S0100000_25) {
        AbsMessageDataSource this$0 = (AbsMessageDataSource) aRunnableS361S0100000_25.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.LIZLLL().loadOlderMessageList();
    }

    public static final void run$13(ARunnableS361S0100000_25 aRunnableS361S0100000_25) {
        IScopedPigeonMessageObserver<CONV_TYPE, MSG_TYPE> iScopedPigeonMessageObserver;
        C1100060ecj this$0 = (C1100060ecj) aRunnableS361S0100000_25.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        PigeonGroupConversation pigeonGroupConversationLJIILLIIL = this$0.getCurrentConversation();
        if (pigeonGroupConversationLJIILLIIL != null && (iScopedPigeonMessageObserver = this$0.LJI) != 0) {
            iScopedPigeonMessageObserver.onUpdateConversation(pigeonGroupConversationLJIILLIIL, 10000);
        }
    }

    public static final void run$14(ARunnableS361S0100000_25 aRunnableS361S0100000_25) {
        IScopedPigeonMessageObserver<CONV_TYPE, MSG_TYPE> iScopedPigeonMessageObserver;
        MessageDataSourceBC this$0 = (MessageDataSourceBC) aRunnableS361S0100000_25.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        IConversationBCModel iConversationBCModelLJIIZILJ = this$0.getCurrentConversation();
        if (iConversationBCModelLJIIZILJ != null && (iScopedPigeonMessageObserver = this$0.LJI) != 0) {
            iScopedPigeonMessageObserver.onUpdateConversation(iConversationBCModelLJIIZILJ, 10000);
        }
    }

    public static final void run$15(ARunnableS361S0100000_25 aRunnableS361S0100000_25) {
        IScopedPigeonMessageObserver<CONV_TYPE, MSG_TYPE> iScopedPigeonMessageObserver;
        AbstractC1100010ece this$0 = (AbstractC1100010ece) aRunnableS361S0100000_25.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        IConversationBCModel iConversationBCModelLJIILL = this$0.getCurrentConversation();
        if (iConversationBCModelLJIILL != null && (iScopedPigeonMessageObserver = this$0.LJI) != 0) {
            iScopedPigeonMessageObserver.onUpdateConversation(iConversationBCModelLJIILL, 10000);
        }
    }

    public static final void run$18(ARunnableS361S0100000_25 aRunnableS361S0100000_25) {
        ((UserProfileActivity) aRunnableS361S0100000_25.l0).getClass();
        IFlamePendant iFlamePendant = (IFlamePendant) ServiceManager.get().getService(IFlamePendant.class);
        iFlamePendant.LIZIZ();
        iFlamePendant.show("profile");
    }

    public static final void run$19(ARunnableS361S0100000_25 aRunnableS361S0100000_25) {
        C411810Fya c411810Fya = (C411810Fya) aRunnableS361S0100000_25.l0;
        UnderTakeTaskManager underTakeTaskManager = UnderTakeTaskManager.INSTANCE;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(AppContextManager.INSTANCE.getApplicationContext(), c411810Fya.LIZ().LIZJ(), 0));
    }

    public static final void run$24(ARunnableS361S0100000_25 aRunnableS361S0100000_25) {
        AbstractViewOnClickListenerC1112700ex7 this$0 = (AbstractViewOnClickListenerC1112700ex7) aRunnableS361S0100000_25.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.b) {
            AbstractViewOnClickListenerC1112700ex7.e = true;
        } else {
            this$0.c = true;
        }
    }

    public static final void run$6(ARunnableS361S0100000_25 aRunnableS361S0100000_25) {
        C1096820eXV this$0 = (C1096820eXV) aRunnableS361S0100000_25.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.LJLJJLL().LJIJI();
        synchronized (this$0.LIZJ) {
            INLEListenerPlayerStatus iNLEListenerPlayerStatus = this$0.LIZIZ;
            if (iNLEListenerPlayerStatus != null) {
                iNLEListenerPlayerStatus.onDestroy();
            }
        }
    }

    public static final void run$16(ARunnableS361S0100000_25 aRunnableS361S0100000_25) {
        VideoViewHolder videoViewHolder = (VideoViewHolder) aRunnableS361S0100000_25.l0;
        videoViewHolder.getClass();
        Keva.getRepo("hot_spot_keva_repo").storeInt("view_holder_height", videoViewHolder.C.getMeasuredHeight());
        videoViewHolder.R = videoViewHolder.C.getMeasuredHeight();
    }

    public static final void run$17(ARunnableS361S0100000_25 aRunnableS361S0100000_25) {
        String str;
        UserProfileActivity userProfileActivity = (UserProfileActivity) aRunnableS361S0100000_25.l0;
        userProfileActivity.getClass();
        if (DowngradePageWhitelistServiceImpl.LIZ().shouldShowInPage("user_home_page")) {
            ViewGroup viewGroup = (ViewGroup) userProfileActivity.findViewById(R.id.content);
            IPendantConfig iPendantConfigLIZ = PendantConfigImpl.LIZ();
            if (TextUtils.equals(userProfileActivity.y, AccountProxyService.userService().getCurUserId())) {
                str = "personal_profile";
            } else {
                str = "other_profile";
            }
            iPendantConfigLIZ.showVideoPendantWithDefaultConfig(viewGroup, str);
        }
    }

    public static final void run$3(ARunnableS361S0100000_25 aRunnableS361S0100000_25) {
        C1096820eXV this$0 = (C1096820eXV) aRunnableS361S0100000_25.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        NLE2VEEditor nLE2VEEditorLJLJJLL = this$0.LJLJJLL();
        VEEditor vEEditor = nLE2VEEditorLJLJJLL.LIZLLL;
        if (vEEditor == null) {
            C1098040eZT.LJI("recycleEngine: ve null");
            return;
        }
        C1098040eZT.LIZLLL("NLEMediaJ", "recycleEngine");
        vEEditor.releaseEngine();
        nLE2VEEditorLJLJJLL.LJIIJJI = NLE2VEEditor.RenderMode.RENDER_MODE_PREPARE;
    }

    public static final void run$5(ARunnableS361S0100000_25 aRunnableS361S0100000_25) {
        C1096820eXV this$0 = (C1096820eXV) aRunnableS361S0100000_25.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        NLE2VEEditor nLE2VEEditorLJLJJLL = this$0.LJLJJLL();
        nLE2VEEditorLJLJJLL.getClass();
        C1098040eZT.LIZLLL("NLEMediaJ", "releaseResource");
        C1096650eXE c1096650eXELJJIII = nLE2VEEditorLJLJJLL.LJJIII();
        VEEditor vEEditor = c1096650eXELJJIII.LIZLLL;
        if (vEEditor != null) {
            vEEditor.releaseResource();
        }
        c1096650eXELJJIII.LIZLLL = null;
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = c1096650eXELJJIII.LIZJ;
        if (pthreadHandlerThreadV2 != null) {
            pthreadHandlerThreadV2.quit();
        }
        c1096650eXELJJIII.LIZJ = null;
        nLE2VEEditorLJLJJLL.LJIILLIIL();
    }

    public static final void run$7(ARunnableS361S0100000_25 aRunnableS361S0100000_25) {
        C1096820eXV this$0 = (C1096820eXV) aRunnableS361S0100000_25.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        VEEditor vEEditorLJLJL = this$0.LJLJL();
        if (vEEditorLJLJL == null) {
            C1098040eZT.LJI("pause: ve null");
            return;
        }
        vEEditorLJLJL.pause();
        synchronized (this$0.LIZJ) {
            INLEListenerPlayerStatus iNLEListenerPlayerStatus = this$0.LIZIZ;
            if (iNLEListenerPlayerStatus != null) {
                iNLEListenerPlayerStatus.onPause();
            }
        }
    }

    public static final void run$8(ARunnableS361S0100000_25 aRunnableS361S0100000_25) {
        C1096820eXV this$0 = (C1096820eXV) aRunnableS361S0100000_25.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        VEEditor vEEditorLJLJL = this$0.LJLJL();
        if (vEEditorLJLJL == null) {
            C1098040eZT.LJI("stop: ve null");
            return;
        }
        vEEditorLJLJL.stop();
        synchronized (this$0.LIZJ) {
            INLEListenerPlayerStatus iNLEListenerPlayerStatus = this$0.LIZIZ;
            if (iNLEListenerPlayerStatus != null) {
                iNLEListenerPlayerStatus.onStop();
            }
        }
    }

    public static final void run$2(ARunnableS361S0100000_25 aRunnableS361S0100000_25) {
        C1096820eXV this$0 = (C1096820eXV) aRunnableS361S0100000_25.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        VEEditor vEEditorLJLJL = this$0.LJLJL();
        if (vEEditorLJLJL == null) {
            C1098040eZT.LJI("play: ve null");
            return;
        }
        int iPlay = vEEditorLJLJL.play();
        NLEMonitor.LIZ().onEvent("nle_media_play", iPlay, "", 0L);
        if (iPlay == 0) {
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, C0MDU.LIZ, null, new NLEPlayer$play$1$1(vEEditorLJLJL, iPlay, null), 2, null);
        }
        synchronized (this$0.LIZJ) {
            INLEListenerPlayerStatus iNLEListenerPlayerStatus = this$0.LIZIZ;
            if (iNLEListenerPlayerStatus != null) {
                iNLEListenerPlayerStatus.onPlay();
            }
        }
    }

    public static final void run$4(ARunnableS361S0100000_25 aRunnableS361S0100000_25) {
        C1096820eXV this$0 = (C1096820eXV) aRunnableS361S0100000_25.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        NLE2VEEditor nLE2VEEditorLJLJJLL = this$0.LJLJJLL();
        VEEditor vEEditor = nLE2VEEditorLJLJJLL.LIZLLL;
        if (vEEditor == null) {
            C1098040eZT.LJI("prepare: ve null");
            return;
        }
        if (nLE2VEEditorLJLJJLL.LJIIJJI != NLE2VEEditor.RenderMode.RENDER_MODE_PREPARE && vEEditor.getState() != VEEditor.VEState.STOPPED) {
            if (nLE2VEEditorLJLJJLL.LJIIJJI != NLE2VEEditor.RenderMode.RENDER_MODE_REFRESH) {
                return;
            }
            int iRefreshCurrentFrame = vEEditor.refreshCurrentFrame();
            TransmitHandler transmitHandler = C1098040eZT.a;
            C1098040eZT.LIZIZ(iRefreshCurrentFrame, "NLEMediaJ", Intrinsics.stringPlus("refreshCurrentFrame: ", Integer.valueOf(iRefreshCurrentFrame)));
            return;
        }
        int iPrepare = vEEditor.prepare();
        TransmitHandler transmitHandler2 = C1098040eZT.a;
        C1098040eZT.LIZIZ(iPrepare, "NLEMediaJ", Intrinsics.stringPlus("prepare: ", Integer.valueOf(iPrepare)));
    }

    public static final void run$21(ARunnableS361S0100000_25 aRunnableS361S0100000_25) {
        String strLJ;
        C1096010eWC this$0 = (C1096010eWC) aRunnableS361S0100000_25.l0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ArrayList<NLETrack> arrayListLJJLIIIJL = this$0.b.LJJLIIIJL();
        if (arrayListLJJLIIIJL != null) {
            ArrayList arrayList = new ArrayList();
            Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
            while (it.hasNext()) {
                NLETrack next = it.next();
                if (next.LJJLJ() == NLETrackType.FILTER) {
                    arrayList.add(next);
                }
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                ArrayList<NLETrackSlot> arrayListLJJLIIJ = ((NLETrack) it2.next()).LJJLIIJ();
                if (arrayListLJJLIIJ != null) {
                    Iterator<NLETrackSlot> it3 = arrayListLJJLIIJ.iterator();
                    while (it3.hasNext()) {
                        NLESegmentComposerFilter nLESegmentComposerFilterLJIILL = NLESegmentComposerFilter.LJIILL(it3.next().LJJLIIIJILLIZJL());
                        if (nLESegmentComposerFilterLJIILL != null) {
                            this$0.d = this$0.b;
                            C1095860eVx c1095860eVx = this$0.a;
                            c1095860eVx.getClass();
                            NLEResourceNode nLEResourceNodeLIZJ = nLESegmentComposerFilterLJIILL.LIZJ();
                            if (nLEResourceNodeLIZJ != null && (strLJ = nLEResourceNodeLIZJ.LJ()) != null && !StringsKt__StringsKt.isBlank(strLJ)) {
                                VEComposerFilterParam vEComposerFilterParam = new VEComposerFilterParam();
                                vEComposerFilterParam.autoDump = true;
                                int iAddTrackFilter = c1095860eVx.LIZIZ().addTrackFilter(0, 0, vEComposerFilterParam);
                                vEComposerFilterParam.setComposerMode(1, 0);
                                c1095860eVx.LIZIZ().updateTrackFilterParam(iAddTrackFilter, vEComposerFilterParam);
                                c1095860eVx.LIZJ(nLESegmentComposerFilterLJIILL, vEComposerFilterParam, iAddTrackFilter);
                            }
                        }
                    }
                }
            }
        }
    }

    public ARunnableS361S0100000_25(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
