package X;

import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.album.flow.common.CommentFlowControlUIAlbumPreviewBottom;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.services.composer.common.BizDataCompat;
import com.ss.android.ugc.aweme.services.composer.common.ComposerPassData;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.PassDataType;
import com.ss.android.ugc.aweme.services.composer.flow.result.CommentCameraParam;
import com.ss.android.ugc.aweme.services.composer.flow.service.FlowControlUIAlbumBottom;
import com.ss.android.ugc.aweme.services.composer.flow.service.FlowControlUIAlbumPreviewBottom;
import com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.ugc.aweme.creation.BizData;
import defpackage.v2;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QQU, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0QQU implements IFlowControlUIAlbum {
    public final ShortVideoContext LIZ;
    public MutableLiveData<Integer> LIZIZ;
    public int LIZJ;

    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
    public final String getUITag() {
        return "CommentFlowControlUIAlbum";
    }

    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
    public final boolean isAlbumHideFirstItemIfNoPermission() {
        return IFlowControlUIAlbum.DefaultImpls.isAlbumHideFirstItemIfNoPermission(this);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
    public final boolean shouldShowAlbumFirstItemView() {
        BizData bizData;
        Object obj;
        BizDataCompat bizDataCompat;
        Map<PassDataType, ComposerPassData> composerPassData;
        Creation creation;
        ShortVideoContext shortVideoContext = this.LIZ;
        CommentCameraParam commentCameraParam = null;
        if (shortVideoContext != null && (creation = shortVideoContext.U6) != null) {
            bizData = creation.getBizData();
        } else {
            bizData = null;
        }
        if ((bizData instanceof BizDataCompat) && (bizDataCompat = (BizDataCompat) bizData) != null && (composerPassData = bizDataCompat.getComposerPassData()) != null) {
            obj = (ComposerPassData) composerPassData.get(PassDataType.COMMENT_CAMERA);
        } else {
            obj = null;
        }
        if (obj instanceof CommentCameraParam) {
            commentCameraParam = (CommentCameraParam) obj;
        }
        boolean z = false;
        if (commentCameraParam != null && !commentCameraParam.getEnableAlbumCamera()) {
            z = true;
        }
        return true ^ z;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
    public final void setLifecycleOwner(LifecycleOwner lifecycleOwner) {
        IFlowControlUIAlbum.DefaultImpls.setLifecycleOwner(this, lifecycleOwner);
    }

    public C0QQU(ShortVideoContext shortVideoContext) {
        this.LIZ = shortVideoContext;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
    public final FlowControlUIAlbumBottom getBottomView(final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new FlowControlUIAlbumBottom(context) { // from class: X.042E
            public DmtTextView a;

            @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbumBottom
            public DmtTextView getSureTextView() {
                return this.a;
            }

            public final DmtTextView getTextView() {
                return this.a;
            }

            @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbumBottom
            public View getHintTextView() {
                View view = new View(getContext());
                view.setVisibility(8);
                return view;
            }

            public final void setTextView(DmtTextView dmtTextView) {
                Intrinsics.checkNotNullParameter(dmtTextView, "<set-?>");
                this.a = dmtTextView;
            }

            @Override // com.ss.android.ugc.aweme.services.composer.flow.service.FlowControlUIAlbumBottom, android.view.View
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
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.al.flo.com.CommentFlowControlUIAlbumBottom", "com_ss_android_ugc_aweme_album_flow_common_CommentFlowControlUIAlbumBottom_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context);
                Intrinsics.checkNotNullParameter(context, "context");
                View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d1f19, (ViewGroup) null);
                viewInflate.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(viewInflate.getContext(), R.color.Transparent));
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ea__res_0x7f0a2099);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                this.a = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                addView(viewInflate, new FrameLayout.LayoutParams(-1, -2));
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
    public final FlowControlUIAlbumPreviewBottom getPreviewBottomView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new CommentFlowControlUIAlbumPreviewBottom(context, this.LIZIZ);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
    public final View getTopView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        View view = new View(context);
        view.setVisibility(8);
        return view;
    }

    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
    public final View getAlbumFirstItemView(Context context) {
        BizData bizData;
        BizDataCompat bizDataCompat;
        boolean z;
        ComposerPassData composerPassData;
        String cmtTipsName;
        ComposerPassData composerPassData2;
        String enterFrom;
        ComposerPassData composerPassData3;
        CommentCameraParam commentCameraParam;
        Map<PassDataType, ComposerPassData> composerPassData4;
        CommentCameraParam commentCameraParam2;
        Map<PassDataType, ComposerPassData> composerPassData5;
        CommentCameraParam commentCameraParam3;
        Map<PassDataType, ComposerPassData> composerPassData6;
        Creation creation;
        Intrinsics.checkNotNullParameter(context, "context");
        ShortVideoContext shortVideoContext = this.LIZ;
        Boolean boolIsLivePhotoEnable = null;
        if (shortVideoContext != null && (creation = shortVideoContext.U6) != null) {
            bizData = creation.getBizData();
        } else {
            bizData = null;
        }
        if (bizData instanceof BizDataCompat) {
            bizDataCompat = (BizDataCompat) bizData;
        } else {
            bizDataCompat = null;
        }
        int i = this.LIZJ;
        if (i == 1) {
            this.LIZJ = 0;
            z = true;
        } else {
            this.LIZJ = i + 1;
            z = false;
        }
        if (!(context instanceof Activity)) {
            return null;
        }
        CommentService.LIZ.getClass();
        CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
        Activity activity = (Activity) context;
        if (bizDataCompat != null && (composerPassData6 = bizDataCompat.getComposerPassData()) != null) {
            composerPassData = composerPassData6.get(PassDataType.COMMENT_CAMERA);
        } else {
            composerPassData = null;
        }
        if ((composerPassData instanceof CommentCameraParam) && (commentCameraParam3 = (CommentCameraParam) composerPassData) != null) {
            cmtTipsName = commentCameraParam3.getCmtTipsName();
        } else {
            cmtTipsName = null;
        }
        if (bizDataCompat != null && (composerPassData5 = bizDataCompat.getComposerPassData()) != null) {
            composerPassData2 = composerPassData5.get(PassDataType.COMMENT_CAMERA);
        } else {
            composerPassData2 = null;
        }
        if ((composerPassData2 instanceof CommentCameraParam) && (commentCameraParam2 = (CommentCameraParam) composerPassData2) != null) {
            enterFrom = commentCameraParam2.getEnterFrom();
        } else {
            enterFrom = null;
        }
        if (bizDataCompat != null && (composerPassData4 = bizDataCompat.getComposerPassData()) != null) {
            composerPassData3 = composerPassData4.get(PassDataType.COMMENT_CAMERA);
        } else {
            composerPassData3 = null;
        }
        if ((composerPassData3 instanceof CommentCameraParam) && (commentCameraParam = (CommentCameraParam) composerPassData3) != null) {
            boolIsLivePhotoEnable = commentCameraParam.isLivePhotoEnable();
        }
        return commentServiceLLLL.LLIIJLIL(activity, cmtTipsName, enterFrom, boolIsLivePhotoEnable, z);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
    public final boolean showStoragePermissionGuideDialog(Context context, Function0<Unit> function0) {
        return IFlowControlUIAlbum.DefaultImpls.showStoragePermissionGuideDialog(this, context, function0);
    }

    @Override // com.ss.android.ugc.aweme.services.composer.flow.service.IFlowControlUIAlbum
    public final void initData(int i, MutableLiveData<Integer> mediaSelectCntEvent) {
        Intrinsics.checkNotNullParameter(mediaSelectCntEvent, "mediaSelectCntEvent");
        this.LIZIZ = mediaSelectCntEvent;
        this.LIZJ = 0;
    }
}
