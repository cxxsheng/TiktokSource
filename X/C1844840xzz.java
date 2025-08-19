package X;

import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.utils.XBridgeResultModelArguments;
import com.bytedance.scene.Scene;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImJsBridgeGetRelationSetting;
import com.ss.android.ugc.aweme.im.sdk.relations.core.SortWeightRelationModel;
import com.ss.android.ugc.aweme.im.selectpanel.filters.RelationFilterParams;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xzz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1844840xzz extends AbstractC1495010otk implements InterfaceC1845330y0m<IMContact> {
    public CompletionBlock<InterfaceC1494990oti> d;
    public int e = UserPublishActiveness.INVALID_VALUE;
    public String f;
    public long g;
    public int h;
    public Set<String> i;
    public int j;

    @Override // X.InterfaceC1845330y0m
    public final void d6(Throwable t2) {
        Intrinsics.checkNotNullParameter(t2, "t");
    }

    @Override // X.InterfaceC1845330y0m
    public final void onLoadError(Throwable t2) {
        Intrinsics.checkNotNullParameter(t2, "t");
        C553401yz.LIZ(1, this.a, System.currentTimeMillis() - this.g, null, t2.getMessage(), null);
        CompletionBlock<InterfaceC1494990oti> completionBlock = this.d;
        if (completionBlock != null) {
            String message = t2.getMessage();
            if (message == null) {
                message = "";
            }
            CompletionBlock.DefaultImpls.onFailure$default(completionBlock, 0, message, null, 4, null);
        }
    }

    public final boolean LIZJ(IMContact iMContact) {
        Set<String> set;
        IMContact iMContact2;
        IMContact iMContact3 = null;
        if (this.h == 0) {
            if (!(iMContact instanceof IMConversation)) {
                iMContact2 = null;
            } else {
                iMContact2 = iMContact;
            }
            IMConversation iMConversation = (IMConversation) iMContact2;
            if (iMConversation != null && iMConversation.isGroupChat()) {
                return false;
            }
        }
        if (this.h == 1) {
            if (iMContact instanceof IMConversation) {
                iMContact3 = iMContact;
            }
            IMConversation iMConversation2 = (IMConversation) iMContact3;
            if (iMConversation2 == null || !iMConversation2.isGroupChat()) {
                return false;
            }
        }
        if (iMContact instanceof IMConversation) {
            IMConversation iMConversation3 = (IMConversation) iMContact;
            if (iMConversation3.isGroupChat() && (((set = this.i) != null && set.contains(iMConversation3.getNewGroupType())) || iMConversation3.getConversationMemberCount() < this.j)) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static InterfaceC1844850y00 LIZLLL(IMContact iMContact) {
        String str;
        List<String> urlList;
        List<String> urlList2;
        String str2;
        String str3 = "";
        if (iMContact instanceof IMUser) {
            String strLJIILL = C1729700v0H.LJIILL(iMContact, true, "contact.name", null);
            InterfaceC1844850y00 interfaceC1844850y00 = (InterfaceC1844850y00) XBridgeResultModelArguments.INSTANCE.createModel(InterfaceC1844850y00.class);
            IMUser iMUser = (IMUser) iMContact;
            String secUid = iMUser.getSecUid();
            if (secUid == null) {
                secUid = "";
            }
            interfaceC1844850y00.setSecUid(secUid);
            String uid = iMUser.getUid();
            if (uid == null) {
                uid = "";
            }
            interfaceC1844850y00.setUid(uid);
            UrlModel displayAvatar = iMUser.getDisplayAvatar();
            if (displayAvatar != null && (urlList2 = displayAvatar.getUrlList()) != null && (str2 = urlList2.get(0)) != null) {
                str3 = str2;
            }
            interfaceC1844850y00.setAvatar(str3);
            interfaceC1844850y00.setName(strLJIILL);
            interfaceC1844850y00.setFollowStatus(Integer.valueOf(iMUser.getFollowStatus()));
            interfaceC1844850y00.setType(0);
            interfaceC1844850y00.setGender(PlatformAbility.LIZIZ.getRelation().LJJI((InterfaceC375520Eh9) iMContact, true, true, false));
            return interfaceC1844850y00;
        }
        if (iMContact instanceof IMConversation) {
            InterfaceC1844850y00 interfaceC1844850y002 = (InterfaceC1844850y00) XBridgeResultModelArguments.INSTANCE.createModel(InterfaceC1844850y00.class);
            IMConversation iMConversation = (IMConversation) iMContact;
            UrlModel displayAvatar2 = iMConversation.getDisplayAvatar();
            if (displayAvatar2 == null || (urlList = displayAvatar2.getUrlList()) == null || (str = urlList.get(0)) == null) {
                str = "";
            }
            interfaceC1844850y002.setAvatar(str);
            String conversationName = iMConversation.getConversationName();
            if (conversationName == null) {
                conversationName = "";
            }
            interfaceC1844850y002.setName(conversationName);
            String conversationId = iMConversation.getConversationId();
            if (conversationId != null) {
                str3 = conversationId;
            }
            interfaceC1844850y002.setConversationId(str3);
            interfaceC1844850y002.setType(1);
            return interfaceC1844850y002;
        }
        InterfaceC1844850y00 interfaceC1844850y003 = (InterfaceC1844850y00) XBridgeResultModelArguments.INSTANCE.createModel(InterfaceC1844850y00.class);
        interfaceC1844850y003.setType(-1);
        return interfaceC1844850y003;
    }

    @Override // X.InterfaceC1845330y0m
    public final void Dh(List<IMContact> list, boolean z) {
        Intrinsics.checkNotNullParameter(list, "list");
    }

    @Override // X.InterfaceC1845330y0m
    public final void CO(List<IMContact> list, boolean z) {
        ArrayList arrayList;
        boolean z2;
        boolean z3;
        Intrinsics.checkNotNullParameter(list, "list");
        String curUserId = PlatformAbility.LIZIZ.getAccount().getCurUserId();
        if (Intrinsics.areEqual(this.f, "morning")) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Set<String> setLJIJJ = IMInternalProxy.get().getContactService().LJIJJ();
            if (setLJIJJ != null) {
                Iterator<T> it = setLJIJJ.iterator();
                while (it.hasNext()) {
                    linkedHashMap.put(it.next(), null);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            int i = 0;
            for (Object obj : list) {
                IMContact iMContact = (IMContact) obj;
                if (i < this.e && (iMContact instanceof IMUser)) {
                    IMUser iMUser = (IMUser) iMContact;
                    if (!Intrinsics.areEqual(iMUser.getUid(), curUserId) && iMUser.getFollowStatus() == 2 && !C1754140vdh.LIZJ(iMUser.getSecUid())) {
                        i++;
                        if (CollectionsKt___CollectionsKt.contains(linkedHashMap.keySet(), iMUser.getSecUid())) {
                            String secUid = iMUser.getSecUid();
                            Intrinsics.checkNotNull(secUid);
                            linkedHashMap.put(secUid, iMContact);
                        } else {
                            arrayList3.add(obj);
                        }
                    }
                }
            }
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                if (entry.getValue() != null) {
                    Object value = entry.getValue();
                    Intrinsics.checkNotNull(value);
                    arrayList2.add(value);
                }
            }
            arrayList2.addAll(arrayList3);
            ArrayList arrayList4 = new ArrayList();
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                Object next = it2.next();
                if (LIZJ((IMContact) next)) {
                    arrayList4.add(next);
                }
            }
            ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList4, 10));
            Iterator it3 = arrayList4.iterator();
            while (it3.hasNext()) {
                arrayList5.add(LIZLLL((IMContact) it3.next()));
            }
            arrayList = new ArrayList();
            Iterator it4 = arrayList5.iterator();
            while (it4.hasNext()) {
                Object next2 = it4.next();
                Number type = ((InterfaceC1844850y00) next2).getType();
                if (type != null && type.intValue() >= 0) {
                    arrayList.add(next2);
                }
            }
        } else {
            ArrayList arrayList6 = new ArrayList();
            int i2 = 0;
            for (Object obj2 : list) {
                IMContact iMContact2 = (IMContact) obj2;
                if (i2 < this.e && (iMContact2 instanceof IMUser) && !Intrinsics.areEqual(((IMUser) iMContact2).getUid(), curUserId) && (!Intrinsics.areEqual(this.f, "exchange_answer") || !Intrinsics.areEqual(C1754140vdh.LIZ("exchange_answer_reverse_receiver", iMContact2.getSecUid()), Boolean.TRUE))) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (Intrinsics.areEqual(this.f, "exchange_answer")) {
                    if (iMContact2 instanceof IMConversation) {
                        IMConversation iMConversation = (IMConversation) iMContact2;
                        if (iMConversation.isSocialGroup()) {
                            iMConversation.getGroupType();
                            z3 = true;
                        }
                    }
                    z3 = false;
                } else {
                    z3 = true;
                }
                if (LIZJ(iMContact2)) {
                    int i3 = this.h;
                    if (i3 != 0) {
                        if (i3 == 1) {
                            z2 = z3;
                        } else if (z2 || z3) {
                            i2++;
                            arrayList6.add(obj2);
                        }
                    }
                    if (z2) {
                        i2++;
                        arrayList6.add(obj2);
                    }
                }
            }
            ArrayList arrayList7 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList6, 10));
            Iterator it5 = arrayList6.iterator();
            while (it5.hasNext()) {
                arrayList7.add(LIZLLL((IMContact) it5.next()));
            }
            arrayList = new ArrayList();
            Iterator it6 = arrayList7.iterator();
            while (it6.hasNext()) {
                Object next3 = it6.next();
                Number type2 = ((InterfaceC1844850y00) next3).getType();
                if (type2 != null && type2.intValue() >= 0) {
                    arrayList.add(next3);
                }
            }
        }
        InterfaceC1494990oti interfaceC1494990oti = (InterfaceC1494990oti) XBridgeResultModelArguments.INSTANCE.createModel(InterfaceC1494990oti.class);
        interfaceC1494990oti.setData(arrayList);
        C553401yz.LIZ(0, this.a, System.currentTimeMillis() - this.g, null, null, null);
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJIJJLI(System.currentTimeMillis() - this.g, "duration");
        c1849320y7D.LJJIFFI(Scene.SCENE_SERVICE, "get_relation_list");
        C1866710yZG.LJFF("im_jsb_duration", c1849320y7D.builder());
        CompletionBlock<InterfaceC1494990oti> completionBlock = this.d;
        if (completionBlock != null) {
            CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, interfaceC1494990oti, null, 2, null);
        }
    }

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
        int iIntValue;
        int iIntValue2;
        Set<String> set;
        int iIntValue3;
        InterfaceC1495020otl params = (InterfaceC1495020otl) xBaseParamModel;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        if (!((Boolean) ImJsBridgeGetRelationSetting.LIZ.getValue()).booleanValue()) {
            CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "im_jsbridge_get_relation_list setting is not open", null, 4, null);
        }
        this.g = System.currentTimeMillis();
        this.d = callback;
        Number count = params.getCount();
        if (count != null) {
            iIntValue = count.intValue();
        } else {
            iIntValue = UserPublishActiveness.INVALID_VALUE;
        }
        this.e = iIntValue;
        this.f = params.getSceneType();
        String enterFrom = params.getEnterFrom();
        if (enterFrom == null) {
            enterFrom = "";
        }
        String str = C1848800y6N.LIZ;
        int i = this.e;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("count", String.valueOf(i));
        linkedHashMap.put("enter_from", enterFrom);
        C1866710yZG.LJFF("get_relation_list", linkedHashMap);
        if (Intrinsics.areEqual(this.f, "exchange_answer")) {
            iIntValue2 = 2;
        } else {
            iIntValue2 = params.getDataType().intValue();
        }
        this.h = iIntValue2;
        List<Number> blockGroupList = params.getBlockGroupList();
        if (blockGroupList != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(blockGroupList, 10));
            Iterator<T> it = blockGroupList.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().toString());
            }
            set = CollectionsKt___CollectionsKt.toSet(arrayList);
        } else {
            set = null;
        }
        this.i = set;
        Number groupMinCount = params.getGroupMinCount();
        if (groupMinCount != null) {
            iIntValue3 = groupMinCount.intValue();
        } else {
            iIntValue3 = this.j;
        }
        this.j = iIntValue3;
        RelationFilterParams relationFilterParams = new RelationFilterParams(5, false);
        relationFilterParams.LJI = true;
        relationFilterParams.LJIIIZ = false;
        relationFilterParams.LJIILL = 0;
        relationFilterParams.LJIIIIZZ = true;
        relationFilterParams.LJIIZILJ = true;
        relationFilterParams.LJIIJJI = "jsb_get_relation";
        SortWeightRelationModel sortWeightRelationModel = new SortWeightRelationModel(enterFrom, relationFilterParams);
        sortWeightRelationModel.c = this;
        sortWeightRelationModel.LJII();
    }
}
