package X;

import X.C923890a2a;
import Y.AConsumerS109S0100000_22;
import android.content.Context;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.core.service.IGameCPService;
import com.bytedance.android.gamecp.base.core.service.depend.PlatformSupportPkg;
import com.bytedance.android.gamecp_business_api.GameCPManager;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.livesdkapi.depend.model.live.ILabelInfo;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.LabelInfo;
import com.bytedance.android.livesdkapi.depend.model.live.PreviewExposeData;
import com.bytedance.android.livesdkapi.depend.model.live.PreviewExtendArea;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.widget.extendarea.utils.ExtendAreaConfig;
import com.ss.android.ugc.aweme.feed.widget.extendarea.utils.ExtendViewFlipper;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0a2a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C923890a2a implements InterfaceC923930a2e {
    public final ExtendViewFlipper LIZ;
    public final VHPreviewContext LIZIZ;
    public final Context LIZJ;
    public Aweme LIZLLL;
    public Room LJ;
    public boolean LJFF;
    public boolean LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;
    public Disposable LJIIIZ;
    public C922050Zzc LJIIJ;

    @Override // X.InterfaceC923930a2e
    public final void LIZLLL() {
    }

    @Override // X.InterfaceC923930a2e
    public final void onResume() {
    }

    @Override // X.InterfaceC923930a2e
    public final void LIZJ() {
        AbstractC923030a1C curExtendView;
        ExtendViewFlipper extendViewFlipper = this.LIZ;
        if (extendViewFlipper != null && (curExtendView = extendViewFlipper.getCurExtendView()) != null) {
            curExtendView.LJFF();
        }
    }

    @Override // X.InterfaceC923930a2e
    public final void LIZIZ() {
        AbstractC923030a1C curExtendView;
        ExtendViewFlipper extendViewFlipper = this.LIZ;
        if (extendViewFlipper != null && (curExtendView = extendViewFlipper.getCurExtendView()) != null) {
            curExtendView.LJ();
        }
        if (this.LJIIIIZZ || this.LJII) {
            LJII();
            this.LJIIIIZZ = false;
            this.LJII = false;
        }
    }

    @Override // X.InterfaceC923930a2e
    public final void LJFF() {
        AbstractC923030a1C curExtendView;
        ExtendViewFlipper extendViewFlipper = this.LIZ;
        if (extendViewFlipper != null && (curExtendView = extendViewFlipper.getCurExtendView()) != null) {
            curExtendView.LJ();
        }
        this.LJIIIIZZ = false;
        this.LJII = false;
    }

    @Override // X.InterfaceC923930a2e
    public final void onPause() {
        AbstractC923030a1C curExtendView;
        ExtendViewFlipper extendViewFlipper = this.LIZ;
        if (extendViewFlipper != null && (curExtendView = extendViewFlipper.getCurExtendView()) != null) {
            curExtendView.LJ();
        }
        this.LJIIIIZZ = true;
    }

    @Override // X.InterfaceC923930a2e
    public final void unBind() {
        Disposable disposable;
        ExtendViewFlipper extendViewFlipper = this.LIZ;
        if (extendViewFlipper != null) {
            extendViewFlipper.LIZJ();
        }
        this.LJIIIIZZ = false;
        this.LJII = false;
        Disposable disposable2 = this.LJIIIZ;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.LJIIIZ) != null) {
            disposable.dispose();
        }
    }

    @Override // X.InterfaceC923930a2e
    public final void LIZ() {
        Fragment fragment;
        AbstractC923030a1C curExtendView;
        ExtendViewFlipper extendViewFlipper = this.LIZ;
        if (extendViewFlipper != null && (curExtendView = extendViewFlipper.getCurExtendView()) != null) {
            curExtendView.LJFF();
        }
        this.LJIIIIZZ = false;
        VHPreviewContext vHPreviewContext = this.LIZIZ;
        if (vHPreviewContext != null && (fragment = vHPreviewContext.z) != null && fragment.isResumed()) {
            LJII();
        } else {
            this.LJII = true;
        }
    }

    public final void LJII() {
        Room roomLIZ;
        PreviewExtendArea previewExtend;
        String str;
        String idString;
        C920700ZxR c920700ZxR;
        HashMap<String, String> map;
        String requestId;
        Aweme aweme = this.LIZLLL;
        if (aweme != null && (roomLIZ = AwemeUtilsKt.LIZ(aweme)) != null) {
            LabelInfo labelInfo = roomLIZ.assistLabel;
            if (labelInfo != null) {
                long labelType = labelInfo.getLabelType();
                ILabelInfo.Companion.getClass();
                if (labelType == ILabelInfo.Companion.LJIIJJI) {
                    return;
                }
            }
            PreviewExposeData previewExposeData = roomLIZ.exposeData;
            if (previewExposeData == null || (previewExtend = previewExposeData.getPreviewExtend()) == null || previewExtend.getExtendType() != 102) {
                return;
            }
            if (!this.LJFF) {
                this.LJI = true;
                return;
            }
            this.LJI = false;
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            VHPreviewContext vHPreviewContext = this.LIZIZ;
            String str2 = "";
            if (vHPreviewContext == null || (str = vHPreviewContext.j) == null) {
                str = "";
            }
            eventMapBuilderNewBuilder.appendParam("enter_from_merge", str);
            eventMapBuilderNewBuilder.appendParam("enter_method", "live_cell");
            User owner = roomLIZ.getOwner();
            if (owner == null || (idString = owner.getIdString()) == null) {
                idString = "";
            }
            eventMapBuilderNewBuilder.appendParam("anchor_id", idString);
            eventMapBuilderNewBuilder.appendParam("room_id", Long.valueOf(roomLIZ.getId()));
            Aweme aweme2 = this.LIZLLL;
            if (aweme2 != null && (requestId = aweme2.getRequestId()) != null) {
                str2 = requestId;
            }
            eventMapBuilderNewBuilder.appendParam("request_id", str2);
            eventMapBuilderNewBuilder.appendParam("action_type", "show");
            C922050Zzc c922050Zzc = this.LJIIJ;
            if ((c922050Zzc instanceof C920700ZxR) && (c920700ZxR = (C920700ZxR) c922050Zzc) != null && (map = c920700ZxR.LJIJJLI) != null) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    eventMapBuilderNewBuilder.appendParam(entry.getKey(), entry.getValue());
                }
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_live_real_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.widget.extendarea.adapter.GamePromoteExtendAreaAdapter", "com.ss.android.ugc.aweme.feed.widget.extendarea.adapter.GamePromoteExtendAreaAdapter", "logGamePromoteExtendAreaRealShow", "()V", "0");
        }
    }

    @Override // X.InterfaceC923930a2e
    public final void LJI(PreviewExtendArea previewExtendArea) {
        PreviewExposeData previewExposeData;
        Intrinsics.checkNotNullParameter(previewExtendArea, "previewExtendArea");
        ExtendViewFlipper extendViewFlipper = this.LIZ;
        if (extendViewFlipper != null) {
            extendViewFlipper.LIZLLL(previewExtendArea, this.LIZLLL);
        }
        Room room = this.LJ;
        if (room != null && (previewExposeData = room.exposeData) != null) {
            previewExposeData.setPreviewExtend(previewExtendArea);
        }
    }

    public C923890a2a(ExtendViewFlipper extendViewFlipper, VHPreviewContext vHPreviewContext, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = extendViewFlipper;
        this.LIZIZ = vHPreviewContext;
        this.LIZJ = context;
    }

    @Override // X.InterfaceC923930a2e
    public final void LJ(Aweme aweme, ExtendAreaConfig extendAreaConfig, C922050Zzc c922050Zzc) {
        Room room;
        PreviewExtendArea previewExtend;
        PreviewExposeData previewExposeData;
        PreviewExtendArea previewExtend2;
        String extra;
        C920700ZxR c920700ZxR;
        final HashMap<String, String> map;
        String string;
        AbstractC923030a1C abstractC923030a1CLIZ;
        PreviewExtendArea previewExtend3;
        Intrinsics.checkNotNullParameter(extendAreaConfig, "extendAreaConfig");
        if (aweme == null) {
            return;
        }
        this.LIZLLL = aweme;
        IRoom liveRoom = aweme.getLiveRoom();
        if (liveRoom != null && (room = com.bytedance.android.livesdkapi.util.AwemeUtilsKt.toRoom(liveRoom)) != null) {
            this.LJ = room;
            this.LJIIJ = c922050Zzc;
            AbstractC924020a2n abstractC924020a2n = extendAreaConfig.LIZIZ;
            String str = null;
            if (abstractC924020a2n != null && (abstractC923030a1CLIZ = abstractC924020a2n.LIZ()) != null) {
                PreviewExposeData previewExposeData2 = room.exposeData;
                if (previewExposeData2 != null) {
                    previewExtend3 = previewExposeData2.getPreviewExtend();
                } else {
                    previewExtend3 = null;
                }
                VHPreviewContext vHPreviewContext = this.LIZIZ;
                if (vHPreviewContext != null) {
                    str = vHPreviewContext.j;
                }
                abstractC923030a1CLIZ.LIZ(previewExtend3, aweme, str);
                ExtendViewFlipper extendViewFlipper = this.LIZ;
                if (extendViewFlipper != null) {
                    extendViewFlipper.LIZIZ(abstractC923030a1CLIZ, extendAreaConfig, this.LIZIZ);
                }
            }
            this.LJII = false;
            Room roomLIZ = AwemeUtilsKt.LIZ(aweme);
            if (roomLIZ != null) {
                final long roomId = roomLIZ.getRoomId();
                LabelInfo labelInfo = roomLIZ.assistLabel;
                if (labelInfo != null) {
                    long labelType = labelInfo.getLabelType();
                    ILabelInfo.Companion.getClass();
                    if (labelType == ILabelInfo.Companion.LJIIJJI) {
                        return;
                    }
                }
                PreviewExposeData previewExposeData3 = roomLIZ.exposeData;
                if (previewExposeData3 == null || (previewExtend = previewExposeData3.getPreviewExtend()) == null || previewExtend.getExtendType() != 102 || (previewExposeData = roomLIZ.exposeData) == null || (previewExtend2 = previewExposeData.getPreviewExtend()) == null || (extra = previewExtend2.getExtra()) == null) {
                    return;
                }
                JSONObject jSONObject = new JSONObject(extra);
                C922050Zzc c922050Zzc2 = this.LJIIJ;
                if (!(c922050Zzc2 instanceof C920700ZxR) || (c920700ZxR = (C920700ZxR) c922050Zzc2) == null || (map = c920700ZxR.LJIJJLI) == null) {
                    return;
                }
                JSONObject jSONObject2 = new JSONObject(jSONObject.optString("game_preview_metrics_info", "{}"));
                Iterator<String> itKeys = jSONObject2.keys();
                final String str2 = "";
                if (itKeys != null) {
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        Object objOpt = jSONObject2.opt(next);
                        if (objOpt == null || (string = objOpt.toString()) == null) {
                            string = "";
                        }
                        map.put(next, string);
                    }
                }
                JSONObject jSONObject3 = new JSONObject(jSONObject.optString("game_preview_extra_info", "{}"));
                final JSONObject jSONObjectOptJSONObject = jSONObject3.optJSONObject("game_attr");
                if (jSONObjectOptJSONObject == null) {
                    return;
                }
                String strOptString = jSONObject3.optString("game_id", "");
                String strOptString2 = jSONObjectOptJSONObject.optString("android_package_name");
                if (strOptString2 != null) {
                    str2 = strOptString2;
                }
                map.put("promote_game_id", strOptString);
                Observable observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: X.0a9M
                    @Override // io.reactivex.ObservableOnSubscribe
                    public final void subscribe(ObservableEmitter<Triple<Boolean, Boolean, List<PlatformSupportPkg>>> emitter) {
                        List<PlatformSupportPkg> listJ;
                        Intrinsics.checkNotNullParameter(emitter, "emitter");
                        boolean zIsInstalledApp = ToolUtils.isInstalledApp(this.LIZ.LIZJ, str2);
                        IGameCPService gameCPService = GameCPManager.getGameCPService();
                        List<PlatformSupportPkg> listF = null;
                        if (gameCPService != null) {
                            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject);
                            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                            listJ = gameCPService.J(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                        } else {
                            listJ = null;
                        }
                        IGameCPService gameCPService2 = GameCPManager.getGameCPService();
                        if (gameCPService2 != null) {
                            listF = gameCPService2.F(this.LIZ.LIZJ, listJ);
                        }
                        boolean z = true;
                        if (!zIsInstalledApp && (listF == null || listF.isEmpty())) {
                            z = false;
                        }
                        emitter.onNext(new Triple<>(Boolean.valueOf(zIsInstalledApp), Boolean.valueOf(z), listF));
                    }
                });
                C1637570sbg c1637570sbg = RxUtil.LIZ;
                this.LJIIIZ = observableCreate.compose(new C945080aal()).subscribe(new AConsumerS109S0100000_22((Function1) new Function1<Triple<? extends Boolean, ? extends Boolean, ? extends List<? extends PlatformSupportPkg>>, Unit>() { // from class: com.ss.android.ugc.aweme.feed.widget.extendarea.adapter.GamePromoteExtendAreaAdapter$checkGameInstallStatus$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Triple<? extends Boolean, ? extends Boolean, ? extends List<? extends PlatformSupportPkg>> triple) {
                        Room roomLIZ2;
                        String str3;
                        Triple<? extends Boolean, ? extends Boolean, ? extends List<? extends PlatformSupportPkg>> triple2 = triple;
                        Aweme aweme2 = this.LIZLLL;
                        if (aweme2 != null && (roomLIZ2 = AwemeUtilsKt.LIZ(aweme2)) != null && roomId == roomLIZ2.getRoomId()) {
                            HashMap<String, String> map2 = map;
                            boolean zBooleanValue = triple2.getFirst().booleanValue();
                            String str4 = ProfileManager.VERSION;
                            if (!zBooleanValue) {
                                str3 = "0";
                            } else {
                                str3 = ProfileManager.VERSION;
                            }
                            map2.put("is_install", str3);
                            HashMap<String, String> map3 = map;
                            if (!triple2.getSecond().booleanValue()) {
                                str4 = "0";
                            }
                            map3.put("is_install_package", str4);
                            ArrayList arrayList = new ArrayList();
                            List<? extends PlatformSupportPkg> third = triple2.getThird();
                            if (third != null) {
                                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(third, 10));
                                Iterator<T> it = third.iterator();
                                while (it.hasNext()) {
                                    String name = ((PlatformSupportPkg) it.next()).getName();
                                    if (name == null) {
                                        name = "";
                                    }
                                    arrayList2.add(name);
                                }
                                arrayList.addAll(arrayList2);
                            }
                            if (triple2.getFirst().booleanValue() && !arrayList.contains(str2)) {
                                arrayList.add(str2);
                            }
                            map.put(Constants.PACKAGE_NAME, FormatExtensionKtKt.toJSONString(arrayList));
                            C923890a2a c923890a2a = this;
                            c923890a2a.LJFF = true;
                            if (c923890a2a.LJI) {
                                c923890a2a.LJII();
                            }
                        }
                        return Unit.INSTANCE;
                    }
                }, 195), new AConsumerS109S0100000_22((Function1) AFLambdaS377S0000000_19.get$arr$(339), 195));
            }
        }
    }
}
