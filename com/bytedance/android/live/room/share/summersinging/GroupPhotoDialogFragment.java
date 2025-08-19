package com.bytedance.android.live.room.share.summersinging;

import X.C1621630sBy;
import X.C636250Oqi;
import X.C951500al7;
import X.C951510al8;
import X.InterfaceC1461790o2A;
import X.InterfaceC951550alC;
import Y.ACListenerS40S0100000_2;
import Y.AUListenerS207S0100000_22;
import android.animation.Keyframe;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.graphics.drawable.RoundedBitmapDrawable;
import androidx.core.graphics.drawable.RoundedBitmapDrawableFactory;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.data.GroupPhotoJumpDetail;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.room.share.summersinging.GroupPhotoDialogFragment;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.chatroom.utils.OfflineImageUtils;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.vivo.push.BuildConfig;
import io.reactivex.disposables.Disposable;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import t.TimonTransmit;

/* loaded from: classes16.dex */
public final class GroupPhotoDialogFragment extends LiveDialogFragment implements InterfaceC951550alC {
    public static final C951500al7 Companion = new Object() { // from class: X.0al7
    };
    public static final GroupPhotoJumpDetail.FieldLocation DEFAULT_OFFSET_XY;
    public ValueAnimator animator;
    public ImageView cancelButton;
    public final DataCenter dataCenter;
    public final GroupPhotoJumpDetail groupPhotoDetail;
    public final C951510al8 imageBitmapStore;
    public ImageView largeAvatar;
    public ImageView photoContent;
    public ConstraintLayout photoContentLayout;
    public ImageView qrCode;
    public TextView qrCodeText;
    public View rootView;
    public final GroupPhotoShareLayoutViewHolder shareLayoutViewHolder;
    public ImageView smallAvatar;

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/live/room/share/summersinging/GroupPhotoDialogFragment";
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "GroupPhotoDialogFragment";
    }

    @Override // X.InterfaceC951550alC
    public View getCaptureView() {
        return this.photoContentLayout;
    }

    @Override // X.InterfaceC951550alC
    public void requestDismiss() {
        dismiss();
    }

    private final void setSmallAvatar() {
        ImageView imageView = this.smallAvatar;
        if (imageView != null) {
            TimonTransmit.android_view_View_post(imageView, new Runnable() { // from class: X.0al9
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int iLJIIJ;
                    int height;
                    int iLJIIJ2;
                    int width;
                    Object objRandom = GroupPhotoDialogFragment.DEFAULT_OFFSET_XY;
                    List<GroupPhotoJumpDetail.FieldLocation> list = this.a.groupPhotoDetail.locationList;
                    if (list != null && (!list.isEmpty())) {
                        objRandom = CollectionsKt___CollectionsKt.random(list, Random.Default);
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("offsetXY: ");
                    sb.append(objRandom);
                    ALogger.i("GroupPhotoDialogFragment", StringBuilderCache.release(sb));
                    ImageView imageView2 = this.a.smallAvatar;
                    if (imageView2 != null) {
                        if (C636250Oqi.LIZ()) {
                            double d = ((GroupPhotoJumpDetail.FieldLocation) objRandom).locationX;
                            IImageModel iImageModel = this.a.groupPhotoDetail.groupPhoto;
                            if (iImageModel != null) {
                                width = iImageModel.getWidth();
                            } else {
                                width = 308;
                            }
                            iLJIIJ2 = (int) UtilityKotlinExtentionsKt.LJIIIZ((float) (d * (260.0d / width)));
                        } else {
                            iLJIIJ2 = UtilityKotlinExtentionsKt.LJIIJ(((GroupPhotoJumpDetail.FieldLocation) objRandom).locationX);
                        }
                        LayoutParamExtensionsKt.LJIIL(imageView2, iLJIIJ2);
                    }
                    ImageView imageView3 = this.a.smallAvatar;
                    if (imageView3 != null) {
                        if (C636250Oqi.LIZ()) {
                            double d2 = ((GroupPhotoJumpDetail.FieldLocation) objRandom).locationY;
                            IImageModel iImageModel2 = this.a.groupPhotoDetail.groupPhoto;
                            if (iImageModel2 != null) {
                                height = iImageModel2.getHeight();
                            } else {
                                height = 475;
                            }
                            iLJIIJ = (int) UtilityKotlinExtentionsKt.LJIIIZ((float) (d2 * (400.0d / height)));
                        } else {
                            iLJIIJ = UtilityKotlinExtentionsKt.LJIIJ(((GroupPhotoJumpDetail.FieldLocation) objRandom).locationY);
                        }
                        LayoutParamExtensionsKt.LJIILJJIL(iLJIIJ, imageView3);
                    }
                    GroupPhotoDialogFragment groupPhotoDialogFragment = this.a;
                    ImageView imageView4 = groupPhotoDialogFragment.smallAvatar;
                    GroupPhotoJumpDetail groupPhotoJumpDetail = groupPhotoDialogFragment.groupPhotoDetail;
                    groupPhotoDialogFragment.setWidthAndHeight(imageView4, groupPhotoJumpDetail.width, groupPhotoJumpDetail.height);
                }
            });
        }
    }

    @Override // X.InterfaceC951550alC
    public Room room() {
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            return DataCenterExtensionsKt.room(dataCenter);
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0al7] */
    static {
        GroupPhotoJumpDetail.FieldLocation fieldLocation = new GroupPhotoJumpDetail.FieldLocation();
        fieldLocation.locationX = 56;
        fieldLocation.locationY = 101;
        DEFAULT_OFFSET_XY = fieldLocation;
    }

    public GroupPhotoDialogFragment() {
        this(new GroupPhotoJumpDetail(), null, new C951510al8(null, null, null));
        ALogger.e("GroupPhotoDialogFragment", "call default constructor");
    }

    private final void initCancelView() {
        ImageView imageView;
        View view = this.rootView;
        if (view != null) {
            imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.c2h);
        } else {
            imageView = null;
        }
        this.cancelButton = imageView;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(this, 503));
        }
    }

    @Override // X.InterfaceC951550alC
    public String getCapturePhotoNamePrefix() {
        Room room;
        User owner;
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null && (room = DataCenterExtensionsKt.room(dataCenter)) != null && (owner = room.getOwner()) != null) {
            return owner.getRemarkNameOrNickname();
        }
        return null;
    }

    private final void initShareLayout() {
        ConstraintLayout constraintLayout;
        GroupPhotoShareLayoutViewHolder groupPhotoShareLayoutViewHolder = this.shareLayoutViewHolder;
        View view = this.rootView;
        if (view != null) {
            constraintLayout = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.w6m);
        } else {
            constraintLayout = null;
        }
        groupPhotoShareLayoutViewHolder.LIZIZ = constraintLayout;
        if (constraintLayout != null) {
            HSImageView hSImageView = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout, R.id.x2__res_0x7f0a9d17);
            if (hSImageView != null) {
                OfflineImageUtils.INSTANCE.loadOfflineImg(hSImageView, "/share/groupphoto/share_friend.png");
            }
            HSImageView hSImageView2 = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout, R.id.x65);
            if (hSImageView2 != null) {
                OfflineImageUtils.INSTANCE.loadOfflineImg(hSImageView2, "/share/groupphoto/share_weixin.png");
            }
            HSImageView hSImageView3 = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout, R.id.x5s);
            if (hSImageView3 != null) {
                OfflineImageUtils.INSTANCE.loadOfflineImg(hSImageView3, "/share/groupphoto/share_qq.png");
            }
            HSImageView hSImageView4 = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout, R.id.x2p);
            if (hSImageView4 != null) {
                OfflineImageUtils.INSTANCE.loadOfflineImg(hSImageView4, "/share/groupphoto/share_download.png");
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout, R.id.x2__res_0x7f0a9d16);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(groupPhotoShareLayoutViewHolder, BuildConfig.VERSION_CODE));
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout, R.id.x64);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS40S0100000_2(groupPhotoShareLayoutViewHolder, 505));
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout, R.id.x5r);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, new ACListenerS40S0100000_2(groupPhotoShareLayoutViewHolder, 506));
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout, R.id.x2l);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, new ACListenerS40S0100000_2(groupPhotoShareLayoutViewHolder, 507));
            }
        }
    }

    private final void loadImage() {
        int width;
        Context context;
        Resources resources;
        ImageView imageView = this.photoContent;
        if (imageView != null) {
            imageView.setImageBitmap(this.imageBitmapStore.LIZ);
        }
        View view = this.rootView;
        if (view != null && (context = view.getContext()) != null && (resources = context.getResources()) != null) {
            RoundedBitmapDrawable roundedBitmapDrawableCreate = RoundedBitmapDrawableFactory.create(resources, this.imageBitmapStore.LIZIZ);
            Intrinsics.checkNotNullExpressionValue(roundedBitmapDrawableCreate, "create(...)");
            roundedBitmapDrawableCreate.setCornerRadius(UtilityKotlinExtentionsKt.LJIIIZ(CameraPositionSearchWaitTime.DEFAULT));
            ImageView imageView2 = this.largeAvatar;
            if (imageView2 != null) {
                imageView2.setImageDrawable(roundedBitmapDrawableCreate);
            }
            ImageView imageView3 = this.largeAvatar;
            if (imageView3 != null) {
                imageView3.setColorFilter(C1621630sBy.LJ(R.color.__res_0x7f061fb3));
            }
        }
        ImageView imageView4 = this.smallAvatar;
        if (imageView4 != null) {
            imageView4.setImageBitmap(this.imageBitmapStore.LIZIZ);
        }
        ImageView imageView5 = this.smallAvatar;
        if (imageView5 != null) {
            imageView5.setColorFilter(C1621630sBy.LJ(R.color.__res_0x7f061fb3));
        }
        if (this.imageBitmapStore.LIZJ != null) {
            double d = 62;
            IImageModel iImageModel = this.groupPhotoDetail.groupPhoto;
            if (iImageModel != null) {
                width = iImageModel.getWidth();
            } else {
                width = 308;
            }
            double d2 = d * (width / 308.0d);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("qrCode size ");
            sb.append(d2);
            ALogger.i("GroupPhotoDialogFragment", StringBuilderCache.release(sb));
            ImageView imageView6 = this.qrCode;
            if (imageView6 != null) {
                LayoutParamExtensionsKt.LJIILL(imageView6, (int) UtilityKotlinExtentionsKt.LJIIIZ((float) d2));
            }
            ImageView imageView7 = this.qrCode;
            if (imageView7 != null) {
                LayoutParamExtensionsKt.LJIIJ(imageView7, (int) UtilityKotlinExtentionsKt.LJIIIZ((float) d2));
            }
            ImageView imageView8 = this.qrCode;
            if (imageView8 != null) {
                imageView8.setImageBitmap(this.imageBitmapStore.LIZJ);
            }
            TextView textView = this.qrCodeText;
            if (textView != null) {
                textView.setText(this.groupPhotoDetail.shareContent);
            }
        } else {
            ImageView imageView9 = this.qrCode;
            if (imageView9 != null) {
                imageView9.setVisibility(8);
            }
            TextView textView2 = this.qrCodeText;
            if (textView2 != null) {
                textView2.setVisibility(8);
            }
        }
        ConstraintLayout constraintLayout = this.shareLayoutViewHolder.LIZIZ;
        if (constraintLayout != null) {
            UtilityKotlinExtentionsKt.LJ(150L, constraintLayout);
        }
        ImageView imageView10 = this.cancelButton;
        if (imageView10 != null) {
            UtilityKotlinExtentionsKt.LJ(150L, imageView10);
        }
        ConstraintLayout constraintLayout2 = this.photoContentLayout;
        if (constraintLayout2 != null) {
            constraintLayout2.setVisibility(0);
        }
        startAnimator();
    }

    private final void startAnimator() {
        Keyframe keyframeOfFloat = Keyframe.ofFloat(0.34305316f, UtilityKotlinExtentionsKt.LJIIIZ(-1));
        keyframeOfFloat.setInterpolator(PathInterpolatorCompat.create(0.16f, 0.66f, 0.48f, 1.0f));
        float f = 0;
        Keyframe keyframeOfFloat2 = Keyframe.ofFloat(1.0f, UtilityKotlinExtentionsKt.LJIIIZ(f));
        keyframeOfFloat2.setInterpolator(PathInterpolatorCompat.create(0.16f, 0.66f, 0.48f, 1.0f));
        Keyframe[] keyframeArr = {Keyframe.ofFloat(0.0f, UtilityKotlinExtentionsKt.LJIIIZ(2)), keyframeOfFloat, keyframeOfFloat2};
        Keyframe keyframeOfFloat3 = Keyframe.ofFloat(1.0f, UtilityKotlinExtentionsKt.LJIIIZ(f));
        keyframeOfFloat3.setInterpolator(PathInterpolatorCompat.create(0.14f, 0.68f, 0.58f, 1.0f));
        Keyframe[] keyframeArr2 = {Keyframe.ofFloat(0.0f, UtilityKotlinExtentionsKt.LJIIIZ(50)), keyframeOfFloat3};
        Keyframe keyframeOfFloat4 = Keyframe.ofFloat(0.57118356f, 0.99f);
        keyframeOfFloat4.setInterpolator(PathInterpolatorCompat.create(0.16f, 0.66f, 0.48f, 1.0f));
        Keyframe keyframeOfFloat5 = Keyframe.ofFloat(1.0f, 1.0f);
        keyframeOfFloat5.setInterpolator(PathInterpolatorCompat.create(0.16f, 0.66f, 0.48f, 1.0f));
        Keyframe[] keyframeArr3 = {Keyframe.ofFloat(0.0f, 1.2f), keyframeOfFloat4, keyframeOfFloat5};
        Keyframe keyframeOfFloat6 = Keyframe.ofFloat(0.85763294f, 0.0f);
        keyframeOfFloat6.setInterpolator(PathInterpolatorCompat.create(0.21f, 0.7f, 0.25f, 1.0f));
        Keyframe[] keyframeArr4 = {Keyframe.ofFloat(0.0f, -10.0f), keyframeOfFloat6, Keyframe.ofFloat(1.0f, 0.0f)};
        Keyframe keyframeOfFloat7 = Keyframe.ofFloat(0.2572899f, 1.0f);
        keyframeOfFloat7.setInterpolator(new LinearInterpolator());
        ValueAnimator valueAnimatorOfPropertyValuesHolder = ValueAnimator.ofPropertyValuesHolder(PropertyValuesHolder.ofKeyframe("xOffset", keyframeArr), PropertyValuesHolder.ofKeyframe("yOffset", keyframeArr2), PropertyValuesHolder.ofKeyframe("scale", keyframeArr3), PropertyValuesHolder.ofKeyframe("rotation", keyframeArr4), PropertyValuesHolder.ofKeyframe("alpha", Keyframe.ofFloat(0.0f, 0.0f), keyframeOfFloat7, Keyframe.ofFloat(1.0f, 1.0f)));
        valueAnimatorOfPropertyValuesHolder.setDuration(583L);
        valueAnimatorOfPropertyValuesHolder.addUpdateListener(new AUListenerS207S0100000_22(this, 4));
        valueAnimatorOfPropertyValuesHolder.start();
        this.animator = valueAnimatorOfPropertyValuesHolder;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120b8c);
        setBottomSheetSlideProcessor(new InterfaceC1461790o2A() { // from class: X.0alA
            @Override // X.InterfaceC1461790o2A
            public final /* synthetic */ boolean LIZ(int i) {
                return true;
            }

            @Override // X.InterfaceC1461790o2A
            public final boolean LIZIZ() {
                return true;
            }
        });
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        View viewFindViewById;
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog != null && (viewFindViewById = dialog.findViewById(R.id._0_p_res_0x7f0ab13d)) != null) {
            LayoutParamExtensionsKt.LJIIJ(viewFindViewById, -1);
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        ValueAnimator valueAnimator = this.animator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        GroupPhotoShareLayoutViewHolder groupPhotoShareLayoutViewHolder = this.shareLayoutViewHolder;
        Disposable disposable = groupPhotoShareLayoutViewHolder.LIZLLL;
        if (disposable != null) {
            disposable.dispose();
        }
        groupPhotoShareLayoutViewHolder.LIZJ = false;
        super.onDismiss(dialog);
    }

    private final void resizePhotoContent(IImageModel iImageModel) {
        if (iImageModel == null) {
            return;
        }
        if (C636250Oqi.LIZ()) {
            setWidthAndHeight(this.photoContent, 260, 400);
        } else {
            setWidthAndHeight(this.photoContent, iImageModel.getWidth(), iImageModel.getHeight());
        }
    }

    private final void initViews(View view) {
        ConstraintLayout constraintLayout;
        this.photoContentLayout = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.s_3_res_0x7f0a7f20);
        if (C636250Oqi.LIZ() && (constraintLayout = this.photoContentLayout) != null) {
            LayoutParamExtensionsKt.LJIIJJI(constraintLayout, UtilityKotlinExtentionsKt.LJIIJ(29));
        }
        this.photoContent = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.content);
        this.largeAvatar = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.avatar);
        this.smallAvatar = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ylp);
        this.qrCode = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.u_c);
        this.qrCodeText = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.u_c_res_0x7f0a8b8b);
        resizePhotoContent(this.groupPhotoDetail.groupPhoto);
        setSmallAvatar();
        initShareLayout();
        initCancelView();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3986, viewGroup, false);
        this.rootView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        initViews(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        loadImage();
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public final void setWidthAndHeight(View view, int i, int i2) {
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.width = UtilityKotlinExtentionsKt.LJIIJ(i);
            layoutParams.height = UtilityKotlinExtentionsKt.LJIIJ(i2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        }
    }

    public GroupPhotoDialogFragment(GroupPhotoJumpDetail groupPhotoDetail, DataCenter dataCenter, C951510al8 imageBitmapStore) {
        Intrinsics.checkNotNullParameter(groupPhotoDetail, "groupPhotoDetail");
        Intrinsics.checkNotNullParameter(imageBitmapStore, "imageBitmapStore");
        this.groupPhotoDetail = groupPhotoDetail;
        this.dataCenter = dataCenter;
        this.imageBitmapStore = imageBitmapStore;
        this.shareLayoutViewHolder = new GroupPhotoShareLayoutViewHolder(this);
    }
}
