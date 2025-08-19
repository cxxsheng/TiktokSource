package com.bytedance.android.live.revlink.link.biz.component;

import X.C1639270seQ;
import X.C20878916gK;
import X.C20900316jm;
import X.C20939316q4;
import X.C267190ASk;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.revlink.impl.plantform.AnchorLinkUserCenterV2;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import com.bytedance.android.livesdk.link.model.ILinkerAnchorStreamSwitchContent;
import com.bytedance.android.livesdk.link.model.ILinkerMessage;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public /* synthetic */ class MultiRTCBizComponent$attach$5 extends FunctionReferenceImpl implements Function1<ILinkerMessage, Unit> {
    public MultiRTCBizComponent$attach$5(Object obj) {
        super(1, obj, MultiRTCBizComponent.class, "onLinkerMessage", "onLinkerMessage(Lcom/bytedance/android/livesdk/link/model/ILinkerMessage;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(ILinkerMessage iLinkerMessage) {
        invoke2(iLinkerMessage);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(ILinkerMessage p0) {
        List list;
        List list2;
        Object next;
        String strLIZ;
        Intrinsics.checkNotNullParameter(p0, "p0");
        MultiRTCBizComponent multiRTCBizComponent = (MultiRTCBizComponent) this.receiver;
        multiRTCBizComponent.getClass();
        if ((((int) p0.getScene()) != 7 && ((int) p0.getScene()) != 2) || ((int) p0.getType()) != 24) {
            return;
        }
        C20939316q4 c20939316q4LJJJJI = C20900316jm.LJJJJI(multiRTCBizComponent);
        c20939316q4LJJJJI.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("msg_id", String.valueOf(p0.getMessageId()));
        linkedHashMap.put("msg_scene", Long.valueOf(p0.getScene()));
        linkedHashMap.put("msg_linker_id", Long.valueOf(p0.getLinkerId()));
        ILinkerAnchorStreamSwitchContent anchorStreamSwitchContent = p0.getAnchorStreamSwitchContent();
        if (anchorStreamSwitchContent != null) {
            linkedHashMap.put("use_backup", Boolean.valueOf(anchorStreamSwitchContent.isUseBackUp()));
            String anchorUserId = anchorStreamSwitchContent.getAnchorUserId();
            if (anchorUserId == null) {
                anchorUserId = "";
            }
            linkedHashMap.put("switch_anchor_id", anchorUserId);
        }
        c20939316q4LJJJJI.LIZ(linkedHashMap);
        if (c20939316q4LJJJJI.LJIIJ()) {
            c20939316q4LJJJJI.LJJJJIZL("receive_anchor_switch_stream_msg", linkedHashMap);
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("receive_anchor_switch_stream_msg ");
            sb.append(linkedHashMap);
            C20878916gK.LJIIIIZZ("ttlive_anchor_link", StringBuilderCache.release(sb));
        }
        ILinkerAnchorStreamSwitchContent anchorStreamSwitchContent2 = p0.getAnchorStreamSwitchContent();
        if (anchorStreamSwitchContent2 == null) {
            return;
        }
        AnchorLinkUserCenterV2 anchorLinkUserCenterV2LJJIIZ = C20900316jm.LJJIIZ(multiRTCBizComponent);
        List<IAnchorLinkUserBridge> linkUsers = anchorStreamSwitchContent2.getLinkUsers();
        IAnchorLinkUser iAnchorLinkUser = null;
        if (linkUsers != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(linkUsers, 10));
            Iterator<T> it = linkUsers.iterator();
            while (it.hasNext()) {
                arrayList.add(((IAnchorLinkUserBridge) it.next()).castTo(IAnchorLinkUser.class));
            }
            list = CollectionsKt___CollectionsKt.toList(arrayList);
        } else {
            list = null;
        }
        anchorLinkUserCenterV2LJJIIZ.LJIJJ(null, "switchStreamMsg", list);
        List<IAnchorLinkUserBridge> linkUsers2 = anchorStreamSwitchContent2.getLinkUsers();
        if (linkUsers2 != null && (list2 = CollectionsKt___CollectionsKt.toList(linkUsers2)) != null) {
            Iterator it2 = list2.iterator();
            while (true) {
                if (it2.hasNext()) {
                    next = it2.next();
                    IBaseUser user = ((IAnchorLinkUserBridge) next).getUser();
                    if (user != null) {
                        strLIZ = C1639270seQ.LIZ(user);
                    } else {
                        strLIZ = null;
                    }
                    if (Intrinsics.areEqual(strLIZ, anchorStreamSwitchContent2.getAnchorUserId())) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            IAnchorLinkUserBridge iAnchorLinkUserBridge = (IAnchorLinkUserBridge) next;
            if (iAnchorLinkUserBridge != null) {
                iAnchorLinkUser = (IAnchorLinkUser) iAnchorLinkUserBridge.castTo(IAnchorLinkUser.class);
            }
        }
        multiRTCBizComponent.LJIL(iAnchorLinkUser, anchorStreamSwitchContent2.isUseBackUp(), "switchStreamMsg");
        if (iAnchorLinkUser == null) {
            return;
        }
        C267190ASk.LIZIZ(iAnchorLinkUser);
    }
}
