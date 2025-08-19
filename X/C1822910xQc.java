package X;

import android.os.Bundle;
import com.bytedance.android.xr.chatroom.data.server.ServerRoom;
import com.bytedance.android.xr.fusion.resource.XrEffectResourceManager;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import com.bytedance.android.xr.interaction.XRStickerOpServiceWrapper;
import com.bytedance.android.xr.interaction.model.Reply;
import com.bytedance.android.xr.interaction.model.XRStickerActionType;
import com.bytedance.android.xr.interaction.model.XRStickerBusinessMethod;
import com.bytedance.android.xr.interaction.model.XRStickerReplyReason;
import com.bytedance.android.xr.interaction.model.XRStickerReplyResult;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.android.xr.xrsdkapi.base.setting.XrSuccessSetting;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.sticker.dispatcher.request.RequestSource;
import com.ss.android.ugc.effectmanager.EffectManager;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListByIdsListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import com.ss.android.ugc.effectmanager.effect.model.net.EffectListResponse;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS155S0400000_36;
import kotlin.jvm.internal.ALambdaS310S0300000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0xQc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1822910xQc implements InterfaceC1823070xQs {
    public boolean LIZ;
    public C1823130xQy LIZIZ;

    @Override // X.InterfaceC1823070xQs
    public final void LJ() {
        this.LIZ = true;
    }

    @Override // X.InterfaceC1823070xQs
    public final boolean LIZ() {
        return this.LIZ;
    }

    @Override // X.InterfaceC1823070xQs
    public final void LIZIZ(InterfaceC1822790xQQ operator) {
        Intrinsics.checkNotNullParameter(operator, "operator");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("shutdown sticker: ");
        C1823170xR2 operation = operator.getOperation();
        Intrinsics.checkNotNull(operation, "null cannot be cast to non-null type com.bytedance.android.xr.interaction.model.XRStickerOperation");
        sb.append(((C1822970xQi) operation).LJIILL);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_sticker] StickerDownloadProcessor", StringBuilderCache.release(sb), 1);
        this.LIZIZ = null;
        LJI(operator, XRStickerReplyReason.FAIL);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v20, types: [X.0xNV] */
    /* JADX WARN: Type inference failed for: r5v0, types: [X.0xQy] */
    @Override // X.InterfaceC1823070xQs
    public final void LJFF(final InterfaceC1822790xQQ operator) {
        final boolean z;
        C1823080xQt c1823080xQt;
        String str;
        Effect effect;
        EffectManager effectManager;
        C0G77 configure;
        String str2;
        boolean zLIZIZ;
        C0RVK c0rvkLIZLLL;
        C0RVB c0rvbStickerChanges;
        int i;
        boolean z2;
        Map<String, InterfaceC1823150xR0> mapInvoke;
        String strInvoke;
        String strInvoke2;
        C0G77 configure2;
        T t2;
        EffectManager effectManager2;
        Map<String, C1823080xQt> map;
        InterfaceC700130RRo interfaceC700130RRo;
        Intrinsics.checkNotNullParameter(operator, "operator");
        final C1822350xPi c1822350xPiLJ = operator.LJ();
        final C1822990xQk c1822990xQkLIZLLL = operator.LIZLLL();
        C1823170xR2 operation = operator.getOperation();
        Intrinsics.checkNotNull(operation, "null cannot be cast to non-null type com.bytedance.android.xr.interaction.model.XRStickerOperation");
        final C1822970xQi c1822970xQi = (C1822970xQi) operation;
        if (c1822970xQi.LIZJ == XRStickerBusinessMethod.OTHER.getValue()) {
            z = true;
        } else {
            z = false;
        }
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("deal sticker: ");
        sb.append(c1822970xQi.LJIILL);
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_sticker] StickerDownloadProcessor", StringBuilderCache.release(sb), 1);
        if (c1822990xQkLIZLLL.LIZ != null && C1823090xQu.LIZ != null && (map = C1823090xQu.LIZJ) != null) {
            c1823080xQt = (C1823080xQt) ((LinkedHashMap) map).get(c1822970xQi.LJIILL);
            if (c1823080xQt != null && c1823080xQt.LIZJ != null && (interfaceC700130RRo = c1822990xQkLIZLLL.LIZLLL) != null && !C701110RVi.LJII(interfaceC700130RRo, c1823080xQt.LIZJ) && c1822970xQi.LJIIJJI == XRStickerActionType.CANCEL.getValue()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("receive effect: ");
                sb2.append(c1822970xQi.LJIILL);
                sb2.append(" wait cancel but current is not use so dispose this operation");
                C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_sticker] StickerDownloadProcessor", StringBuilderCache.release(sb2), 1);
                LJI(operator, XRStickerReplyReason.FAIL);
                return;
            }
        } else {
            c1823080xQt = null;
        }
        this.LIZIZ = new C0RVP() { // from class: X.0xQy
            @Override // X.C0RVP
            public final void onDownloading(Effect effect2, Bundle bundle) {
            }

            @Override // X.C0RVP
            public final void onProgress(Effect effect2, int i2, Bundle bundle) {
            }

            @Override // X.C0RVP
            public final void onSuccess(Effect effect2, Bundle bundle) {
            }

            @Override // X.C0RVP
            public final void onFailed(Effect effect2, ExceptionResult exceptionResult, Bundle bundle) {
                this.a.LJI(operator, XRStickerReplyReason.UNSUPPORTED);
            }
        };
        if (c1822990xQkLIZLLL.LIZIZ == null && XrSuccessSetting.LIZIZ()) {
            if (c1823080xQt != null) {
                t2 = c1823080xQt.LIZJ;
            } else {
                t2 = 0;
            }
            if (operator.LIZLLL().LIZLLL == null) {
                C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_sticker] StickerDownloadProcessor", "checkIsFloat receive effect", 1);
                operator.LIZLLL();
                C1823170xR2 operation2 = operator.getOperation();
                Intrinsics.checkNotNull(operation2, "null cannot be cast to non-null type com.bytedance.android.xr.interaction.model.XRStickerOperation");
                C1822970xQi c1822970xQi2 = (C1822970xQi) operation2;
                ArrayList arrayList = new ArrayList();
                String str3 = c1822970xQi2.LJIILJJIL;
                if (str3 != null) {
                    arrayList.add(str3);
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                linkedHashMap.put("panel", "default");
                final ALambdaS155S0400000_36 aLambdaS155S0400000_36 = new ALambdaS155S0400000_36(operator, (InterfaceC1822790xQQ) objectRef, (Ref.ObjectRef<Effect>) c1822970xQi2, (C1822970xQi) this, (C1822910xQc) 9);
                final ALambdaS310S0300000_36 aLambdaS310S0300000_36 = new ALambdaS310S0300000_36(objectRef, (Ref.ObjectRef<Effect>) aLambdaS155S0400000_36, (Function0<Unit>) new InterfaceC1823210xR6() { // from class: X.0xNV
                    @Override // X.InterfaceC1823210xR6
                    public final void LIZIZ(int i2) {
                    }

                    @Override // X.InterfaceC1823210xR6
                    public final void LIZJ(Effect effect2, String errorCode) {
                        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
                    }

                    @Override // X.InterfaceC1823210xR6
                    public final void onStart() {
                    }

                    @Override // X.InterfaceC1823210xR6
                    public final void LIZLLL(Effect effect2) {
                        aLambdaS155S0400000_36.invoke();
                    }
                }, (C1820980xNV) 18);
                if (t2 == 0) {
                    C0GDR c0gdrLIZLLL = XrEffectResourceManager.LJ.LIZ().LIZLLL();
                    if (c0gdrLIZLLL != null && (effectManager2 = c0gdrLIZLLL.getEffectManager()) != null) {
                        effectManager2.fetchEffectList(arrayList, linkedHashMap, new IFetchEffectListByIdsListener() { // from class: X.0G1d
                            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListByIdsListener
                            public final void onFail(ExceptionResult exceptionResult) {
                            }

                            /* JADX WARN: Type inference failed for: r0v1, types: [T, java.lang.Object] */
                            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                            public final void onSuccess(EffectListResponse effectListResponse) {
                                List<Effect> data;
                                EffectListResponse effectListResponse2 = effectListResponse;
                                if (effectListResponse2 != null && (data = effectListResponse2.getData()) != null) {
                                    Ref.ObjectRef<Effect> objectRef2 = objectRef;
                                    Function0<Unit> function0 = aLambdaS310S0300000_36;
                                    objectRef2.element = CollectionsKt___CollectionsKt.firstOrNull((List) data);
                                    function0.invoke();
                                }
                            }
                        });
                        return;
                    }
                    return;
                }
                objectRef.element = t2;
                aLambdaS310S0300000_36.invoke();
                return;
            }
            return;
        }
        InterfaceC700130RRo interfaceC700130RRo2 = c1822990xQkLIZLLL.LIZLLL;
        if (interfaceC700130RRo2 != null && (configure2 = interfaceC700130RRo2.getConfigure()) != null) {
            str = configure2.LIZ;
        } else {
            str = null;
        }
        if (c1823080xQt != null) {
            effect = c1823080xQt.LIZJ;
        } else {
            effect = null;
        }
        if (effect != null) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("effect: ");
            sb3.append(c1822970xQi.LJIILL);
            sb3.append(" is fetched and click it");
            C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_sticker] StickerDownloadProcessor", StringBuilderCache.release(sb3), 1);
            C1823010xQm c1823010xQm = c1822970xQi.LJIIZILJ;
            if (c1822990xQkLIZLLL.LIZ != null && C1823090xQu.LIZ != null) {
                zLIZIZ = C1823090xQu.LIZIZ(c1822990xQkLIZLLL.LIZLLL, c1823080xQt.LIZJ);
            } else {
                zLIZIZ = true;
            }
            c1823010xQm.LIZIZ = zLIZIZ;
            String str4 = c1823080xQt.LIZ;
            Intrinsics.checkNotNullParameter(str4, "<set-?>");
            c1822970xQi.LJIILL = str4;
            operator.proceed();
            C1822990xQk c1822990xQkLIZLLL2 = operator.LIZLLL();
            C1823170xR2 operation3 = operator.getOperation();
            Intrinsics.checkNotNull(operation3, "null cannot be cast to non-null type com.bytedance.android.xr.interaction.model.XRStickerOperation");
            C1822970xQi c1822970xQi3 = (C1822970xQi) operation3;
            Function0<? extends Map<String, InterfaceC1823150xR0>> function0 = c1822990xQkLIZLLL2.LJFF;
            if (function0 != null && (mapInvoke = function0.invoke()) != null) {
                Function0<String> function02 = c1822990xQkLIZLLL2.LJI;
                if (function02 != null) {
                    strInvoke = function02.invoke();
                } else {
                    strInvoke = null;
                }
                InterfaceC1823150xR0 interfaceC1823150xR0 = mapInvoke.get(strInvoke);
                if (interfaceC1823150xR0 != null) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("sticker ");
                    sb4.append(c1823080xQt.LIZ);
                    sb4.append(" is in currentTab ");
                    Function0<String> function03 = c1822990xQkLIZLLL2.LJI;
                    if (function03 != null) {
                        strInvoke2 = function03.invoke();
                    } else {
                        strInvoke2 = null;
                    }
                    sb4.append(strInvoke2);
                    sb4.append(" and listViewModel start download");
                    C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_sticker] StickerDownloadProcessor", StringBuilderCache.release(sb4), 1);
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("BUNDLE_FROM_OTHER", true);
                    interfaceC1823150xR0.requestSelectSticker(new C709000Rkl<>(c1823080xQt.LIZJ, c1823080xQt.LJ, -1, false, false, false, bundle, null, null, null, 952));
                    return;
                }
            }
            InterfaceC700130RRo interfaceC700130RRo3 = c1822990xQkLIZLLL2.LIZLLL;
            if (interfaceC700130RRo3 != null && (c0rvbStickerChanges = interfaceC700130RRo3.stickerChanges()) != null) {
                Effect effect2 = c1823080xQt.LIZJ;
                if (c1822990xQkLIZLLL2.LIZ != null && C1823090xQu.LIZ != null) {
                    InterfaceC700130RRo interfaceC700130RRo4 = c1822990xQkLIZLLL2.LIZLLL;
                    String categoryKey = c1823080xQt.LIZLLL;
                    Intrinsics.checkNotNullParameter(categoryKey, "categoryKey");
                    if (interfaceC700130RRo4 != null) {
                        Iterator<EffectCategoryModel> it = C414600G7j.LIZIZ(interfaceC700130RRo4.LJJIJIIJIL().LJIIIZ()).iterator();
                        i = 0;
                        while (it.hasNext()) {
                            if (Intrinsics.areEqual(it.next().getKey(), categoryKey)) {
                                break;
                            } else {
                                i++;
                            }
                        }
                        i = -1;
                    } else {
                        i = -1;
                    }
                } else {
                    i = 0;
                }
                int i2 = c1823080xQt.LJ;
                if (c1822970xQi3.LJIIJJI == XRStickerActionType.CANCEL.getValue()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                c0rvbStickerChanges.LJIIIIZZ(new C0RW2(effect2, i, i2, z2, false, 32));
            }
            InterfaceC691960QyN interfaceC691960QyN = c1822990xQkLIZLLL2.LJ;
            if (interfaceC691960QyN == null) {
                return;
            }
            if (c1822970xQi3.LJIIJJI == XRStickerActionType.USE.getValue()) {
                c0rvkLIZLLL = C708970Rki.LIZIZ(c1823080xQt.LIZJ, c1823080xQt.LJ, RequestSource.MANUAL_SET, null, null, this.LIZIZ, null, 0, null, false, false, false, null, 4076);
            } else {
                c0rvkLIZLLL = C708970Rki.LIZLLL(c1823080xQt.LIZJ, c1823080xQt.LJ, RequestSource.MANUAL_SET, null);
            }
            interfaceC691960QyN.LJFF(c0rvkLIZLLL);
            return;
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("effect: ");
        sb5.append(c1822970xQi.LJIILL);
        sb5.append(" is not fetched so need to fetchEffectList and then use it");
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_sticker] StickerDownloadProcessor", StringBuilderCache.release(sb5), 1);
        final C1823080xQt c1823080xQt2 = c1823080xQt;
        IFetchEffectListByIdsListener iFetchEffectListByIdsListener = new IFetchEffectListByIdsListener(c1822970xQi, operator, this, c1822350xPiLJ, c1823080xQt2, z) { // from class: X.0xQd
            public final /* synthetic */ C1822970xQi LIZIZ;
            public final /* synthetic */ InterfaceC1822790xQQ LIZJ;
            public final /* synthetic */ C1822910xQc LIZLLL;
            public final /* synthetic */ C1822350xPi LJ;
            public final /* synthetic */ boolean LJFF;

            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListByIdsListener
            public final void onFail(ExceptionResult exceptionResult) {
                String msg;
                XrRtcLogger xrRtcLogger2 = XrRtcLogger.LIZ;
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("fetchEffectList onFail effect: ");
                sb6.append(this.LIZIZ.LJIILL);
                sb6.append(" reason: ");
                if (exceptionResult != null) {
                    msg = exceptionResult.getMsg();
                } else {
                    msg = null;
                }
                sb6.append(msg);
                C1822560xQ3.LIZLLL(xrRtcLogger2, null, "[xr_sticker] StickerDownloadProcessor", StringBuilderCache.release(sb6), 1);
                this.LIZLLL.LJI(this.LIZJ, XRStickerReplyReason.UNSUPPORTED);
            }

            /* JADX WARN: Removed duplicated region for block: B:35:0x0114  */
            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onSuccess(com.ss.android.ugc.effectmanager.effect.model.net.EffectListResponse r27) throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 333
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1822920xQd.onSuccess(java.lang.Object):void");
            }

            {
                this.LJFF = z;
            }
        };
        if (Intrinsics.areEqual(c1822970xQi.LJIILLIIL, str)) {
            InterfaceC700130RRo interfaceC700130RRo5 = c1822990xQkLIZLLL.LIZLLL;
            if (interfaceC700130RRo5 == null) {
                return;
            }
            interfaceC700130RRo5.LIZ(CollectionsKt__CollectionsKt.mutableListOf(c1822970xQi.LJIILL), null, iFetchEffectListByIdsListener);
            return;
        }
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("because currentPanel is ");
        sb6.append(str);
        sb6.append(" and effectPanel is ");
        sb6.append(c1822970xQi.LJIILLIIL);
        sb6.append(" so need use panel and resourceId to fetch");
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_sticker] StickerDownloadProcessor", StringBuilderCache.release(sb6), 1);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        InterfaceC700130RRo interfaceC700130RRo6 = c1822990xQkLIZLLL.LIZLLL;
        if (interfaceC700130RRo6 != null && (configure = interfaceC700130RRo6.getConfigure()) != null && (str2 = configure.LIZ) != null) {
            linkedHashMap2.put("panel", str2);
        }
        String str5 = c1822970xQi.LJIILJJIL;
        if (str5 == null || (effectManager = c1822990xQkLIZLLL.LIZJ) == null) {
            return;
        }
        effectManager.fetchEffectList(CollectionsKt__CollectionsKt.mutableListOf(str5), linkedHashMap2, iFetchEffectListByIdsListener);
    }

    @Override // X.InterfaceC1823070xQs
    public final void LIZJ(InterfaceC1822790xQQ interfaceC1822790xQQ, Reply reply) {
        C1823160xR1.LIZ(interfaceC1822790xQQ, reply);
    }

    @Override // X.InterfaceC1823070xQs
    public final void LIZLLL(InterfaceC1822790xQQ operator, C1823060xQr c1823060xQr) {
        Intrinsics.checkNotNullParameter(operator, "operator");
    }

    public final void LJI(InterfaceC1822790xQQ interfaceC1822790xQQ, XRStickerReplyReason xRStickerReplyReason) {
        ServerRoom serverRoom;
        String roomId;
        String str;
        String str2;
        C0G77 configure;
        String str3;
        C1823080xQt c1823080xQtLIZJ;
        XRStickerOpServiceWrapper xRStickerOpServiceWrapper;
        C1822990xQk c1822990xQkLIZLLL = interfaceC1822790xQQ.LIZLLL();
        C1822350xPi c1822350xPiLJ = interfaceC1822790xQQ.LJ();
        C1823170xR2 operation = interfaceC1822790xQQ.getOperation();
        Intrinsics.checkNotNull(operation, "null cannot be cast to non-null type com.bytedance.android.xr.interaction.model.XRStickerOperation");
        C1822970xQi c1822970xQi = (C1822970xQi) operation;
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("failToUseSticker sticker: ");
        sb.append(c1822970xQi.LJIILL);
        sb.append(", replyReason: ");
        sb.append(xRStickerReplyReason);
        ServerRoom serverRoom2 = null;
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "[xr_sticker] StickerDownloadProcessor", StringBuilderCache.release(sb), 1);
        XrRoomInfo xrRoomInfo = c1822350xPiLJ.LIZ;
        if (xrRoomInfo != null && (serverRoom = xrRoomInfo.LIZJ) != null && (roomId = serverRoom.getRoomId()) != null) {
            long j = Long.parseLong(roomId);
            String str4 = "";
            if (c1822990xQkLIZLLL.LIZ == null || C1823090xQu.LIZ == null || (str = C1823090xQu.LJI) == null) {
                str = "";
            }
            Long l = c1822970xQi.LJIIL;
            if (l != null) {
                long jLongValue = l.longValue();
                if (c1822990xQkLIZLLL.LIZ != null && (xRStickerOpServiceWrapper = XRStickerOpServiceWrapper.LIZ) != null) {
                    XRStickerOpServiceWrapper.LIZ(xRStickerOpServiceWrapper, c1822970xQi.LIZIZ, j, c1822970xQi.LJIIJ, jLongValue, XRStickerReplyResult.REFUSE.getValue(), Integer.valueOf(xRStickerReplyReason.getValue()), c1822970xQi.LJIILLIIL, 64);
                }
                if (c1822990xQkLIZLLL.LIZ != null && XRStickerOpServiceWrapper.LIZ != null) {
                    long j2 = c1822970xQi.LIZIZ;
                    if (C1823090xQu.LIZ == null || (c1823080xQtLIZJ = C1823090xQu.LIZJ(str)) == null || (str2 = c1823080xQtLIZJ.LIZIZ) == null) {
                        str2 = "";
                    }
                    InterfaceC700130RRo interfaceC700130RRo = c1822990xQkLIZLLL.LIZLLL;
                    if (interfaceC700130RRo != null && (configure = interfaceC700130RRo.getConfigure()) != null && (str3 = configure.LIZ) != null) {
                        str4 = str3;
                    }
                    XRStickerOpServiceWrapper.LIZIZ(j2, j, str, str2, str4, CollectionsKt__CollectionsKt.emptyList(), XRStickerActionType.REPORT.getValue(), c1822970xQi.LJIIL);
                }
                XrRoomInfo xrRoomInfo2 = c1822350xPiLJ.LIZ;
                if (xrRoomInfo2 != null) {
                    serverRoom2 = xrRoomInfo2.LIZJ;
                }
                C1822630xQA.LIZIZ(c1822970xQi, serverRoom2, Boolean.valueOf(c1822970xQi.LJIIZILJ.LIZIZ), false, Integer.valueOf(xRStickerReplyReason.getValue()));
            }
            this.LIZ = true;
            interfaceC1822790xQQ.release();
        }
    }
}
