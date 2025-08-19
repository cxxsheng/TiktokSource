package com.bytedance.android.live.browser.jsbridge.newmethods;

import X.AbstractC1410010mge;
import X.C1425250n5E;
import X.C1431860nFt;
import X.C1434660nKP;
import X.C1435400nLb;
import X.C944660aa5;
import com.bytedance.android.live.browser.jsbridge.newmethods.OpenLiveEffectPanelMethod;
import com.bytedance.android.live.core.monitor.NewBroadcastMonitor;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.livesdk.chatroom.event.OpenStickerEventKt;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.InsertEffectType;
import com.bytedance.android.livesdkapi.depend.model.InsertStickerInfo;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListByIdsListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.net.EffectListResponse;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes25.dex */
public final class OpenLiveEffectPanelMethod extends AbstractC1410010mge<C1425250n5E, Object> {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(259));

    /* JADX WARN: Code restructure failed: missing block: B:16:0x004b, code lost:
    
        if (r1 != com.bytedance.android.livesdkapi.depend.model.live.LiveMode.VIDEO) goto L6;
     */
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void invoke(java.lang.Object r14, com.bytedance.ies.web.jsbridge2.CallContext r15) throws org.json.JSONException {
        /*
            r13 = this;
            r5 = r14
            X.0n5E r5 = (X.C1425250n5E) r5
            java.lang.String r0 = "params"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "context"
            r1 = r15
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            X.04YG r7 = com.bytedance.android.livesdk.chatroom.RoomContext.R9
            r1 = 0
            r2 = 0
            r6 = 3
            com.bytedance.android.livesdk.chatroom.RoomContext r0 = X.C04YG.LIZLLL(r7, r1, r2, r6)
            r12 = 0
            if (r0 != 0) goto L33
            X.0WAJ r4 = X.C1566205xx.LIZ
            java.lang.Class<com.bytedance.android.live.broadcast.api.IBroadcastService> r0 = com.bytedance.android.live.broadcast.api.IBroadcastService.class
            java.lang.Object r0 = r4.LIZIZ(r0)
            com.bytedance.android.live.broadcast.api.IBroadcastService r0 = (com.bytedance.android.live.broadcast.api.IBroadcastService) r0
            com.bytedance.android.livesdkapi.depend.model.live.LiveMode r4 = r0.getPreviewLiveMode()
            com.bytedance.android.livesdkapi.depend.model.live.LiveMode r0 = com.bytedance.android.livesdkapi.depend.model.live.LiveMode.VIDEO
            if (r4 == r0) goto L33
        L2d:
            java.lang.String r0 = "请在视频开播时使用特效"
            com.bytedance.android.live.core.utils.ToastUtil.centerToast(r0)
            return
        L33:
            com.bytedance.android.livesdk.chatroom.RoomContext r0 = X.C04YG.LIZLLL(r7, r1, r2, r6)
            if (r0 == 0) goto L4e
            com.bytedance.android.livesdk.chatroom.RoomContext r0 = X.C04YG.LIZLLL(r7, r1, r2, r6)
            if (r0 == 0) goto L49
            X.06eo r0 = r0.Yl1()
            if (r0 == 0) goto L49
            java.lang.Object r1 = r0.getValue()
        L49:
            com.bytedance.android.livesdkapi.depend.model.live.LiveMode r0 = com.bytedance.android.livesdkapi.depend.model.live.LiveMode.VIDEO
            if (r1 == r0) goto L4e
            goto L2d
        L4e:
            java.lang.String r2 = r5.LIZ()
            java.lang.String r9 = ""
            if (r2 != 0) goto L57
            r2 = r9
        L57:
            java.lang.String r11 = r5.LJ()
            if (r11 != 0) goto L5e
            r11 = r9
        L5e:
            java.lang.String r0 = r5.LIZIZ()
            if (r0 == 0) goto L65
            r9 = r0
        L65:
            java.lang.Boolean r0 = r5.LIZJ()
            if (r0 == 0) goto L6e
            r0.booleanValue()
        L6e:
            java.lang.Boolean r0 = r5.LIZLLL()
            if (r0 == 0) goto L78
            boolean r12 = r0.booleanValue()
        L78:
            java.lang.String r0 = "campaign"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            r8 = r13
            if (r0 == 0) goto Lb2
            kotlin.Lazy r0 = r8.a
            java.lang.Object r0 = r0.getValue()
            X.0nGU r0 = (X.InterfaceC1432230nGU) r0
            java.lang.String r1 = X.C1431860nFt.LIZJ
            boolean r0 = r0.LIZJ(r1)
            if (r0 != 0) goto La8
            kotlin.Lazy r0 = r8.a
            java.lang.Object r0 = r0.getValue()
            X.0nGU r0 = (X.InterfaceC1432230nGU) r0
            X.0n5F r7 = new X.0n5F
            r10 = r2
            r7.<init>(r8)
            r3 = 0
            java.lang.String r5 = "0"
            r6 = 0
            r4 = r3
            r0.LJIILL(r1, r2, r3, r4, r5, r6, r7)
            return
        La8:
            r5 = 1
            r0 = r9
            r1 = r2
            r2 = r11
            r3 = r8
            r4 = r12
            LJIIIIZZ(r0, r1, r2, r3, r4, r5)
            return
        Lb2:
            r5 = 0
            r0 = r9
            r1 = r2
            r2 = r11
            r3 = r8
            r4 = r12
            LJIIIIZZ(r0, r1, r2, r3, r4, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.browser.jsbridge.newmethods.OpenLiveEffectPanelMethod.invoke(java.lang.Object, com.bytedance.ies.web.jsbridge2.CallContext):void");
    }

    public final void LJIIIZ(Effect effect, String effectID, boolean z, String tabKey, String subCategoryTabKey) throws JSONException {
        InsertStickerInfo insertStickerInfo;
        int i;
        String str;
        Intrinsics.checkNotNullParameter(effectID, "effectID");
        Intrinsics.checkNotNullParameter(tabKey, "tabKey");
        Intrinsics.checkNotNullParameter(subCategoryTabKey, "subCategoryTabKey");
        if (z && effect != null) {
            i = 0;
            insertStickerInfo = new InsertStickerInfo(InsertEffectType.Other, C1434660nKP.LIZIZ(effect), new Effect(effect), tabKey, false, true, true, subCategoryTabKey, 256);
        } else {
            i = 0;
            insertStickerInfo = new InsertStickerInfo(InsertEffectType.Other, (Sticker) null, (Effect) null, tabKey, false, true, false, subCategoryTabKey, 320);
        }
        C944660aa5 c944660aa5LIZJ = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.SERVICE_ANCHOR_OPEN_STICKER_DIALOG_JSB, null, null, null);
        c944660aa5LIZJ.LJIILIIL(i);
        c944660aa5LIZJ.LIZJ(tabKey);
        if (effect != null) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        c944660aa5LIZJ.LIZLLL(str);
        c944660aa5LIZJ.LJIIIIZZ(effectID, "effectID");
        c944660aa5LIZJ.LIZ().LIZ();
        RxBus.LIZJ().LIZ(new OpenStickerEventKt(insertStickerInfo));
        finishWithSuccess();
    }

    public static final void LJIIIIZZ(final String str, final String str2, final String str3, final OpenLiveEffectPanelMethod openLiveEffectPanelMethod, final boolean z, boolean z2) throws JSONException {
        InsertEffectType insertEffectType;
        Object next;
        if (z2) {
            insertEffectType = InsertEffectType.Campaign;
        } else {
            insertEffectType = InsertEffectType.Other;
        }
        if (str.length() == 0) {
            RxBus.LIZJ().LIZ(new OpenStickerEventKt(new InsertStickerInfo(insertEffectType, (Sticker) null, (Effect) null, str2, false, true, false, str3, 320)));
            openLiveEffectPanelMethod.finishWithFailure(new Throwable("effectID is Empty"));
            return;
        }
        Effect effect = null;
        if (z2) {
            List<String> list = LiveEffectContext.LJII;
            Iterator<T> it = C1435400nLb.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LIZIZ().LJIIJ().LIZLLL(C1431860nFt.LIZJ).iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((Effect) next).getEffect_id(), str)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            Effect effect2 = (Effect) next;
            if (effect2 != null) {
                effect = new Effect(effect2);
            }
            openLiveEffectPanelMethod.LJIIIZ(effect, str, z, str2, str3);
            return;
        }
        List<String> list2 = LiveEffectContext.LJII;
        C1435400nLb.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LIZLLL().fetchEffectList2(CollectionsKt__CollectionsKt.mutableListOf(str), null, new IFetchEffectListByIdsListener() { // from class: X.0n5D
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListByIdsListener
            public final void onFail(ExceptionResult exceptionResult) {
                String msg;
                OpenLiveEffectPanelMethod openLiveEffectPanelMethod2 = this.LIZ;
                if (exceptionResult != null) {
                    msg = exceptionResult.getMsg();
                } else {
                    msg = null;
                }
                openLiveEffectPanelMethod2.finishWithFailure(new Throwable(msg));
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(EffectListResponse effectListResponse) throws JSONException {
                Effect effect3;
                List<Effect> effect_list;
                Effect effect4;
                EffectListResponse effectListResponse2 = effectListResponse;
                OpenLiveEffectPanelMethod openLiveEffectPanelMethod2 = this.LIZ;
                if (effectListResponse2 != null && (effect_list = effectListResponse2.getEffect_list()) != null && (effect4 = (Effect) CollectionsKt___CollectionsKt.firstOrNull((List) effect_list)) != null) {
                    effect3 = new Effect(effect4);
                } else {
                    effect3 = null;
                }
                openLiveEffectPanelMethod2.LJIIIZ(effect3, str, z, str2, str3);
            }
        });
    }
}
