package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.common.api.xigua.AccessibilityUtils;
import com.bytedance.android.ec.core.imagex.ImageExtensionsKt;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncCacheInflater;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.ResourceHelper;
import com.bytedance.android.ec.core.widget.RoundedFrameLayout;
import com.bytedance.android.ec.model.response.PromotionProductCommentPhotoDTO;
import com.bytedance.android.ec.model.response.anchorv3.PromotionVideoInfo;
import com.bytedance.android.ec.sdk.helper.ECFrescoService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv3.comment.model.CommentNodeVO;
import com.bytedance.android.shopping.events.ImagePosition;
import com.bytedance.android.shopping.widget.RemoteRoundImageView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15Tp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20568215Tp extends RoundedFrameLayout {
    public static final /* synthetic */ int e = 0;
    public final RemoteRoundImageView a;
    public final ImageView b;
    public AbstractC20568415Tr c;
    public int d;

    public final void LIZJ() {
        String strLIZIZ;
        Long lValueOf;
        AbstractC20568415Tr abstractC20568415Tr = this.c;
        if (abstractC20568415Tr != null && !abstractC20568415Tr.a) {
            C15UM c15um = C15UM.LIZ;
            int iLJI = abstractC20568415Tr.LJI();
            int iLIZJ = abstractC20568415Tr.LIZJ();
            int iLJIIIIZZ = abstractC20568415Tr.LJIIIIZZ();
            int iLJFF = abstractC20568415Tr.LJFF();
            CommentNodeVO commentNodeVOLIZ = abstractC20568415Tr.LIZ();
            Context context = null;
            if (commentNodeVOLIZ != null) {
                strLIZIZ = C20568515Ts.LIZIZ(commentNodeVOLIZ);
            } else {
                strLIZIZ = null;
            }
            CommentNodeVO commentNodeVOLIZ2 = abstractC20568415Tr.LIZ();
            if (commentNodeVOLIZ2 != null) {
                lValueOf = Long.valueOf(commentNodeVOLIZ2.getId());
            } else {
                lValueOf = null;
            }
            String strValueOf = String.valueOf(lValueOf);
            RemoteRoundImageView remoteRoundImageView = this.a;
            if (remoteRoundImageView != null) {
                context = remoteRoundImageView.getContext();
            }
            int i = this.d;
            abstractC20568415Tr.LIZ();
            c15um.getClass();
            C15UM.LJIILLIIL(iLJI, iLIZJ, iLJIIIIZZ, iLJFF, "pic", strValueOf, strLIZIZ, context, i);
            abstractC20568415Tr.a = true;
        }
    }

    public /* synthetic */ C20568215Tp(Context context) {
        this(context, null, 0);
    }

    @Override // com.bytedance.android.ec.core.widget.RoundedFrameLayout, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.sh.anc.com4.w.AnchorV3CommentMediaView", "com_bytedance_android_shopping_anchorv3_comment_widget_AnchorV3CommentMediaView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20568215Tp(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = -1;
        C344460DVp.LIZ.getClass();
        if (C344460DVp.LIZJ) {
            ShoppingAsyncCacheInflater.Companion.get(context).getView(R.layout.__res_0x7f0d0d05, this, true);
        } else {
            PluginResourcesKt.inflate(context, R.layout.__res_0x7f0d0d05, this, true);
        }
        this.a = (RemoteRoundImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.edd);
        this.b = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.eew);
    }

    public final void LIZ(final AbstractC20568415Tr mediaData, final int i, int i2, final InterfaceC549920Lal interfaceC549920Lal, final boolean z) {
        ViewGroup.LayoutParams layoutParams;
        String string;
        String thumbnail;
        Intrinsics.checkNotNullParameter(mediaData, "mediaData");
        this.c = mediaData;
        this.d = i;
        RemoteRoundImageView remoteRoundImageView = this.a;
        String posterUrl = null;
        if (remoteRoundImageView != null) {
            layoutParams = remoteRoundImageView.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if ((layoutParams instanceof ViewGroup.LayoutParams) && layoutParams != null) {
            layoutParams.width = i2;
            layoutParams.height = i2;
            RemoteRoundImageView remoteRoundImageView2 = this.a;
            if (remoteRoundImageView2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(remoteRoundImageView2, layoutParams);
            }
        }
        if (mediaData.LJI() == 1) {
            ImageView imageView = this.b;
            if (imageView != null) {
                imageView.setVisibility(0);
            }
        } else {
            ImageView imageView2 = this.b;
            if (imageView2 != null) {
                imageView2.setVisibility(8);
            }
        }
        RemoteRoundImageView remoteRoundImageView3 = this.a;
        if (remoteRoundImageView3 != null) {
            remoteRoundImageView3.setCornersRadius(C357840Dtj.LIZIZ(10));
        }
        RemoteRoundImageView remoteRoundImageView4 = this.a;
        if (remoteRoundImageView4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(remoteRoundImageView4, new View.OnClickListener() { // from class: X.0Lao
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, ViewOnClickListenerC549950Lao.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(ViewOnClickListenerC549950Lao viewOnClickListenerC549950Lao, View view) {
                    String simpleName;
                    String str;
                    C20568215Tp c20568215Tp = viewOnClickListenerC549950Lao.a;
                    AbstractC20568415Tr abstractC20568415Tr = c20568215Tp.c;
                    if (abstractC20568415Tr != null) {
                        AbstractC20568415Tr abstractC20568415Tr2 = mediaData;
                        int i3 = i;
                        boolean z2 = z;
                        InterfaceC549920Lal interfaceC549920Lal2 = interfaceC549920Lal;
                        C15UM c15um = C15UM.LIZ;
                        int iLJI = abstractC20568415Tr.LJI();
                        int iLIZJ = abstractC20568415Tr2.LIZJ();
                        int iLJIIIIZZ = abstractC20568415Tr2.LJIIIIZZ();
                        int iLJFF = abstractC20568415Tr2.LJFF();
                        CommentNodeVO commentNodeVOLIZ = abstractC20568415Tr2.LIZ();
                        Context context = c20568215Tp.getContext();
                        int i4 = i3 + 1;
                        if (z2) {
                            str = "pic";
                        } else {
                            str = "list";
                        }
                        c15um.getClass();
                        C15UM.LJIIL(iLJI, iLIZJ, iLJIIIIZZ, iLJFF, commentNodeVOLIZ, context, i4, str);
                        if (interfaceC549920Lal2 != null) {
                            int iLJ = abstractC20568415Tr.LJ();
                            Intrinsics.checkNotNull(view);
                            interfaceC549920Lal2.LIZ(abstractC20568415Tr, iLJ, view, String.valueOf(abstractC20568415Tr.LIZIZ()));
                        }
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC549950Lao.toString());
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
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.a.sh.anc.com4.w.AnchorV3CommentMediaView$bindImage$2", "com_bytedance_android_shopping_anchorv3_comment_widget_AnchorV3CommentMediaView$bindImage$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        RemoteRoundImageView remoteRoundImageView5 = this.a;
        if (remoteRoundImageView5 != null) {
            ImageExtensionsKt.LJJIIZ(remoteRoundImageView5, new C1886380z4z("ec_detail", "ec_comments_content_image"));
        }
        RemoteRoundImageView remoteRoundImageView6 = this.a;
        if (remoteRoundImageView6 != null) {
            ECFrescoService eCFrescoService = ECFrescoService.INSTANCE;
            if (mediaData.LJI() == 2) {
                PromotionProductCommentPhotoDTO promotionProductCommentPhotoDTOLIZLLL = mediaData.LIZLLL();
                if (promotionProductCommentPhotoDTOLIZLLL != null) {
                    posterUrl = promotionProductCommentPhotoDTOLIZLLL.getThumbnail();
                }
            } else {
                PromotionVideoInfo promotionVideoInfoLJII = mediaData.LJII();
                if (promotionVideoInfoLJII != null) {
                    posterUrl = promotionVideoInfoLJII.getPosterUrl();
                }
            }
            int i3 = remoteRoundImageView6.getLayoutParams().width;
            int i4 = remoteRoundImageView6.getLayoutParams().height;
            PromotionProductCommentPhotoDTO promotionProductCommentPhotoDTOLIZLLL2 = mediaData.LIZLLL();
            if (promotionProductCommentPhotoDTOLIZLLL2 == null || (thumbnail = promotionProductCommentPhotoDTOLIZLLL2.getThumbnail()) == null) {
                thumbnail = "";
            }
            eCFrescoService.bindImage(remoteRoundImageView6, posterUrl, i3, i4, (Bitmap.Config) null, new C331150Crm(CollectionsKt__CollectionsJVMKt.listOf(thumbnail), ImagePosition.COMMENT_PAGE.getValue(), (Function0) null, false, 28));
        }
        if (mediaData.LJI() == 1) {
            ResourceHelper.Companion companion = ResourceHelper.Companion;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            string = companion.getString(context, R.string.__res_0x7f1116cb, String.valueOf(i + 1));
        } else {
            ResourceHelper.Companion companion2 = ResourceHelper.Companion;
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            string = companion2.getString(context2, R.string.__res_0x7f1116ca, String.valueOf(i + 1));
        }
        AccessibilityUtils.setContentDescriptionWithButtonType(this.a, string);
    }
}
