package X;

import android.content.Context;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.model.CommentVideoModel;
import com.ss.android.ugc.aweme.comment.sticker.view.QaCommentStickerView;
import com.ss.android.ugc.aweme.editSticker.interact.view.StickerHelpBoxView;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SyH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C742860SyH {
    /* JADX WARN: Type inference failed for: r2v0, types: [X.0SyA, X.0SyC] */
    public static final C742790SyA LIZ(final Context context, CommentVideoModel commentVideoModel) {
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(commentVideoModel, "commentVideoModel");
        final AttributeSet attributeSet = null;
        switch (commentVideoModel.getType()) {
            case 0:
                return new C742790SyA(context) { // from class: X.0SyG
                    @Override // X.C742790SyA, X.C742870SyI
                    public final C1FXB LIZJ() {
                        if (getAddDelete()) {
                            return new C0QQI(this, new C742950SyQ(this));
                        }
                        return null;
                    }

                    @Override // X.C742790SyA
                    public final void LJJIIZI() {
                        LayoutInflater.from(this.a).inflate(R.layout.__res_0x7f0d1f27, this);
                        this.f = (StickerHelpBoxView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.y4f);
                        this.g = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.content_layout);
                        setStickerView((InterfaceC726910SWo) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ec__res_0x7f0a20ec));
                        setVisibility(8);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(context, null);
                        Intrinsics.checkNotNullParameter(context, "context");
                    }

                    @Override // X.C742790SyA, X.C742870SyI, android.view.View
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
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.commentsticker.RecordCommentInteractViewOld", "com_ss_android_ugc_aweme_commentsticker_RecordCommentInteractViewOld_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                            }
                            return zBooleanValue;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                    }
                };
            case 1:
                return new C742790SyA(context, attributeSet) { // from class: X.0SyE
                    @Override // X.C742790SyA, X.C742870SyI
                    public final C1FXB LIZJ() {
                        return new C0QQG(this, getCommentModel(), this.h);
                    }

                    @Override // X.C742790SyA
                    public final void LJJIIZI() {
                        LayoutInflater.from(this.a).inflate(R.layout.__res_0x7f0d2143, this);
                        this.f = (StickerHelpBoxView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.y4f);
                        this.g = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.content_layout);
                        setStickerView((InterfaceC726910SWo) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._4ir_res_0x7f0ac60a));
                        setVisibility(8);
                    }

                    @Override // X.C742790SyA, X.C742870SyI, android.view.View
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
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.commentsticker.RecordVideoReplyInteractView", "com_ss_android_ugc_aweme_commentsticker_RecordVideoReplyInteractView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                            }
                            return zBooleanValue;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(context, attributeSet);
                        Intrinsics.checkNotNullParameter(context, "context");
                        this.H = LIZJ();
                    }
                };
            case 2:
                return new C742790SyA(context, attributeSet) { // from class: X.0SyF
                    @Override // X.C742790SyA, X.C742870SyI
                    public final C1FXB LIZJ() {
                        if (getAddDelete()) {
                            return new C0QQI(this, new C742950SyQ(this));
                        }
                        return null;
                    }

                    @Override // X.C742790SyA
                    public final void LJJIIZI() {
                        LayoutInflater.from(this.a).inflate(R.layout.__res_0x7f0d1f28, this);
                        this.f = (StickerHelpBoxView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.y4f);
                        this.g = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.content_layout);
                        setStickerView((InterfaceC726910SWo) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ec__res_0x7f0a20ec));
                        setVisibility(8);
                    }

                    @Override // X.C742790SyA, X.C742870SyI, android.view.View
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
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.commentsticker.RecordCommentInteractNewViewV1", "com_ss_android_ugc_aweme_commentsticker_RecordCommentInteractNewViewV1_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                            }
                            return zBooleanValue;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(context, attributeSet);
                        Intrinsics.checkNotNullParameter(context, "context");
                        LJJIIZI();
                    }
                };
            case 3:
                return new C742790SyA(context, attributeSet) { // from class: X.0SyD
                    @Override // X.C742790SyA, X.C742870SyI
                    public final C1FXB LIZJ() {
                        CommentVideoModel commentModel = getCommentModel();
                        if (commentModel != null && commentModel.isVideoReply()) {
                            return new C0QQG(this, getCommentModel(), this.h);
                        }
                        if (getAddDelete()) {
                            return new C0QQI(this, new C742950SyQ(this));
                        }
                        return null;
                    }

                    @Override // X.C742790SyA
                    public final void LJJIIZI() {
                        LayoutInflater.from(this.a).inflate(R.layout.__res_0x7f0d1f29, this);
                        this.f = (StickerHelpBoxView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.y4f);
                        this.g = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.content_layout);
                        setStickerView((InterfaceC726910SWo) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ec__res_0x7f0a20ec));
                        setVisibility(8);
                    }

                    @Override // X.C742790SyA, X.C742870SyI, android.view.View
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
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.commentsticker.RecordCommentInteractNewViewV2", "com_ss_android_ugc_aweme_commentsticker_RecordCommentInteractNewViewV2_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                            }
                            return zBooleanValue;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(context, attributeSet);
                        Intrinsics.checkNotNullParameter(context, "context");
                        LJJIIZI();
                    }
                };
            case 4:
                return new C742790SyA(context, attributeSet) { // from class: X.0SyD
                    @Override // X.C742790SyA, X.C742870SyI
                    public final C1FXB LIZJ() {
                        CommentVideoModel commentModel = getCommentModel();
                        if (commentModel != null && commentModel.isVideoReply()) {
                            return new C0QQG(this, getCommentModel(), this.h);
                        }
                        if (getAddDelete()) {
                            return new C0QQI(this, new C742950SyQ(this));
                        }
                        return null;
                    }

                    @Override // X.C742790SyA
                    public final void LJJIIZI() {
                        LayoutInflater.from(this.a).inflate(R.layout.__res_0x7f0d1f29, this);
                        this.f = (StickerHelpBoxView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.y4f);
                        this.g = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.content_layout);
                        setStickerView((InterfaceC726910SWo) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ec__res_0x7f0a20ec));
                        setVisibility(8);
                    }

                    @Override // X.C742790SyA, X.C742870SyI, android.view.View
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
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.commentsticker.RecordCommentInteractNewViewV2", "com_ss_android_ugc_aweme_commentsticker_RecordCommentInteractNewViewV2_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                            }
                            return zBooleanValue;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(context, attributeSet);
                        Intrinsics.checkNotNullParameter(context, "context");
                        LJJIIZI();
                    }
                };
            case 5:
            default:
                throw new IllegalStateException("NOT SUPPORT STICKER TYPE");
            case 6:
            case 7:
            case 8:
                ?? r2 = new C742790SyA(context) { // from class: X.0SyC
                    @Override // X.C742790SyA, X.C742870SyI
                    public final C1FXB LIZJ() {
                        if (getAddDelete()) {
                            return new C0QQI(this, new C742950SyQ(this));
                        }
                        return null;
                    }

                    @Override // X.C742790SyA
                    public final void LJJIIZI() {
                        LayoutInflater.from(this.a).inflate(R.layout.__res_0x7f0d1f2a, this);
                        this.f = (StickerHelpBoxView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.y4f);
                        this.g = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.content_layout);
                        KeyEvent.Callback callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ec__res_0x7f0a20ec);
                        Intrinsics.checkNotNullExpressionValue(callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                        setStickerView((InterfaceC726910SWo) callbackCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                        setVisibility(8);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(context, null);
                        Intrinsics.checkNotNullParameter(context, "context");
                    }

                    public final void setStyle(int i2) {
                        InterfaceC726910SWo stickerView = getStickerView();
                        Intrinsics.checkNotNull(stickerView, "null cannot be cast to non-null type com.ss.android.ugc.aweme.comment.sticker.view.QaCommentStickerView");
                        ((QaCommentStickerView) stickerView).setStyle(i2);
                    }

                    @Override // X.C742790SyA, X.C742870SyI, android.view.View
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
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.commentsticker.QaRecordCommentInteractView", "com_ss_android_ugc_aweme_commentsticker_QaRecordCommentInteractView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                            }
                            return zBooleanValue;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                    }
                };
                int type = commentVideoModel.getType();
                if (type != 6) {
                    if (type != 7) {
                        i = 2;
                    } else {
                        i = 1;
                    }
                } else {
                    i = 0;
                }
                r2.setStyle(i);
                return r2;
        }
    }
}
