package X;

import Y.AConsumerS137S0100000_50;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.LinearLayout;
import androidx.core.app.ComponentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.interactsticker.videoqa.model.QuestionInfoModel;
import com.ss.android.ugc.aweme.shortvideo.network.factory.CreativeNetworkFactory;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.data.NormalTrackTimeStamp;
import com.ss.android.ugc.aweme.sticker.reply.comment.api.QaReplyAuthorListApi;
import com.ss.android.ugc.aweme.sticker.reply.comment.view.QAStickerContentView;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.ugc.aweme.QaCommentStruct;
import com.ss.ugc.aweme.QaUserInfo;
import com.ss.ugc.aweme.ReplyAuthorInfo;
import defpackage.v2;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS934S0100000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.1FJV, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FJV extends LinearLayout implements C0SWV<C2308871FJa>, InterfaceC726910SWo, InterfaceC742970SyS {
    public View a;
    public InterfaceC2308961FJj b;
    public QuestionInfoModel c;
    public boolean d;
    public InterfaceC743140Syj e;
    public final QAStickerContentView f;
    public final Lazy g;

    public void setController(InterfaceC2308971FJk controller) {
        Intrinsics.checkNotNullParameter(controller, "controller");
    }

    public void setPlayPosition(long j) {
    }

    @Override // X.InterfaceC742970SyS
    public final boolean LIZ() {
        return this.d;
    }

    public final QuestionInfoModel getData() {
        return this.c;
    }

    private final CompositeDisposable getCompositeDisposable() {
        return (CompositeDisposable) this.g.getValue();
    }

    public final View getRoot() {
        View view = this.a;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("root");
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getCompositeDisposable().clear();
    }

    @Override // X.C0SWV
    public final int LJFF() {
        if (getData() != null) {
            QuestionInfoModel data = getData();
            Intrinsics.checkNotNull(data);
            if (data.hasTimeData()) {
                QuestionInfoModel data2 = getData();
                Intrinsics.checkNotNull(data2);
                return data2.getStartTime();
            }
            return 0;
        }
        return 0;
    }

    @Override // X.C0SWV
    public final int getStartTime() {
        if (getData() != null) {
            QuestionInfoModel data = getData();
            Intrinsics.checkNotNull(data);
            if (data.hasTimeData()) {
                QuestionInfoModel data2 = getData();
                Intrinsics.checkNotNull(data2);
                return data2.getStartTime();
            }
            return 0;
        }
        return 0;
    }

    @Override // X.C0SWV
    public final InterfaceC726530SVc LJIIIIZZ() {
        QuestionInfoModel questionInfoModel;
        InteractStickerStruct interactStickerStruct;
        InteractStickerStruct interactStickerStructLLD;
        if (this.c == null) {
            this.c = new QuestionInfoModel("", "", -1, 0, false, null, null, null, -1L, 0, null, null, null);
        }
        QuestionInfoModel questionInfoModel2 = this.c;
        if (questionInfoModel2 == null) {
            questionInfoModel = new QuestionInfoModel("", "", -1, 0, false, null, null, null, -1L, 0, null, null, null);
        } else {
            int questionType = questionInfoModel2.getQuestionType();
            String questionId = questionInfoModel2.getQuestionId();
            String questionText = questionInfoModel2.getQuestionText();
            int questionSource = questionInfoModel2.getQuestionSource();
            QaUserInfo questionAuthorInfo = questionInfoModel2.getQuestionAuthorInfo();
            questionInfoModel = new QuestionInfoModel(questionId, questionText, questionType, questionSource, questionInfoModel2.isReply(), questionAuthorInfo, questionInfoModel2.getAskedAuthorInfo(), questionInfoModel2.getQuestionReplyAuthorList(), questionInfoModel2.getTotalReplyCount(), questionInfoModel2.getQuestionReviewStatus(), questionInfoModel2.getQuestionComment(), questionInfoModel2.getEnterMethod(), null);
            questionInfoModel.setStartTime(questionInfoModel2.getStartTime());
            questionInfoModel.setEndTime(questionInfoModel2.getEndTime());
        }
        InterfaceC2308961FJj interfaceC2308961FJj = this.b;
        if (interfaceC2308961FJj != null && (interactStickerStructLLD = interfaceC2308961FJj.LLD()) != null) {
            interactStickerStruct = new InteractStickerStruct();
            interactStickerStruct.setType(interactStickerStructLLD.getType());
            interactStickerStruct.setIndex(interactStickerStructLLD.getIndex());
            interactStickerStruct.setAttr(interactStickerStructLLD.getAttr());
            interactStickerStruct.setTrackList(interactStickerStructLLD.getTrackList());
        } else {
            interactStickerStruct = new InteractStickerStruct();
        }
        return new C2308871FJa(questionInfoModel, interactStickerStruct);
    }

    public void setDumpData(InterfaceC2308961FJj dumpData) {
        Intrinsics.checkNotNullParameter(dumpData, "dumpData");
        this.b = dumpData;
    }

    public final void setRoot(View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.a = view;
    }

    @Override // X.InterfaceC742970SyS
    public void setTouching(boolean z) {
        if (z == this.d) {
            return;
        }
        this.d = z;
    }

    @Override // X.C0SX1
    public void setAlpha(boolean z) {
        float f;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.7f;
        }
        LJ(f, false);
    }

    @Override // X.InterfaceC726910SWo
    public void setEndTime(int i) {
        QuestionInfoModel data = getData();
        if (data != null) {
            data.setEndTime(i);
        }
    }

    @Override // X.InterfaceC726910SWo
    public void setStartTime(int i) {
        QuestionInfoModel data = getData();
        if (data != null) {
            data.setStartTime(i);
        }
    }

    public final void setStyle(int i) {
        if (i >= 0 && i < 3) {
            this.f.setStyle(i);
        }
    }

    @Override // X.C0SWV
    public final int LIZIZ(int i) {
        if (getData() != null) {
            QuestionInfoModel data = getData();
            Intrinsics.checkNotNull(data);
            if (data.hasTimeData()) {
                QuestionInfoModel data2 = getData();
                Intrinsics.checkNotNull(data2);
                return data2.getEndTime();
            }
            return i;
        }
        return i;
    }

    @Override // X.C0SWV
    public final int LJII(int i) {
        if (getData() != null) {
            QuestionInfoModel data = getData();
            Intrinsics.checkNotNull(data);
            if (data.hasTimeData()) {
                QuestionInfoModel data2 = getData();
                Intrinsics.checkNotNull(data2);
                return data2.getEndTime();
            }
            return i;
        }
        return i;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.videoQa.BaseVideoQAStickerView", "com_ss_android_ugc_aweme_videoQa_BaseVideoQAStickerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1FJV(Context context) {
        super(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
        QAStickerContentView qAStickerContentView = new QAStickerContentView(context);
        this.f = qAStickerContentView;
        this.g = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(658));
        setRoot(qAStickerContentView);
        addView(qAStickerContentView);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.ConstTextInverse));
        gradientDrawable.setAlpha(204);
        float fDip2Px = UIUtils.dip2Px(16.0f);
        gradientDrawable.setCornerRadii(new float[]{fDip2Px, fDip2Px, fDip2Px, fDip2Px, fDip2Px, fDip2Px, fDip2Px, fDip2Px});
        setBackground(gradientDrawable);
        setOrientation(0);
        setVisibility(8);
        qAStickerContentView.setBottomLayoutState(false);
        Activity activityLIZ = C421590GYg.LIZ(context);
        Intrinsics.checkNotNull(activityLIZ, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        QmiHandler.setName2(new HandlerC285110Azi((ComponentActivity) activityLIZ), "BaseVideoQAStickerView_<init>_handler");
    }

    @Override // X.InterfaceC726910SWo
    public final void LJ(float f, boolean z) {
        setAlpha(0.7f);
    }

    @Override // X.InterfaceC742970SyS
    public final void LIZLLL(QuestionInfoModel questionInfoModel, C742980SyT c742980SyT) {
        setVisibility(4);
        LJI(questionInfoModel, c742980SyT);
        if (questionInfoModel != null) {
            List<ReplyAuthorInfo> questionReplyAuthorList = questionInfoModel.getQuestionReplyAuthorList();
            if (questionReplyAuthorList == null || questionReplyAuthorList.isEmpty()) {
                String questionId = questionInfoModel.getQuestionId();
                int questionType = questionInfoModel.getQuestionType();
                if (questionId != null) {
                    QaReplyAuthorListApi.LIZ.getClass();
                    Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create(Api.LIZIZ).create(QaReplyAuthorListApi.class);
                    Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
                    Disposable disposableSubscribe = ((QaReplyAuthorListApi) objCreate).getQuestionReplyAuthorList(questionId, questionType).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS137S0100000_50((Function1) new ALambdaS934S0100000_50(this, 264), 55), new AConsumerS137S0100000_50((Function1) AFLambdaS383S0000000_25.get$arr$(589), 55));
                    Intrinsics.checkNotNull(disposableSubscribe);
                    getCompositeDisposable().add(disposableSubscribe);
                }
            }
        }
    }

    public final void LJI(QuestionInfoModel questionInfoModel, InterfaceC743140Syj interfaceC743140Syj) {
        boolean z;
        String questionText;
        UrlModel urlModel;
        boolean z2;
        InterfaceC743140Syj interfaceC743140Syj2;
        String questionText2;
        QaCommentStruct questionComment;
        QaUserInfo questionAuthorInfo;
        String str;
        String uid;
        UrlModel urlModel2;
        UrlModel avatarThumb;
        this.c = questionInfoModel;
        this.e = interfaceC743140Syj;
        QAStickerContentView qAStickerContentView = this.f;
        ArrayList arrayList = new ArrayList();
        if (questionInfoModel != null && questionInfoModel.isReply()) {
            z = true;
        } else {
            z = false;
        }
        String str2 = "";
        String questionText3 = null;
        if (z) {
            C0TIK currentUser = C2317371Fga.LJIJI.getCurrentUser();
            if (currentUser != null && (avatarThumb = currentUser.getAvatarThumb()) != null) {
                arrayList.add(new C1680520tix(avatarThumb));
            }
            List<ReplyAuthorInfo> questionReplyAuthorList = questionInfoModel.getQuestionReplyAuthorList();
            if (questionReplyAuthorList != null && !questionReplyAuthorList.isEmpty()) {
                for (ReplyAuthorInfo replyAuthorInfo : questionReplyAuthorList) {
                    if (arrayList.size() < 4) {
                        String strValueOf = String.valueOf(replyAuthorInfo.id);
                        C0TIK currentUser2 = C2317371Fga.LJIJI.getCurrentUser();
                        if (currentUser2 != null) {
                            uid = currentUser2.getUid();
                        } else {
                            uid = null;
                        }
                        if (!Intrinsics.areEqual(strValueOf, uid) && (urlModel2 = replyAuthorInfo.avatar) != null) {
                            arrayList.add(new C1680520tix(urlModel2));
                        }
                    }
                }
                if (questionInfoModel.getTotalReplyCount() > arrayList.size()) {
                    long totalReplyCount = questionInfoModel.getTotalReplyCount() - arrayList.size();
                    qAStickerContentView.getClass();
                    qAStickerContentView.setAvatarRightText(QAStickerContentView.LIZ(totalReplyCount));
                } else {
                    qAStickerContentView.setAvatarRightText("");
                }
            }
            if (arrayList.size() == 1) {
                arrayList.add(new C1680520tix());
            }
        }
        this.f.setAvatarImages(arrayList);
        if (arrayList.size() > 0 && qAStickerContentView.getAvatarListVisibility()) {
            qAStickerContentView.LJII(true);
        } else {
            qAStickerContentView.LJII(false);
        }
        QAStickerContentView qAStickerContentView2 = this.f;
        if (questionInfoModel != null && (questionAuthorInfo = questionInfoModel.getQuestionAuthorInfo()) != null && (str = questionAuthorInfo.authorNickname) != null) {
            str2 = str;
        }
        qAStickerContentView.setTopText(qAStickerContentView2.LJ(str2));
        QAStickerContentView qAStickerContentView3 = this.f;
        QuestionInfoModel questionInfoModel2 = this.c;
        if (questionInfoModel2 != null) {
            questionText = questionInfoModel2.getQuestionText();
        } else {
            questionText = null;
        }
        qAStickerContentView3.setCommentMsg(questionText);
        QAStickerContentView qAStickerContentView4 = this.f;
        QuestionInfoModel questionInfoModel3 = this.c;
        if (questionInfoModel3 != null && (questionComment = questionInfoModel3.getQuestionComment()) != null) {
            urlModel = questionComment.commentSticker;
        } else {
            urlModel = null;
        }
        QuestionInfoModel questionInfoModel4 = this.c;
        if (questionInfoModel4 != null && (questionText2 = questionInfoModel4.getQuestionText()) != null && !StringsKt__StringsKt.isBlank(questionText2)) {
            z2 = false;
        } else {
            z2 = true;
        }
        qAStickerContentView4.LJFF(urlModel, false, true ^ z2);
        Context context = qAStickerContentView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        String strLIZLLL = qAStickerContentView.LIZLLL(context);
        Context context2 = qAStickerContentView.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        Drawable drawableLIZJ = qAStickerContentView.LIZJ(context2);
        Context context3 = qAStickerContentView.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        qAStickerContentView.LJI(qAStickerContentView.LIZIZ(context3), drawableLIZJ, strLIZLLL);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.1FJX
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                if (this.a.getRoot().getWidth() > 0 && this.a.f.getMsgTextView().getLineCount() > 0) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(this.a.getViewTreeObserver(), this);
                    InterfaceC743140Syj interfaceC743140Syj3 = this.a.e;
                    if (interfaceC743140Syj3 != null) {
                        interfaceC743140Syj3.LIZ();
                    }
                }
            }
        });
        QuestionInfoModel questionInfoModel5 = this.c;
        if (questionInfoModel5 != null) {
            questionText3 = questionInfoModel5.getQuestionText();
        }
        if (TextUtils.isEmpty(questionText3) && (interfaceC743140Syj2 = this.e) != null) {
            interfaceC743140Syj2.LIZ();
        }
    }

    @Override // X.C0SWV
    public final void LIZJ(InterfaceC726530SVc interfaceC726530SVc, int i, int i2) {
        InteractStickerStruct interactStickerStructLLD;
        int endTime;
        int startTime;
        C2308871FJa stickerData = (C2308871FJa) interfaceC726530SVc;
        Intrinsics.checkNotNullParameter(stickerData, "stickerData");
        QuestionInfoModel questionInfoModel = this.c;
        if (questionInfoModel != null) {
            QuestionInfoModel questionInfoModel2 = stickerData.a;
            if (questionInfoModel2 != null) {
                startTime = questionInfoModel2.getStartTime();
            } else {
                startTime = 0;
            }
            questionInfoModel.setStartTime(startTime);
        }
        QuestionInfoModel questionInfoModel3 = this.c;
        if (questionInfoModel3 != null) {
            QuestionInfoModel questionInfoModel4 = stickerData.a;
            if (questionInfoModel4 != null) {
                endTime = questionInfoModel4.getEndTime();
            } else {
                endTime = 0;
            }
            questionInfoModel3.setEndTime(endTime);
        }
        NormalTrackTimeStamp normalTrackTimeStampLJ = C0TMS.LJ(stickerData.b);
        InterfaceC2308961FJj interfaceC2308961FJj = this.b;
        if (interfaceC2308961FJj != null) {
            interactStickerStructLLD = interfaceC2308961FJj.LLD();
        } else {
            interactStickerStructLLD = null;
        }
        NormalTrackTimeStamp normalTrackTimeStampLJ2 = C0TMS.LJ(interactStickerStructLLD);
        if (normalTrackTimeStampLJ != null && normalTrackTimeStampLJ2 != null) {
            normalTrackTimeStampLJ.setRotation(normalTrackTimeStampLJ.getRotation() - normalTrackTimeStampLJ2.getRotation());
            if (!Intrinsics.areEqual(normalTrackTimeStampLJ2.getScale(), 0.0f)) {
                float fFloatValue = normalTrackTimeStampLJ.getScale().floatValue();
                Float scale = normalTrackTimeStampLJ2.getScale();
                Intrinsics.checkNotNullExpressionValue(scale, "getScale(...)");
                normalTrackTimeStampLJ.setScale(Float.valueOf(fFloatValue / scale.floatValue()));
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(normalTrackTimeStampLJ);
            String json = GsonProtectorUtils.toJson(CreativeNetworkFactory.LIZLLL(), arrayList);
            InteractStickerStruct interactStickerStruct = stickerData.b;
            if (interactStickerStruct != null) {
                interactStickerStruct.setTrackList(json);
            }
            InterfaceC2308961FJj interfaceC2308961FJj2 = this.b;
            if (interfaceC2308961FJj2 != null) {
                ((AbstractC740430SuM) interfaceC2308961FJj2).LJIILL(false);
            }
            InterfaceC2308961FJj interfaceC2308961FJj3 = this.b;
            if (interfaceC2308961FJj3 != null) {
                ((AbstractC740430SuM) interfaceC2308961FJj3).LJIILJJIL(stickerData.b, Boolean.FALSE);
            }
            InterfaceC2308961FJj interfaceC2308961FJj4 = this.b;
            if (interfaceC2308961FJj4 != null) {
                ((AbstractC740430SuM) interfaceC2308961FJj4).LJIILL(true);
            }
        }
    }
}
