package X;

import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.abtest.RealTimeUpdateSetting;
import com.ss.android.ugc.aweme.im.business.chat.root.preload.realtimeupdate.MsgCardCheckAndUpdateHelper;
import com.ss.android.ugc.aweme.im.business.chat.root.preload.realtimeupdate.RealTimeUpdateUtil;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareUserContent;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS62S1300000_34;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0v5q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1733150v5q extends C1733160v5r {
    public final MsgCardCheckAndUpdateHelper LIZIZ;

    public C1733150v5q(MsgCardCheckAndUpdateHelper manager) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        this.LIZIZ = manager;
    }

    @Override // X.C1733160v5r, X.InterfaceC1714930ucS
    public final boolean LIZJ(Message message) {
        Intrinsics.checkNotNullParameter(message, "message");
        return C1729600v07.LJJIZ(message);
    }

    @Override // X.C1733160v5r, X.InterfaceC1714930ucS
    public final C1733170v5s LIZ(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Object obj = null;
        if (!C1729600v07.LJJIZ(msg)) {
            return null;
        }
        Object contentObj = msg.getContentObj();
        if (contentObj == null) {
            contentObj = C1754270vdu.LIZIZ().LJLIL(msg, true);
        }
        if (contentObj instanceof ShareUserContent) {
            obj = contentObj;
        }
        return new C1733170v5s(msg, (BaseContent) obj);
    }

    public final void LJI(List<C1733170v5s> list) {
        if (!RealTimeUpdateSetting.LIZ()) {
            return;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            Message message = ((C1733170v5s) it.next()).LIZ;
            RealTimeUpdateUtil.LJIIIIZZ(message, "l:user_info_update_time");
            this.LIZIZ.LIZIZ.setValue(message);
        }
    }

    @Override // X.C1733160v5r, X.InterfaceC1714930ucS
    public final Disposable LIZIZ(List<C1733170v5s> list) {
        ShareUserContent shareUserContent;
        String uid;
        ShareUserContent shareUserContent2;
        ShareUserContent shareUserContent3;
        Intrinsics.checkNotNullParameter(list, "list");
        ArrayList arrayList = new ArrayList();
        Iterator<C1733170v5s> it = list.iterator();
        while (true) {
            String uid2 = null;
            if (!it.hasNext()) {
                break;
            }
            C1733170v5s next = it.next();
            C1733170v5s checkContent = next;
            Intrinsics.checkNotNullParameter(checkContent, "checkContent");
            if (LIZJ(checkContent.LIZ)) {
                if (this.LIZ.contains(checkContent.LIZ.getUuid())) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("mQueryTasks contains uuid, msgId=");
                    sb.append(checkContent.LIZ.getMsgId());
                    IMLog.i("UserInfoCheckAndUpdateHandler", StringBuilderCache.release(sb));
                } else {
                    BaseContent baseContent = checkContent.LIZIZ;
                    if ((baseContent instanceof ShareUserContent) && (shareUserContent3 = (ShareUserContent) baseContent) != null) {
                        uid2 = shareUserContent3.getUid();
                    }
                    LinkedHashMap<String, Object> linkedHashMap = C03WO.LIZ;
                    if (uid2 == null) {
                        uid2 = "";
                    }
                    boolean zContainsKey = linkedHashMap.containsKey(uid2);
                    if (C1733160v5r.LJ(checkContent.LIZ, "l:user_info_update_time") || !zContainsKey) {
                        arrayList.add(next);
                    }
                }
            }
        }
        List<C1733170v5s> list2 = CollectionsKt___CollectionsKt.toList(arrayList);
        int size = list2.size();
        boolean z = C1729080uzH.LIZ;
        if (size >= 20) {
            list2 = list2.subList(0, 20);
        }
        if (list2.isEmpty()) {
            return null;
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (C1733170v5s c1733170v5s : list2) {
            BaseContent baseContent2 = c1733170v5s.LIZIZ;
            if ((baseContent2 instanceof ShareUserContent) && (shareUserContent = (ShareUserContent) baseContent2) != null && (uid = shareUserContent.getUid()) != null && uid.length() != 0) {
                linkedHashMap2.put(uid, c1733170v5s);
                LIZLLL(c1733170v5s.LIZ);
                BaseContent baseContent3 = c1733170v5s.LIZIZ;
                if ((baseContent3 instanceof ShareUserContent) && (shareUserContent2 = (ShareUserContent) baseContent3) != null) {
                    shareUserContent2.getName();
                }
                RealTimeUpdateUtil.LJI(c1733170v5s.LIZ, "userinfo", uid);
            }
        }
        if (linkedHashMap2.isEmpty()) {
            return null;
        }
        if (list2.size() == linkedHashMap2.size()) {
            list2 = null;
        }
        IMLog.i("update_userinfo", String.valueOf(linkedHashMap2.size()));
        for (Map.Entry entry : linkedHashMap2.entrySet()) {
            String str = (String) entry.getKey();
            C1733170v5s c1733170v5s2 = (C1733170v5s) entry.getValue();
            C0FF8 c0ff8 = new C0FF8();
            c0ff8.LIZIZ(UserRequestParam.Scene.NET);
            UserRequestParam userRequestParam = c0ff8.LIZ;
            userRequestParam.LJ = "UserInfoCheckAndUpdateHandler-fetchUser";
            if (C195400iL.LIZ) {
                userRequestParam.LJII = false;
            }
            userRequestParam.LIZ = str;
            IMUserRepository.LJIILJJIL(userRequestParam, new ALambdaS62S1300000_34(c1733170v5s2, (C1733170v5s) this, (C1733150v5q) list2, (List<C1733170v5s>) str, (String) 9));
        }
        return null;
    }
}
