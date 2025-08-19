package com.bytedance.android.ec.common.api;

import android.animation.AnimatorSet;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.btm.api.model.IBtmModel;
import com.bytedance.android.ec.common.api.order.IOpenOrderSchemaHelper;
import com.bytedance.android.ec.common.api.order.IOrderSchemaService;
import com.bytedance.android.ec.model.ECAddCartExtraParams;
import com.bytedance.android.ec.model.entranceinfo.EntranceInfoScene;
import com.bytedance.android.ec.model.order.IOrderSchema;
import com.bytedance.android.ec.model.promotion.ECResultDialogContentVO;
import com.bytedance.android.ec.model.promotion.ECUICampaign;
import com.bytedance.android.ec.model.response.ECPromotionCampaign;
import com.bytedance.android.ec.model.sku.SkuCartResult;
import com.bytedance.android.ec.model.sku.SkuCheckResult;
import com.bytedance.android.ec.model.sku.SkuParams;
import com.bytedance.android.ec.model.sku.SkuProductDetailInfo;
import com.bytedance.android.ec.model.sku.SkuSchemaModel;
import com.bytedance.android.ec.model.sku.SkuShowAndDismissState;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes53.dex */
public interface IECCommonService {
    void addCartDirectly(Context context, int i, int i2, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, boolean z, String str10, String str11, boolean z2, String str12, String str13, boolean z3, String str14, IBtmModel iBtmModel, boolean z4, String str15, String str16, Integer num, String str17, Integer num2, String str18, ECAddCartExtraParams eCAddCartExtraParams, AddCartListener addCartListener, Map<String, ? extends Object> map, String str19, String str20, Function1<? super Integer, Unit> function1);

    void addCartMotion(Context context, float[] fArr, float[] fArr2, long j, View view, Float f, Float f2, Integer num, AnimatorSet animatorSet, Boolean bool, Function0<Unit> function0);

    void addCartMotion(View view, View view2, long j, Integer num, Boolean bool, View view3, Float f, Float f2, AnimatorSet animatorSet, Function0<Unit> function0);

    void buyNowDirectly(Context context, SkuParams skuParams, String str, long j, String str2);

    ECUICampaign convertCampaign(ECPromotionCampaign eCPromotionCampaign, long j);

    IOrderSchema convertToOrderSchema(Uri uri, EntranceInfoScene entranceInfoScene);

    IOrderSchema convertToOrderSchema(String str, EntranceInfoScene entranceInfoScene);

    IPageStateListenerHelper createPageStateListenerHelper(String str, String str2);

    Map<String, String> getExplainReplayCommonParams();

    IOpenOrderSchemaHelper getOpenOrderSchemaHelper(Class<? extends IOrderSchemaService> cls, Function0<? extends IOrderSchemaService> function0);

    void openBuyNowSchemaWidthRouterHelper(String str, Activity activity, String str2, String str3);

    void showResultDialog(Context context, ECResultDialogContentVO eCResultDialogContentVO, int i, Function0<Unit> function0, Function0<Unit> function02, Function0<Unit> function03, Function0<Unit> function04);

    ISkuPanelService showSkuPanel(FragmentManager fragmentManager, SkuParams skuParams, ISkuLiveService iSkuLiveService, IBtmModel iBtmModel, Function0<String> function0, Function2<? super SkuParams, ? super Long, Unit> function2, Function1<? super String, Unit> function1, Function1<? super SkuShowAndDismissState, Unit> function12, Function1<? super SkuProductDetailInfo, Unit> function13, Function1<? super SkuCartResult, Unit> function14, Function1<? super SkuCheckResult, Unit> function15, int i, SkuSchemaModel skuSchemaModel, Function0<Unit> function02);

    public static final class DefaultImpls {
        public static /* synthetic */ void showResultDialog$default(IECCommonService iECCommonService, Context context, ECResultDialogContentVO eCResultDialogContentVO, int i, Function0 function0, Function0 function02, Function0 function03, Function0 function04, int i2, Object obj) {
            Function0 function05 = function03;
            Function0 function06 = function02;
            Function0 function07 = function0;
            if (obj == null) {
                Function0 function08 = null;
                if ((i2 & 8) != 0) {
                    function07 = null;
                }
                if ((i2 & 16) != 0) {
                    function06 = null;
                }
                if ((i2 & 32) != 0) {
                    function05 = null;
                }
                if ((i2 & 64) == 0) {
                    function08 = function04;
                }
                iECCommonService.showResultDialog(context, eCResultDialogContentVO, i, function07, function06, function05, function08);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showResultDialog");
        }

        public static /* synthetic */ void addCartMotion$default(IECCommonService iECCommonService, View view, View view2, long j, Integer num, Boolean bool, View view3, Float f, Float f2, AnimatorSet animatorSet, Function0 function0, int i, Object obj) {
            AnimatorSet animatorSet2 = animatorSet;
            Float f3 = f2;
            Float f4 = f;
            View view4 = view3;
            if (obj == null) {
                Function0 function02 = null;
                if ((i & 32) != 0) {
                    view4 = null;
                }
                if ((i & 64) != 0) {
                    f4 = null;
                }
                if ((i & 128) != 0) {
                    f3 = null;
                }
                if ((i & 256) != 0) {
                    animatorSet2 = null;
                }
                if ((i & 512) == 0) {
                    function02 = function0;
                }
                iECCommonService.addCartMotion(view, view2, j, num, bool, view4, f4, f3, animatorSet2, function02);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addCartMotion");
        }

        public static /* synthetic */ void addCartMotion$default(IECCommonService iECCommonService, Context context, float[] fArr, float[] fArr2, long j, View view, Float f, Float f2, Integer num, AnimatorSet animatorSet, Boolean bool, Function0 function0, int i, Object obj) {
            AnimatorSet animatorSet2 = animatorSet;
            Boolean bool2 = bool;
            Integer num2 = num;
            if (obj == null) {
                Function0 function02 = null;
                if ((i & 128) != 0) {
                    num2 = null;
                }
                if ((i & 256) != 0) {
                    animatorSet2 = null;
                }
                if ((i & 512) != 0) {
                    bool2 = Boolean.TRUE;
                }
                if ((i & 1024) == 0) {
                    function02 = function0;
                }
                iECCommonService.addCartMotion(context, fArr, fArr2, j, view, f, f2, num2, animatorSet2, bool2, function02);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addCartMotion");
        }

        public static /* synthetic */ ISkuPanelService showSkuPanel$default(IECCommonService iECCommonService, FragmentManager fragmentManager, SkuParams skuParams, ISkuLiveService iSkuLiveService, IBtmModel iBtmModel, Function0 function0, Function2 function2, Function1 function1, Function1 function12, Function1 function13, Function1 function14, Function1 function15, int i, SkuSchemaModel skuSchemaModel, Function0 function02, int i2, Object obj) {
            SkuSchemaModel skuSchemaModel2 = skuSchemaModel;
            int i3 = i;
            Function1 function16 = function15;
            Function1 function17 = function14;
            Function1 function18 = function13;
            Function1 function19 = function1;
            Function2 function22 = function2;
            Function0 function03 = function0;
            IBtmModel iBtmModel2 = iBtmModel;
            ISkuLiveService iSkuLiveService2 = iSkuLiveService;
            if (obj == null) {
                Function0 function04 = null;
                if ((i2 & 4) != 0) {
                    iSkuLiveService2 = null;
                }
                if ((i2 & 8) != 0) {
                    iBtmModel2 = null;
                }
                if ((i2 & 16) != 0) {
                    function03 = null;
                }
                if ((i2 & 32) != 0) {
                    function22 = null;
                }
                if ((i2 & 64) != 0) {
                    function19 = null;
                }
                if ((i2 & 256) != 0) {
                    function18 = null;
                }
                if ((i2 & 512) != 0) {
                    function17 = null;
                }
                if ((i2 & 1024) != 0) {
                    function16 = null;
                }
                if ((i2 & 2048) != 0) {
                    i3 = 0;
                }
                if ((i2 & 4096) != 0) {
                    skuSchemaModel2 = null;
                }
                if ((i2 & 8192) == 0) {
                    function04 = function02;
                }
                return iECCommonService.showSkuPanel(fragmentManager, skuParams, iSkuLiveService2, iBtmModel2, function03, function22, function19, function12, function18, function17, function16, i3, skuSchemaModel2, function04);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showSkuPanel");
        }

        public static /* synthetic */ void addCartDirectly$default(IECCommonService iECCommonService, Context context, int i, int i2, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, boolean z, String str10, String str11, boolean z2, String str12, String str13, boolean z3, String str14, IBtmModel iBtmModel, boolean z4, String str15, String str16, Integer num, String str17, Integer num2, String str18, ECAddCartExtraParams eCAddCartExtraParams, AddCartListener addCartListener, Map map, String str19, String str20, Function1 function1, int i3, int i4, Object obj) {
            String str21 = str20;
            String str22 = str19;
            Map map2 = map;
            AddCartListener addCartListener2 = addCartListener;
            Integer num3 = num;
            String str23 = str18;
            Integer num4 = num2;
            ECAddCartExtraParams eCAddCartExtraParams2 = eCAddCartExtraParams;
            String str24 = str16;
            String str25 = str15;
            boolean z5 = z4;
            IBtmModel iBtmModel2 = iBtmModel;
            String str26 = str14;
            boolean z6 = z3;
            String str27 = str13;
            String str28 = str12;
            boolean z7 = z2;
            String str29 = str11;
            String str30 = str10;
            String str31 = str17;
            int i5 = i2;
            if (obj == null) {
                if ((i3 & 4) != 0) {
                    i5 = 0;
                }
                Function1 function12 = null;
                if ((i3 & 8192) != 0) {
                    str30 = null;
                }
                if ((i3 & 16384) != 0) {
                    str29 = null;
                }
                if ((32768 & i3) != 0) {
                    z7 = false;
                }
                if ((65536 & i3) != 0) {
                    str28 = null;
                }
                if ((131072 & i3) != 0) {
                    str27 = null;
                }
                if ((262144 & i3) != 0) {
                    z6 = false;
                }
                if ((524288 & i3) != 0) {
                    str26 = null;
                }
                if ((1048576 & i3) != 0) {
                    iBtmModel2 = null;
                }
                if ((2097152 & i3) != 0) {
                    z5 = false;
                }
                if ((4194304 & i3) != 0) {
                    str25 = null;
                }
                if ((8388608 & i3) != 0) {
                    str24 = null;
                }
                if ((16777216 & i3) != 0) {
                    num3 = 0;
                }
                if ((33554432 & i3) != 0) {
                    str31 = null;
                }
                if ((67108864 & i3) != 0) {
                    num4 = null;
                }
                if ((134217728 & i3) != 0) {
                    str23 = null;
                }
                if ((268435456 & i3) != 0) {
                    eCAddCartExtraParams2 = null;
                }
                if ((536870912 & i3) != 0) {
                    addCartListener2 = null;
                }
                if ((1073741824 & i3) != 0) {
                    map2 = null;
                }
                if ((i3 & Integer.MIN_VALUE) != 0) {
                    str22 = null;
                }
                if ((i4 & 1) != 0) {
                    str21 = null;
                }
                if ((i4 & 2) == 0) {
                    function12 = function1;
                }
                iECCommonService.addCartDirectly(context, i, i5, str, str2, str3, str4, str5, str6, str7, str8, str9, z, str30, str29, z7, str28, str27, z6, str26, iBtmModel2, z5, str25, str24, num3, str31, num4, str23, eCAddCartExtraParams2, addCartListener2, map2, str22, str21, function12);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addCartDirectly");
        }
    }
}
