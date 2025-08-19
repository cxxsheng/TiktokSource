package com.bytedance.android.livesdk.ceremony.viewmodel;

import X.C1486070ofK;
import X.C1580330r7M;
import X.C1626650sK4;
import X.C1626720sKB;
import X.C2359291HGy;
import X.C274780Aj3;
import X.C303290Bnw;
import X.C406290Fpg;
import X.InterfaceC1626670sK6;
import X.InterfaceC1640970shA;
import X.InterfaceC1702306eo;
import X.InterfaceC1702406ep;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.core.resources.AssetCleanStrategy;
import com.bytedance.android.live.core.resources.IAssetsModel;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.gift.platform.business.effect.assets.IAssetsManager;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.message.model.ITopEffectExtra;
import com.bytedance.android.livesdk.message.model.ITopEffectMessage;
import com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt;
import com.bytedance.android.livesdk.utils.TimeUtil;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import com.ss.ugc.live.sdk.message.wrds.IWRDSMessageManager;
import java.util.HashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.PriorityQueue;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes27.dex */
public final class CeremonyViewModel extends ViewModel implements OnMessageListener {
    public final RoomContext a;
    public final DataCenter b;
    public final NextLiveData<C1626720sKB> c;
    public final NextLiveData<C1626650sK4> d;
    public final NextLiveData<C406290Fpg> e;
    public final boolean f;
    public final Lazy g;
    public IMessageManager h;
    public final Room i;
    public boolean j;
    public final PriorityQueue<C1626720sKB> k;
    public final NextLiveData<C1626720sKB> l;

    /* renamed from: m, reason: collision with root package name */
    public final NextLiveData<C1626720sKB> f6246m;
    public C1626720sKB n;

    public CeremonyViewModel() {
        this(null, null);
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.j = false;
    }

    public final IAssetsManager Zk1() {
        Object value = this.g.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (IAssetsManager) value;
    }

    public final void bl1() {
        IMessageManager value;
        IWRDSMessageManager iWRDSMessageManager;
        InterfaceC1702406ep<IMessageManager> interfaceC1702406epLJIIL;
        if (this.j) {
            return;
        }
        RoomContext roomContext = this.a;
        if (roomContext == null || (interfaceC1702406epLJIIL = roomContext.LJIIL()) == null || (value = interfaceC1702406epLJIIL.getValue()) == null) {
            DataCenter dataCenter = this.b;
            if (dataCenter != null) {
                value = (IMessageManager) dataCenter.get("data_message_manager", (String) null);
            } else {
                value = null;
            }
        }
        this.h = value;
        if (value != null) {
            value.addMessageListener(MessageType.PRIZE_NOTICE_MESSAGE.getIntType(), this);
        }
        IMessageManager iMessageManager = this.h;
        if (iMessageManager != null) {
            iMessageManager.addMessageListener(MessageType.ROOM_BORDER_MESSAGE.getIntType(), this);
        }
        IMessageManager iMessageManager2 = this.h;
        if ((iMessageManager2 instanceof IWRDSMessageManager) && (iWRDSMessageManager = (IWRDSMessageManager) iMessageManager2) != null) {
            iWRDSMessageManager.addWRDSMessageListener(MessageType.TOP_EFFECT_MESSAGE.getIntType(), this);
        }
        this.j = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0046  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void al1(final com.bytedance.android.livesdkapi.depend.model.live.RoomBorderInfo r11) {
        /*
            r10 = this;
            r5 = r10
            com.bytedance.android.livesdk.chatroom.RoomContext r0 = r5.a
            if (r0 == 0) goto L18
            X.04Zt r0 = r0.LJJJJZI()
            if (r0 == 0) goto L18
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
        L11:
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L29
            return
        L18:
            com.bytedance.ies.sdk.widgets.DataCenter r2 = r5.b
            if (r2 == 0) goto L29
            java.lang.String r1 = "data_is_portrait"
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            java.lang.Object r0 = r2.get(r1, r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            if (r0 == 0) goto L29
            goto L11
        L29:
            r6 = r11
            long r3 = r6.borderType
            r1 = 1
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto L46
            com.bytedance.ies.sdk.widgets.NextLiveData<X.0sK4> r4 = r5.d
            X.0sK4 r3 = new X.0sK4
            com.bytedance.android.livesdkapi.depend.model.live.RoomBorderInfo$StaticBorderInfo r2 = r6.staticBorderInfo
            java.lang.String r0 = "staticBorderInfo"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            long r0 = r6.duration
            r3.<init>(r2, r0)
            r4.setValue(r3)
        L45:
            return
        L46:
            r1 = 2
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto L45
            long r8 = java.lang.System.currentTimeMillis()
            com.bytedance.android.livesdk.gift.platform.business.effect.assets.IAssetsManager r2 = r5.Zk1()
            com.bytedance.android.livesdkapi.depend.model.live.RoomBorderInfo$DynamicBorderInfo r0 = r6.dynamicBorderInfo
            long r0 = r0.assetId
            boolean r7 = r2.V9(r0)
            com.bytedance.android.livesdkapi.depend.model.live.RoomBorderInfo$DynamicBorderInfo r0 = r6.dynamicBorderInfo
            long r0 = r0.assetId
            X.0sK2 r4 = new X.0sK2
            r4.<init>()
            r5.dl1(r0, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ceremony.viewmodel.CeremonyViewModel.al1(com.bytedance.android.livesdkapi.depend.model.live.RoomBorderInfo):void");
    }

    public final boolean cl1(ITopEffectMessage iTopEffectMessage) {
        ITopEffectExtra topEffectExtra;
        Map<String, String> paramsMap;
        String str;
        DataCenter dataCenter;
        InterfaceC1702306eo<Boolean> interfaceC1702306eoIsAnchor;
        if (iTopEffectMessage == null || (topEffectExtra = iTopEffectMessage.getTopEffectExtra()) == null || (paramsMap = topEffectExtra.getParamsMap()) == null || (str = paramsMap.get("gift_role_is_character")) == null || !str.equals(ProfileManager.VERSION)) {
            return false;
        }
        RoomContext roomContext = this.a;
        if (roomContext == null || (interfaceC1702306eoIsAnchor = roomContext.isAnchor()) == null || !interfaceC1702306eoIsAnchor.getValue().booleanValue()) {
            String currentUserIdStr = ((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ().getCurrentUserIdStr();
            String str2 = paramsMap.get("trigger_user_id");
            if (IsNotNullOrEmptyKt.isNotNullOrEmpty(str2) && ((str2 == null || !str2.equals(currentUserIdStr)) && (dataCenter = this.b) != null && Intrinsics.areEqual(dataCenter.get("cmd_gift_effect_is_open", (String) Boolean.TRUE), Boolean.FALSE))) {
                return true;
            }
        }
        return false;
    }

    public final void el1(C1626720sKB c1626720sKB) {
        ITopEffectMessage iTopEffectMessage;
        this.k.add(c1626720sKB);
        if (this.f6246m.getValue() == null) {
            while (true) {
                C1626720sKB c1626720sKBPeek = this.k.peek();
                if (c1626720sKBPeek != null) {
                    iTopEffectMessage = c1626720sKBPeek.k;
                } else {
                    iTopEffectMessage = null;
                }
                if (!cl1(iTopEffectMessage)) {
                    break;
                } else {
                    this.k.poll();
                }
            }
            C1626720sKB c1626720sKBPoll = this.k.poll();
            this.f6246m.setValue(c1626720sKBPoll);
            if (c1626720sKBPoll != null && c1626720sKBPoll.e > TimeUtil.LIZJ() / 1000) {
                this.n = c1626720sKBPoll;
            }
        }
        this.l.setValue(this.k.peek());
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0110  */
    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMessage(com.ss.ugc.live.sdk.message.data.IMessage r14) {
        /*
            Method dump skipped, instructions count: 400
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ceremony.viewmodel.CeremonyViewModel.onMessage(com.ss.ugc.live.sdk.message.data.IMessage):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.0sK5, X.17t6] */
    public final void dl1(final long j, final InterfaceC1626670sK6 interfaceC1626670sK6) {
        boolean zIsAnchor;
        InterfaceC1702306eo<Boolean> interfaceC1702306eoIsAnchor;
        final ?? r2 = new C1580330r7M() { // from class: X.0sK5
            @Override // X.C1580330r7M
            public final String LIZIZ() {
                return "CeremonyViewModel.loadResource";
            }

            @Override // X.C1580330r7M, X.InterfaceC21212917t6
            public final void LIZ(long j2) {
                interfaceC1626670sK6.onCancelled();
            }

            @Override // X.C1580330r7M, X.InterfaceC21212917t6
            public final void onFailed(Throwable t2) {
                Intrinsics.checkNotNullParameter(t2, "t");
                super.onFailed(t2);
                interfaceC1626670sK6.onFailed(t2);
            }

            @Override // X.C1580330r7M, X.InterfaceC21212917t6
            public final void LIZLLL(long j2, String path) {
                Intrinsics.checkNotNullParameter(path, "path");
                super.LIZLLL(j2, path);
                interfaceC1626670sK6.onSucceed(path);
            }
        };
        if (Zk1().Wa(j) == null) {
            Zk1().jb(new InterfaceC1640970shA() { // from class: X.0rkk
                @Override // X.InterfaceC1640970shA
                public final void LIZIZ() {
                    onFailed(new Throwable("asset not found"));
                    this.LIZ.Zk1().jd(this);
                }

                @Override // X.InterfaceC1640970shA
                public final void LIZ(List<? extends IAssetsModel> assetsModels) {
                    Intrinsics.checkNotNullParameter(assetsModels, "assetsModels");
                    this.LIZ.Zk1().Kg0(j, r2, 4);
                    this.LIZ.Zk1().jd(this);
                }
            });
            RoomContext roomContext = this.a;
            if (roomContext != null && (interfaceC1702306eoIsAnchor = roomContext.isAnchor()) != null) {
                zIsAnchor = interfaceC1702306eoIsAnchor.getValue().booleanValue();
            } else {
                DataCenter dataCenter = this.b;
                if (dataCenter != null) {
                    zIsAnchor = DataCenterExtensionsKt.isAnchor(dataCenter, false);
                } else {
                    zIsAnchor = false;
                }
            }
            Zk1().Mv0(4, j, "CeremonyViewModel", zIsAnchor);
            return;
        }
        Zk1().Kg0(j, r2, 4);
    }

    public final void fl1(long j, String str) {
        Object objPrevious;
        if (this.f) {
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"/"}, false, 0, 6, (Object) null);
            ListIterator listIterator = listSplit$default.listIterator(listSplit$default.size());
            while (true) {
                if (listIterator.hasPrevious()) {
                    objPrevious = listIterator.previous();
                    if (((String) objPrevious).length() > 0) {
                        break;
                    }
                } else {
                    objPrevious = null;
                    break;
                }
            }
            HashMap map = new HashMap();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(j);
            sb.append(',');
            sb.append((String) objPrevious);
            map.put("gift_top_asset", StringBuilderCache.release(sb));
            C303290Bnw.LIZ(map);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00b3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public CeremonyViewModel(com.bytedance.android.livesdk.chatroom.RoomContext r6, com.bytedance.ies.sdk.widgets.DataCenter r7) {
        /*
            r5 = this;
            r5.<init>()
            r5.a = r6
            r5.b = r7
            com.bytedance.ies.sdk.widgets.NextLiveData r0 = new com.bytedance.ies.sdk.widgets.NextLiveData
            r0.<init>()
            r5.c = r0
            com.bytedance.ies.sdk.widgets.NextLiveData r0 = new com.bytedance.ies.sdk.widgets.NextLiveData
            r0.<init>()
            r5.d = r0
            com.bytedance.ies.sdk.widgets.NextLiveData r0 = new com.bytedance.ies.sdk.widgets.NextLiveData
            r0.<init>()
            r5.e = r0
            X.0sK9 r0 = X.C1626700sK9.LIZ
            java.lang.Object r1 = r0.getValue()
            java.lang.String r0 = "getValue(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r0 = r1.booleanValue()
            r5.f = r0
            r0 = 58
            kotlin.jvm.internal.AFLambdaS330S0000000_32 r0 = kotlin.jvm.internal.AFLambdaS330S0000000_32.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS330S0000000_32 r0 = (kotlin.jvm.internal.AFLambdaS330S0000000_32) r0
            kotlin.Lazy r0 = kotlin.LazyKt__LazyJVMKt.lazy(r0)
            r5.g = r0
            r0 = 0
            if (r7 == 0) goto Lb3
            X.05y3 r1 = com.bytedance.android.livesdk.chatroom.VSDataContext.f6253m
            r1.getClass()
            com.bytedance.android.livesdk.chatroom.VSDataContext r1 = X.C1566805y3.LIZIZ(r7)
            if (r1 == 0) goto Lb3
            X.04Zt r1 = r1.cl1()
            if (r1 == 0) goto Lb3
            java.lang.Object r1 = r1.getValue()
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r2 = r1.booleanValue()
            r1 = 1
            if (r2 != r1) goto Lb3
            com.bytedance.android.livesdk.chatroom.VSDataContext r1 = X.C1566805y3.LIZIZ(r7)
            if (r1 == 0) goto Lb1
            X.04Zy r1 = r1.getEpisode()
            if (r1 == 0) goto Lb1
            java.lang.Object r4 = r1.getValue()
            com.bytedance.android.livesdkapi.depend.model.live.episode.Episode r4 = (com.bytedance.android.livesdkapi.depend.model.live.episode.Episode) r4
        L70:
            com.bytedance.android.livesdkapi.depend.model.live.Room r3 = new com.bytedance.android.livesdkapi.depend.model.live.Room
            r3.<init>()
            r1 = 0
            r3.setId(r1)
            if (r4 == 0) goto L8a
            com.bytedance.android.live.base.model.user.IBaseUser r1 = r4.getOwner()
            if (r1 == 0) goto L8a
            java.lang.Class<com.bytedance.android.live.base.model.user.User> r0 = com.bytedance.android.live.base.model.user.User.class
            java.lang.Object r0 = com.bytedance.android.live.base.model.ModelUtilsKt.LIZ(r0, r1)
            com.bytedance.android.live.base.model.user.User r0 = (com.bytedance.android.live.base.model.user.User) r0
        L8a:
            r3.setOwner(r0)
            if (r4 == 0) goto Lae
            java.lang.String r0 = X.C1708206fl.LIZ(r4)
        L93:
            r3.setOwnerUserIdString(r0)
        L96:
            r5.i = r3
            java.util.PriorityQueue r0 = new java.util.PriorityQueue
            r0.<init>()
            r5.k = r0
            com.bytedance.ies.sdk.widgets.NextLiveData r0 = new com.bytedance.ies.sdk.widgets.NextLiveData
            r0.<init>()
            r5.l = r0
            com.bytedance.ies.sdk.widgets.NextLiveData r0 = new com.bytedance.ies.sdk.widgets.NextLiveData
            r0.<init>()
            r5.f6246m = r0
            return
        Lae:
            java.lang.String r0 = "0"
            goto L93
        Lb1:
            r4 = r0
            goto L70
        Lb3:
            if (r6 == 0) goto Lc6
            X.04Zt r1 = r6.getRoom()
            if (r1 == 0) goto Lc6
            java.lang.Object r1 = r1.getValue()
            com.bytedance.android.livesdkapi.depend.model.live.Room r1 = (com.bytedance.android.livesdkapi.depend.model.live.Room) r1
            if (r1 == 0) goto Lc6
            r0 = r1
        Lc4:
            r3 = r0
            goto L96
        Lc6:
            if (r7 == 0) goto Lc4
            java.lang.String r1 = "data_room"
            java.lang.Object r0 = r7.get(r1, r0)
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = (com.bytedance.android.livesdkapi.depend.model.live.Room) r0
            goto Lc4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ceremony.viewmodel.CeremonyViewModel.<init>(com.bytedance.android.livesdk.chatroom.RoomContext, com.bytedance.ies.sdk.widgets.DataCenter):void");
    }

    public final void Yk1(long j, long j2, boolean z) {
        boolean zBooleanValue;
        Object obj;
        String assetType;
        AssetCleanStrategy cleanStrategy;
        Boolean bool;
        HashMap map = new HashMap();
        ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
        ILiveLogFilter filter2 = C2359291HGy.LIZLLL().getFilter(Room.class);
        if (filter != null) {
            filter.filter(map);
        }
        if (filter2 != null) {
            filter2.filter(map);
        }
        Room room = this.i;
        if (room != null) {
            map.put("room_id", String.valueOf(room.getId()));
            map.put("anchor_id", room.getOwnerUserIdString());
        }
        DataCenter dataCenter = this.b;
        if (dataCenter != null && (bool = (Boolean) dataCenter.get("data_is_anchor", (String) Boolean.FALSE)) != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        String str = ProfileManager.VERSION;
        if (!zBooleanValue) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        map.put("is_anchor", obj);
        map.put("effect_id", String.valueOf(j));
        map.put("effect_type", "4");
        map.put("is_gift_effect_play", "0");
        IAssetsModel iAssetsModelWa = Zk1().Wa(j);
        if (iAssetsModelWa == null || (cleanStrategy = iAssetsModelWa.getCleanStrategy()) == null || (assetType = cleanStrategy.getAssetType()) == null) {
            assetType = "";
        }
        map.put("asset_pool_type", assetType);
        if (!z) {
            str = "0";
        }
        map.put("asset_predownload", str);
        map.put("fetch_assets_duration", String.valueOf(j2));
        C2359291HGy.LIZLLL().sendLog("livesdk_gift_effect_show_failed", map, new Object[0]);
    }

    public final void gl1(long j, long j2, boolean z) {
        boolean zBooleanValue;
        Object obj;
        String assetType;
        AssetCleanStrategy cleanStrategy;
        Boolean bool;
        HashMap map = new HashMap();
        ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
        ILiveLogFilter filter2 = C2359291HGy.LIZLLL().getFilter(Room.class);
        if (filter != null) {
            filter.filter(map);
        }
        if (filter2 != null) {
            filter2.filter(map);
        }
        Room room = this.i;
        if (room != null) {
            map.put("room_id", String.valueOf(room.getId()));
            map.put("anchor_id", room.getOwnerUserIdString());
        }
        DataCenter dataCenter = this.b;
        if (dataCenter != null && (bool = (Boolean) dataCenter.get("data_is_anchor", (String) Boolean.FALSE)) != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        String str = ProfileManager.VERSION;
        if (!zBooleanValue) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        map.put("is_anchor", obj);
        map.put("effect_id", String.valueOf(j));
        map.put("ies_effect", "0");
        map.put("gift_effect_type", "4");
        IAssetsModel iAssetsModelWa = Zk1().Wa(j);
        if (iAssetsModelWa == null || (cleanStrategy = iAssetsModelWa.getCleanStrategy()) == null || (assetType = cleanStrategy.getAssetType()) == null) {
            assetType = "";
        }
        map.put("asset_pool_type", assetType);
        if (!z) {
            str = "0";
        }
        map.put("asset_predownload", str);
        map.put("fetch_assets_duration", String.valueOf(j2));
        C2359291HGy.LIZLLL().sendLog("livesdk_gift_effect_show", map, new Object[0]);
    }
}
