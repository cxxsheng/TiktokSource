package X;

import Y.AConsumerS130S0100000_43;
import Y.AObjectS15S0102000_43;
import Y.AObjectS204S0200000_43;
import Y.AObjectS332S0100000_43;
import android.content.Context;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.recharge.widget.TreasureBoxCircleProgressView;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.facebook.imagepipeline.image.ImageInfo;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17r9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21200817r9 extends AbstractC1934707bC implements AnonymousClass0780 {
    public Disposable c;
    public View d;
    public TreasureBoxCircleProgressView e;
    public HSImageView f;
    public HSImageView g;
    public int h;
    public AnimatedDrawable2 i;
    public boolean l;
    public final CompositeDisposable b = new CompositeDisposable();
    public int j = -1;
    public final String k = ((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).getCurrentUserId();

    /* renamed from: m, reason: collision with root package name */
    public final String f4448m = "https://lf1-webcastcdn-tos.douyinstatic.com/obj/live-foundation-service/ttlive_treasure_box.webp";

    public final void LJJIFFI() {
        HSImageView hSImageView = this.f;
        if (hSImageView != null) {
            hSImageView.setActualImageResource(R.drawable.__res_0x7f087298);
        }
        HSImageView hSImageView2 = this.f;
        if (hSImageView2 != null) {
            C1638160scd.LJ(hSImageView2);
        }
        TreasureBoxCircleProgressView treasureBoxCircleProgressView = this.e;
        if (treasureBoxCircleProgressView != null) {
            UtilityKotlinExtentionsKt.LJIJI(treasureBoxCircleProgressView);
        }
        AnimatedDrawable2 animatedDrawable2 = this.i;
        if (animatedDrawable2 != null) {
            animatedDrawable2.stop();
        }
        this.i = null;
        HSImageView hSImageView3 = this.g;
        if (hSImageView3 != null) {
            UtilityKotlinExtentionsKt.LJIJI(hSImageView3);
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [T, X.078W] */
    @Override // X.AnonymousClass0780
    public final View.OnClickListener getBehavior() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        callScope.getCallResult().value = ((InterfaceC1640520sgR) C658270Pl8.LIZ(InterfaceC1640520sgR.class)).zt0().LIZIZ(this);
        callScope.setHasMatched(true);
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = null;
        }
        return (View.OnClickListener) callScope.getCallResult().value;
    }

    public final void LJIL() {
        HSImageView hSImageView = this.g;
        if (hSImageView != null) {
            C1638160scd.LJ(hSImageView);
        }
        HSImageView hSImageView2 = this.f;
        if (hSImageView2 != null) {
            UtilityKotlinExtentionsKt.LJIJI(hSImageView2);
        }
        BaseControllerListener<ImageInfo> baseControllerListener = new BaseControllerListener<ImageInfo>() { // from class: X.17rA
            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onFailure(String str, Throwable th) {
                this.LIZ.LJJIFFI();
            }

            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onFinalImageSet(String str, Object obj, Animatable animatable) {
                if (animatable != null && (animatable instanceof AnimatedDrawable2)) {
                    this.LIZ.i = (AnimatedDrawable2) animatable;
                }
            }
        };
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(baseControllerListener);
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilder = pipelineDraweeControllerBuilderNewDraweeControllerBuilder;
        pipelineDraweeControllerBuilder.setUri(this.f4448m);
        pipelineDraweeControllerBuilder.setAutoPlayAnimations(true);
        AbstractDraweeController abstractDraweeControllerBuild = pipelineDraweeControllerBuilder.build();
        HSImageView hSImageView3 = this.g;
        if (hSImageView3 != null) {
            hSImageView3.setController(abstractDraweeControllerBuild);
        }
        AnimatedDrawable2 animatedDrawable2 = this.i;
        if (animatedDrawable2 != null) {
            animatedDrawable2.start();
        } else {
            LJJIFFI();
        }
        this.b.add(Observable.interval(60L, TimeUnit.SECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 231), 462)));
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [T, kotlin.Unit] */
    @Override // X.InterfaceC1933107aw
    public final void onClick(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        CallResult callResult = callScope.getCallResult();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, C05F3.LIZ(500L, new AObjectS204S0200000_43(this, view, 30)));
        ?? r1 = Unit.INSTANCE;
        callResult.value = r1;
        callScope.setHasMatched(true);
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = r1;
        }
        callScope.getCallResult();
    }

    public final boolean LJIJ(String str) {
        if (str != null) {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("MM-dd");
            Calendar calendar = Calendar.getInstance();
            Calendar calendar2 = Calendar.getInstance();
            calendar.setTime(simpleDateFormat.parse(str));
            Calendar calendar3 = Calendar.getInstance();
            Intrinsics.checkNotNull(calendar3);
            String str2 = new SimpleDateFormat("MM-dd").format(calendar3.getTime());
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            calendar2.setTime(simpleDateFormat.parse(str2));
            if (calendar.get(6) == calendar2.get(6) && calendar.get(1) == calendar2.get(1)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void LJIJI(int i) {
        C17Q8 c17q8 = C17Q8.LIZ;
        MapsKt__MapsKt.toMutableMap(c17q8.LIZ()).clear();
        Map<String, String> mutableMap = MapsKt__MapsKt.toMutableMap(c17q8.LIZ());
        mutableMap.put("userId", this.k);
        mutableMap.put("countdown", String.valueOf(i));
        Calendar calendar = Calendar.getInstance();
        Intrinsics.checkNotNull(calendar);
        String str = new SimpleDateFormat("MM-dd").format(calendar.getTime());
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        mutableMap.put("date", str);
        c17q8.LIZIZ(mutableMap);
    }

    public final void LJIJJ(Context context) {
        ((C17AI) C1486800ogV.LIZ(C17AI.class)).sendEventToAllJsBridges("H5_webcastNotification", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("eventName", "task_center_close")));
        C1641610siC c1641610siC = new C1641610siC((String) C21146617iP.LJIILLIIL.getValue(null, C21146617iP.LIZ[14]));
        C1641610siC c1641610siCLIZLLL = c1641610siC.LIZLLL("url");
        c1641610siCLIZLLL.LIZIZ("timestamp", String.valueOf(System.currentTimeMillis()));
        c1641610siCLIZLLL.LIZIZ("rest_time", String.valueOf(this.h));
        ((InterfaceC210086172z) C1486800ogV.LIZ(C17AI.class)).W7(context, c1641610siC.LIZJ(), null);
        LJJ("livesdk_gem_icon_click");
    }

    public final void LJJ(String eventName) {
        String str;
        int i = this.h;
        if (i > 0) {
            str = ProfileManager.VERSION;
        } else if (i == 0) {
            if (this.l) {
                str = "3";
            } else {
                str = "2";
            }
        } else {
            str = "0";
        }
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        HashMap map = new HashMap();
        map.put("icon_name", "gem_task");
        map.put("icon_position", "tool_bar");
        map.put("icon_status", str);
        C1148780ftJ.LIZLLL(eventName, map, IRoom.class, C274780Aj3.class);
    }

    @Override // X.AbstractC1934707bC, X.InterfaceC1933107aw
    public final void LJIIJJI(C1644060sm9 button) throws NumberFormatException {
        TreasureBoxCircleProgressView treasureBoxCircleProgressView;
        HSImageView hSImageView;
        HSImageView hSImageView2;
        Integer num;
        Integer num2;
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        Integer num3;
        Integer num4;
        Integer num5;
        Context context;
        Disposable disposableSubscribe;
        Intrinsics.checkNotNullParameter(button, "button");
        Disposable disposableSubscribe2 = ((InterfaceC21093917Zu) C658270Pl8.LIZ(InterfaceC21093917Zu.class)).registerJsEventSubscriber("excitation.douyin.dailyWatchTask.boxOpen").observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 230), 463));
        this.c = disposableSubscribe2;
        if (disposableSubscribe2 != null) {
            this.b.add(disposableSubscribe2);
        }
        View view = this.d;
        if (view != null && (context = view.getContext()) != null && (disposableSubscribe = ((InterfaceC21093917Zu) C658270Pl8.LIZ(InterfaceC21093917Zu.class)).registerJsEventSubscriber("excitation.douyin.openTaskPanel").observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS204S0200000_43(this, context, 31), 464))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.b);
        }
        View view2 = this.d;
        if (view2 != null) {
            treasureBoxCircleProgressView = (TreasureBoxCircleProgressView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.e99);
        } else {
            treasureBoxCircleProgressView = null;
        }
        this.e = treasureBoxCircleProgressView;
        View view3 = this.d;
        if (view3 != null) {
            hSImageView = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id._06f_res_0x7f0ab093);
        } else {
            hSImageView = null;
        }
        this.f = hSImageView;
        View view4 = this.d;
        if (view4 != null) {
            hSImageView2 = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id._06g_res_0x7f0ab094);
        } else {
            hSImageView2 = null;
        }
        this.g = hSImageView2;
        if (!TextUtils.isEmpty(button.LIZIZ)) {
            C0ATN c0atn = (C0ATN) GsonProtectorUtils.fromJson(GsonHelper.get(), button.LIZIZ, C0ATN.class);
            if (c0atn != null) {
                num = c0atn.LIZJ;
                num2 = c0atn.LIZLLL;
            } else {
                num = null;
                num2 = null;
            }
            if (Intrinsics.areEqual(num, num2)) {
                TreasureBoxCircleProgressView treasureBoxCircleProgressView2 = this.e;
                if (treasureBoxCircleProgressView2 != null) {
                    UtilityKotlinExtentionsKt.LJIJI(treasureBoxCircleProgressView2);
                }
                HSImageView hSImageView3 = this.g;
                if (hSImageView3 != null) {
                    UtilityKotlinExtentionsKt.LJIJI(hSImageView3);
                }
                this.l = true;
            } else {
                int iIntValue4 = 0;
                if (c0atn != null && (num5 = c0atn.LIZLLL) != null) {
                    iIntValue = num5.intValue();
                } else {
                    iIntValue = 0;
                }
                this.j = iIntValue;
                Fresco.getImagePipeline().prefetchToBitmapCache(ImageRequestBuilder.newBuilderWithSource(Uri.parse(this.f4448m)).build(), null);
                if (c0atn != null && (num4 = c0atn.LIZ) != null) {
                    iIntValue2 = num4.intValue();
                } else {
                    iIntValue2 = 0;
                }
                Map<String, String> mapLIZ = C17Q8.LIZ.LIZ();
                if (mapLIZ.get("userId") == null || mapLIZ.get("countdown") == null || mapLIZ.get("date") == null) {
                    LJIJI(iIntValue2);
                }
                if (LJIJ(mapLIZ.get("date")) && Intrinsics.areEqual(mapLIZ.get("userId"), this.k)) {
                    String str = mapLIZ.get("countdown");
                    if (str != null) {
                        iIntValue2 = Integer.parseInt(str);
                    } else {
                        iIntValue2 = 0;
                    }
                } else {
                    LJIJI(iIntValue2);
                }
                Integer numValueOf = Integer.valueOf(iIntValue2);
                if (numValueOf != null) {
                    iIntValue3 = numValueOf.intValue();
                } else {
                    iIntValue3 = 0;
                }
                if (c0atn != null && (num3 = c0atn.LIZ) != null) {
                    iIntValue4 = num3.intValue();
                }
                UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new AObjectS15S0102000_43(iIntValue3, iIntValue4, this, 1));
            }
        }
        LJJ("livesdk_gem_icon_show");
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [T, kotlin.Unit] */
    @Override // X.InterfaceC1933107aw
    public final void LLLLLLIL(View view, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        CallResult callResult = callScope.getCallResult();
        this.d = view;
        ?? r1 = Unit.INSTANCE;
        callResult.value = r1;
        callScope.setHasMatched(true);
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = r1;
        }
        callScope.getCallResult();
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [T, kotlin.Unit] */
    @Override // X.InterfaceC1933107aw
    public final void j0(View view, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        CallResult callResult = callScope.getCallResult();
        if (!((Boolean) C21146617iP.LJIIZILJ.getValue(null, C21146617iP.LIZ[15])).booleanValue()) {
            int i = this.h;
            C17Q8 c17q8 = C17Q8.LIZ;
            Map<String, String> mutableMap = MapsKt__MapsKt.toMutableMap(c17q8.LIZ());
            if (LJIJ(mutableMap.get("date")) && Intrinsics.areEqual(mutableMap.get("userId"), this.k)) {
                mutableMap.put("countdown", String.valueOf(i));
                c17q8.LIZIZ(mutableMap);
            } else {
                LJIJI(i);
            }
        }
        AnimatedDrawable2 animatedDrawable2 = this.i;
        if (animatedDrawable2 != null) {
            animatedDrawable2.stop();
        }
        TreasureBoxCircleProgressView treasureBoxCircleProgressView = this.e;
        if (treasureBoxCircleProgressView != null) {
            UtilityKotlinExtentionsKt.LJIJI(treasureBoxCircleProgressView);
        }
        Disposable disposable = this.c;
        if (disposable != null) {
            disposable.dispose();
        }
        this.b.clear();
        this.l = false;
        ?? r1 = Unit.INSTANCE;
        callResult.value = r1;
        callScope.setHasMatched(true);
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = r1;
        }
        callScope.getCallResult();
    }
}
