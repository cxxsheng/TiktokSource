package X;

import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.View;
import com.GlobalProxyLancet;
import com.airbnb.lottie.ImageAssetDelegateOpt;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieCompositionFactory;
import com.airbnb.lottie.LottieImageAsset;
import com.airbnb.lottie.LottieListener;
import com.bytedance.ies.im.core.api.exp.ImAddOrUpdateMsgOptExperiment;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.UpdateMessageParam;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx;
import java.io.FileInputStream;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mko, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C581630Mko extends BasicViewHolder<C573640MVb> {
    public LottieAnimationView M4;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void s3() {
        super.s3();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._5ax_res_0x7f0acb1e);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.M4 = (LottieAnimationView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C581630Mko(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }

    public final void o4(Message message) {
        if (System.currentTimeMillis() - message.getCreatedAt() > ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
            return;
        }
        String localExtValue = message.getExt().get("ext_animation_is_showing");
        if ((localExtValue == null || localExtValue.length() == 0) && ImAddOrUpdateMsgOptExperiment.LIZ()) {
            localExtValue = message.getLocalExtValue("ext_animation_is_showing");
        }
        if (!TextUtils.isEmpty(localExtValue) && Intrinsics.areEqual(localExtValue, "true")) {
            return;
        }
        LottieAnimationView lottieAnimationView = this.M4;
        if (lottieAnimationView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lottieAnimationView");
            lottieAnimationView = null;
        }
        lottieAnimationView.playAnimation();
        if (ImAddOrUpdateMsgOptExperiment.LIZ()) {
            message.addLocalExt("ext_animation_is_showing", "true");
        } else {
            Map<String, String> ext = message.getExt();
            Intrinsics.checkNotNullExpressionValue(ext, "getExt(...)");
            ext.put("ext_animation_is_showing", "true");
        }
        UpdateMessageParam.LJIIIIZZ.getClass();
        C1736770vBg.LJJIFFI(message, UpdateMessageParam.LJIIJJI);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void r2(SplitDataEx item, int i, List payloads) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.r2(item, i, payloads);
        final Message message = item.LIZ;
        final C581640Mkp c581640MkpLIZ = C581880MlD.LIZ(this.u2);
        LottieAnimationView lottieAnimationView = null;
        if (c581640MkpLIZ == null) {
            LottieAnimationView lottieAnimationView2 = this.M4;
            if (lottieAnimationView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lottieAnimationView");
            } else {
                lottieAnimationView = lottieAnimationView2;
            }
            lottieAnimationView.setImageResource(R.drawable.im_x_hand_self);
        } else {
            LottieAnimationView lottieAnimationView3 = this.M4;
            if (lottieAnimationView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lottieAnimationView");
                lottieAnimationView3 = null;
            }
            lottieAnimationView3.cancelAnimation();
            LottieAnimationView lottieAnimationView4 = this.M4;
            if (lottieAnimationView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lottieAnimationView");
                lottieAnimationView4 = null;
            }
            lottieAnimationView4.setProgress(0.0f);
            LottieAnimationView lottieAnimationView5 = this.M4;
            if (lottieAnimationView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lottieAnimationView");
                lottieAnimationView5 = null;
            }
            lottieAnimationView5.setRepeatCount(0);
            if (!c581640MkpLIZ.LIZ) {
                LottieCompositionFactory.fromJsonInputStream(new FileInputStream(c581640MkpLIZ.LIZJ), String.valueOf(c581640MkpLIZ.LIZJ.hashCode())).addListener(new LottieListener() { // from class: X.0MlR
                    @Override // com.airbnb.lottie.LottieListener
                    public final void onResult(Object obj) {
                        LottieComposition lottieComposition = (LottieComposition) obj;
                        LottieAnimationView lottieAnimationView6 = this.LIZ.M4;
                        LottieAnimationView lottieAnimationView7 = null;
                        if (lottieAnimationView6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("lottieAnimationView");
                            lottieAnimationView6 = null;
                        }
                        lottieAnimationView6.setComposition(lottieComposition);
                        LottieAnimationView lottieAnimationView8 = this.LIZ.M4;
                        if (lottieAnimationView8 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("lottieAnimationView");
                            lottieAnimationView8 = null;
                        }
                        lottieAnimationView8.setImageAssetsFolder(c581640MkpLIZ.LIZIZ);
                        LottieAnimationView lottieAnimationView9 = this.LIZ.M4;
                        if (lottieAnimationView9 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("lottieAnimationView");
                        } else {
                            lottieAnimationView7 = lottieAnimationView9;
                        }
                        final C581630Mko c581630Mko = this.LIZ;
                        final Message message2 = message;
                        lottieAnimationView7.setImageAssetDelegate(new ImageAssetDelegateOpt() { // from class: X.0MlQ
                            @Override // com.airbnb.lottie.ImageAssetDelegateOpt
                            public final boolean forbidBitmapCopy() {
                                return true;
                            }

                            @Override // com.airbnb.lottie.ImageAssetDelegate
                            public final Bitmap fetchBitmap(LottieImageAsset asset) {
                                Intrinsics.checkNotNullParameter(asset, "asset");
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(C1754270vdu.LIZ().getProxy().getImPictureChannelPath("im_x_interactive_animation"));
                                sb.append('/');
                                sb.append(asset.getDirName());
                                sb.append('/');
                                sb.append(asset.getFileName());
                                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(StringBuilderCache.release(sb));
                                c581630Mko.o4(message2);
                                return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile;
                            }
                        });
                    }
                });
            } else {
                LottieAnimationView lottieAnimationView6 = this.M4;
                if (lottieAnimationView6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("lottieAnimationView");
                    lottieAnimationView6 = null;
                }
                lottieAnimationView6.setImageAssetsFolder(c581640MkpLIZ.LIZIZ);
                LottieAnimationView lottieAnimationView7 = this.M4;
                if (lottieAnimationView7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("lottieAnimationView");
                } else {
                    lottieAnimationView = lottieAnimationView7;
                }
                lottieAnimationView.setAnimation(c581640MkpLIZ.LIZJ);
                o4(message);
            }
        }
        C574620MYv.LIZLLL("", "impression");
    }
}
