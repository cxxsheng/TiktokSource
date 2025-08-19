package X;

import Y.ACListenerS48S0200000_36;
import Y.AConsumerS123S0100000_36;
import com.GlobalProxyLancet;
import com.common.utils.UExKt;
import com.facebook.drawee.drawable.ScalingUtils;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.sdk.chat.input.actionbar.schema.SupportSchemaUtils;
import com.ss.android.ugc.aweme.im.sdk.chat.strategy.IconConfig;
import com.ss.android.ugc.aweme.im.sdk.chat.strategy.LightInteractionConfig;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendFriendsInfo;
import com.ss.android.ugc.aweme.im.sdk.relations.fastreply.AnimatorHelper;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0y8T, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public class C1850100y8T extends C1849950y8E<RecommendFriendsInfo> {
    public final IconConfig LJ;
    public final C1377460lq9 LJFF;
    public Disposable LJI;
    public AnimatorHelper LJII;
    public boolean LJIIIIZZ;

    @Override // X.C1849950y8E
    public final void LIZJ() {
        Disposable disposable = this.LJI;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // X.C1849950y8E
    public final void LIZIZ() {
        String strLIZIZ;
        InterfaceC1849890y88 interfaceC1849890y88;
        RemoteImageView remoteImageViewLIZJ;
        InterfaceC1849890y88 interfaceC1849890y882;
        LightInteractionConfig lightInteractionConfigLIZJ;
        LightInteractionConfig lightInteractionConfigLIZJ2;
        IconConfig iconConfig = this.LJ;
        String strLIZIZ2 = null;
        if (iconConfig != null && (lightInteractionConfigLIZJ2 = iconConfig.LIZJ()) != null) {
            strLIZIZ = lightInteractionConfigLIZJ2.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        this.LJIIIIZZ = SupportSchemaUtils.LIZIZ(strLIZIZ, new C1726000uuJ(null, ((RecommendFriendsInfo) this.LIZ).LJIIJ("FastReplyComponent-onBind"), 1));
        InterfaceC1849940y8D interfaceC1849940y8D = this.LIZLLL;
        if (interfaceC1849940y8D != null && (remoteImageViewLIZJ = interfaceC1849940y8D.LIZJ()) != null) {
            IconConfig iconConfig2 = this.LJ;
            if (iconConfig2 != null && (lightInteractionConfigLIZJ = iconConfig2.LIZJ()) != null) {
                strLIZIZ2 = lightInteractionConfigLIZJ.LIZIZ();
            }
            if (IMExtensionsKt.isNonNullOrEmpty(strLIZIZ2) && !this.LJIIIIZZ) {
                C1707880uR5.LIZLLL(remoteImageViewLIZJ);
                return;
            }
            InterfaceC1849940y8D interfaceC1849940y8D2 = this.LIZLLL;
            if ((interfaceC1849940y8D2 instanceof InterfaceC1849890y88) && (interfaceC1849890y882 = (InterfaceC1849890y88) interfaceC1849940y8D2) != null) {
                if (this.LJIIIIZZ) {
                    Disposable disposable = this.LJI;
                    if (disposable != null) {
                        disposable.dispose();
                    }
                    this.LJI = C2318961Fj9.LIZ(remoteImageViewLIZJ, 100L).onErrorResumeNext(Observable.empty()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS123S0100000_36((Function1) new ALambdaS920S0100000_36(this, 390), 64));
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(remoteImageViewLIZJ, new ACListenerS48S0200000_36(this, interfaceC1849890y882, 17));
                }
            }
            C563540Lwj.LIZ(remoteImageViewLIZJ, UExKt.dp(11), UExKt.dp(11), (int) UExKt.dp(6), (int) UExKt.dp(6));
            IconConfig iconConfig3 = this.LJ;
            if (iconConfig3 != null) {
                if (C1865790yXm.LJIILJJIL() && IMExtensionsKt.isNonNullOrEmpty(iconConfig3.LIZ())) {
                    FrescoLoadParams frescoLoadParams = new FrescoLoadParams(remoteImageViewLIZJ);
                    frescoLoadParams.LIZLLL = iconConfig3.LIZ();
                    frescoLoadParams.setCallerId("fast_reply_component");
                    frescoLoadParams.LJJIJIIJIL = ScalingUtils.ScaleType.CENTER_CROP;
                    remoteImageViewLIZJ.setVisibility(0);
                    ImFrescoHelper.loadFresco(frescoLoadParams);
                } else if (IMExtensionsKt.isNonNullOrEmpty(iconConfig3.LIZIZ())) {
                    FrescoLoadParams frescoLoadParams2 = new FrescoLoadParams(remoteImageViewLIZJ);
                    frescoLoadParams2.LIZLLL = iconConfig3.LIZIZ();
                    frescoLoadParams2.setCallerId("fast_reply_component");
                    remoteImageViewLIZJ.setVisibility(0);
                    frescoLoadParams2.LJJIJIIJIL = ScalingUtils.ScaleType.CENTER_CROP;
                    ImFrescoHelper.loadFresco(frescoLoadParams2);
                } else {
                    C1707880uR5.LIZLLL(remoteImageViewLIZJ);
                }
            } else {
                C1707880uR5.LIZLLL(remoteImageViewLIZJ);
            }
        }
        InterfaceC1849940y8D interfaceC1849940y8D3 = this.LIZLLL;
        if (!(interfaceC1849940y8D3 instanceof InterfaceC1849890y88) || (interfaceC1849890y88 = (InterfaceC1849890y88) interfaceC1849940y8D3) == null || this.LJ == null) {
            return;
        }
        this.LJII = new AnimatorHelper(interfaceC1849890y88, this.LJ);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1850100y8T(IconConfig iconConfig, RecommendFriendsInfo info, Integer num) {
        super(info, num);
        Intrinsics.checkNotNullParameter(info, "info");
        this.LJ = iconConfig;
        this.LJFF = new C1377460lq9();
        this.LJIIIIZZ = true;
    }
}
