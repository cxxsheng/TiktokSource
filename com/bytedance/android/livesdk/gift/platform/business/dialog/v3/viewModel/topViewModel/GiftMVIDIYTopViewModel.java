package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.topViewModel;

import X.AbstractC1652270szO;
import X.AbstractC1652570szs;
import X.AbstractC21113517d4;
import X.AbstractC21117617dj;
import X.C1486800ogV;
import X.C1621630sBy;
import X.C1640880sh1;
import X.C1645770sou;
import X.C1646450sq0;
import X.C1649250suW;
import X.C1649330sue;
import X.C1649480sut;
import X.C1649750svK;
import X.C1651550syE;
import X.C1651930syq;
import X.C1651970syu;
import X.C1652140szB;
import X.C21102117bE;
import X.C21102717bK;
import X.C21108117cC;
import X.C21108617cH;
import X.C21108717cI;
import X.C21109317cO;
import X.C21116517dY;
import X.C21116617dZ;
import X.C21120317eA;
import X.C21198317qk;
import X.C21248617yr;
import X.InterfaceC1486810ogW;
import X.InterfaceC1640890sh2;
import X.InterfaceC1642330sjM;
import X.InterfaceC21102317bG;
import X.InterfaceC21107317c4;
import X.InterfaceC21117017dd;
import X.InterfaceC21118117do;
import X.InterfaceC21118517ds;
import X.InterfaceC21218017tv;
import X.InterfaceC289520BGh;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.anya.BaseMVIDataStore;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.chatroom.event.LocateGiftInfo;
import com.bytedance.android.livesdk.gift.model.CardLockInfo;
import com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo;
import com.bytedance.android.livesdk.gift.model.DIYGiftToolbarInfo;
import com.bytedance.android.livesdk.gift.model.DIYPageEnterButton;
import com.bytedance.android.livesdk.gift.model.GiftExtraInfo;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.model.IGiftMarketingInfo;
import com.bytedance.android.livesdk.gift.model.PluginInfo;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.topbar.diy.DIYGiftCardLocalInfo;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datalayer.GiftMVIMarketingUseCase;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore.GiftDialogStateDataStore;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.GiftExtraRepo;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ClickCustomDIYButton;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.DIYCardSelectType;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftAction;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftDIYCardBusinessState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftDIYCardItem;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftDIYViewState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftListBusinessState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftPanelState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTopViewState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftVerticalState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.OnLocateGiftRequestReceived;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.PagerListData;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ShowCustomDIYPage;
import com.bytedance.android.livesdk.gift.platform.business.effect.assets.AssetDownloadPriority;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.AssetsService;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.GiftLogService;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.spongepreference.runtime.Preference;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.AFLambdaS402S0000000_43;
import kotlin.jvm.internal.AFLambdaS458S0000000_43;
import kotlin.jvm.internal.ALambdaS642S0200000_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes27.dex */
public final class GiftMVIDIYTopViewModel extends AbstractC21113517d4<GiftTopViewState, GiftDIYViewState, GiftAction> implements InterfaceC21107317c4<GiftDIYViewState, GiftAction> {
    public final GiftExtraRepo A;
    public final C1649750svK B;
    public final C1649250suW C;
    public final GiftMVIMarketingUseCase D;
    public final GiftDialogStateDataStore E;
    public long F;
    public IGift G;
    public String H;
    public final InterfaceC21218017tv I;

    /* renamed from: J, reason: collision with root package name */
    public int f6507J;
    public final Set<BaseMVIDataStore<?>> K;
    public final ArrayList<DIYGiftCardInfo> L;
    public final C1645770sou u;
    public final GiftLogService v;
    public final AssetsService w;
    public final DataCenter x;
    public final InterfaceC1642330sjM y;
    public final LocateGiftInfo z;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final Set<BaseMVIDataStore<?>> LJIIIIZZ() {
        return this.K;
    }

    public final boolean LJJJ() {
        if ((this.G.getReqExtraType() & 2) == 2) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final MVIState LJII(C1651970syu c1651970syu) {
        Intrinsics.checkNotNullParameter(c1651970syu, "<this>");
        return new GiftDIYViewState();
    }

    @Override // X.InterfaceC21107017c1
    public final void LIZ(C21108617cH<GiftTopViewState, GiftAction> c21108617cH) {
        Intrinsics.checkNotNullParameter(c21108617cH, "<this>");
        AFLambdaS458S0000000_43 aFLambdaS458S0000000_43 = AFLambdaS458S0000000_43.get$arr$(103);
        ((ArrayList) c21108617cH.LIZ).add(new C21108717cI(this, aFLambdaS458S0000000_43, GiftAction.class));
    }

    public static List LJJIZ(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(Integer.valueOf((int) ((PluginInfo) it.next()).getPluginId()));
        }
        return arrayList2;
    }

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final void LIZLLL(C21116517dY<GiftDIYViewState, InterfaceC21102317bG, GiftAction> c21116517dY) {
        Intrinsics.checkNotNullParameter(c21116517dY, "<this>");
        ALambdaS916S0100000_32 aLambdaS916S0100000_32 = new ALambdaS916S0100000_32(this, 362);
        HashMap map = c21116517dY.LIZ;
        C21116617dZ c21116617dZ = new C21116617dZ();
        aLambdaS916S0100000_32.invoke(c21116617dZ);
        map.put(GiftDIYCardBusinessState.Idle.class, c21116617dZ.LIZ);
        ALambdaS916S0100000_32 aLambdaS916S0100000_322 = new ALambdaS916S0100000_32(this, 363);
        HashMap map2 = c21116517dY.LIZ;
        C21116617dZ c21116617dZ2 = new C21116617dZ();
        aLambdaS916S0100000_322.invoke(c21116617dZ2);
        map2.put(GiftDIYCardBusinessState.DIYSelected.class, c21116617dZ2.LIZ);
    }

    public final Map<String, String> LJJIL(DIYGiftCardInfo dIYGiftCardInfo) {
        int lockStatus;
        Object obj;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        boolean zIsAnchor = this.y.isAnchor();
        CardLockInfo lockInfo = dIYGiftCardInfo.getLockInfo();
        if (lockInfo != null) {
            lockStatus = lockInfo.getLockStatus();
        } else {
            lockStatus = 0;
        }
        linkedHashMap.put("card_lock_status", String.valueOf(lockStatus));
        String str = ProfileManager.VERSION;
        if (!zIsAnchor) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        linkedHashMap.put("is_anchor", obj);
        if (!LJJJJ(dIYGiftCardInfo)) {
            str = "0";
        }
        linkedHashMap.put("whether_mark", str);
        return linkedHashMap;
    }

    public final boolean LJJJI(DIYGiftCardInfo dIYGiftCardInfo) {
        int size = this.L.size();
        for (int i = 0; i < size; i++) {
            DIYGiftCardInfo dIYGiftCardInfo2 = this.L.get(i);
            Intrinsics.checkNotNullExpressionValue(dIYGiftCardInfo2, "get(...)");
            if (C1651930syq.LJI(C1651930syq.LJFF(dIYGiftCardInfo2), C1651930syq.LJFF(dIYGiftCardInfo))) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean LJJJJ(DIYGiftCardInfo dIYGiftCardInfo) {
        String idString;
        boolean z;
        if (dIYGiftCardInfo.getCardType() == 1) {
            idString = this.C.h.getIdString();
        } else {
            idString = null;
        }
        ArrayList<PluginInfo> arrayListLJFF = C1651930syq.LJFF(dIYGiftCardInfo);
        String cardName = dIYGiftCardInfo.getCardName();
        if (cardName == null) {
            cardName = "";
        }
        String strLJ = C1651930syq.LJ(cardName, idString, arrayListLJFF);
        long updateTime = dIYGiftCardInfo.getUpdateTime();
        String str = (String) ((HashMap) C1649330sue.LJLJI.getValue(null, C1649330sue.LIZ[80])).get(strLJ);
        if (str == null) {
            str = "0";
        }
        if (updateTime >= Long.parseLong(str)) {
            z = true;
        } else {
            z = false;
        }
        if (dIYGiftCardInfo.getShowRemindDot() && z) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJJJJJL(DIYGiftCardInfo dIYGiftCardInfo) {
        String idString;
        if (dIYGiftCardInfo.getCardType() == 1) {
            idString = this.C.h.getIdString();
        } else {
            idString = null;
        }
        ArrayList<PluginInfo> arrayListLJFF = C1651930syq.LJFF(dIYGiftCardInfo);
        String cardName = dIYGiftCardInfo.getCardName();
        if (cardName == null) {
            cardName = "";
        }
        String strLJ = C1651930syq.LJ(cardName, idString, arrayListLJFF);
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        Preference preference = C1649330sue.LJLJI;
        KProperty<?>[] kPropertyArr = C1649330sue.LIZ;
        HashMap map = (HashMap) preference.getValue(null, kPropertyArr[80]);
        map.put(strLJ, String.valueOf(jCurrentTimeMillis));
        preference.setValue(null, kPropertyArr[80], map);
    }

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final void LJJIIJ(C21109317cO c21109317cO, MVIState mVIState) {
        GiftDIYViewState state = (GiftDIYViewState) mVIState;
        Intrinsics.checkNotNullParameter(c21109317cO, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        c21109317cO.LIZLLL(this.E.LJIIIZ(), this.D.LJIIIIZZ(), new ALambdaS642S0200000_32(this, state, 17));
    }

    public final void LJJIJLIJ(C1651970syu<GiftDIYViewState> c1651970syu, GiftDIYViewState giftDIYViewState) {
        AbstractC21117617dj abstractC21117617dj = (AbstractC21117617dj) giftDIYViewState.getDiyCardList();
        int i = 0;
        for (Object obj : (Iterable) abstractC21117617dj.LIZJ()) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            MVIState mVIState = (MVIState) obj;
            try {
                new C1651970syu(0);
                GiftDIYCardItem giftDIYCardItem = (GiftDIYCardItem) mVIState;
                C1651970syu.LJIIIZ(giftDIYCardItem.getSelected(), Boolean.FALSE);
                C1651970syu.LJIIIZ(giftDIYCardItem.getSelectType(), DIYCardSelectType.IDLE);
                i = i2;
            } finally {
                if (!mVIState.modifiedProperties.isEmpty()) {
                    ((C21120317eA) abstractC21117617dj.LIZJ()).LJ(i);
                }
            }
        }
        this.H = "";
        InterfaceC21118517ds<GiftDIYViewState, Integer> selectedPosition = giftDIYViewState.getSelectedPosition();
        c1651970syu.getClass();
        C1651970syu.LJIIIZ(selectedPosition, -1);
        this.v.LIZLLL(-1);
    }

    public final boolean LJJIJL(DIYGiftCardLocalInfo dIYGiftCardLocalInfo, ArrayList<DIYGiftCardInfo> arrayList, ArrayList<DIYGiftCardInfo> arrayList2) {
        String strLJJIII;
        int size = arrayList2.size();
        boolean z = false;
        int i = 0;
        while (true) {
            if (i >= size) {
                break;
            }
            ArrayList<PluginInfo> arrayListLJFF = C1651930syq.LJFF(dIYGiftCardLocalInfo);
            DIYGiftCardInfo dIYGiftCardInfo = arrayList2.get(i);
            Intrinsics.checkNotNullExpressionValue(dIYGiftCardInfo, "get(...)");
            if (C1651930syq.LJI(arrayListLJFF, C1651930syq.LJFF(dIYGiftCardInfo))) {
                z = true;
                if (dIYGiftCardLocalInfo.isRecommend()) {
                    DIYGiftCardInfo dIYGiftCardInfo2 = arrayList2.get(i);
                    Intrinsics.checkNotNullExpressionValue(dIYGiftCardInfo2, "get(...)");
                    DIYGiftCardInfo card = dIYGiftCardInfo2;
                    Intrinsics.checkNotNullParameter(card, "card");
                    if (!card.getNotCache()) {
                        DIYGiftCardInfo dIYGiftCardInfo3 = arrayList2.get(i);
                        if (TextUtils.isEmpty(arrayList2.get(i).getMainTextAfterSend()) || (strLJJIII = arrayList2.get(i).getMainTextAfterSend()) == null) {
                            strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11955d);
                        }
                        Intrinsics.checkNotNull(strLJJIII);
                        dIYGiftCardInfo3.setMainText(strLJJIII);
                    }
                }
                arrayList.add(arrayList2.get(i));
                if (i >= 0 && i < arrayList2.size()) {
                    arrayList2.remove(i);
                }
            } else {
                i++;
            }
        }
        return z;
    }

    public final void LJJJIL(C1651970syu<GiftDIYViewState> c1651970syu, OnLocateGiftRequestReceived onLocateGiftRequestReceived, GiftDIYViewState giftDIYViewState) {
        if (onLocateGiftRequestReceived.getLocateGiftInfo().getTargetGiftId() == this.G.getId()) {
            AbstractC1652570szs abstractC1652570szs = c1651970syu.LIZIZ;
            InterfaceC21118117do<GiftDIYViewState, GiftDIYCardItem> diyCardList = giftDIYViewState.getDiyCardList();
            abstractC1652570szs.getClass();
            List listLIZJ = AbstractC1652270szO.LIZJ(diyCardList);
            String cardName = onLocateGiftRequestReceived.getLocateGiftInfo().getCardName();
            Iterator it = listLIZJ.iterator();
            int i = 0;
            while (true) {
                if (it.hasNext()) {
                    DIYGiftCardInfo dIYGiftCardInfo = (DIYGiftCardInfo) AbstractC1652570szs.LIZIZ(((GiftDIYCardItem) it.next()).getDiyCardInfo());
                    String cardName2 = dIYGiftCardInfo.getCardName();
                    if (cardName2 != null && cardName2.length() != 0 && Intrinsics.areEqual(dIYGiftCardInfo.getCardName(), cardName) && C1649480sut.LIZJ(dIYGiftCardInfo)) {
                        break;
                    } else {
                        i++;
                    }
                } else {
                    i = -1;
                    break;
                }
            }
            Integer numValueOf = Integer.valueOf(i);
            if (numValueOf.intValue() >= 0) {
                int iIntValue = numValueOf.intValue();
                LJJJJIZL(c1651970syu, giftDIYViewState, iIntValue, DIYCardSelectType.CARD_NAME_SELECT);
                C1651970syu.LJIIIZ(giftDIYViewState.getSelectedPosition(), Integer.valueOf(iIntValue));
                return;
            }
            return;
        }
        this.H = onLocateGiftRequestReceived.getLocateGiftInfo().getCardName();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final void LJJI(C21102717bK c21102717bK, MVIState mVIState, InterfaceC289520BGh action) {
        InterfaceC21117017dd interfaceC21117017dd;
        AbstractC21117617dj abstractC21117617dj;
        DIYGiftToolbarInfo diyGiftToolbarInfo;
        DIYPageEnterButton button;
        String defaultPattern;
        String str;
        IText text;
        boolean z;
        GiftDIYViewState state = (GiftDIYViewState) mVIState;
        Intrinsics.checkNotNullParameter(c21102717bK, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(action, "action");
        if (!C1646450sq0.LJII().LIZLLL()) {
            DIYGiftToolbarInfo diyGiftToolbarInfo2 = null;
            if (action instanceof ClickCustomDIYButton) {
                Object obj = (FlexModel) C21248617yr.LIZLLL(IGift.class);
                C21248617yr.LIZLLL(IBaseUser.class);
                C21108117cC c21108117cCLIZ = c21102717bK.LIZ();
                Object obj2 = 0;
                interfaceC21117017dd = (InterfaceC21117017dd) c21108117cCLIZ.LIZ(c21108117cCLIZ.LIZIZ(c21108117cCLIZ.LIZJ(GiftPanelState.class), AFLambdaS402S0000000_43.get$arr$(149)), AFLambdaS402S0000000_43.get$arr$(150)).LIZ.invoke();
                if (interfaceC21117017dd != null) {
                    abstractC21117617dj = (AbstractC21117617dj) interfaceC21117017dd;
                    try {
                        Object objLIZJ = ((AbstractC21117617dj) interfaceC21117017dd).LIZJ();
                        int i = ((AbstractC21117617dj) interfaceC21117017dd).c;
                        Object obj3 = ((LinkedHashMap) c21102717bK.LIZLLL).get(interfaceC21117017dd);
                        if (obj3 != null) {
                            obj2 = obj3;
                        }
                        if (i > ((Number) obj2).intValue()) {
                            z = true;
                        } else {
                            z = false;
                        }
                        C21102117bE c21102117bE = C21102117bE.LIZ;
                        c21102117bE.getClass();
                        InterfaceC21102317bG businessState = ((GiftVerticalState) objLIZJ).toBusinessState((AbstractC1652270szO) c21102117bE);
                        if ((businessState instanceof GiftListBusinessState.GiftSelected) && ((GiftListBusinessState.GiftSelected) businessState).getIconModel() != null) {
                            obj = ((GiftListBusinessState.GiftSelected) businessState).getIconModel().LIZ;
                        }
                        if (z) {
                            c21102717bK.LIZIZ();
                        }
                    } finally {
                    }
                }
                final IBaseUser iBaseUser = this.C.h;
                if (C21102117bE.LIZ != null) {
                    final String str2 = (String) AbstractC1652570szs.LIZIZ(state.getSchema());
                    final IGift iGift = (IGift) obj;
                    DataCenter dataCenter = this.x;
                    Boolean bool = Boolean.TRUE;
                    if (!Intrinsics.areEqual(dataCenter.get("data_is_portrait", (String) bool), bool)) {
                        C21198317qk.LIZ(R.string.__res_0x7f11955c, 0);
                    } else {
                        ArrayList arrayList = new ArrayList();
                        List<Long> assetIds = iGift.getAssetIds();
                        if (assetIds == null) {
                            assetIds = new ArrayList<>();
                        }
                        arrayList.addAll(assetIds);
                        C1640880sh1.LIZ(this.w, arrayList, new InterfaceC1640890sh2() { // from class: X.0sye
                            @Override // X.InterfaceC1640890sh2
                            public final void LIZJ(boolean z2) {
                            }

                            @Override // X.InterfaceC1640890sh2
                            public final void LIZIZ(List<C1640270sg2> assetsResult) {
                                Intrinsics.checkNotNullParameter(assetsResult, "assetsResult");
                                C21223317um.LIZ("DIYGiftWidget", "cancel download asset");
                            }

                            @Override // X.InterfaceC1640890sh2
                            public final void onFailed(Throwable th) {
                                String message;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("download asset failed: ");
                                if (th != null) {
                                    message = th.getMessage();
                                } else {
                                    message = null;
                                }
                                sb.append(message);
                                C21223317um.LIZ("DIYGiftWidget", StringBuilderCache.release(sb));
                            }

                            @Override // X.InterfaceC1640890sh2
                            public final void onResult(List<C1640270sg2> assetsResult) throws JSONException {
                                long configId;
                                String str3;
                                Intrinsics.checkNotNullParameter(assetsResult, "assetsResult");
                                GiftExtraInfo giftExtraInfoLJIIJ = this.LIZ.A.LJIIJ(iGift.getId());
                                DIYGiftToolbarInfo diyGiftToolbarInfo3 = null;
                                if (giftExtraInfoLJIIJ != null) {
                                    diyGiftToolbarInfo3 = giftExtraInfoLJIIJ.getDiyGiftToolbarInfo();
                                }
                                C1641610siC c1641610siC = new C1641610siC(str2);
                                C1641610siC c1641610siCLIZLLL = c1641610siC.LIZLLL("url");
                                c1641610siCLIZLLL.LIZIZ("giftId", String.valueOf(iGift.getId()));
                                if (diyGiftToolbarInfo3 != null) {
                                    configId = diyGiftToolbarInfo3.getConfigId();
                                } else {
                                    configId = 0;
                                }
                                c1641610siCLIZLLL.LIZIZ("configId", String.valueOf(configId));
                                c1641610siCLIZLLL.LIZIZ("pageSource", "gift_panel");
                                c1641610siCLIZLLL.LIZIZ("toUserId", iBaseUser.getIdString());
                                c1641610siCLIZLLL.LIZIZ("secToUserId", iBaseUser.getSecUid());
                                if (!assetsResult.isEmpty()) {
                                    IGift iGift2 = iGift;
                                    JSONObject jSONObject = new JSONObject();
                                    int size = assetsResult.size();
                                    for (int i2 = 0; i2 < size; i2++) {
                                        if (assetsResult.get(i2).LIZ == iGift2.getPrimaryEffectId()) {
                                            StringBuilder sb = StringBuilderCache.get();
                                            sb.append("file://");
                                            sb.append(assetsResult.get(i2).LIZIZ);
                                            c1641610siCLIZLLL.LIZIZ("modelPath", StringBuilderCache.release(sb));
                                        }
                                        String strValueOf = String.valueOf(assetsResult.get(i2).LIZ);
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("file://");
                                        sb2.append(assetsResult.get(i2).LIZIZ);
                                        jSONObject.put(strValueOf, StringBuilderCache.release(sb2));
                                    }
                                    c1641610siCLIZLLL.LIZIZ("assetPath", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                                }
                                c1641610siCLIZLLL.LIZIZ("baseDiamond", String.valueOf(iGift.getDiamondCount()));
                                InterfaceC20938116ps interfaceC20938116ps = (InterfaceC20938116ps) C658270Pl8.LIZ(InterfaceC20938116ps.class);
                                c1641610siCLIZLLL.LIZIZ("liveType", interfaceC20938116ps.getLiveTypeForLog());
                                c1641610siCLIZLLL.LIZIZ("functionType", interfaceC20938116ps.getCurrentFunctionType());
                                c1641610siCLIZLLL.LIZIZ("functionType2", interfaceC20938116ps.getFunctionTypeForLog());
                                if (this.LIZ.y.isAnchor()) {
                                    str3 = "anchor";
                                } else {
                                    str3 = "guest";
                                }
                                c1641610siCLIZLLL.LIZIZ("userType", str3);
                                this.LIZ.LJJIIJZLJL(new ShowCustomDIYPage(c1641610siC.toString()));
                            }
                        }, 3, AssetDownloadPriority.OPEN_DIY_PAGE);
                    }
                    GiftExtraInfo giftExtraInfoLJIIJ = this.A.LJIIJ(iGift.getId());
                    if (giftExtraInfoLJIIJ != null) {
                        diyGiftToolbarInfo2 = giftExtraInfoLJIIJ.getDiyGiftToolbarInfo();
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    if (diyGiftToolbarInfo2 != null && (button = diyGiftToolbarInfo2.getButton()) != null) {
                        if (button.getLocked()) {
                            linkedHashMap.put("entrance_status", "locked");
                        } else {
                            linkedHashMap.put("entrance_status", "unlocked");
                        }
                        DIYPageEnterButton button2 = diyGiftToolbarInfo2.getButton();
                        if (button2 == null || (text = button2.getText()) == null || (defaultPattern = text.getDefaultPattern()) == null) {
                            defaultPattern = "";
                        }
                        linkedHashMap.put("show_info", defaultPattern);
                        if (this.y.isAnchor()) {
                            str = ProfileManager.VERSION;
                        } else {
                            str = "0";
                        }
                        linkedHashMap.put("is_anchor", str);
                    }
                    C1645770sou c1645770sou = this.u;
                    long id = iGift.getId();
                    c1645770sou.getClass();
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    linkedHashMap2.putAll(linkedHashMap);
                    linkedHashMap2.put("gift_id", String.valueOf(id));
                    linkedHashMap2.put("user_id", ((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).getCurrentUserId());
                    IRoom iRoomK6 = c1645770sou.g.k6();
                    linkedHashMap2.put("anchor_id", iRoomK6.getAnchorId());
                    linkedHashMap2.put("room_id", String.valueOf(iRoomK6.getRoomId()));
                    c1645770sou.LJIILIIL(linkedHashMap2);
                    c1645770sou.LJJLI("customize_entrance_click", linkedHashMap2, true);
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type com.bytedance.android.anya.ReadOnlyStateContext<STATE, *>");
                }
            }
            C21108117cC c21108117cCLIZ2 = c21102717bK.LIZ();
            interfaceC21117017dd = (InterfaceC21117017dd) c21108117cCLIZ2.LIZ(c21108117cCLIZ2.LIZIZ(c21108117cCLIZ2.LIZJ(GiftPanelState.class), AFLambdaS402S0000000_43.get$arr$(151)), AFLambdaS402S0000000_43.get$arr$(152)).LIZ.invoke();
            if (interfaceC21117017dd != null) {
                abstractC21117617dj = (AbstractC21117617dj) interfaceC21117017dd;
                try {
                    Object objLIZJ2 = ((AbstractC21117617dj) interfaceC21117017dd).LIZJ();
                    int i2 = ((AbstractC21117617dj) interfaceC21117017dd).c;
                    Object obj4 = ((LinkedHashMap) c21102717bK.LIZLLL).get(interfaceC21117017dd);
                    if (obj4 == null) {
                        obj4 = 0;
                    }
                    if (i2 > ((Number) obj4).intValue()) {
                        C21102117bE c21102117bE2 = C21102117bE.LIZ;
                        GiftVerticalState giftVerticalState = (GiftVerticalState) objLIZJ2;
                        c21102117bE2.getClass();
                        InterfaceC21102317bG businessState2 = giftVerticalState.toBusinessState((AbstractC1652270szO) c21102117bE2);
                        if ((businessState2 instanceof GiftListBusinessState.GiftSelected) && ((GiftListBusinessState.GiftSelected) businessState2).getIconModel() != null) {
                            this.f6507J = ((Number) AbstractC1652570szs.LIZIZ(((PagerListData) AbstractC1652270szO.LIZLLL(giftVerticalState.getPanelList(), ((GiftListBusinessState.GiftSelected) businessState2).getSelectedPagePosition())).getTabType())).intValue();
                            C1651970syu<STATE> c1651970syu = c21102717bK.LJI;
                            IGift iGift2 = ((GiftListBusinessState.GiftSelected) businessState2).getIconModel().LIZ;
                            if (this.F != iGift2.getId()) {
                                this.F = iGift2.getId();
                                C1651970syu.LJIIIZ(state.getOriginId(), Long.valueOf(iGift2.getId()));
                                this.G = iGift2;
                                GiftExtraInfo giftExtraInfoLJIIJ2 = this.A.LJIIJ(iGift2.getId());
                                if (giftExtraInfoLJIIJ2 != null && (diyGiftToolbarInfo = giftExtraInfoLJIIJ2.getDiyGiftToolbarInfo()) != null) {
                                    LJJJJI(c1651970syu, iGift2, state, diyGiftToolbarInfo, false);
                                }
                            }
                        } else {
                            C1651970syu.LJIIIZ(state.getSchema(), "");
                            C1651970syu.LJ(state.getDiyCardList());
                            C1651970syu.LJIIIZ(state.getOriginId(), 0L);
                            C1651970syu.LJIIIZ(state.getButtonText(), (FlexModel) C21248617yr.LIZLLL(IText.class));
                            C1651970syu.LJIIIZ(state.getButtonVisibility(), Boolean.FALSE);
                            C1651970syu.LJIIIZ(state.getSelectedPosition(), -1);
                            this.F = -1L;
                            this.f6507J = -1;
                        }
                        c21102717bK.LIZIZ();
                    }
                } finally {
                }
            }
        }
    }

    public final void LJJJJJ(C1651970syu<GiftDIYViewState> c1651970syu, GiftDIYViewState giftDIYViewState, IGift iGift, IGiftMarketingInfo iGiftMarketingInfo) {
        GiftExtraInfo giftExtraInfoLJIIJ;
        if (iGift != null && iGiftMarketingInfo != null) {
            GiftExtraRepo giftExtraRepo = this.A;
            if (giftExtraRepo != null) {
                giftExtraInfoLJIIJ = giftExtraRepo.LJIIJ(iGift.getId());
            } else {
                giftExtraInfoLJIIJ = null;
            }
            if (C1651550syE.LJ(iGiftMarketingInfo) && giftExtraInfoLJIIJ != null && iGiftMarketingInfo.getBuffMergeType() == IGiftMarketingInfo.BuffMergeType.Both.getValue() && giftExtraInfoLJIIJ.getDiyGiftToolbarInfo() != null) {
                Map mapLIZIZ = C1651550syE.LIZIZ(iGift, iGiftMarketingInfo, null, null, null, null);
                InterfaceC21118517ds<GiftDIYViewState, Map<String, Object>> giftMarketingInfo = giftDIYViewState.getGiftMarketingInfo();
                c1651970syu.getClass();
                C1651970syu.LJIIIZ(giftMarketingInfo, mapLIZIZ);
                return;
            }
            InterfaceC21118517ds<GiftDIYViewState, Map<String, Object>> giftMarketingInfo2 = giftDIYViewState.getGiftMarketingInfo();
            Map mapEmptyMap = MapsKt__MapsKt.emptyMap();
            c1651970syu.getClass();
            C1651970syu.LJIIIZ(giftMarketingInfo2, mapEmptyMap);
        }
    }

    public final void LJJJJIZL(C1651970syu<GiftDIYViewState> c1651970syu, GiftDIYViewState giftDIYViewState, int i, DIYCardSelectType dIYCardSelectType) {
        LJJIJLIJ(c1651970syu, giftDIYViewState);
        AbstractC21117617dj abstractC21117617dj = (AbstractC21117617dj) giftDIYViewState.getDiyCardList();
        MVIState mVIState = (MVIState) ((List) abstractC21117617dj.LIZJ()).get(i);
        try {
            new C1651970syu(0);
            GiftDIYCardItem giftDIYCardItem = (GiftDIYCardItem) mVIState;
            C1651970syu.LJIIIZ(giftDIYCardItem.getSelected(), Boolean.TRUE);
            C1651970syu.LJIIIZ(giftDIYCardItem.getSelectType(), dIYCardSelectType);
            C1651970syu.LJIIIZ(giftDIYCardItem.getShowRemindDot(), Boolean.FALSE);
            LJJJJJL((DIYGiftCardInfo) AbstractC1652570szs.LIZIZ(giftDIYCardItem.getDiyCardInfo()));
            C1651970syu.LJIIIZ(giftDIYViewState.getSelectedPosition(), Integer.valueOf(i));
            this.v.LIZLLL(dIYCardSelectType.ordinal());
        } finally {
            if (!mVIState.modifiedProperties.isEmpty()) {
                ((C21120317eA) abstractC21117617dj.LIZJ()).LJ(i);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:72:0x020b, code lost:
    
        r15 = r9.iterator();
        r14 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0214, code lost:
    
        if (r15.hasNext() == false) goto L295;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0216, code lost:
    
        r11 = r14 + 1;
        r2 = ((com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo) r15.next()).getLockInfo();
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0222, code lost:
    
        if (r2 == null) goto L297;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x022e, code lost:
    
        if (r2.getLockStatus() != com.bytedance.android.livesdk.gift.model.CardLockInfo.Companion.LockStatus.UNLOCKED.getV()) goto L298;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0230, code lost:
    
        r1 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0231, code lost:
    
        r14 = r38.z.getJumpSchema();
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x023b, code lost:
    
        if (r14.length() <= 0) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x023d, code lost:
    
        r11 = (X.InterfaceC824070WEg) X.C1486800ogV.LIZ(X.InterfaceC824070WEg.class);
        r4 = X.C1621630sBy.LJI();
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, "getContext(...)");
        r11.S(r4, r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x02a4, code lost:
    
        r14 = r11;
     */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0354  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0436  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x048d  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x010d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJI(X.C1651970syu<com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftDIYViewState> r39, com.bytedance.android.livesdk.gift.model.IGift r40, com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftDIYViewState r41, com.bytedance.android.livesdk.gift.model.DIYGiftToolbarInfo r42, boolean r43) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1919
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.business.dialog.v3.viewModel.topViewModel.GiftMVIDIYTopViewModel.LJJJJI(X.0syu, com.bytedance.android.livesdk.gift.model.IGift, com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftDIYViewState, com.bytedance.android.livesdk.gift.model.DIYGiftToolbarInfo, boolean):void");
    }

    public final void LJJIJIL(int i, ArrayList<DIYGiftCardInfo> arrayList, IGift iGift, List<DIYGiftCardInfo> list, boolean z, boolean z2) {
        String str;
        String str2;
        for (DIYGiftCardInfo dIYGiftCardInfo : CollectionsKt___CollectionsKt.take(arrayList, i)) {
            ArrayList arrayList2 = (ArrayList) list;
            arrayList2.add(dIYGiftCardInfo);
            Map<String, String> mapLJJIL = LJJIL(dIYGiftCardInfo);
            if (!LJJJ() || z2) {
                C1645770sou c1645770sou = this.u;
                long id = iGift.getId();
                int diamondCount = iGift.getDiamondCount();
                int size = arrayList2.size();
                long totalDiamonds = dIYGiftCardInfo.getTotalDiamonds();
                List customizeItem = LJJIZ(C1651930syq.LJFF(dIYGiftCardInfo));
                String cardName = dIYGiftCardInfo.getCardName();
                if (cardName == null) {
                    cardName = "";
                }
                String labelText = dIYGiftCardInfo.getLabelText();
                c1645770sou.getClass();
                Intrinsics.checkNotNullParameter(customizeItem, "customizeItem");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.putAll(mapLJJIL);
                IRoom iRoomK6 = c1645770sou.g.k6();
                linkedHashMap.put("anchor_id", iRoomK6.getAnchorId());
                linkedHashMap.put("room_id", String.valueOf(iRoomK6.getRoomId()));
                linkedHashMap.put("user_id", ((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).getCurrentUserId());
                linkedHashMap.put("gift_id", String.valueOf(id));
                linkedHashMap.put("price", String.valueOf(diamondCount));
                if (z) {
                    str = "recommend";
                } else {
                    str = "lately_setting";
                }
                linkedHashMap.put("card_type", str);
                linkedHashMap.put("card_location", String.valueOf(size));
                linkedHashMap.put("customize_item", GsonProtectorUtils.toJson(GsonHelper.get(), customizeItem));
                linkedHashMap.put("customize_price", String.valueOf(totalDiamonds));
                linkedHashMap.put("card_name", cardName);
                if (labelText != null && labelText.length() != 0) {
                    str2 = "countdown";
                } else {
                    str2 = "null";
                }
                linkedHashMap.put("tag_type", str2);
                c1645770sou.LJIILIIL(linkedHashMap);
                c1645770sou.LJJLI("customize_gift_buff_show", linkedHashMap, true);
            }
        }
    }

    public GiftMVIDIYTopViewModel(C1645770sou giftPanelLogService, GiftLogService giftLogService, AssetsService assertService, DataCenter dataCenter, InterfaceC1642330sjM roomDataService, LocateGiftInfo locateGiftInfo, GiftExtraRepo giftExtraRepo, C1649750svK giftDIYService, C1649250suW receiverService, GiftMVIMarketingUseCase giftMarketingUseCase, GiftDialogStateDataStore giftDialogStateDataStore) {
        Intrinsics.checkNotNullParameter(giftPanelLogService, "giftPanelLogService");
        Intrinsics.checkNotNullParameter(giftLogService, "giftLogService");
        Intrinsics.checkNotNullParameter(assertService, "assertService");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        Intrinsics.checkNotNullParameter(locateGiftInfo, "locateGiftInfo");
        Intrinsics.checkNotNullParameter(giftExtraRepo, "giftExtraRepo");
        Intrinsics.checkNotNullParameter(giftDIYService, "giftDIYService");
        Intrinsics.checkNotNullParameter(receiverService, "receiverService");
        Intrinsics.checkNotNullParameter(giftMarketingUseCase, "giftMarketingUseCase");
        Intrinsics.checkNotNullParameter(giftDialogStateDataStore, "giftDialogStateDataStore");
        this.u = giftPanelLogService;
        this.v = giftLogService;
        this.w = assertService;
        this.x = dataCenter;
        this.y = roomDataService;
        this.z = locateGiftInfo;
        this.A = giftExtraRepo;
        this.B = giftDIYService;
        this.C = receiverService;
        this.D = giftMarketingUseCase;
        this.E = giftDialogStateDataStore;
        this.F = -1L;
        this.G = (IGift) ((FlexModel) C21248617yr.LIZLLL(IGift.class));
        this.H = "";
        this.I = C1652140szB.LIZ();
        this.K = SetsKt__SetsKt.setOf((Object[]) new BaseMVIDataStore[]{giftMarketingUseCase, giftDialogStateDataStore});
        this.L = new ArrayList<>();
    }
}
