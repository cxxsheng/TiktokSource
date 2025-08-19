package X;

import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.sdk.relations.core.SortWeightRelationModel;
import com.ss.android.ugc.aweme.im.selectpanel.filters.RelationFilterParams;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0y02, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1844870y02 extends AbstractC1495040otn implements InterfaceC1845390y0s {
    public CompletionBlock<InterfaceC1495030otm> d;
    public final HashMap<String, InterfaceC1495060otp> e = new HashMap<>();
    public long f;

    @Override // X.InterfaceC1845390y0s
    public final void D2(Throwable it) {
        Intrinsics.checkNotNullParameter(it, "it");
        IMLog.e("doSearch  error ", it);
        CompletionBlock<InterfaceC1495030otm> completionBlock = this.d;
        if (completionBlock != null) {
            CompletionBlock.DefaultImpls.onFailure$default(completionBlock, 0, "doSearch fts query error", null, 4, null);
        }
        C553401yz.LIZ(2, this.a, System.currentTimeMillis() - this.f, null, it.getMessage(), null);
    }

    @Override // X.InterfaceC1845390y0s
    public final void LLI(String keyword, List list) {
        InterfaceC1844880y03 interfaceC1844880y03;
        List<String> urlList;
        String str;
        List<String> urlList2;
        String str2;
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            IMContact iMContact = (IMContact) obj;
            if (!(iMContact instanceof IMConversation) || ((IMConversation) iMContact).isSocialGroup()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            IMContact iMContact2 = (IMContact) it.next();
            String str3 = "";
            if (iMContact2 instanceof IMUser) {
                String strLJIILL = C1729700v0H.LJIILL(iMContact2, true, "contact.name", null);
                interfaceC1844880y03 = (InterfaceC1844880y03) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC1844880y03.class));
                IMUser iMUser = (IMUser) iMContact2;
                interfaceC1844880y03.setUid(iMUser.getUid());
                interfaceC1844880y03.setSecUid(iMUser.getSecUid());
                UrlModel avatarThumb = iMUser.getAvatarThumb();
                if (avatarThumb != null && (urlList2 = avatarThumb.getUrlList()) != null && (str2 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList2)) != null) {
                    str3 = str2;
                }
                interfaceC1844880y03.setAvatar(str3);
                interfaceC1844880y03.setName(strLJIILL);
                interfaceC1844880y03.setFollowStatus(Integer.valueOf(iMUser.getFollowStatus()));
                interfaceC1844880y03.setType(0);
            } else if (iMContact2 instanceof IMConversation) {
                interfaceC1844880y03 = (InterfaceC1844880y03) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC1844880y03.class));
                IMConversation iMConversation = (IMConversation) iMContact2;
                UrlModel conversationAvatar = iMConversation.getConversationAvatar();
                if (conversationAvatar != null && (urlList = conversationAvatar.getUrlList()) != null && (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList)) != null) {
                    str3 = str;
                }
                interfaceC1844880y03.setAvatar(str3);
                interfaceC1844880y03.setName(iMConversation.getConversationName());
                interfaceC1844880y03.setConversationId(iMConversation.getConversationId());
                interfaceC1844880y03.setType(1);
            } else {
                interfaceC1844880y03 = (InterfaceC1844880y03) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC1844880y03.class));
                interfaceC1844880y03.setAvatar("");
                interfaceC1844880y03.setName("");
                interfaceC1844880y03.setType(-1);
            }
            arrayList2.add(interfaceC1844880y03);
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            Number type = ((InterfaceC1844880y03) next).getType();
            if (type != null && type.intValue() >= 0) {
                arrayList3.add(next);
            }
        }
        InterfaceC1495030otm interfaceC1495030otm = (InterfaceC1495030otm) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC1495030otm.class));
        interfaceC1495030otm.setData(arrayList3);
        CompletionBlock<InterfaceC1495030otm> completionBlock = this.d;
        if (completionBlock != null) {
            CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, interfaceC1495030otm, null, 2, null);
        }
        this.e.remove(keyword);
        C553401yz.LIZ(1, this.a, System.currentTimeMillis() - this.f, null, null, null);
    }

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
        InterfaceC1495060otp params = (InterfaceC1495060otp) xBaseParamModel;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        this.f = System.currentTimeMillis();
        String keyword = params.getKeyword();
        if (keyword != null && keyword.length() != 0 && params.getType() != null) {
            String keyword2 = params.getKeyword();
            this.d = callback;
            this.e.put(keyword2, params);
            String enterFrom = params.getEnterFrom();
            RelationFilterParams relationFilterParams = new RelationFilterParams(5, false);
            relationFilterParams.LJI = true;
            relationFilterParams.LJIIIZ = false;
            relationFilterParams.LJIILL = 24;
            relationFilterParams.LJIIIIZZ = true;
            relationFilterParams.LJIIZILJ = true;
            SortWeightRelationModel sortWeightRelationModel = new SortWeightRelationModel(enterFrom, relationFilterParams);
            sortWeightRelationModel.k = this;
            sortWeightRelationModel.search(keyword2);
            return;
        }
        CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "params invalid", null, 4, null);
        C553401yz.LIZ(1, this.a, System.currentTimeMillis() - this.f, String.valueOf(params.toJSON()), "params invalid", null);
    }
}
