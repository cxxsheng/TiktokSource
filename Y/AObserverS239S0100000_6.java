package Y;

import X.AbstractC272200Aet;
import X.AbstractC913000Zl1;
import X.C0B2H;
import X.C1901330zT6;
import X.C1EMY;
import X.C1EMZ;
import X.C2284171EMa;
import X.C2359291HGy;
import X.C271440Adf;
import X.C271670Ae2;
import X.C275840Akl;
import X.C276210AlM;
import X.C276230AlO;
import X.C277060Amj;
import X.C930870aDq;
import android.app.Activity;
import android.text.TextUtils;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.panel.ConnectSubDeviceDialog;
import com.bytedance.android.live.broadcast.panel.SwitchCameraViewDialog;
import com.bytedance.android.livesdk.log.model.LiveVSLog;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomCart;
import com.bytedance.android.livesdkapi.depend.model.live.RoomSpecificSceneTypeInfo;
import com.bytedance.android.livesdkapi.feed.LoadMoreTrigger;
import com.bytedance.common.profilesdk.ProfileManager;
import io.reactivex.Observable;
import io.reactivex.functions.Predicate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import t.TimonTransmit;

/* loaded from: classes52.dex */
public class AObserverS239S0100000_6 implements Observer {
    public final int $t;
    public Object l0;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
            case 2:
                onChanged$2(this, obj);
                break;
            case 3:
                onChanged$3(this, obj);
                break;
            case 4:
                onChanged$4(this, obj);
                break;
            case 5:
                onChanged$5(this, obj);
                break;
            case 6:
                onChanged$6(this, obj);
                break;
            case 7:
                onChanged$7(this, obj);
                break;
            case 8:
                onChanged$8(this, obj);
                break;
            case 9:
                onChanged$9(this, obj);
                break;
            case 10:
                onChanged$10(this, obj);
                break;
            case 11:
                onChanged$11(this, obj);
                break;
            case 12:
                onChanged$12(this, obj);
                break;
        }
    }

    public static final void onChanged$0(AObserverS239S0100000_6 aObserverS239S0100000_6, Object obj) {
        ((ConnectSubDeviceDialog) aObserverS239S0100000_6.l0).dismiss();
    }

    public static final void onChanged$1(AObserverS239S0100000_6 aObserverS239S0100000_6, Object obj) {
        ((SwitchCameraViewDialog) aObserverS239S0100000_6.l0).dismiss();
    }

    public AObserverS239S0100000_6(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onChanged$10(AObserverS239S0100000_6 aObserverS239S0100000_6, Object obj) {
        C2284171EMa c2284171EMa = (C2284171EMa) aObserverS239S0100000_6.l0;
        Integer num = (Integer) obj;
        if (num == null) {
            c2284171EMa.getClass();
            return;
        }
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = c2284171EMa.e.findViewHolderForAdapterPosition(num.intValue());
        if (!(viewHolderFindViewHolderForAdapterPosition instanceof C0B2H)) {
            return;
        }
        TimonTransmit.android_view_View_postDelayed(c2284171EMa.e, new ARunnableS147S0200000_6(viewHolderFindViewHolderForAdapterPosition, c2284171EMa, 13), 500L);
    }

    public static final void onChanged$6(AObserverS239S0100000_6 aObserverS239S0100000_6, Object obj) {
        C1EMY c1emy = (C1EMY) aObserverS239S0100000_6.l0;
        Integer num = (Integer) obj;
        if (num == null) {
            c1emy.getClass();
            return;
        }
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = c1emy.e.findViewHolderForAdapterPosition(num.intValue());
        if (!(viewHolderFindViewHolderForAdapterPosition instanceof C0B2H)) {
            return;
        }
        TimonTransmit.android_view_View_postDelayed(c1emy.e, new ARunnableS147S0200000_6(viewHolderFindViewHolderForAdapterPosition, c1emy, 7), 500L);
    }

    public static final void onChanged$8(AObserverS239S0100000_6 aObserverS239S0100000_6, Object obj) {
        C1EMZ c1emz = (C1EMZ) aObserverS239S0100000_6.l0;
        Integer num = (Integer) obj;
        if (num == null) {
            c1emz.getClass();
            return;
        }
        RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = c1emz.e.findViewHolderForAdapterPosition(num.intValue());
        if (!(viewHolderFindViewHolderForAdapterPosition instanceof C0B2H)) {
            return;
        }
        TimonTransmit.android_view_View_postDelayed(c1emz.e, new ARunnableS147S0200000_6(viewHolderFindViewHolderForAdapterPosition, c1emz, 6), 500L);
    }

    public static final void onChanged$11(AObserverS239S0100000_6 aObserverS239S0100000_6, Object obj) {
        C271670Ae2 c271670Ae2 = (C271670Ae2) aObserverS239S0100000_6.l0;
        C276230AlO c276230AlO = (C276230AlO) obj;
        AbstractC272200Aet abstractC272200Aet = c271670Ae2.LIZJ;
        if (abstractC272200Aet != null && c271670Ae2.LJ != null) {
            List<Room> listLJJIIJ = abstractC272200Aet.LJJIIJ();
            int i = c276230AlO.LIZ;
            Long lValueOf = Long.valueOf(c276230AlO.LIZIZ);
            if (listLJJIIJ.size() > i && listLJJIIJ.get(i).getRoomId() == lValueOf.longValue()) {
                c271670Ae2.LJ.setCurrentItem(i);
                return;
            }
            for (int i2 = 0; i2 < listLJJIIJ.size(); i2++) {
                if (listLJJIIJ.get(i2).getRoomId() == lValueOf.longValue()) {
                    c271670Ae2.LJ.setCurrentItem(i2);
                    return;
                }
            }
        }
    }

    public static final void onChanged$3(AObserverS239S0100000_6 aObserverS239S0100000_6, Object obj) {
        final C271440Adf c271440Adf = (C271440Adf) aObserverS239S0100000_6.l0;
        final Map map = (Map) obj;
        AbstractC272200Aet abstractC272200Aet = c271440Adf.P2;
        if (abstractC272200Aet != null && abstractC272200Aet.LJJIIJ() != null) {
            ArrayList arrayList = new ArrayList(c271440Adf.P2.LJJIIJ());
            Iterator it = map.values().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else if (!((C276210AlM) it.next()).LIZIZ) {
                    c271440Adf.F++;
                    break;
                }
            }
            Observable.fromIterable(arrayList).filter(new Predicate() { // from class: X.0Aer
                @Override // io.reactivex.functions.Predicate
                public final boolean test(Object obj2) {
                    C776440URb c776440URb;
                    String str;
                    C271440Adf c271440Adf2 = c271440Adf;
                    Map map2 = map;
                    int i = C271440Adf.J5;
                    c271440Adf2.getClass();
                    String strValueOf = String.valueOf(((Room) obj2).getId());
                    if (!map2.containsKey(strValueOf) || ((C276210AlM) map2.get(strValueOf)).LIZIZ || ((c776440URb = c271440Adf2.R) != null && (str = c776440URb.LIZ) != null && strValueOf != null && TextUtils.equals(str, strValueOf))) {
                        return false;
                    }
                    return true;
                }
            }).subscribe(new AConsumerS272S0200000_6(c271440Adf, arrayList, 6), new AConsumerS176S0000000_6(8));
            c271440Adf.jW();
        }
    }

    public static final void onChanged$4(AObserverS239S0100000_6 aObserverS239S0100000_6, Object obj) {
        C271440Adf c271440Adf = (C271440Adf) aObserverS239S0100000_6.l0;
        C276230AlO c276230AlO = (C276230AlO) obj;
        AbstractC272200Aet abstractC272200Aet = c271440Adf.P2;
        if (abstractC272200Aet != null && c271440Adf.v2 != null) {
            List<Room> listLJJIIJ = abstractC272200Aet.LJJIIJ();
            int i = c276230AlO.LIZ;
            Long lValueOf = Long.valueOf(c276230AlO.LIZIZ);
            if (listLJJIIJ.size() > i && listLJJIIJ.get(i).getRoomId() == lValueOf.longValue()) {
                c271440Adf.v2.setCurrentItem(i);
                return;
            }
            for (int i2 = 0; i2 < listLJJIIJ.size(); i2++) {
                if (listLJJIIJ.get(i2).getRoomId() == lValueOf.longValue()) {
                    c271440Adf.v2.setCurrentItem(i2);
                    return;
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$12(Y.AObserverS239S0100000_6 r3, java.lang.Object r4) {
        /*
            java.lang.Object r3 = r3.l0
            X.0CBA r3 = (X.C0CBA) r3
            com.bytedance.ies.sdk.widgets.KVData r4 = (com.bytedance.ies.sdk.widgets.KVData) r4
            r3.getClass()
            if (r4 == 0) goto L3b
            java.lang.Object r0 = r4.getData()
            if (r0 == 0) goto L3b
            java.lang.Object r4 = r4.getData()
            X.0Bq4 r4 = (X.C304610Bq4) r4
            X.05sE r0 = r3.getViewInterface()
            if (r0 == 0) goto L3b
            int r1 = r4.LIZ
            r0 = 5
            r2 = 1
            if (r1 == r0) goto L6b
            r0 = 9
            if (r1 != r0) goto L3b
            r3.getClass()
            X.0C8G r0 = r3.i
            X.0C9h r0 = r0.Gh()
            boolean r0 = r0.LJ()
            if (r0 == 0) goto L3c
            boolean r0 = r3.d
            X.C0CB7.LJI(r0)
        L3b:
            return
        L3c:
            boolean r0 = r3.d
            if (r0 == 0) goto L50
            X.C0CB7.LJII(r0)
            X.0C8G r0 = r3.i
            X.0C9h r2 = r0.Gh()
            java.lang.String r1 = "cancel_application_when_rtc_on"
            r0 = 0
            r2.LJIIJ(r1, r0)
            return
        L50:
            java.lang.Object r1 = r4.LIZIZ
            boolean r0 = r1 instanceof java.lang.String
            if (r0 == 0) goto L68
            java.lang.String r1 = (java.lang.String) r1
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto L68
        L5e:
            X.0C8G r0 = r3.i
            X.0C9h r0 = r0.Gh()
            r0.LJIIJ(r1, r2)
            return
        L68:
            java.lang.String r1 = "cancel_application"
            goto L5e
        L6b:
            java.lang.Object r1 = r4.LIZIZ
            boolean r0 = r1 instanceof java.lang.Integer
            if (r0 == 0) goto L79
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r0 = r1.intValue()
            r3.c = r0
        L79:
            X.05sE r0 = r3.getViewInterface()
            X.0CCH r0 = (X.C0CCH) r0
            r0.FK0()
            X.0C8G r0 = r3.i
            X.0C9h r1 = r0.Gh()
            java.lang.String r0 = "leave_normally"
            r1.LIZLLL(r0, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObserverS239S0100000_6.onChanged$12(Y.AObserverS239S0100000_6, java.lang.Object):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$2(Y.AObserverS239S0100000_6 r3, java.lang.Object r4) {
        /*
            java.lang.Object r3 = r3.l0
            X.0CB8 r3 = (X.C0CB8) r3
            com.bytedance.ies.sdk.widgets.KVData r4 = (com.bytedance.ies.sdk.widgets.KVData) r4
            r3.getClass()
            if (r4 == 0) goto L3b
            java.lang.Object r0 = r4.getData()
            if (r0 == 0) goto L3b
            java.lang.Object r4 = r4.getData()
            X.0Bq4 r4 = (X.C304610Bq4) r4
            X.05sE r0 = r3.getViewInterface()
            if (r0 == 0) goto L3b
            int r1 = r4.LIZ
            r0 = 5
            r2 = 1
            if (r1 == r0) goto L6b
            r0 = 9
            if (r1 != r0) goto L3b
            r3.getClass()
            X.0C8G r0 = r3.j
            X.0C9h r0 = r0.Gh()
            boolean r0 = r0.LJ()
            if (r0 == 0) goto L3c
            boolean r0 = r3.d
            X.C0CB7.LJI(r0)
        L3b:
            return
        L3c:
            boolean r0 = r3.d
            if (r0 == 0) goto L50
            X.C0CB7.LJII(r0)
            X.0C8G r0 = r3.j
            X.0C9h r2 = r0.Gh()
            java.lang.String r1 = "cancel_application_when_rtc_on"
            r0 = 0
            r2.LJIIJ(r1, r0)
            return
        L50:
            java.lang.Object r1 = r4.LIZIZ
            boolean r0 = r1 instanceof java.lang.String
            if (r0 == 0) goto L68
            java.lang.String r1 = (java.lang.String) r1
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto L68
        L5e:
            X.0C8G r0 = r3.j
            X.0C9h r0 = r0.Gh()
            r0.LJIIJ(r1, r2)
            return
        L68:
            java.lang.String r1 = "cancel_application"
            goto L5e
        L6b:
            java.lang.Object r1 = r4.LIZIZ
            boolean r0 = r1 instanceof java.lang.Integer
            if (r0 == 0) goto L79
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r0 = r1.intValue()
            r3.c = r0
        L79:
            X.0C8G r0 = r3.j
            X.0C9h r1 = r0.Gh()
            java.lang.String r0 = "leave_normally"
            r1.LIZLLL(r0, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObserverS239S0100000_6.onChanged$2(Y.AObserverS239S0100000_6, java.lang.Object):void");
    }

    public static final void onChanged$5(AObserverS239S0100000_6 aObserverS239S0100000_6, Object obj) {
        C275840Akl c275840Akl;
        C271440Adf c271440Adf = (C271440Adf) aObserverS239S0100000_6.l0;
        Boolean bool = (Boolean) obj;
        if (c271440Adf.P2 != null && c271440Adf.V2 != null && c271440Adf.v2 != null) {
            if (bool.booleanValue()) {
                int currentItem = c271440Adf.v2.getCurrentItem();
                if (currentItem >= 0) {
                    c271440Adf.EV(currentItem, LoadMoreTrigger.MERGE_DRAWER_AUTO_TRIGGER.getSource());
                    c271440Adf.jW();
                    return;
                }
                return;
            }
            int currentItem2 = c271440Adf.v2.getCurrentItem();
            if (currentItem2 < 0 || (c275840Akl = c271440Adf.V3) == null || c275840Akl.c == null) {
                return;
            }
            if (c271440Adf.P2.LJJIIJ() != null && c271440Adf.P2.LJJIIJ().size() <= 6) {
                c271440Adf.EV(currentItem2, LoadMoreTrigger.MERGE_DRAWER_AUTO_TRIGGER.getSource());
                c271440Adf.V3.c.setValue(new C277060Amj(c271440Adf.P2.LJJIIJ(), currentItem2, true));
                c271440Adf.jW();
                return;
            }
            c271440Adf.V3.c.setValue(new C277060Amj(c271440Adf.P2.LJJIIJ(), currentItem2, true));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onChanged$9(Y.AObserverS239S0100000_6 r3, java.lang.Object r4) {
        /*
            java.lang.Object r3 = r3.l0
            X.0CB9 r3 = (X.C0CB9) r3
            com.bytedance.ies.sdk.widgets.KVData r4 = (com.bytedance.ies.sdk.widgets.KVData) r4
            r3.getClass()
            if (r4 == 0) goto L3b
            java.lang.Object r0 = r4.getData()
            if (r0 == 0) goto L3b
            java.lang.Object r4 = r4.getData()
            X.0Bq4 r4 = (X.C304610Bq4) r4
            X.05sE r0 = r3.getViewInterface()
            if (r0 == 0) goto L3b
            int r1 = r4.LIZ
            r0 = 5
            r2 = 1
            if (r1 == r0) goto L6b
            r0 = 9
            if (r1 != r0) goto L3b
            r3.getClass()
            X.0C8G r0 = r3.i
            X.0C9h r0 = r0.Gh()
            boolean r0 = r0.LJ()
            if (r0 == 0) goto L3c
            boolean r0 = r3.d
            X.C0CB7.LJI(r0)
        L3b:
            return
        L3c:
            boolean r0 = r3.d
            if (r0 == 0) goto L50
            X.C0CB7.LJII(r0)
            X.0C8G r0 = r3.i
            X.0C9h r2 = r0.Gh()
            java.lang.String r1 = "cancel_application_when_rtc_on"
            r0 = 0
            r2.LJIIJ(r1, r0)
            return
        L50:
            java.lang.Object r1 = r4.LIZIZ
            boolean r0 = r1 instanceof java.lang.String
            if (r0 == 0) goto L68
            java.lang.String r1 = (java.lang.String) r1
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto L68
        L5e:
            X.0C8G r0 = r3.i
            X.0C9h r0 = r0.Gh()
            r0.LJIIJ(r1, r2)
            return
        L68:
            java.lang.String r1 = "cancel_application"
            goto L5e
        L6b:
            java.lang.Object r1 = r4.LIZIZ
            boolean r0 = r1 instanceof java.lang.Integer
            if (r0 == 0) goto L79
            java.lang.Integer r1 = (java.lang.Integer) r1
            int r0 = r1.intValue()
            r3.c = r0
        L79:
            X.0C8G r0 = r3.i
            X.0C9h r1 = r0.Gh()
            java.lang.String r0 = "leave_normally"
            r1.LIZLLL(r0, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObserverS239S0100000_6.onChanged$9(Y.AObserverS239S0100000_6, java.lang.Object):void");
    }

    public static final void onChanged$7(AObserverS239S0100000_6 aObserverS239S0100000_6, Object obj) {
        String enterFromMerge;
        String str;
        AbstractC913000Zl1 abstractC913000Zl1 = (AbstractC913000Zl1) aObserverS239S0100000_6.l0;
        Boolean bool = (Boolean) obj;
        abstractC913000Zl1.getClass();
        abstractC913000Zl1.I = bool.booleanValue();
        if (!bool.booleanValue() && abstractC913000Zl1.f2683J != 0) {
            Room room = abstractC913000Zl1.p;
            HashMap map = new HashMap();
            if (room != null) {
                map.put("anchor_id", String.valueOf(room.getOwnerUserIdString()));
                map.put("room_id", String.valueOf(room.mGroupId));
                map.put("log_pb", room.getLog_pb());
                map.put("request_id", room.getRequestId());
                RoomSpecificSceneTypeInfo roomSpecificSceneTypeInfo = room.sceneTypeInfo;
                if (roomSpecificSceneTypeInfo != null && roomSpecificSceneTypeInfo.isLife()) {
                    map.put("is_life", ProfileManager.VERSION);
                } else {
                    map.put("is_life", "0");
                }
                RoomCart roomCart = room.roomCart;
                if (roomCart != null && roomCart.getShowCartExt() == 1) {
                    map.put("is_ecom_live", ProfileManager.VERSION);
                } else {
                    map.put("is_ecom_live", "0");
                }
            }
            map.put("action_type", "click");
            map.put("enter_from_merge", abstractC913000Zl1.k2());
            map.put("enter_method", "drawer_cell");
            if (TTLiveService.getLiveService() != null) {
                enterFromMerge = TTLiveService.getLiveService().getLiveOntologyRecord().getEnterFromMerge();
            } else {
                enterFromMerge = "";
            }
            map.put("drawer_page", enterFromMerge);
            map.put("duration", String.valueOf(System.currentTimeMillis() - abstractC913000Zl1.f2683J));
            if (room != null && room.isMergeVSRoom()) {
                LiveVSLog.p.getClass();
                map.putAll(C930870aDq.LIZIZ(room).LIZ());
                Activity activityLIZ = C1901330zT6.LIZ(abstractC913000Zl1.itemView.getContext());
                if (activityLIZ != null) {
                    if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(activityLIZ) != 0 && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(activityLIZ) != 6) {
                        str = "portrait";
                    } else {
                        str = "landscape";
                    }
                    map.put("vs_screen_type", str);
                }
            }
            C2359291HGy.LIZLLL().sendLog("livesdk_live_window_duration_v2", map, new Object[0]);
            abstractC913000Zl1.f2683J = 0L;
        }
    }
}
