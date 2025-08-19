package com.bytedance.android.livesdk.interactivity.enteranim.controller.v2.biz.animplayer;

import X.AbstractC1597450rYy;
import X.C1603750rj8;
import X.C1604150rjm;
import X.C1604610rkW;
import X.C1604630rkY;
import X.C1605710rmI;
import X.C1605880rmZ;
import X.C1635900sYz;
import X.C1GEZ;
import X.InterfaceC1576470r18;
import X.InterfaceC1604510rkM;
import X.InterfaceC1604640rkZ;
import X.InterfaceC1605670rmE;
import X.InterfaceC1605910rmc;
import Y.AActionS592S0100000_32;
import Y.AConsumerS119S0100000_32;
import android.content.Context;
import android.view.ViewGroup;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.base.model.message.ITextPiece;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.profit.dress.api.OpenAssetPlayErrorType;
import com.bytedance.android.live.profit.dress.config.TextAlignType;
import com.bytedance.android.live.profit.player.OpenAssetUtils;
import com.bytedance.android.live.profit.privilege.model.ProfitCheckType;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.gift.platform.business.effect.assets.IAssetsManager;
import com.bytedance.android.livesdk.interactivity.InteractivityPlatformContext;
import com.bytedance.android.livesdk.interactivity.api.enteranim.model.BaseEnterUserMessage;
import com.bytedance.android.livesdk.interactivity.enteranim.controller.v2.biz.animplayer.AnimPlayer;
import com.bytedance.android.livesdk.interactivity.enteranim.controller.v2.biz.animplayer.OpenAssetVideoPlayer;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.disposables.CompositeDisposable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.ALambdaS29S0600000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class OpenAssetVideoPlayer extends AnimPlayer<C1604630rkY> {
    public final CompositeDisposable LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;

    @Override // com.bytedance.android.livesdk.interactivity.enteranim.controller.v2.biz.animplayer.AnimPlayer
    public final AnimPlayer.PlayerType LIZIZ() {
        return AnimPlayer.PlayerType.OpenAssetVideo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OpenAssetVideoPlayer(InteractivityPlatformContext interactivityContext, DataCenter dataCenter) {
        super(interactivityContext, dataCenter);
        Intrinsics.checkNotNullParameter(interactivityContext, "interactivityContext");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.LIZJ = compositeDisposable;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(327));
        this.LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(326));
        RxUtilKt.LIZIZ(interactivityContext.Yk1().subscribe(new AActionS592S0100000_32(this, 32)), compositeDisposable);
    }

    public final void LJ(C1604630rkY c1604630rkY, long j, OpenAssetPlayErrorType openAssetPlayErrorType, String str, InterfaceC1604510rkM interfaceC1604510rkM) {
        ALogger.e("OpenAsset", str);
        ((InterfaceC1576470r18) this.LIZLLL.getValue()).LJFF(c1604630rkY.LJIJ, j, openAssetPlayErrorType, str);
        if (!c1604630rkY.LJJIFFI.getAndSet(true)) {
            c1604630rkY.LJJ.onEnd();
            ((C1603750rj8) interfaceC1604510rkM).LIZ();
        }
    }

    @Override // com.bytedance.android.livesdk.interactivity.enteranim.controller.v2.biz.animplayer.AnimPlayer
    public final void LIZJ(BaseEnterUserMessage baseEnterUserMessage, final Context context, final C1604150rjm animParams, final ViewGroup parentView, final InterfaceC1604510rkM animatorPlayerListener) {
        final C1604630rkY msg = (C1604630rkY) baseEnterUserMessage;
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(animParams, "animParams");
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        Intrinsics.checkNotNullParameter(animatorPlayerListener, "animatorPlayerListener");
        ALogger.w("OpenAsset", "start to play");
        final C1604610rkW c1604610rkW = (C1604610rkW) C1635900sYz.LIZ().getDressData(msg.LJIJ, 23, "OpenAsset: playAnim");
        if (c1604610rkW == null) {
            LJ(msg, 0L, OpenAssetPlayErrorType.DressIdNotFound, "dressModel or openAssetConfig is null", animatorPlayerListener);
            return;
        }
        final long j = c1604610rkW.LIZ;
        IText iText = c1604610rkW.LIZLLL;
        if (iText == null && (iText = msg.LJIJI) == null) {
            LJ(msg, j, OpenAssetPlayErrorType.SomeIsNull, "both fullText and template is null", animatorPlayerListener);
            return;
        }
        Object value = this.LJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        String strAY0 = ((IAssetsManager) value).AY0(j);
        if (strAY0 == null) {
            OpenAssetPlayErrorType openAssetPlayErrorType = OpenAssetPlayErrorType.AssetNotFound;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("resource not ready: assetId=");
            sb.append(j);
            LJ(msg, j, openAssetPlayErrorType, StringBuilderCache.release(sb), animatorPlayerListener);
            return;
        }
        final InterfaceC1604640rkZ interfaceC1604640rkZLJII = C1635900sYz.LJII();
        if (interfaceC1604640rkZLJII == null) {
            LJ(msg, j, OpenAssetPlayErrorType.SomeIsNull, "player service is null", animatorPlayerListener);
            return;
        }
        InterfaceC1605670rmE interfaceC1605670rmEX21 = interfaceC1604640rkZLJII.x21();
        Map<String, ITextPiece> map = msg.LJIJJ;
        TextAlignType textAlignType = c1604610rkW.LJFF;
        String str = msg.LIZJ;
        Intrinsics.checkNotNullExpressionValue(str, "getUserAvatarUrl(...)");
        RxUtilKt.LIZIZ(interfaceC1605670rmEX21.LIZ(context, strAY0, iText, map, textAlignType, str, c1604610rkW.LJ, -1, true, new C1605710rmI((int) c1604610rkW.LIZIZ, (int) c1604610rkW.LIZJ)).subscribe(new AConsumerS119S0100000_32((Function1) new Function1<AbstractC1597450rYy<List<? extends C1GEZ>>, Unit>() { // from class: com.bytedance.android.livesdk.interactivity.enteranim.controller.v2.biz.animplayer.OpenAssetVideoPlayer$playAnim$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(AbstractC1597450rYy<List<? extends C1GEZ>> abstractC1597450rYy) {
                String message;
                AbstractC1597450rYy<List<? extends C1GEZ>> abstractC1597450rYy2 = abstractC1597450rYy;
                List<? extends C1GEZ> listLIZIZ = abstractC1597450rYy2.LIZIZ();
                if (listLIZIZ == null) {
                    OpenAssetVideoPlayer openAssetVideoPlayer = this.this$0;
                    C1604630rkY c1604630rkY = msg;
                    long j2 = j;
                    InterfaceC1604510rkM interfaceC1604510rkM = animatorPlayerListener;
                    OpenAssetPlayErrorType openAssetPlayErrorType2 = OpenAssetPlayErrorType.UserInfoRenderFailed;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("MaskSrc list create failed: ");
                    Throwable thLIZ = abstractC1597450rYy2.LIZ();
                    if (thLIZ != null) {
                        message = thLIZ.getMessage();
                    } else {
                        message = null;
                    }
                    sb2.append(message);
                    openAssetVideoPlayer.LJ(c1604630rkY, j2, openAssetPlayErrorType2, StringBuilderCache.release(sb2), interfaceC1604510rkM);
                } else {
                    InterfaceC1604640rkZ interfaceC1604640rkZ = interfaceC1604640rkZLJII;
                    long j3 = j;
                    ALambdaS29S0600000_32 aLambdaS29S0600000_32 = new ALambdaS29S0600000_32(animParams, parentView, this.this$0, context, c1604610rkW, msg, 2);
                    final C1604630rkY c1604630rkY2 = msg;
                    final OpenAssetVideoPlayer openAssetVideoPlayer2 = this.this$0;
                    final C1604610rkW c1604610rkW2 = c1604610rkW;
                    final InterfaceC1604510rkM interfaceC1604510rkM2 = animatorPlayerListener;
                    final long j4 = j;
                    final C1604150rjm c1604150rjm = animParams;
                    interfaceC1604640rkZ.b11(j3, new C1605880rmZ(listLIZIZ, aLambdaS29S0600000_32, new InterfaceC1605910rmc() { // from class: X.0rkX
                        @Override // X.InterfaceC1605910rmc
                        public final void onLoad() {
                        }

                        @Override // X.InterfaceC1605910rmc
                        public final void onStart() {
                            OpenAssetUtils openAssetUtilsUk;
                            InterfaceC1604640rkZ interfaceC1604640rkZLJII2 = C1635900sYz.LJII();
                            if (interfaceC1604640rkZLJII2 != null && (openAssetUtilsUk = interfaceC1604640rkZLJII2.uk()) != null) {
                                C1604630rkY c1604630rkY3 = c1604630rkY2;
                                openAssetUtilsUk.LIZJ(c1604630rkY3.LJIJJLI, c1604630rkY3.LJIL);
                            }
                            OpenAssetVideoPlayer openAssetVideoPlayer3 = openAssetVideoPlayer2;
                            String str2 = c1604630rkY2.LJIJ;
                            long j5 = c1604610rkW2.LIZ;
                            openAssetVideoPlayer3.getClass();
                            ((IPerformanceManager) ServiceManager.LJIIJ(IPerformanceManager.class)).onModuleStart("open_asset", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("assert_id", str2), TuplesKt.to("dress_id", String.valueOf(j5))));
                            ((C1603750rj8) interfaceC1604510rkM2).LIZIZ();
                        }

                        @Override // X.InterfaceC1605910rmc
                        public final void onStop() {
                            String strLIZIZ;
                            List<String> urls;
                            Object orNull;
                            OpenAssetUtils openAssetUtilsUk;
                            OpenAssetVideoPlayer openAssetVideoPlayer3 = openAssetVideoPlayer2;
                            C1604630rkY c1604630rkY3 = c1604630rkY2;
                            long j5 = j4;
                            InterfaceC1604510rkM interfaceC1604510rkM3 = interfaceC1604510rkM2;
                            ((InterfaceC1576470r18) openAssetVideoPlayer3.LIZLLL.getValue()).LJIIIZ(j5, c1604630rkY3.LJIJ);
                            InterfaceC1604640rkZ interfaceC1604640rkZLJII2 = C1635900sYz.LJII();
                            if (interfaceC1604640rkZLJII2 != null && (openAssetUtilsUk = interfaceC1604640rkZLJII2.uk()) != null) {
                                openAssetUtilsUk.LIZIZ(c1604630rkY3.LJIJJLI, c1604630rkY3.LJIL);
                            }
                            if (Intrinsics.areEqual(c1604630rkY3.LIZ, ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr())) {
                                C1604610rkW c1604610rkW3 = (C1604610rkW) C1635900sYz.LIZ().getDressData(c1604630rkY3.LJIJ, 23, "OpenAsset: playAnim");
                                LinkedHashMap linkedHashMap = new LinkedHashMap();
                                if (c1604610rkW3 != null) {
                                    IText iText2 = c1604610rkW3.LIZLLL;
                                    if (iText2 != null) {
                                        String defaultPattern = iText2.getDefaultPattern();
                                        if (defaultPattern == null) {
                                            defaultPattern = "";
                                        }
                                        linkedHashMap.put("script", C1596160rWt.LJII(iText2, defaultPattern, false).toString());
                                    }
                                    linkedHashMap.put("asset_id", Long.valueOf(c1604610rkW3.LIZ));
                                }
                                IImageModel avatarThumb = c1604630rkY3.LJIJJLI.getAvatarThumb();
                                if (avatarThumb != null && (urls = avatarThumb.getUrls()) != null && (orNull = CollectionsKt___CollectionsKt.getOrNull(urls, 0)) != null) {
                                    linkedHashMap.put("user_avatar_url", orNull);
                                }
                                InterfaceC1703006ev border = c1604630rkY3.LJIJJLI.getBorder();
                                if (border != null && (strLIZIZ = ((C0AXZ) border).LIZIZ()) != null) {
                                    linkedHashMap.put("avatar_border_dress_id", strLIZIZ);
                                }
                                linkedHashMap.put("dress_id", c1604630rkY3.LJIJ);
                                ((InterfaceC1413680mmZ) C1486650ogG.LIZJ(InterfaceC1413680mmZ.class)).z(ProfitCheckType.DRESS_OPEN_EFFECT, linkedHashMap, null);
                            }
                            if (!c1604630rkY3.LJJIFFI.getAndSet(true)) {
                                c1604630rkY3.LJJ.onEnd();
                                ((C1603750rj8) interfaceC1604510rkM3).LIZ();
                            }
                            openAssetVideoPlayer2.getClass();
                            ((IPerformanceManager) ServiceManager.LJIIJ(IPerformanceManager.class)).onModuleStop("open_asset");
                        }

                        @Override // X.InterfaceC1605910rmc
                        public final void LIZ(Throwable th) {
                            String message2;
                            OpenAssetVideoPlayer openAssetVideoPlayer3 = openAssetVideoPlayer2;
                            C1604630rkY c1604630rkY3 = c1604630rkY2;
                            long j5 = j4;
                            OpenAssetPlayErrorType openAssetPlayErrorType3 = OpenAssetPlayErrorType.PlayError;
                            if (th == null || (message2 = th.getMessage()) == null) {
                                message2 = "onErrorEnd";
                            }
                            openAssetVideoPlayer3.LJ(c1604630rkY3, j5, openAssetPlayErrorType3, message2, interfaceC1604510rkM2);
                        }

                        @Override // X.InterfaceC1605910rmc
                        public final AbstractC1605940rmf LIZIZ(int i, int i2) {
                            return C1604560rkR.LIZIZ(i, i2, (C1621630sBy.LJIL() - c1604150rjm.LIZ) - ((int) C1621630sBy.LJJIJIIJIL(11.0f)));
                        }
                    }, 1));
                }
                return Unit.INSTANCE;
            }
        }, 331)), this.LIZJ);
    }
}
