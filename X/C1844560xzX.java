package X;

import android.os.SystemClock;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.core.proto.ConversationType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.im.infra.utils.IMExtKt;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.business.backpack.ImSpCreateGroupNoConversationDaysSetting;
import com.ss.android.ugc.aweme.im.business.huolongguo.settings.HuolongguoTaskEnterGroupConfig;
import com.ss.android.ugc.aweme.im.business.huolongguo.settings.HuolongguoTaskGroupPanelConfig;
import com.ss.android.ugc.aweme.im.business.huolongguo.settings.IMTaskEnterGroupSettings;
import com.ss.android.ugc.aweme.im.sdk.relations.core.SortWeightRelationModel;
import com.ss.android.ugc.aweme.im.selectpanel.filters.RelationFilterParams;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import defpackage.z;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xzX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1844560xzX extends z {
    public final HashMap<String, CompletionBlock<InterfaceC1844590xza>> d = new HashMap<>();
    public final HashMap<String, List<String>> e = new HashMap<>();
    public final HashMap<String, Long> f = new HashMap<>();

    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
        final InterfaceC1844580xzZ params = (InterfaceC1844580xzZ) xBaseParamModel;
        Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("imGetRelationListByTaskType, handle sceneType=");
        sb.append(params.getSceneType());
        sb.append(", onlyGroup=");
        sb.append(params.getOnlyGroup());
        IMLog.i(StringBuilderCache.release(sb));
        for (String str : params.getTaskTypes()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("imGetRelationListByTaskType, handle taskType=");
            sb2.append(str);
            IMLog.i(StringBuilderCache.release(sb2));
        }
        final String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        params.getSceneType();
        this.d.put(string, callback);
        this.e.put(string, params.getTaskTypes());
        this.f.put(string, Long.valueOf(SystemClock.currentThreadTimeMillis()));
        boolean zAreEqual = false;
        RelationFilterParams relationFilterParams = new RelationFilterParams(5, false);
        relationFilterParams.LJI = true;
        relationFilterParams.LJIIIIZZ = true;
        relationFilterParams.LJIIZILJ = true;
        relationFilterParams.LJIJI = true;
        relationFilterParams.LJIJ = false;
        relationFilterParams.LJIILL = 0;
        relationFilterParams.LJ = params.getOnlyGroup();
        relationFilterParams.LJJIIJ = true;
        relationFilterParams.LIZJ = true;
        HuolongguoTaskEnterGroupConfig huolongguoTaskEnterGroupConfigLIZ = IMTaskEnterGroupSettings.LIZ();
        if (huolongguoTaskEnterGroupConfigLIZ != null) {
            zAreEqual = Intrinsics.areEqual(huolongguoTaskEnterGroupConfigLIZ.getPanelListOptimization(), Boolean.TRUE);
        }
        relationFilterParams.LIZLLL = zAreEqual;
        SortWeightRelationModel sortWeightRelationModel = new SortWeightRelationModel(params.getSceneType(), relationFilterParams);
        sortWeightRelationModel.c = new InterfaceC1845330y0m<IMContact>() { // from class: X.0xzY
            @Override // X.InterfaceC1845330y0m
            public final void d6(Throwable t2) {
                Intrinsics.checkNotNullParameter(t2, "t");
            }

            @Override // X.InterfaceC1845330y0m
            public final void onLoadError(Throwable t2) {
                long jLongValue;
                Intrinsics.checkNotNullParameter(t2, "t");
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("imGetRelationListByTaskType, onLoadError sceneType=");
                sb3.append(params.getSceneType());
                sb3.append(", onlyGroup=");
                sb3.append(params.getOnlyGroup());
                sb3.append(", tips=");
                sb3.append(t2.getMessage());
                IMLog.i(StringBuilderCache.release(sb3));
                String str2 = this.a.a;
                String message = t2.getMessage();
                long jCurrentTimeMillis = System.currentTimeMillis();
                Long l = this.a.f.get(string);
                if (l != null) {
                    jLongValue = l.longValue();
                } else {
                    jLongValue = 0;
                }
                C553401yz.LIZ(1, str2, jCurrentTimeMillis - jLongValue, null, message, null);
                CompletionBlock<InterfaceC1844590xza> completionBlockRemove = this.a.d.remove(string);
                if (completionBlockRemove != null) {
                    String message2 = t2.getMessage();
                    if (message2 == null) {
                        message2 = "";
                    }
                    CompletionBlock.DefaultImpls.onFailure$default(completionBlockRemove, 0, message2, null, 4, null);
                }
            }

            @Override // X.InterfaceC1845330y0m
            public final void Dh(List<IMContact> list, boolean z) {
                Intrinsics.checkNotNullParameter(list, "list");
            }

            @Override // X.InterfaceC1845330y0m
            public final void CO(List<IMContact> list, boolean z) {
                long jLongValue;
                Object next;
                InterfaceC1844600xzb interfaceC1844600xzb;
                String string2;
                ConversationCoreInfo coreInfo;
                String name;
                String cid;
                List<String> urlList;
                String str2;
                long jCurrentTimeMillis;
                boolean z2;
                Intrinsics.checkNotNullParameter(list, "list");
                String curUserId = PlatformAbility.LIZIZ.getAccount().getCurUserId();
                ArrayList arrayList = new ArrayList();
                List<String> list2 = this.a.e.get(string);
                if (list2 != null) {
                    C1844560xzX c1844560xzX = this.a;
                    InterfaceC1844580xzZ interfaceC1844580xzZ = params;
                    for (String str3 : list2) {
                        Iterator<T> it = list.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next = it.next();
                                IMContact iMContact = (IMContact) next;
                                if (iMContact instanceof IMUser) {
                                    if (!Intrinsics.areEqual(((IMUser) iMContact).getUid(), curUserId)) {
                                        break;
                                    }
                                } else if (iMContact instanceof IMConversation) {
                                    IMConversation iMConversation = (IMConversation) iMContact;
                                    c1844560xzX.getClass();
                                    if (str3 == null) {
                                        break;
                                    }
                                    HuolongguoTaskEnterGroupConfig huolongguoTaskEnterGroupConfig = IMTaskEnterGroupSettings.LIZ;
                                    HuolongguoTaskGroupPanelConfig huolongguoTaskGroupPanelConfigLIZJ = IMTaskEnterGroupSettings.LIZJ(IMExtKt.safeToLong(str3));
                                    Conversation conversationLJII = C1723450uqC.LIZ().LJII(iMConversation.getConversationId());
                                    if (conversationLJII != null) {
                                        Boolean panelTypePickTimePick = IMTaskEnterGroupSettings.LIZ().getPanelTypePickTimePick();
                                        if (panelTypePickTimePick != null && panelTypePickTimePick.booleanValue()) {
                                            jCurrentTimeMillis = C581710Mkw.LIZ();
                                        } else {
                                            jCurrentTimeMillis = System.currentTimeMillis();
                                        }
                                        if (jCurrentTimeMillis - conversationLJII.getLastMessageCreateTime() < ((Number) ImSpCreateGroupNoConversationDaysSetting.LIZ.getValue()).intValue() * 86400000) {
                                            z2 = true;
                                        } else {
                                            z2 = false;
                                        }
                                        if (huolongguoTaskGroupPanelConfigLIZJ.enableByTaskTypeConfig(conversationLJII) && z2 && !C1838840xqJ.LIZIZ.LIZJ().LIZIZ(iMConversation.getConversationId())) {
                                            break;
                                        }
                                    } else {
                                        continue;
                                    }
                                } else {
                                    continue;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        IMContact iMContact2 = (IMContact) next;
                        c1844560xzX.getClass();
                        String str4 = "";
                        if (iMContact2 instanceof IMUser) {
                            String strLJIILL = C1729700v0H.LJIILL(iMContact2, true, "contact.name", null);
                            interfaceC1844600xzb = (InterfaceC1844600xzb) XBridgeKTXKt.createXModel(InterfaceC1844600xzb.class);
                            IMUser iMUser = (IMUser) iMContact2;
                            UrlModel displayAvatar = iMUser.getDisplayAvatar();
                            if (displayAvatar != null && (urlList = displayAvatar.getUrlList()) != null && (str2 = urlList.get(0)) != null) {
                                str4 = str2;
                            }
                            interfaceC1844600xzb.setAvatar(str4);
                            interfaceC1844600xzb.setName(strLJIILL);
                            interfaceC1844600xzb.setCid(C1754620veT.LIZJ(iMUser.getUid()));
                            interfaceC1844600xzb.setCType(String.valueOf(ConversationType.ONE_TO_ONE_CHAT.getValue()));
                        } else if (iMContact2 instanceof IMConversation) {
                            IMConversation iMConversation2 = (IMConversation) iMContact2;
                            Conversation conversationLJII2 = C1723450uqC.LIZ().LJII(iMConversation2.getConversationId());
                            interfaceC1844600xzb = (InterfaceC1844600xzb) XBridgeKTXKt.createXModel(InterfaceC1844600xzb.class);
                            String strLIZ = C1835430xko.LIZ(conversationLJII2);
                            if (strLIZ == null) {
                                strLIZ = "";
                            }
                            interfaceC1844600xzb.setAvatar(strLIZ);
                            if (conversationLJII2 != null && (coreInfo = conversationLJII2.getCoreInfo()) != null && (name = coreInfo.getName()) != null) {
                                str4 = name;
                            }
                            interfaceC1844600xzb.setName(str4);
                            interfaceC1844600xzb.setCid(iMConversation2.getConversationId());
                            if (conversationLJII2 != null) {
                                string2 = Integer.valueOf(conversationLJII2.getConversationType()).toString();
                            } else {
                                string2 = null;
                            }
                            interfaceC1844600xzb.setCType(string2);
                        } else {
                            interfaceC1844600xzb = null;
                        }
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("imGetRelationListByTaskType, onLoadSuccess sceneType=");
                        sb3.append(interfaceC1844580xzZ.getSceneType());
                        sb3.append(", onlyGroup=");
                        sb3.append(interfaceC1844580xzZ.getOnlyGroup());
                        sb3.append(", taskType=");
                        sb3.append(str3);
                        sb3.append(", cid=");
                        if (interfaceC1844600xzb != null) {
                            cid = interfaceC1844600xzb.getCid();
                        } else {
                            cid = null;
                        }
                        sb3.append(cid);
                        IMLog.i(StringBuilderCache.release(sb3));
                        XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC1844610xzc.class);
                        InterfaceC1844610xzc interfaceC1844610xzc = (InterfaceC1844610xzc) xBaseModelCreateXModel;
                        interfaceC1844610xzc.setTaskType(str3);
                        interfaceC1844610xzc.setCInfo(interfaceC1844600xzb);
                        arrayList.add(xBaseModelCreateXModel);
                    }
                }
                InterfaceC1844590xza interfaceC1844590xza = (InterfaceC1844590xza) XBridgeKTXKt.createXModel(InterfaceC1844590xza.class);
                interfaceC1844590xza.setData(arrayList);
                C1844560xzX c1844560xzX2 = this.a;
                String str5 = string;
                String str6 = c1844560xzX2.a;
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                Long l = c1844560xzX2.f.get(str5);
                if (l != null) {
                    jLongValue = l.longValue();
                } else {
                    jLongValue = 0;
                }
                C553401yz.LIZ(0, str6, jCurrentTimeMillis2 - jLongValue, null, null, null);
                CompletionBlock<InterfaceC1844590xza> completionBlockRemove = c1844560xzX2.d.remove(str5);
                if (completionBlockRemove != null) {
                    CompletionBlock.DefaultImpls.onSuccess$default(completionBlockRemove, interfaceC1844590xza, null, 2, null);
                }
            }
        };
        sortWeightRelationModel.LJII();
    }
}
