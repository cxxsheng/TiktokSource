package Y;

import X.C0S1E;
import X.C0S1G;
import X.C0S1H;
import X.C0S2J;
import X.C0SBJ;
import X.C1109660esD;
import X.C1114490f00;
import X.C1776250wDM;
import X.C1EVV;
import X.C1G59;
import X.C2182511ANa;
import X.C2268221DjV;
import X.C713630RsE;
import X.C713640RsF;
import X.C715310Ruw;
import X.C718650S0u;
import X.C782930Ugi;
import X.C791580Uuf;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS43S0100000_6;
import Y.ACListenerS62S0100000_25;
import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewStub;
import android.widget.Button;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.MotionEventCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import com.ss.android.ugc.aweme.editSticker.model.InfoStickerModel;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.experiment.StoryOptimizeSwitch;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.shortvideo.edit.VEVideoPublishEditActivity;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.nlehelper.timeline.NLETimeLine;
import com.ss.android.ugc.aweme.shortvideo.edit.nlehelper.timeline.bean.FilterBean;
import com.ss.android.ugc.aweme.shortvideo.edit.nlehelper.timeline.bean.SlotBean;
import com.ss.android.ugc.aweme.shortvideo.edit.nlehelper.timeline.bean.TrackBean;
import com.ss.android.ugc.aweme.shortvideo.ui.VEVideoPublishPreviewActivity;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import defpackage.v2;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class AObjectS497S0100000_17 implements Function0 {
    public final int $t;
    public Object l0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            case 12:
                return invoke$12(this);
            case 13:
                return invoke$13(this);
            case 14:
                return invoke$14(this);
            case 15:
                return invoke$15(this);
            case 16:
                return invoke$16(this);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this);
            case 18:
                return invoke$18(this);
            case 19:
                return invoke$19(this);
            case 20:
                return invoke$20(this);
            case 21:
                return invoke$21(this);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this);
            case 24:
                return invoke$24(this);
            default:
                return null;
        }
    }

    public static final Object invoke$0(AObjectS497S0100000_17 aObjectS497S0100000_17) {
        ((C2182511ANa) aObjectS497S0100000_17.l0).LJJIJL.F81();
        return null;
    }

    public static final Object invoke$1(AObjectS497S0100000_17 aObjectS497S0100000_17) {
        return Boolean.valueOf(C0S2J.LIZ((VideoPublishEditModel) aObjectS497S0100000_17.l0));
    }

    public static final Object invoke$13(AObjectS497S0100000_17 aObjectS497S0100000_17) {
        ((VEVideoPublishPreviewActivity) aObjectS497S0100000_17.l0).c.LJIJJ.LJIJJLI(101);
        return Unit.INSTANCE;
    }

    public static final Object invoke$17(AObjectS497S0100000_17 aObjectS497S0100000_17) {
        C0S1E c0s1e = (C0S1E) aObjectS497S0100000_17.l0;
        if (c0s1e.LJJIJL) {
            c0s1e.LJJIIZI.LJJIIJ();
            return null;
        }
        return null;
    }

    public static final Object invoke$2(AObjectS497S0100000_17 aObjectS497S0100000_17) {
        VEVideoPublishEditActivity vEVideoPublishEditActivity = (VEVideoPublishEditActivity) aObjectS497S0100000_17.l0;
        boolean z = VEVideoPublishEditActivity.P0;
        vEVideoPublishEditActivity.getClass();
        CreativeStyleToastFactory.LIZJ(vEVideoPublishEditActivity, "edit app privacy check failed");
        return null;
    }

    public static final Object invoke$24(AObjectS497S0100000_17 aObjectS497S0100000_17) {
        Function1 function1 = (Function1) aObjectS497S0100000_17.l0;
        if (function1 != null) {
            function1.invoke(Boolean.TRUE);
            return null;
        }
        return null;
    }

    public static final Object invoke$3(AObjectS497S0100000_17 aObjectS497S0100000_17) {
        Intent intent = (Intent) aObjectS497S0100000_17.l0;
        boolean z = VEVideoPublishEditActivity.P0;
        intent.putExtra("NLE", "");
        return null;
    }

    public static final Object invoke$4(AObjectS497S0100000_17 aObjectS497S0100000_17) {
        VEVideoPublishEditActivity vEVideoPublishEditActivity = (VEVideoPublishEditActivity) aObjectS497S0100000_17.l0;
        boolean z = VEVideoPublishEditActivity.P0;
        vEVideoPublishEditActivity.P4(true, true);
        return null;
    }

    public static final Object invoke$5(AObjectS497S0100000_17 aObjectS497S0100000_17) {
        VEVideoPublishEditActivity vEVideoPublishEditActivity = (VEVideoPublishEditActivity) aObjectS497S0100000_17.l0;
        boolean z = VEVideoPublishEditActivity.P0;
        vEVideoPublishEditActivity.getClass();
        vEVideoPublishEditActivity.W4(DraftSaveFrom.CLICK_SAVE_IN_BEGGING_FOR_STAY_EDIT, null);
        return null;
    }

    public static final Object invoke$6(AObjectS497S0100000_17 aObjectS497S0100000_17) {
        Intent intent = (Intent) aObjectS497S0100000_17.l0;
        boolean z = VEVideoPublishEditActivity.P0;
        intent.putExtra("NLE", "");
        return null;
    }

    public static final Object invoke$8(AObjectS497S0100000_17 aObjectS497S0100000_17) {
        ((C713640RsF) aObjectS497S0100000_17.l0).LIZJ.LJLLLL(false);
        return null;
    }

    public static final Object invoke$9(AObjectS497S0100000_17 aObjectS497S0100000_17) {
        ((C713630RsE) aObjectS497S0100000_17.l0).LIZIZ.LIZJ.LJLLLL(false);
        return null;
    }

    public static final Object invoke$10(AObjectS497S0100000_17 aObjectS497S0100000_17) {
        C0S1H c0s1h = (C0S1H) ((VEVideoPublishEditActivity) aObjectS497S0100000_17.l0).f12406J.Ll().getValue();
        if (c0s1h instanceof C1114490f00) {
            return ((C1114490f00) c0s1h).LLJJIJI().LIZIZ;
        }
        return null;
    }

    public static final Object invoke$14(AObjectS497S0100000_17 aObjectS497S0100000_17) {
        C0SBJ c0sbj = (C0SBJ) aObjectS497S0100000_17.l0;
        if (c0sbj.x.contains(c0sbj.getContext().getPackageName())) {
            return null;
        }
        throw new IllegalArgumentException("封面路径不允许沙盒外路径: imgPath");
    }

    public static final Object invoke$15(AObjectS497S0100000_17 aObjectS497S0100000_17) {
        C0S1G c0s1g = (C0S1G) aObjectS497S0100000_17.l0;
        if (!TextUtils.isEmpty(c0s1g.d.LIZ)) {
            C0S1E c0s1e = c0s1g.d;
            c0s1e.LJJIIZI.LJJIFFI(c0s1e.LIZ, true);
            return null;
        }
        return null;
    }

    public static final Object invoke$16(AObjectS497S0100000_17 aObjectS497S0100000_17) {
        C718650S0u c718650S0u = (C718650S0u) aObjectS497S0100000_17.l0;
        if (!TextUtils.isEmpty(c718650S0u.LIZ)) {
            c718650S0u.LJJIIZI.LJJIFFI(c718650S0u.LIZ, true);
            return null;
        }
        return null;
    }

    public static final Object invoke$19(AObjectS497S0100000_17 aObjectS497S0100000_17) {
        InfoStickerModel infoStickerModel = (InfoStickerModel) aObjectS497S0100000_17.l0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VeSdk add infoSticker failed ");
        sb.append(infoStickerModel);
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }

    public static final Object invoke$20(AObjectS497S0100000_17 aObjectS497S0100000_17) {
        InfoStickerModel infoStickerModel = (InfoStickerModel) aObjectS497S0100000_17.l0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VeSdk add subtitle failed ");
        sb.append(infoStickerModel);
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }

    public static final Object invoke$21(AObjectS497S0100000_17 aObjectS497S0100000_17) {
        InfoStickerModel infoStickerModel = (InfoStickerModel) aObjectS497S0100000_17.l0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VeSdk add infoSticker failed ");
        sb.append(infoStickerModel);
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }

    public static final Object invoke$22(AObjectS497S0100000_17 aObjectS497S0100000_17) {
        StickerItemModel stickerItemModel = (StickerItemModel) aObjectS497S0100000_17.l0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("infoSticker not exist ");
        sb.append(stickerItemModel);
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }

    public static final Object invoke$23(AObjectS497S0100000_17 aObjectS497S0100000_17) {
        InfoStickerModel infoStickerModel = (InfoStickerModel) aObjectS497S0100000_17.l0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VeSdk add infoSticker failed ");
        sb.append(infoStickerModel);
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }

    public static final Object invoke$11(AObjectS497S0100000_17 aObjectS497S0100000_17) {
        C0S1H c0s1h = (C0S1H) ((VEVideoPublishEditActivity) aObjectS497S0100000_17.l0).f12406J.Ll().getValue();
        if (c0s1h instanceof C1114490f00) {
            return ((C1114490f00) c0s1h).LLJJIJI().LIZ.LJIIIZ();
        }
        return null;
    }

    public static final Object invoke$12(AObjectS497S0100000_17 aObjectS497S0100000_17) {
        VEVideoPublishPreviewActivity vEVideoPublishPreviewActivity = (VEVideoPublishPreviewActivity) aObjectS497S0100000_17.l0;
        int i = VEVideoPublishPreviewActivity.o;
        vEVideoPublishPreviewActivity.getClass();
        vEVideoPublishPreviewActivity.c = new C718650S0u(vEVideoPublishPreviewActivity.b);
        VideoPublishEditModel videoPublishEditModel = vEVideoPublishPreviewActivity.b;
        if (videoPublishEditModel != null && videoPublishEditModel.getNleData() != null) {
            vEVideoPublishPreviewActivity.c.LIZ = vEVideoPublishPreviewActivity.b.getNleData();
            return null;
        }
        return null;
    }

    public static final Object invoke$18(AObjectS497S0100000_17 aObjectS497S0100000_17) {
        VideoPublishEditModel videoPublishEditModel = (VideoPublishEditModel) aObjectS497S0100000_17.l0;
        C2268221DjV.LIZ().LJJIL().LIZ();
        if (TextUtils.isEmpty(videoPublishEditModel.getNleData())) {
            NLEEditor nLEEditorLIZLLL = C2268221DjV.LIZ().LJJIL().LIZLLL(videoPublishEditModel);
            nLEEditorLIZLLL.LJFF();
            videoPublishEditModel.setNleData(nLEEditorLIZLLL.LJIIZILJ());
            return null;
        }
        return null;
    }

    public static final Object invoke$7(AObjectS497S0100000_17 aObjectS497S0100000_17) {
        VEVideoPublishEditActivity vEVideoPublishEditActivity = (VEVideoPublishEditActivity) aObjectS497S0100000_17.l0;
        boolean z = VEVideoPublishEditActivity.P0;
        vEVideoPublishEditActivity.getClass();
        C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("storyOptimize=");
        int i = StoryOptimizeSwitch.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("totalIs=4094,asyncLoad=");
        sb2.append(((Boolean) StoryOptimizeSwitch.LIZJ.getValue()).booleanValue());
        sb2.append(",preloadEffect=");
        sb2.append(StoryOptimizeSwitch.LJI());
        sb2.append(",inflateOptEnable=");
        sb2.append(StoryOptimizeSwitch.LIZLLL());
        sb2.append(",reuseEP=");
        sb2.append(StoryOptimizeSwitch.LJII());
        sb2.append(",logAsync=");
        sb2.append(StoryOptimizeSwitch.LJ());
        sb2.append(",delayLoadComponent=");
        sb2.append(((Boolean) StoryOptimizeSwitch.LJII.getValue()).booleanValue());
        sb2.append(",asyncSurfaceCallback=");
        sb2.append(StoryOptimizeSwitch.LIZIZ());
        sb2.append(",asyncHDRModel=");
        sb2.append(StoryOptimizeSwitch.LIZ());
        sb2.append(",firstFramePlaceHolder=");
        sb2.append(StoryOptimizeSwitch.LIZJ());
        sb2.append(",otherOpt=");
        sb2.append(StoryOptimizeSwitch.LJFF());
        sb.append(StringBuilderCache.release(sb2));
        C1G59.LIZJ(c1776250wDM, StringBuilderCache.release(sb));
        final C1109660esD c1109660esD = new C1109660esD((ViewStub) vEVideoPublishEditActivity.findViewById(R.id.hgp));
        AObjectS497S0100000_17 aObjectS497S0100000_172 = new AObjectS497S0100000_17(vEVideoPublishEditActivity, 10);
        AObjectS497S0100000_17 aObjectS497S0100000_173 = new AObjectS497S0100000_17(vEVideoPublishEditActivity, 11);
        c1109660esD.LIZIZ = aObjectS497S0100000_172;
        c1109660esD.LIZJ = aObjectS497S0100000_173;
        c1109660esD.LIZ.setOnInflateListener(new ViewStub.OnInflateListener() { // from class: com.ss.android.ugc.aweme.shortvideo.edit.nlehelper.NLEDebugToolHelper$setup$2
            @Override // android.view.ViewStub.OnInflateListener
            public final void onInflate(ViewStub viewStub, View view) {
                if (view != null) {
                    final C1109660esD c1109660esD2 = c1109660esD;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2sb_res_0x7f0abaef);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                    final TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                    textView.setVisibility(0);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(textView, new View.OnLongClickListener() { // from class: X.0510
                        @Override // android.view.View.OnLongClickListener
                        public final boolean onLongClick(View view2) {
                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                return LIZ(this, view2);
                            }
                            OperateMonitor.onLongClick(view2, AnonymousClass0510.class.getName());
                            return LIZ(this, view2);
                        }

                        public static boolean LIZ(AnonymousClass0510 anonymousClass0510, View view2) {
                            String simpleName;
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    String strLIZ = v2.LIZ();
                                    StringBuilder sb3 = new StringBuilder();
                                    sb3.append(System.currentTimeMillis());
                                    sb3.append(",3,");
                                    sb3.append(anonymousClass0510.toString());
                                    sb3.append(',');
                                    if (view2 == null) {
                                        simpleName = null;
                                    } else {
                                        simpleName = view2.getClass().getSimpleName();
                                    }
                                    sb3.append(simpleName);
                                    sb3.append(',');
                                    sb3.append(strLIZ);
                                    C0XNL.LIZJ.LIZ(sb3.toString());
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.nlehelper.NLEDebugToolHelper$setup$2$1$1", "com_ss_android_ugc_aweme_shortvideo_edit_nlehelper_NLEDebugToolHelper$setup$2$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                            }
                            textView.setVisibility(8);
                            if (Boolean.TRUE != null) {
                                return true;
                            }
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                        }
                    });
                    C715310Ruw.LJ("VEVideoPublishEditActivity#NLEDebugCautionLight", new ALambdaS856S0100000_25(textView, 318));
                    C715310Ruw.LJI(new ALambdaS856S0100000_25(textView, 319));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS62S0100000_25(c1109660esD2, 29));
                    ConstraintLayout constraintLayout = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.dqs);
                    c1109660esD2.LJ = constraintLayout;
                    Intrinsics.checkNotNull(constraintLayout);
                    constraintLayout.setVisibility(8);
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ccw);
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS40S0100000_2(c1109660esD2, 3925));
                    NLETimeLine nLETimeLine = (NLETimeLine) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._0j1_res_0x7f0aacf9);
                    c1109660esD2.LIZLLL = nLETimeLine;
                    Intrinsics.checkNotNull(nLETimeLine);
                    nLETimeLine.setClipListener(new C1EVV() { // from class: X.0esE
                        @Override // X.C1EVV
                        public final void LIZ(FilterBean filterBean) throws JSONException {
                            Intrinsics.checkNotNullParameter(filterBean, "filterBean");
                            JSONObject jSONObject = filterBean.LIZ;
                            if (jSONObject != null) {
                                c1109660esD2.LIZIZ(jSONObject);
                            }
                        }

                        @Override // X.C1EVV
                        public final void LIZIZ(SlotBean slotBean) throws JSONException {
                            Intrinsics.checkNotNullParameter(slotBean, "slotBean");
                            c1109660esD2.LIZIZ(slotBean.LIZ);
                        }

                        @Override // X.C1EVV
                        public final void LIZJ(TrackBean clipBean) throws JSONException {
                            Intrinsics.checkNotNullParameter(clipBean, "clipBean");
                            c1109660esD2.LIZIZ(clipBean.LIZ);
                        }
                    });
                    ConstraintLayout constraintLayout2 = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.dqu);
                    c1109660esD2.LJI = constraintLayout2;
                    Intrinsics.checkNotNull(constraintLayout2);
                    constraintLayout2.setVisibility(8);
                    RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wo0);
                    c1109660esD2.LJFF = recyclerView;
                    Intrinsics.checkNotNull(recyclerView);
                    recyclerView.setLayoutManager(new LinearLayoutManager(view.getContext(), 1, false));
                    C791580Uuf c791580Uuf = new C791580Uuf();
                    RecyclerView recyclerView2 = c1109660esD2.LJFF;
                    Intrinsics.checkNotNull(recyclerView2);
                    recyclerView2.setAdapter(c791580Uuf);
                    ArrayList<C782930Ugi> list = c1109660esD2.LJII;
                    Intrinsics.checkNotNullParameter(list, "list");
                    c791580Uuf.a = list;
                    c791580Uuf.notifyDataSetChanged();
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ccx);
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, new ACListenerS43S0100000_6(c1109660esD2, 583));
                    TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2sd_res_0x7f0abaf1);
                    c1109660esD2.LJIIIIZZ = textView2;
                    if (textView2 != null) {
                        textView2.setVisibility(8);
                    }
                    TextView textView3 = c1109660esD2.LJIIIIZZ;
                    if (textView3 != null) {
                        textView3.setText("ve version: 19.6.0.282 \nnle version: 19.6.0.284");
                    }
                    Button button = (Button) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ccv);
                    c1109660esD2.LJIIIZ = button;
                    if (button != null) {
                        button.setVisibility(8);
                    }
                    Button button2 = c1109660esD2.LJIIIZ;
                    if (button2 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button2, new ACListenerS43S0100000_6(c1109660esD2, 582));
                    }
                }
            }
        });
        c1109660esD.LIZ.inflate();
        return null;
    }

    public AObjectS497S0100000_17(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }
}
