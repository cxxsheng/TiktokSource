package X;

import Y.AObjectS286S0100000_16;
import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.ktx.SceneExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.FamiliarRecordPageUtil;
import com.ss.android.ugc.aweme.interactsticker.videoqa.model.QuestionInfoModel;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.shootmode.CameraShootMode;
import com.ss.android.ugc.aweme.shootmode.CameraShootModeKt;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditMusicModel;
import com.ss.android.ugc.aweme.shortvideo.tc21.RedPacketInfo;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.commerce.Anchor;
import com.ss.ugc.aweme.commerce.CommerceModel;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creative.FlashMobExtraData;
import com.ss.ugc.aweme.creative.PublishModel;
import java.io.Serializable;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.json.JSONObject;

/* renamed from: X.0QsZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C688360QsZ extends AbstractC687310Qqs implements InterfaceC680210QfQ, C0GR4, InterfaceC429730GmO {
    public static final /* synthetic */ KProperty<Object>[] j;
    public final ObjectContainer a;
    public final InterfaceC681900Qi9 b;
    public final C680160QfL c;
    public final C680160QfL d;
    public final C680160QfL e;
    public final C680160QfL f;
    public final ShortVideoContext g;
    public String h;
    public volatile boolean i;

    @Override // X.InterfaceC429660GmH
    public final void LLIIII() {
    }

    @Override // X.AbstractC687310Qqs
    public final String getTag() {
        return "TextRecorderScene";
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC429660GmH
    public final AbstractC694000R3z getPriority() {
        return C0R40.LIZIZ;
    }

    @Override // X.AbstractC687310Qqs
    public final void hide() {
        InterfaceC681900Qi9 interfaceC681900Qi9 = this.b;
        if (interfaceC681900Qi9 != null) {
            interfaceC681900Qi9.LIZIZ();
        }
    }

    public final InterfaceC689590QuY LLJJJIL() {
        return (InterfaceC689590QuY) this.c.getValue(this, j[0]);
    }

    @Override // X.AbstractC687310Qqs
    public final void show() {
        InterfaceC681900Qi9 interfaceC681900Qi9 = this.b;
        if (interfaceC681900Qi9 != null) {
            interfaceC681900Qi9.LIZ();
        }
        this.i = true;
        SceneExtensionsKt.LIZLLL(this, new Runnable() { // from class: X.0RXA
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                BizData bizData;
                Anchor anchor;
                String content;
                String string;
                String musicId;
                String mid;
                C688360QsZ c688360QsZ = this.a;
                Activity activity = c688360QsZ.getActivity();
                if (activity != null) {
                    Intent intent = new Intent();
                    int i = c688360QsZ.g.b.f12347t;
                    if (i > 0) {
                        intent.putExtra("music_start", i);
                    }
                    intent.putExtra("workspace", c688360QsZ.g.b.j);
                    int i2 = c688360QsZ.g.l;
                    if (i2 > -1) {
                        intent.putExtra("music_rec_type", i2);
                    }
                    Creation creation = c688360QsZ.g.U6;
                    if (creation != null) {
                        intent.putExtra("creation", creation);
                    }
                    if (c688360QsZ.g.getEditReportModel().getPublishNoLanding()) {
                        intent.putExtra("extra_publish_no_landing", c688360QsZ.g.getEditReportModel().getPublishNoLanding());
                        intent.putExtra("extra_publish_no_landing_stack", c688360QsZ.g.getEditReportModel().getPublishNoLandingStack());
                    }
                    QuestionInfoModel questionInfoModel = c688360QsZ.g.f12359t;
                    if (questionInfoModel != null) {
                        intent.putExtra("extra_video_question_answer", questionInfoModel);
                    }
                    intent.putExtra("challenge", (Serializable) c688360QsZ.g.LJIJ());
                    intent.putExtra("comment_video_model", c688360QsZ.g.s);
                    ShortVideoContext shortVideoContext = c688360QsZ.g;
                    PublishModel publishModel = shortVideoContext.getPublishModel();
                    Intrinsics.checkNotNullExpressionValue(publishModel, "getPublishModel(...)");
                    C755540Tdd c755540Tdd = new C755540Tdd(publishModel);
                    c755540Tdd.LIZLLL(shortVideoContext.s);
                    C702560RaN.LJJIIJ(intent, c755540Tdd.LIZ());
                    ShortVideoContext shortVideoContext2 = c688360QsZ.g;
                    EditMusicModel editMusicModel = new EditMusicModel();
                    editMusicModel.setSelectedFrom(shortVideoContext2.g);
                    editMusicModel.setUseMusicBeforeEdit(shortVideoContext2.LJJJ());
                    editMusicModel.setEnableMusicLoop(shortVideoContext2.b.E);
                    if (shortVideoContext2.LJJJ()) {
                        editMusicModel.setEditMusicFrom(shortVideoContext2.z5);
                        editMusicModel.setRecommendClip(shortVideoContext2.s5);
                    }
                    if (shortVideoContext2.p != null && shortVideoContext2.q != null) {
                        AVMusic aVMusic = C701690RXo.LJ().LIZ;
                        if (aVMusic != null) {
                            musicId = aVMusic.getMusicId();
                        } else {
                            musicId = null;
                        }
                        Music music = shortVideoContext2.q;
                        if (music != null) {
                            mid = music.getMid();
                        } else {
                            mid = null;
                        }
                        if (Intrinsics.areEqual(musicId, mid)) {
                            editMusicModel.setSingleSongMusic(shortVideoContext2.p);
                            editMusicModel.setSingleSongMergedMusic(shortVideoContext2.q);
                        }
                    }
                    if (!TextUtils.isEmpty(shortVideoContext2.r)) {
                        editMusicModel.setSimilarMusicId(shortVideoContext2.r);
                    }
                    C702560RaN.LJJIFFI(intent, editMusicModel);
                    C702680RaZ.LJIIJ(intent, c688360QsZ.g.getSocialData());
                    CommerceModel commerceModel = c688360QsZ.g.L0;
                    if (commerceModel != null && (anchor = commerceModel.getAnchor()) != null && (content = anchor.getContent()) != null) {
                        try {
                            if (new JSONObject(content).optBoolean("add_text_anchor", false)) {
                                CommerceModel commerceModel2 = c688360QsZ.g.L0;
                                if (commerceModel2 != null) {
                                    commerceModel2.setAddAnchor(true);
                                    Anchor anchor2 = commerceModel2.getAnchor();
                                    if (anchor2 != null) {
                                        string = Integer.valueOf(anchor2.getType()).toString();
                                    } else {
                                        string = null;
                                    }
                                    commerceModel2.setAnchorType(string);
                                } else {
                                    commerceModel2 = null;
                                }
                                C702680RaZ.LJII(intent, commerceModel2);
                            }
                            Result.m1866constructorimpl(Unit.INSTANCE);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.tex.ori13", "puancd", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                        }
                    }
                    C702680RaZ.LJIIIIZZ(intent, c688360QsZ.g.getEditReportModel());
                    intent.putExtra("activity_video_type", c688360QsZ.g.X4);
                    intent.putExtra("extra_request_code", 12348);
                    String shootWay = c688360QsZ.g.getEditReportModel().getShootWay();
                    if (shootWay == null) {
                        shootWay = "direct_shoot";
                    }
                    intent.putExtra("shoot_way", shootWay);
                    RedPacketInfo redPacketInfo = c688360QsZ.g.d7;
                    if (!(redPacketInfo instanceof Parcelable)) {
                        redPacketInfo = null;
                    }
                    intent.putExtra("red_packet_video_info", (Parcelable) redPacketInfo);
                    intent.putExtra("extra_plus_icon_type", c688360QsZ.g.d5);
                    Creation creation2 = c688360QsZ.g.U6;
                    if (creation2 != null && (bizData = creation2.getBizData()) != null && Intrinsics.areEqual(bizData.getEditDisableNextStep(), Boolean.TRUE)) {
                        EditContextModel editContextModel = new EditContextModel();
                        editContextModel.setCreationId(c688360QsZ.g.F);
                        editContextModel.setEditPageBottomButtonStyle(1);
                        C702560RaN.LJIL(intent, editContextModel);
                    }
                    intent.putExtra("edit_page_button_style", c688360QsZ.g.G);
                    intent.putExtra("flash_mob_model", (Serializable) c688360QsZ.g.getEditReportModel().getFlashMobStruct());
                    FlashMobExtraData flashMobExtraData = c688360QsZ.g.getEditReportModel().getFlashMobExtraData();
                    if (!(flashMobExtraData instanceof Serializable)) {
                        flashMobExtraData = null;
                    }
                    intent.putExtra("flash_mob_extra_data", (Serializable) flashMobExtraData);
                    C756900Tfp.LIZ().LJIIIZ(activity, intent, false, false);
                }
                if (this.a.getActivity() != null && C683750Ql8.LIZIZ(this.a.g)) {
                    CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f118af2, this.a.requireActivity());
                }
            }
        }, 150L);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C688360QsZ.class, "bottomTabRootApi", "getBottomTabRootApi()Lcom/ss/android/ugc/gamora/recorder/bottom/root/RecordBottomRootApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C688360QsZ.class, "shootModeManageApi", "getShootModeManageApi()Lcom/ss/android/ugc/aweme/shortvideo/shootmode/ShootModeManageApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C688360QsZ.class, "recordLogicCallbackApi", "getRecordLogicCallbackApi()Lcom/ss/android/ugc/aweme/shortvideo/record/RecordLogicCallbackApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(C688360QsZ.class, "activityCallbackRegisterApi", "getActivityCallbackRegisterApi()Lcom/ss/android/ugc/aweme/shortvideo/ui/ActivityCallbackRegisterApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        j = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    @Override // com.bytedance.scene.Scene
    public final void onDestroyView() {
        C429650GmG<InterfaceC429730GmO> c429650GmGXo;
        super.onDestroyView();
        ComponentCallbacks2 componentCallbacks2RequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(componentCallbacks2RequireActivity, "requireActivity(...)");
        if (componentCallbacks2RequireActivity instanceof C0GX3) {
            C0GX3 c0gx3 = (C0GX3) componentCallbacks2RequireActivity;
            if (c0gx3 != null) {
                c0gx3.X(this);
                return;
            }
            return;
        }
        C680160QfL c680160QfL = this.e;
        KProperty<?>[] kPropertyArr = j;
        C0GX3 c0gx32 = (C0GX3) c680160QfL.getValue(this, kPropertyArr[2]);
        if (c0gx32 != null) {
            c0gx32.X(this);
        }
        InterfaceC688480Qsl interfaceC688480Qsl = (InterfaceC688480Qsl) this.f.getValue(this, kPropertyArr[3]);
        if (interfaceC688480Qsl == null || (c429650GmGXo = interfaceC688480Qsl.xo()) == null) {
            return;
        }
        c429650GmGXo.LJFF(this);
    }

    public final void LLJJJ() {
        String strLIZJ;
        InterfaceC687510QrC interfaceC687510QrC;
        CameraShootMode cameraShootModeD2;
        String uiTag;
        this.i = false;
        InterfaceC689590QuY interfaceC689590QuYLLJJJIL = LLJJJIL();
        String strP1 = null;
        if (interfaceC689590QuYLLJJJIL != null) {
            strP1 = interfaceC689590QuYLLJJJIL.P1();
        }
        if (strP1 == null || strP1.length() == 0 || (interfaceC687510QrC = (InterfaceC687510QrC) this.d.getValue(this, j[1])) == null || (cameraShootModeD2 = interfaceC687510QrC.d2()) == null || (uiTag = cameraShootModeD2.getUiTag()) == null || uiTag.length() == 0) {
            if (this.h.length() != 0 && !Intrinsics.areEqual(this.h, "null")) {
                strLIZJ = this.h;
            } else {
                strLIZJ = C739390Ssg.LIZJ(R.string.__res_0x7f11742f);
            }
            InterfaceC689590QuY interfaceC689590QuYLLJJJIL2 = LLJJJIL();
            if (interfaceC689590QuYLLJJJIL2 != null) {
                FamiliarRecordPageUtil.LIZJ.getClass();
                interfaceC689590QuYLLJJJIL2.E6(0, FamiliarRecordPageUtil.LJIIIZ);
            }
            InterfaceC689590QuY interfaceC689590QuYLLJJJIL3 = LLJJJIL();
            if (interfaceC689590QuYLLJJJIL3 != null) {
                interfaceC689590QuYLLJJJIL3.Z4(strLIZJ);
            }
            InterfaceC687510QrC interfaceC687510QrC2 = (InterfaceC687510QrC) this.d.getValue(this, j[1]);
            if (interfaceC687510QrC2 != null) {
                interfaceC687510QrC2.pG(0, CameraShootModeKt.findCameraShootModeByTagNonNull(strLIZJ), true);
            }
        }
        hide();
    }

    @Override // X.InterfaceC429730GmO
    public final void onNewIntent(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (intent.getBooleanExtra("key_is_start_main_activity", false)) {
            LLJJJ();
        }
    }

    public C688360QsZ(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = null;
        this.c = C680170QfM.LIZIZ(diContainer, InterfaceC689590QuY.class);
        this.d = C680170QfM.LIZIZ(diContainer, InterfaceC687510QrC.class);
        this.e = C680170QfM.LIZIZ(diContainer, InterfaceC688550Qss.class);
        this.f = C680170QfM.LIZIZ(diContainer, InterfaceC688480Qsl.class);
        this.g = (ShortVideoContext) diContainer.LJII(null, ShortVideoContext.class);
        this.h = "";
    }

    @Override // com.bytedance.scene.Scene
    public final void onActivityCreated(Bundle bundle) {
        C692300Qyv c692300QyvD11;
        C694510R5y c694510R5yR0;
        super.onActivityCreated(bundle);
        InterfaceC689590QuY interfaceC689590QuYLLJJJIL = LLJJJIL();
        if (interfaceC689590QuYLLJJJIL != null && (c694510R5yR0 = interfaceC689590QuYLLJJJIL.R0()) != null) {
            c694510R5yR0.observe(this, new AObjectS286S0100000_16(this, 502));
        }
        InterfaceC687510QrC interfaceC687510QrC = (InterfaceC687510QrC) this.d.getValue(this, j[1]);
        if (interfaceC687510QrC != null && (c692300QyvD11 = interfaceC687510QrC.D11()) != null) {
            c692300QyvD11.observe(this, new AObjectS286S0100000_16(this, 503));
        }
    }

    @Override // X.C0GR4
    public final boolean onActivityResult(int i, int i2, Intent intent) {
        if (i == 12348 && i2 == -1) {
            LLJJJ();
            return true;
        }
        return false;
    }

    @Override // X.AbstractC687310Qqs, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) {
        C429650GmG<InterfaceC429730GmO> c429650GmGXo;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        ComponentCallbacks2 componentCallbacks2RequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(componentCallbacks2RequireActivity, "requireActivity(...)");
        if (componentCallbacks2RequireActivity instanceof C0GX3) {
            C0GX3 c0gx3 = (C0GX3) componentCallbacks2RequireActivity;
            if (c0gx3 != null) {
                c0gx3.LLIIZ(this);
            }
        } else {
            C680160QfL c680160QfL = this.e;
            KProperty<?>[] kPropertyArr = j;
            C0GX3 c0gx32 = (C0GX3) c680160QfL.getValue(this, kPropertyArr[2]);
            if (c0gx32 != null) {
                c0gx32.LLIIZ(this);
            }
            InterfaceC688480Qsl interfaceC688480Qsl = (InterfaceC688480Qsl) this.f.getValue(this, kPropertyArr[3]);
            if (interfaceC688480Qsl != null && (c429650GmGXo = interfaceC688480Qsl.xo()) != null) {
                c429650GmGXo.LIZIZ(this);
            }
        }
        Context sceneContext = getSceneContext();
        Intrinsics.checkNotNull(sceneContext);
        return new FrameLayout(sceneContext);
    }
}
