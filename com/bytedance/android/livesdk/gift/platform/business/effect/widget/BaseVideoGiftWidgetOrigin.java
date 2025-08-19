package com.bytedance.android.livesdk.gift.platform.business.effect.widget;

import X.C1580330r7M;
import X.C1634230sWI;
import X.C1638910sdq;
import X.C1638920sdr;
import X.C1639630sf0;
import X.C1639810sfI;
import X.C1639850sfM;
import X.C1639860sfN;
import X.C1640010sfc;
import X.C1640050sfg;
import X.C1641370sho;
import X.C1643510slG;
import X.C1644670sn8;
import X.C1645650soi;
import X.InterfaceC1616790s4A;
import X.InterfaceC1639800sfH;
import X.InterfaceC1639980sfZ;
import X.InterfaceC918970Zue;
import Y.AConsumerS119S0100000_32;
import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.resources.IAssetsModel;
import com.bytedance.android.live.gift.IGiftService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.gift.effect.model.EffectMessage;
import com.bytedance.android.livesdk.gift.platform.business.config.GiftConfigKey;
import com.bytedance.android.livesdk.gift.platform.business.effect.giftview.VideoGiftView;
import com.bytedance.android.livesdk.gift.platform.business.effect.utils.VideoGiftLinkMonitor;
import com.bytedance.android.livesdk.gift.platform.core.GiftContext;
import com.bytedance.android.livesdk.gift.platform.core.utils.GiftUtilsKt;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public abstract class BaseVideoGiftWidgetOrigin extends BaseVideoGiftWidget {

    /* renamed from: J, reason: collision with root package name */
    public static final int f6513J = ((Number) C1643510slG.LJIILIIL.getValue(null, C1643510slG.LIZ[12])).intValue();
    public final List<EffectMessage> I = new ArrayList();
    public final C1639630sf0<EffectMessage> H = new C1639630sf0<>(f6513J + 1, new InterfaceC1639800sfH() { // from class: X.0sf6
        @Override // X.InterfaceC1639800sfH
        public final boolean compare(Object obj, Object obj2) {
            EffectMessage effectMessage = (EffectMessage) obj;
            EffectMessage effectMessage2 = (EffectMessage) obj2;
            int i = effectMessage.c;
            int i2 = effectMessage2.c;
            if (i == i2) {
                List<EffectMessage> list = this.LIZ.I;
                Intrinsics.checkNotNull(list);
                if (((ArrayList) list).indexOf(effectMessage) > ((ArrayList) this.LIZ.I).indexOf(effectMessage2)) {
                    return true;
                }
                return false;
            }
            if (i < i2) {
                return true;
            }
            return false;
        }
    });

    @Override // com.bytedance.android.livesdk.gift.platform.business.effect.widget.BaseVideoGiftWidget, X.AbstractC1639740sfB, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.effect.widget.BaseVideoGiftWidget
    public final InterfaceC1639980sfZ th() {
        return new InterfaceC1639980sfZ() { // from class: X.0sfK
            @Override // X.InterfaceC1639980sfZ
            public final boolean LIZ() {
                List<EffectMessage> list = this.LIZ.I;
                if (list != null && !((ArrayList) list).isEmpty()) {
                    return true;
                }
                return false;
            }
        };
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.0sf6] */
    public BaseVideoGiftWidgetOrigin() {
        InterfaceC1616790s4A interfaceC1616790s4A;
        PublishSubject publishSubjectOnEvent;
        InterfaceC918970Zue interfaceC918970Zue;
        GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
        if (giftContextLIZIZ != null && (interfaceC1616790s4A = (InterfaceC1616790s4A) giftContextLIZIZ.j.LIZ(giftContextLIZIZ, GiftContext.p2[8])) != null && (publishSubjectOnEvent = interfaceC1616790s4A.onEvent()) != null && (interfaceC918970Zue = (InterfaceC918970Zue) publishSubjectOnEvent.as(C1634230sWI.LJFF(this))) != null) {
            interfaceC918970Zue.LIZ(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 381), 206));
        }
    }

    public final boolean Wh(final EffectMessage effectMessage) {
        Object objValueOf;
        if (effectMessage == null) {
            C1638910sdq.LIZJ(this.b, "loadEffectResource: effectMessage is null");
            return false;
        }
        IAssetsModel iAssetsModelWa = this.c.Wa(effectMessage.b);
        if (!this.c.kG0(iAssetsModelWa)) {
            String str = this.b;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("loadEffectResource: assets is not valid ; assets = ");
            if (iAssetsModelWa != null) {
                objValueOf = Long.valueOf(iAssetsModelWa.getId());
            } else {
                objValueOf = "null";
            }
            sb.append(objValueOf);
            C1638910sdq.LIZJ(str, StringBuilderCache.release(sb));
            return false;
        }
        if (iAssetsModelWa != null && iAssetsModelWa.getResourceType() == 9) {
            return false;
        }
        this.c.Kg0(effectMessage.b, new C1580330r7M() { // from class: X.0seq
            @Override // X.C1580330r7M
            public final String LIZIZ() {
                return "BaseVideoGiftWidgetOrigin.downloadAssets";
            }

            @Override // X.C1580330r7M, X.InterfaceC21212917t6
            public final void LIZ(long j) {
                C1645650soi.LJIJJLI("特效资源下载任务被取消", String.valueOf(effectMessage.l), String.valueOf(effectMessage.a), String.valueOf(effectMessage.b), effectMessage.n);
                this.Dh();
                String str2 = this.b;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("loadResource cancel, try consume next resourceId ");
                sb2.append(j);
                C1638910sdq.LIZJ(str2, StringBuilderCache.release(sb2));
            }

            @Override // X.C1580330r7M, X.InterfaceC21212917t6
            public final void onFailed(Throwable t2) {
                Intrinsics.checkNotNullParameter(t2, "t");
                this.Eh(t2);
                C1645650soi.LJIJJLI("获取特效资源本地路径失败", String.valueOf(effectMessage.l), String.valueOf(effectMessage.a), String.valueOf(effectMessage.b), effectMessage.n);
                EffectMessage effectMessage2 = effectMessage;
                effectMessage2.d = "";
                this.Vh(effectMessage2);
                String str2 = this.b;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("loadResource failed ");
                sb2.append(t2.getMessage());
                sb2.append(" add to specialmsg list again");
                C1638910sdq.LIZJ(str2, StringBuilderCache.release(sb2));
            }

            @Override // X.C1580330r7M, X.InterfaceC21212917t6
            public final void LIZLLL(long j, String path) {
                Intrinsics.checkNotNullParameter(path, "path");
                super.LIZLLL(j, path);
                EffectMessage effectMessage2 = effectMessage;
                effectMessage2.d = path;
                VideoGiftLinkMonitor.LIZ(VideoGiftLinkMonitor.Event.load_resource_success, effectMessage2.a, effectMessage2.l, effectMessage2.b);
                this.Vh(effectMessage);
            }
        }, 4);
        return true;
    }

    public final void Vh(EffectMessage effectMessage) {
        boolean z;
        String str;
        if (isViewValid() && effectMessage != null) {
            boolean z2 = true;
            if (effectMessage.g) {
                List<EffectMessage> list = this.I;
                Intrinsics.checkNotNull(list);
                ((ArrayList) list).add(0, effectMessage);
            } else {
                List<EffectMessage> list2 = this.I;
                Intrinsics.checkNotNull(list2);
                ((ArrayList) list2).add(effectMessage);
                C1639630sf0<EffectMessage> c1639630sf0 = this.H;
                int i = c1639630sf0.LIZJ;
                if (i == c1639630sf0.LIZIZ) {
                    if (!c1639630sf0.LIZLLL.compare(effectMessage, c1639630sf0.LIZ[1])) {
                        c1639630sf0.LIZ[1] = effectMessage;
                        c1639630sf0.LIZ();
                    }
                } else {
                    int i2 = i + 1;
                    c1639630sf0.LIZJ = i2;
                    c1639630sf0.LIZ[i2] = effectMessage;
                    while (true) {
                        int i3 = i2;
                        i2 /= 2;
                        if (i2 <= 0) {
                            break;
                        }
                        InterfaceC1639800sfH interfaceC1639800sfH = c1639630sf0.LIZLLL;
                        Object[] objArr = c1639630sf0.LIZ;
                        if (!interfaceC1639800sfH.compare(objArr[i3], objArr[i2])) {
                            break;
                        }
                        Object[] objArr2 = c1639630sf0.LIZ;
                        Object obj = objArr2[i2];
                        objArr2[i2] = objArr2[i3];
                        objArr2[i3] = obj;
                    }
                }
            }
            List<EffectMessage> list3 = this.I;
            Intrinsics.checkNotNull(list3);
            if (!((ArrayList) list3).isEmpty() && !this.l && this.e != null && this.d != null) {
                EffectMessage effectMessage2 = (EffectMessage) ((ArrayList) this.I).remove(0);
                if (effectMessage2 == null) {
                    C1638910sdq.LIZIZ(this.b, "msg from EffectMessageList is null");
                    C1639850sfM.LIZ(-1);
                    return;
                }
                VideoGiftLinkMonitor.LIZ(VideoGiftLinkMonitor.Event.consume_effect_message, effectMessage2.a, effectMessage2.l, effectMessage2.b);
                this.o = effectMessage2;
                C1639630sf0<EffectMessage> c1639630sf02 = this.H;
                int i4 = 0;
                while (true) {
                    if (i4 >= c1639630sf02.LIZJ) {
                        break;
                    }
                    i4++;
                    if (c1639630sf02.LIZ[i4].equals(effectMessage2)) {
                        Object[] objArr3 = c1639630sf02.LIZ;
                        int i5 = c1639630sf02.LIZJ;
                        c1639630sf02.LIZJ = i5 - 1;
                        objArr3[i4] = objArr3[i5];
                        c1639630sf02.LIZ();
                        break;
                    }
                }
                IAssetsModel iAssetsModelWa = this.c.Wa(effectMessage2.b);
                if (iAssetsModelWa == null) {
                    String strValueOf = String.valueOf(effectMessage2.l);
                    String strValueOf2 = String.valueOf(effectMessage2.a);
                    EffectMessage effectMessage3 = this.o;
                    if (effectMessage3 == null) {
                        str = "";
                    } else {
                        Intrinsics.checkNotNull(effectMessage3);
                        str = effectMessage3.n;
                    }
                    C1645650soi.LJIJJLI("特效列表找不到该Id", strValueOf, strValueOf2, "", str);
                    Lg();
                    String str2 = this.b;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("assets not found consume next one, effectId:");
                    sb.append(effectMessage2.b);
                    C1638910sdq.LIZIZ(str2, StringBuilderCache.release(sb));
                    C1639850sfM.LIZ(-1);
                    return;
                }
                int iLIZ = C1641370sho.LIZ(effectMessage2);
                if (iLIZ != 0) {
                    if (iLIZ != 1) {
                        if (iLIZ == 2 && C1638920sdr.LJII(effectMessage2)) {
                            String str3 = this.b;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("recycle resource");
                            sb2.append(effectMessage2.b);
                            C1638910sdq.LIZIZ(str3, StringBuilderCache.release(sb2));
                            Wh(effectMessage2);
                        }
                    } else if (C1638920sdr.LJI(effectMessage2)) {
                        String str4 = this.b;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("recycle resource");
                        sb3.append(effectMessage2.b);
                        C1638910sdq.LIZIZ(str4, StringBuilderCache.release(sb3));
                        Wh(effectMessage2);
                    }
                    String str5 = this.b;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("resource type not match");
                    sb4.append(effectMessage2.b);
                    C1638910sdq.LIZIZ(str5, StringBuilderCache.release(sb4));
                    Lg();
                    C1639850sfM.LIZ(-1);
                    return;
                }
                if (iAssetsModelWa.getResourceType() != 4 && iAssetsModelWa.getResourceType() != 15) {
                    BaseVideoGiftWidget.Qh(effectMessage2, iAssetsModelWa);
                    Lg();
                    return;
                }
                if (TextUtils.isEmpty(effectMessage2.d)) {
                    Th(effectMessage2);
                    Lg();
                    C1639850sfM.LIZ(-1);
                    return;
                }
                this.l = true;
                String str6 = this.b;
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("ConsumeEffectMessage(), giftId = ");
                sb5.append(effectMessage2.l);
                C1638910sdq.LIZ(str6, StringBuilderCache.release(sb5));
                C1639860sfN c1639860sfN = this.f6511m;
                long j = effectMessage2.b;
                c1639860sfN.getClass();
                c1639860sfN.LIZ = ((IGiftService) ServiceManager.LJIIJ(IGiftService.class)).getAssets("effects", j);
                boolean zLJIL = GiftUtilsKt.LJIL();
                if (!GiftUtilsKt.LJIIZILJ() && ((this.q || ((Boolean) C1644670sn8.LIZ().LIZJ(GiftConfigKey.KEY_VIDEO_GIFT_ENABLE_LANDSCAPE_EFFECT, Boolean.FALSE)).booleanValue()) && !effectMessage2.o && !zLJIL)) {
                    VideoGiftView videoGiftView = this.e;
                    Intrinsics.checkNotNull(videoGiftView);
                    videoGiftView.LIZJ(this.j);
                    int iLIZ2 = C1640050sfg.LIZ(Long.valueOf(effectMessage2.b), effectMessage2.d);
                    C1639810sfI c1639810sfI = new C1639810sfI(C1640050sfg.LIZLLL(effectMessage2.d), C1640050sfg.LIZJ(effectMessage2.d), iLIZ2, effectMessage2.b, wh(iLIZ2));
                    VideoGiftView videoGiftView2 = this.e;
                    Intrinsics.checkNotNull(videoGiftView2);
                    IRoom iRoom = this.d;
                    Intrinsics.checkNotNull(iRoom);
                    iRoom.getOwner();
                    videoGiftView2.LJFF(effectMessage2, c1639810sfI);
                    C1640010sfc c1640010sfc = this.i;
                    if (c1640010sfc != null) {
                        Intrinsics.checkNotNull(c1640010sfc);
                        C1640010sfc.LIZ(effectMessage2);
                    }
                    Jg(effectMessage2, iLIZ2);
                } else {
                    uh(effectMessage2);
                }
                C1645650soi.LJIJJLI("播放视频礼物", String.valueOf(effectMessage2.l), String.valueOf(effectMessage2.a), "", effectMessage2.n);
                return;
            }
            String str7 = this.b;
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("[tryConsumeEffectMessage] not consume, mEffectMessageList:");
            sb6.append(((ArrayList) this.I).size());
            sb6.append(" mIsPlayingSpecialGift:");
            sb6.append(this.l);
            sb6.append(" mVideoGiftView(null?):");
            if (this.e == null) {
                z = true;
            } else {
                z = false;
            }
            sb6.append(z);
            sb6.append(" mRoom(null?):");
            if (this.d != null) {
                z2 = false;
            }
            sb6.append(z2);
            C1638910sdq.LIZIZ(str7, StringBuilderCache.release(sb6));
            C1639850sfM.LIZ(-1);
            return;
        }
        String str8 = this.b;
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append("addSpecialMessage failed: message");
        sb7.append(effectMessage);
        C1638910sdq.LIZJ(str8, StringBuilderCache.release(sb7));
    }
}
