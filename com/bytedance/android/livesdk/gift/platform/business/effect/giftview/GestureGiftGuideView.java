package com.bytedance.android.livesdk.gift.platform.business.effect.giftview;

import X.C0XNL;
import X.C1486800ogV;
import X.C15979067i;
import X.C1649330sue;
import X.C17AI;
import X.C17MI;
import X.C17NE;
import X.C21223317um;
import X.InterfaceC15980067j;
import X.InterfaceC1642330sjM;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.resources.AnchorGuide;
import com.bytedance.android.live.core.resources.IAssetsModel;
import com.bytedance.android.live.core.resources.IMainAssetModelKt;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.gift.IGiftService;
import com.bytedance.android.live.revenue.model.extension.IMainRoom;
import com.bytedance.android.livesdk.gift.model.ILiteGiftProtocol;
import com.bytedance.android.livesdk.gift.platform.business.effect.assets.IAssetsManager;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class GestureGiftGuideView extends FrameLayout {
    public C17MI a;

    public final void LIZ() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        C17MI c17mi = this.a;
        if (c17mi != null) {
            c17mi.dispose();
        }
        this.a = null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GestureGiftGuideView(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new FrameLayout.LayoutParams(-1, -1));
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.bu.ef.gif11.GestureGiftGuideView", "com_bytedance_android_livesdk_gift_platform_business_effect_giftview_GestureGiftGuideView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZIZ(String schema, ILiteGiftProtocol gift) {
        String str;
        String queryParameter;
        String str2;
        IAssetsModel iAssetsModelWa;
        IImageModel textImageModel;
        int textMaxShowTimes;
        int imageMaxShowTimes;
        C17NE<?> c17neM8;
        IRoom iRoomK6;
        IMainRoom iMainRoom;
        Map<String, String> anchorAbMap;
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(gift, "gift");
        IImageModel pictureImageModel = null;
        if (TextUtils.isEmpty(schema)) {
            C21223317um.LIZJ(4, "GestureGiftGuideView", "scheme is empty", null);
            return;
        }
        if (getContext() instanceof Activity) {
            Context context = getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            if (!((Activity) context).isFinishing()) {
                Context context2 = getContext();
                Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type android.app.Activity");
                if (!((Activity) context2).isDestroyed()) {
                    InterfaceC15980067j.LJJLIL.getClass();
                    InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
                    if (interfaceC1642330sjM != null && (iRoomK6 = interfaceC1642330sjM.k6()) != null && (iMainRoom = (IMainRoom) iRoomK6.castToOrNull(IMainRoom.class)) != null && (anchorAbMap = iMainRoom.getAnchorAbMap()) != null) {
                        str = anchorAbMap.get("interact_anchor_guide");
                    } else {
                        str = null;
                    }
                    if (Intrinsics.areEqual(str, "2")) {
                        return;
                    }
                    LIZ();
                    C17AI c17ai = (C17AI) C1486800ogV.LIZ(C17AI.class);
                    Context context3 = getContext();
                    Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                    this.a = c17ai.bD(context3, Uri.parse(schema), new ALambdaS916S0100000_32(this, 376));
                    Uri uri = Uri.parse(schema);
                    if (uri != null && (queryParameter = uri.getQueryParameter("url")) != null) {
                        Uri.Builder builderBuildUpon = Uri.parse(queryParameter).buildUpon();
                        if (((List) C1649330sue.LJJJJL.getValue(null, C1649330sue.LIZ[47])).contains(String.valueOf(gift.getId()))) {
                            str2 = ProfileManager.VERSION;
                        } else {
                            str2 = "0";
                        }
                        String string = builderBuildUpon.appendQueryParameter("is_guided", str2).appendQueryParameter("gift_id", String.valueOf(gift.getId())).toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        IAssetsManager iAssetsManagerMo306getAssetsManager = ((IGiftService) C1486800ogV.LIZ(IGiftService.class)).mo306getAssetsManager();
                        if (iAssetsManagerMo306getAssetsManager != null && (iAssetsModelWa = iAssetsManagerMo306getAssetsManager.Wa(gift.getPrimaryEffectId())) != null) {
                            HashMap map = new HashMap();
                            AnchorGuide anchorGuideLIZ = IMainAssetModelKt.LIZ(iAssetsModelWa);
                            if (anchorGuideLIZ != null) {
                                textImageModel = anchorGuideLIZ.getTextImageModel();
                            } else {
                                textImageModel = null;
                            }
                            String strLIZ = ImageUtil.LIZ(textImageModel);
                            AnchorGuide anchorGuideLIZ2 = IMainAssetModelKt.LIZ(iAssetsModelWa);
                            if (anchorGuideLIZ2 != null) {
                                pictureImageModel = anchorGuideLIZ2.getPictureImageModel();
                            }
                            String strLIZ2 = ImageUtil.LIZ(pictureImageModel);
                            AnchorGuide anchorGuideLIZ3 = IMainAssetModelKt.LIZ(iAssetsModelWa);
                            if (anchorGuideLIZ3 != null) {
                                textMaxShowTimes = anchorGuideLIZ3.getTextMaxShowTimes();
                            } else {
                                textMaxShowTimes = 0;
                            }
                            AnchorGuide anchorGuideLIZ4 = IMainAssetModelKt.LIZ(iAssetsModelWa);
                            if (anchorGuideLIZ4 != null) {
                                imageMaxShowTimes = anchorGuideLIZ4.getImageMaxShowTimes();
                            } else {
                                imageMaxShowTimes = 0;
                            }
                            map.put("guideConfig", MapsKt__MapsKt.mapOf(TuplesKt.to("textUrl", strLIZ), TuplesKt.to("imageUrl", strLIZ2), TuplesKt.to("textMaxShowTimes", Integer.valueOf(textMaxShowTimes)), TuplesKt.to("imageMaxShowTimes", Integer.valueOf(imageMaxShowTimes))));
                            C17MI c17mi = this.a;
                            if (c17mi != null && (c17neM8 = c17mi.m8()) != null) {
                                c17neM8.load(string, map);
                            }
                        } else {
                            return;
                        }
                    }
                    C17MI c17mi2 = this.a;
                    if (c17mi2 != null) {
                        c17mi2.A20(new ALambdaS916S0100000_32(this, 377));
                        return;
                    }
                    return;
                }
            }
        }
        C21223317um.LIZJ(4, "GestureGiftGuideView", "activity error", null);
    }
}
