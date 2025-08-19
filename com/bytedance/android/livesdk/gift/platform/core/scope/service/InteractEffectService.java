package com.bytedance.android.livesdk.gift.platform.core.scope.service;

import X.C07VH;
import X.C0E5W;
import X.C658270Pl8;
import X.InterfaceC1487320ohL;
import X.InterfaceC1639290seS;
import X.InterfaceC21103617bT;
import Y.AConsumerS130S0100000_43;
import android.text.TextUtils;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.revenue.platform.interacteffect.api.MessageType;
import com.bytedance.android.live.revenue.platform.interacteffect.api.Scene;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.message.model.IGiftMessage;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.JsonElement;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class InteractEffectService implements C07VH {
    public final InterfaceC1487320ohL a;
    public int b;
    public Disposable c;
    public final List<InterfaceC1639290seS> d;
    public Disposable e;

    @Override // X.C07VH
    public final void onStop() {
        Disposable disposable = this.c;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = this.e;
        if (disposable2 != null) {
            disposable2.dispose();
        }
    }

    public static void LIZIZ() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("type", "gift_ready");
        ((InterfaceC21103617bT) C658270Pl8.LIZ(InterfaceC21103617bT.class)).ce0(10000000, MessageType.MSG_TYPE_LIVE_INTERACTION, Scene.GIFT, GsonProtectorUtils.toJsonTree(C0E5W.LIZJ, linkedHashMap).toString());
    }

    @Override // X.C07VH
    public final void onStart() {
        ((ArrayList) this.d).add(new InterfaceC1639290seS() { // from class: X.0seO
            public final Map<String, List<Long>> LIZ = new LinkedHashMap();
            public final Map<Long, List<String>> LIZIZ = new LinkedHashMap();
            public final Map<String, Long> LIZJ = new LinkedHashMap();
            public final C1639280seR LIZLLL = (C1639280seR) C1640800sgt.LJJIII.getValue(null, C1640800sgt.LIZ[26]);

            @Override // X.InterfaceC1639290seS
            public final void LIZIZ(C1639260seP msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                if (msg.LIZJ().equals("gift_message_request")) {
                    String strLIZ = msg.LIZ();
                    List list = (List) ((LinkedHashMap) this.LIZ).get(strLIZ);
                    ArrayList arrayList = new ArrayList();
                    arrayList.addAll(msg.LIZIZ());
                    this.LIZ.put(strLIZ, arrayList);
                    if (list != null) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            long jLongValue = ((Number) it.next()).longValue();
                            List list2 = (List) ((LinkedHashMap) this.LIZIZ).get(Long.valueOf(jLongValue));
                            if (list2 != null && list2.contains(strLIZ)) {
                                list2.remove(strLIZ);
                            }
                        }
                    }
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        Object next = it2.next();
                        Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                        long jLongValue2 = ((Number) next).longValue();
                        List<String> arrayList2 = (List) ((LinkedHashMap) this.LIZIZ).get(Long.valueOf(jLongValue2));
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList<>();
                        }
                        arrayList2.add(strLIZ);
                        this.LIZIZ.put(Long.valueOf(jLongValue2), arrayList2);
                    }
                }
            }

            @Override // X.InterfaceC1639290seS
            public final void LIZ(IGiftMessage msg, IGift gift, Function2 action) {
                String webcastId;
                long jLongValue;
                long repeatCount;
                Intrinsics.checkNotNullParameter(msg, "msg");
                Intrinsics.checkNotNullParameter(gift, "gift");
                Intrinsics.checkNotNullParameter(action, "action");
                IBaseUser toUser = msg.getToUser();
                IBaseUser currentUser = ((C17PT) C658270Pl8.LIZ(C17PT.class)).getCurrentUser();
                if (toUser == null || (C1639270seQ.LIZ(toUser) != null && TextUtils.equals(C1639270seQ.LIZ(toUser), C1639270seQ.LIZ(currentUser)))) {
                    if ((C1641370sho.LJ() && this.LIZLLL.LIZ()) || this.LIZLLL.LIZIZ()) {
                        List list = (List) ((LinkedHashMap) this.LIZIZ).get(Long.valueOf(gift.getId()));
                        if (list != null && !list.isEmpty()) {
                            long id = gift.getId();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(id);
                            sb.append('-');
                            IBaseUser fromUser = msg.getFromUser();
                            String idString = null;
                            if (fromUser != null) {
                                webcastId = fromUser.getWebcastId();
                            } else {
                                webcastId = null;
                            }
                            sb.append(webcastId);
                            sb.append('-');
                            sb.append(msg.getGroupId());
                            sb.append('-');
                            IBaseUser fromUser2 = msg.getFromUser();
                            if (fromUser2 != null) {
                                idString = fromUser2.getIdString();
                            }
                            sb.append(idString);
                            String strRelease = StringBuilderCache.release(sb);
                            if (msg.getRepeatEnd() == 1) {
                                this.LIZJ.remove(strRelease);
                                repeatCount = msg.getRepeatCount();
                            } else {
                                Long l = (Long) ((LinkedHashMap) this.LIZJ).get(strRelease);
                                if (l != null) {
                                    jLongValue = l.longValue();
                                } else {
                                    jLongValue = 0;
                                }
                                if (jLongValue >= msg.getRepeatCount()) {
                                    return;
                                }
                                repeatCount = msg.getRepeatCount() - jLongValue;
                                this.LIZJ.put(strRelease, Long.valueOf(msg.getRepeatCount()));
                            }
                            if (repeatCount > 0) {
                                int repeatEnd = msg.getRepeatEnd();
                                long repeatCount2 = msg.getRepeatCount();
                                LinkedHashMap linkedHashMap = new LinkedHashMap();
                                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                                linkedHashMap2.put("gift_id", Long.valueOf(gift.getId()));
                                linkedHashMap2.put("unit_price", Integer.valueOf(gift.getDiamondCount()));
                                linkedHashMap2.put("count", Long.valueOf(repeatCount));
                                linkedHashMap2.put("repeat_end", Integer.valueOf(repeatEnd));
                                linkedHashMap2.put("gift_type", Integer.valueOf(gift.getType()));
                                linkedHashMap2.put("unique_combo_id", strRelease);
                                linkedHashMap2.put("total_count", Long.valueOf(repeatCount2));
                                linkedHashMap.put("gift_message", linkedHashMap2);
                                action.invoke(list, linkedHashMap);
                            }
                        }
                    }
                }
            }
        });
        boolean zBooleanValue = this.a.getRoomContext().og1().getValue().booleanValue();
        this.e = ((InterfaceC21103617bT) C658270Pl8.LIZ(InterfaceC21103617bT.class)).c30().subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 345), 202));
        if (zBooleanValue) {
            LIZIZ();
        } else {
            this.c = this.a.getRoomContext().og1().onValueChanged().subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 346), 202));
        }
    }

    public InteractEffectService(InterfaceC1487320ohL roomService) {
        Intrinsics.checkNotNullParameter(roomService, "roomService");
        this.a = roomService;
        this.b = 1000000;
        this.d = new ArrayList();
    }

    public final void LIZ(List list, Map map) {
        map.put("type", "gift_message_notify");
        map.put("key_list", list);
        JsonElement jsonTree = GsonProtectorUtils.toJsonTree(C0E5W.LIZJ, map);
        if (this.b > 9999999) {
            this.b = 1000000;
        }
        ((InterfaceC21103617bT) C658270Pl8.LIZ(InterfaceC21103617bT.class)).ce0(this.b, MessageType.MSG_TYPE_LIVE_INTERACTION, Scene.GIFT, jsonTree.toString());
        this.b++;
    }
}
