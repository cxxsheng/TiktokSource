package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.mviview.topview;

import X.C1486800ogV;
import X.C21108817cJ;
import X.C21108917cK;
import X.C21111217ch;
import X.InterfaceC1479650oUy;
import X.InterfaceC21118517ds;
import X.InterfaceC824070WEg;
import Y.ACListenerS43S0100000_6;
import android.content.Context;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.gift.framework.base.BaseGiftMVIViewChildNode;
import com.bytedance.android.livesdk.gift.model.GiftPreviewInfo;
import com.bytedance.android.livesdk.gift.model.SubscribeGiftPackInfo;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.CustomData;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftAction;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftCustomBarViewState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTopViewState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.OpenCustomBuyPage;
import com.ss.android.ugc.aweme.R;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS458S0000000_43;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class GiftMVICustomBarTopView extends BaseGiftMVIViewChildNode<GiftTopViewState, GiftCustomBarViewState, GiftAction> {
    public ImageView LJIIL;
    public HSImageView LJIILIIL;
    public TextView LJIILJJIL;
    public TextView LJIILL;
    public TextView LJIILLIIL;
    public View LJIIZILJ;
    public TextView LJIJ;
    public View LJIJI;
    public final Lazy LJIJJ;

    @Override // com.bytedance.android.livesdk.gift.framework.base.BaseGiftMVIViewChildNode
    public final int LJIJ() {
        return R.layout.__res_0x7f0d38fd;
    }

    @Override // com.bytedance.android.anya.BaseMVIView
    public final void LJI() {
        this.LJIIL = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIIZILJ(), R.id.fic);
        this.LJIILIIL = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIIZILJ(), R.id.fib);
        this.LJIILJJIL = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIIZILJ(), R.id.fh6);
        this.LJIILL = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIIZILJ(), R.id.fig);
        this.LJIILLIIL = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIIZILJ(), R.id.fii);
        this.LJIIZILJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIIZILJ(), R.id.fid);
        this.LJIJ = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIIZILJ(), R.id.fh5);
        this.LJIJI = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(LJIIZILJ(), R.id.fih);
        TextView textView = this.LJIJ;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS43S0100000_6(this, 262));
        }
        View view = this.LJIIZILJ;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS43S0100000_6(this, 263));
        }
    }

    @Override // X.InterfaceC21107417c5
    public final void LIZ(C21108917cK<GiftTopViewState> c21108917cK) {
        Intrinsics.checkNotNullParameter(c21108917cK, "<this>");
        AFLambdaS458S0000000_43 aFLambdaS458S0000000_43 = AFLambdaS458S0000000_43.get$arr$(60);
        ((ArrayList) c21108917cK.LIZ).add(new C21108817cJ(this, aFLambdaS458S0000000_43));
    }

    @Override // com.bytedance.android.anya.BaseMVIView
    public final boolean LIZLLL(InterfaceC1479650oUy e) {
        Intrinsics.checkNotNullParameter(e, "e");
        if (e instanceof OpenCustomBuyPage) {
            ((InterfaceC824070WEg) C1486800ogV.LIZ(InterfaceC824070WEg.class)).S(this.LJII, ((OpenCustomBuyPage) e).getSchemaUrl());
            return true;
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GiftMVICustomBarTopView(Context context, ViewGroup containerView) {
        super(context, containerView);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        this.LJIJJ = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(context, 40));
    }

    @Override // com.bytedance.android.anya.BaseMVIView
    public final void LIZIZ(C21111217ch c21111217ch, MVIState mVIState) {
        int i;
        GiftCustomBarViewState state = (GiftCustomBarViewState) mVIState;
        Intrinsics.checkNotNullParameter(c21111217ch, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        InterfaceC21118517ds<GiftCustomBarViewState, CustomData> customData = state.getCustomData();
        Object objLIZ = c21111217ch.LIZJ.LIZ(customData);
        int i2 = R.drawable.__res_0x7f0866ac;
        if (objLIZ != null) {
            c21111217ch.LIZIZ.LIZ.invoke(customData);
            CustomData customData2 = (CustomData) objLIZ;
            SubscribeGiftPackInfo subscribeGiftPackInfo = customData2.getSubscribeGiftPackInfo();
            long lockStatus = customData2.getLockStatus();
            String str = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(Long.valueOf(subscribeGiftPackInfo.getOfflineTimeSecond()));
            String string = this.LJII.getString(R.string.__res_0x7f1194eb);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String str2 = String.format(string, Arrays.copyOf(new Object[]{str}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            TextView textView = this.LJIILLIIL;
            if (textView != null) {
                textView.setText(str2);
            }
            if (lockStatus != GiftPreviewInfo.UNLOCKED) {
                TextView textView2 = this.LJIJ;
                if (textView2 != null) {
                    textView2.setText(this.LJII.getString(R.string.__res_0x7f1194de));
                }
                TextView textView3 = this.LJIJ;
                if (textView3 != null) {
                    textView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.LJII.getResources(), R.color.__res_0x7f061d9a));
                }
                TextView textView4 = this.LJIILJJIL;
                if (textView4 != null) {
                    textView4.setVisibility(8);
                }
                ImageView imageView = this.LJIIL;
                if (imageView != null) {
                    imageView.setImageResource(R.drawable.__res_0x7f0866ad);
                }
                View view = this.LJIJI;
                if (view != null) {
                    view.setVisibility(8);
                }
            } else {
                if (subscribeGiftPackInfo.getLeftScores() > 0) {
                    ImageView imageView2 = this.LJIIL;
                    if (imageView2 != null) {
                        imageView2.setImageResource(R.drawable.__res_0x7f0866ac);
                    }
                    TextView textView5 = this.LJIJ;
                    if (textView5 != null) {
                        textView5.setText(this.LJII.getString(R.string.__res_0x7f1194df));
                    }
                    TextView textView6 = this.LJIJ;
                    if (textView6 != null) {
                        textView6.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.LJII.getResources(), R.color.__res_0x7f061d98));
                    }
                } else {
                    ImageView imageView3 = this.LJIIL;
                    if (imageView3 != null) {
                        imageView3.setImageResource(R.drawable.__res_0x7f0866ad);
                    }
                    TextView textView7 = this.LJIJ;
                    if (textView7 != null) {
                        textView7.setText(this.LJII.getString(R.string.__res_0x7f1194df));
                    }
                    TextView textView8 = this.LJIJ;
                    if (textView8 != null) {
                        textView8.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.LJII.getResources(), R.color.__res_0x7f061d9a));
                    }
                }
                TextView textView9 = this.LJIILJJIL;
                if (textView9 != null) {
                    textView9.setVisibility(0);
                }
                TextView textView10 = this.LJIILJJIL;
                if (textView10 != null) {
                    textView10.setText(String.valueOf(subscribeGiftPackInfo.getLeftScores()));
                }
                View view2 = this.LJIJI;
                if (view2 != null) {
                    view2.setVisibility(0);
                }
            }
        }
        InterfaceC21118517ds<GiftCustomBarViewState, IImageModel> giftImage = state.getGiftImage();
        Object objLIZ2 = c21111217ch.LIZJ.LIZ(giftImage);
        if (objLIZ2 != null) {
            c21111217ch.LIZIZ.LIZ.invoke(giftImage);
            ImageUtil.LJ(this.LJIILIIL, (IImageModel) objLIZ2, 0);
        }
        InterfaceC21118517ds<GiftCustomBarViewState, String> giftName = state.getGiftName();
        Object objLIZ3 = c21111217ch.LIZJ.LIZ(giftName);
        if (objLIZ3 != null) {
            c21111217ch.LIZIZ.LIZ.invoke(giftName);
            String str3 = (String) objLIZ3;
            TextView textView11 = this.LJIILL;
            if (textView11 != null) {
                textView11.setText(str3);
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.LJII.getResources(), R.color.__res_0x7f061d9b)));
            arrayList.add(Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.LJII.getResources(), R.color.__res_0x7f061d9e)));
            arrayList.add(Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.LJII.getResources(), R.color.__res_0x7f061d97)));
            arrayList.add(Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.LJII.getResources(), R.color.__res_0x7f061d99)));
            TextView textView12 = this.LJIILL;
            if (textView12 != null) {
                textView12.getPaint().setShader(new LinearGradient(0.0f, 0.0f, textView12.getText().length() * textView12.getPaint().getTextSize(), 0.0f, CollectionsKt___CollectionsKt.toIntArray(arrayList), (float[]) null, Shader.TileMode.CLAMP));
                textView12.invalidate();
            }
        }
        InterfaceC21118517ds<GiftCustomBarViewState, Boolean> interfaceC21118517dsIsSelected = state.isSelected();
        Object objLIZ4 = c21111217ch.LIZJ.LIZ(interfaceC21118517dsIsSelected);
        if (objLIZ4 != null) {
            c21111217ch.LIZIZ.LIZ.invoke(interfaceC21118517dsIsSelected);
            boolean zBooleanValue = ((Boolean) objLIZ4).booleanValue();
            ImageView imageView4 = this.LJIIL;
            if (imageView4 != null) {
                if (!zBooleanValue) {
                    i2 = R.drawable.__res_0x7f0866ad;
                }
                imageView4.setImageResource(i2);
            }
            View view3 = this.LJIJI;
            if (view3 != null) {
                if (zBooleanValue) {
                    i = 0;
                } else {
                    i = 8;
                }
                view3.setVisibility(i);
            }
        }
    }
}
