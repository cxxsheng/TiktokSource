package X;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.luckycat.impl.utils.LuckyCatALogHelper;
import com.ss.android.excitingvideo.ExcitingVideoAd;
import com.ss.android.excitingvideo.IRewardCompleteListener;
import com.ss.android.excitingvideo.model.ExcitingAdParamsModel;
import com.ss.android.excitingvideo.model.reward.StandardNextRewardPanelInfo;
import com.ss.android.excitingvideo.model.reward.StandardRewardInfo;
import com.ss.android.excitingvideo.sdk.ExcitingVideoConfig;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* renamed from: X.18PV, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18PV implements InterfaceC21320818Pb {
    public final /* synthetic */ InterfaceC1161770gEG LIZ;
    public final /* synthetic */ ExcitingAdParamsModel LIZIZ;
    public final /* synthetic */ Context LIZJ;
    public final /* synthetic */ String LIZLLL;
    public final /* synthetic */ String LJ;
    public final /* synthetic */ String LJFF;
    public final /* synthetic */ String LJI;
    public final /* synthetic */ String LJII;
    public final /* synthetic */ Ref.ObjectRef LJIIIIZZ;
    public final /* synthetic */ Ref.ObjectRef LJIIIZ;
    public final /* synthetic */ CopyOnWriteArrayList LJIIJ;

    @Override // com.ss.android.excitingvideo.ExcitingVideoListener
    public final void onComplete(int i, int i2, int i3) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.excitingvideo.ExcitingVideoListener
    public final void onSuccess() {
        ExcitingAdParamsModel adParams = this.LIZIZ;
        Intrinsics.checkExpressionValueIsNotNull(adParams, "adParams");
        ExcitingVideoAd.startExcitingVideo(new ExcitingVideoConfig(adParams, this.LIZJ, new C18PS(this.LIZLLL, this.LJ, this.LJFF, this.LJI, this.LJII, (StandardRewardInfo) this.LJIIIIZZ.element, (StandardNextRewardPanelInfo) this.LJIIIZ.element, this.LJIIJ), 8), new IRewardCompleteListener() { // from class: X.0gEF
            @Override // com.ss.android.excitingvideo.IRewardCompleteListener
            public final void onDestroy() {
                C1160390gC2.LIZ.set(true);
                if (C1160390gC2.LIZIZ.get()) {
                    if (C1160390gC2.LIZJ == C1160390gC2.LIZLLL) {
                        C1160390gC2.LIZ();
                    }
                } else {
                    if (C1160390gC2.LIZLLL < 1) {
                        return;
                    }
                    C1160390gC2.LIZ();
                }
            }

            @Override // com.ss.android.excitingvideo.IRewardCompleteListener
            public final void onRewardComplete(int i, IRewardCompleteListener.RewardCompleteParams rewardCompleteParams) {
                C1160390gC2.LIZJ = rewardCompleteParams.LJFF;
                if (i != 2) {
                    if (i != 4) {
                        C1160390gC2.LIZIZ.set(false);
                        InterfaceC1161770gEG interfaceC1161770gEG = this.LIZ.LIZ;
                        if (interfaceC1161770gEG != null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("打开励广告失败,但是用户没看完,跳过或者手动关闭了，rewardType：");
                            sb.append(i);
                            interfaceC1161770gEG.LIZ(5, rewardCompleteParams.LJFF, StringBuilderCache.release(sb));
                            return;
                        }
                        return;
                    }
                    C1160390gC2.LIZIZ.set(true);
                    if (!this.LIZ.LJIIJ.isEmpty()) {
                        int size = this.LIZ.LJIIJ.size();
                        int i2 = rewardCompleteParams.LJFF;
                        if (size > i2 - 1 && i2 >= 1) {
                            C18PV c18pv = this.LIZ;
                            InterfaceC1161770gEG interfaceC1161770gEG2 = c18pv.LIZ;
                            if (interfaceC1161770gEG2 == null) {
                                return;
                            }
                            interfaceC1161770gEG2.LIZIZ(rewardCompleteParams.LJFF, (String) c18pv.LJIIJ.get(i2 - 1), null);
                            return;
                        }
                    }
                    InterfaceC1161770gEG interfaceC1161770gEG3 = this.LIZ.LIZ;
                    if (interfaceC1161770gEG3 == null) {
                        return;
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("token异常，rewardType：");
                    sb2.append(i);
                    interfaceC1161770gEG3.LIZ(6, rewardCompleteParams.LJFF, StringBuilderCache.release(sb2));
                    return;
                }
                C1160390gC2.LIZIZ.set(true);
                if (!this.LIZ.LJIIJ.isEmpty()) {
                    int size2 = this.LIZ.LJIIJ.size();
                    int i3 = rewardCompleteParams.LJFF;
                    if (size2 > i3 - 1 && i3 >= 1) {
                        C18PV c18pv2 = this.LIZ;
                        InterfaceC1161770gEG interfaceC1161770gEG4 = c18pv2.LIZ;
                        if (interfaceC1161770gEG4 == null) {
                            return;
                        }
                        interfaceC1161770gEG4.LIZIZ(rewardCompleteParams.LJFF, (String) c18pv2.LJIIJ.get(i3 - 1), null);
                        return;
                    }
                }
                InterfaceC1161770gEG interfaceC1161770gEG5 = this.LIZ.LIZ;
                if (interfaceC1161770gEG5 == null) {
                    return;
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("token异常，rewardType：");
                sb3.append(i);
                interfaceC1161770gEG5.LIZ(6, rewardCompleteParams.LJFF, StringBuilderCache.release(sb3));
            }
        });
    }

    @Override // com.ss.android.excitingvideo.ExcitingVideoListener
    public final void onError(int i, String str) {
        onError(i, str, null);
    }

    @Override // X.InterfaceC21320818Pb
    public final void onError(int i, String str, JSONObject jSONObject) {
        LuckyCatALogHelper luckyCatALogHelper = LuckyCatALogHelper.LJI;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("errorCode: ");
        sb.append(i);
        sb.append(", errorMsg: ");
        sb.append(str);
        sb.append(", extra: ");
        sb.append(jSONObject);
        String strRelease = StringBuilderCache.release(sb);
        luckyCatALogHelper.getClass();
        LuckyCatALogHelper.LIZ(4, "LuckydogShowAdManager", strRelease);
        InterfaceC1161770gEG interfaceC1161770gEG = this.LIZ;
        if (interfaceC1161770gEG != null) {
            interfaceC1161770gEG.LIZ(4, 0, "打开激励广告失败,激励广告界面异常");
        }
    }

    public C18PV(InterfaceC1161770gEG interfaceC1161770gEG, ExcitingAdParamsModel excitingAdParamsModel, Context context, String str, String str2, String str3, String str4, String str5, Ref.ObjectRef objectRef, Ref.ObjectRef objectRef2, CopyOnWriteArrayList copyOnWriteArrayList) {
        this.LIZ = interfaceC1161770gEG;
        this.LIZIZ = excitingAdParamsModel;
        this.LIZJ = context;
        this.LIZLLL = str;
        this.LJ = str2;
        this.LJFF = str3;
        this.LJI = str4;
        this.LJII = str5;
        this.LJIIIIZZ = objectRef;
        this.LJIIIZ = objectRef2;
        this.LJIIJ = copyOnWriteArrayList;
    }
}
