package X;

import android.app.Activity;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.GenericLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.livesdk.chatroom.RoomBundleUtilsKt;
import com.bytedance.android.livesdk.live.model.LiveDrawerUrl;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* renamed from: X.0AoH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C278020AoH implements C0B36 {
    public static C278020AoH LJIILLIIL;
    public static int LJIIZILJ;
    public boolean LIZ;
    public C278030AoI LIZIZ;
    public C278030AoI LIZJ;
    public String LIZLLL;
    public String LJ;
    public long LJFF;
    public boolean LJI;
    public int LJII;
    public long LJIIIIZZ;
    public int LJIIIZ = 3;
    public int LJIIJ;
    public C276280AlT LJIIJJI;
    public HashMap<String, Long> LJIIL;
    public List<Long> LJIILIIL;
    public boolean LJIILJJIL;
    public boolean LJIILL;

    @Override // X.C0B36
    public final void LIZIZ() {
    }

    @Override // X.C0B36
    public final boolean LIZJ() {
        return this.LJIILJJIL;
    }

    @Override // X.C0B36
    public final int LJII() {
        return LJIIZILJ;
    }

    @Override // X.C0B36
    public final void LIZLLL() {
        C278030AoI c278030AoI = this.LIZIZ;
        if (c278030AoI != null) {
            c278030AoI.LIZ();
        }
        this.LJIILL = true;
    }

    @Override // X.C0B36
    public final LiveDrawerUrl LJI() {
        C278030AoI c278030AoI;
        if (this.LIZ && (c278030AoI = this.LIZIZ) != null) {
            return c278030AoI.LIZIZ;
        }
        return null;
    }

    @Override // X.C0B36
    public final String getEnterFromMerge() {
        if (this.LIZ && this.LIZIZ != null) {
            return this.LIZLLL;
        }
        return null;
    }

    @Override // X.C0B36
    public final String getEnterMethod() {
        if (this.LIZ && this.LIZIZ != null) {
            return this.LJ;
        }
        return null;
    }

    public static C278020AoH LJIILL() {
        if (LJIILLIIL == null) {
            synchronized (C278020AoH.class) {
                if (LJIILLIIL == null) {
                    LJIILLIIL = new C278020AoH();
                }
            }
        }
        return LJIILLIIL;
    }

    @Override // X.C0B36
    public final boolean LJ() {
        C278030AoI c278030AoI;
        LiveDrawerUrl liveDrawerUrl;
        if (!this.LIZ || (c278030AoI = this.LIZIZ) == null || (liveDrawerUrl = c278030AoI.LIZIZ) == null || !liveDrawerUrl.isEnableReplaceRecommend()) {
            return false;
        }
        return true;
    }

    @Override // X.C0B36
    public final String LJIIIIZZ() {
        C278030AoI c278030AoI;
        LiveDrawerUrl liveDrawerUrl;
        if (!this.LIZ || (c278030AoI = this.LIZIZ) == null || (liveDrawerUrl = c278030AoI.LIZIZ) == null) {
            return null;
        }
        return liveDrawerUrl.getUrl();
    }

    @Override // X.C0B36
    public final String LJIIIZ() {
        C278030AoI c278030AoI;
        LiveDrawerUrl liveDrawerUrl;
        if (this.LIZ && (c278030AoI = this.LIZIZ) != null && (liveDrawerUrl = c278030AoI.LIZJ) != null) {
            return liveDrawerUrl.getUrl();
        }
        return null;
    }

    @Override // X.C0B36
    public final String LJIIJJI() {
        C278030AoI c278030AoI;
        LiveDrawerUrl liveDrawerUrl;
        if (this.LIZ && (c278030AoI = this.LIZIZ) != null && (liveDrawerUrl = c278030AoI.LIZJ) != null) {
            return liveDrawerUrl.getInnerUrl();
        }
        return null;
    }

    @Override // X.C0B36
    public final boolean LJIIL() {
        C278030AoI c278030AoI;
        LiveDrawerUrl liveDrawerUrl;
        if (!this.LIZ || (c278030AoI = this.LIZIZ) == null || (liveDrawerUrl = c278030AoI.LIZIZ) == null || !liveDrawerUrl.isEnableMultiTab()) {
            return false;
        }
        return true;
    }

    @Override // X.C0B36
    public final String getInnerUrl() {
        C278030AoI c278030AoI;
        LiveDrawerUrl liveDrawerUrl;
        if (!this.LIZ || (c278030AoI = this.LIZIZ) == null || (liveDrawerUrl = c278030AoI.LIZIZ) == null) {
            return null;
        }
        return liveDrawerUrl.getInnerUrl();
    }

    @Override // X.C0B36
    public final String getReqFrom() {
        C278030AoI c278030AoI;
        LiveDrawerUrl liveDrawerUrl;
        if (!this.LIZ || (c278030AoI = this.LIZIZ) == null || (liveDrawerUrl = c278030AoI.LIZIZ) == null) {
            return null;
        }
        return liveDrawerUrl.getReqFrom();
    }

    @Override // X.C0B36
    public final String getTitle() {
        C278030AoI c278030AoI;
        LiveDrawerUrl liveDrawerUrl;
        if (!this.LIZ || (c278030AoI = this.LIZIZ) == null || (liveDrawerUrl = c278030AoI.LIZIZ) == null) {
            return null;
        }
        return liveDrawerUrl.getTitle();
    }

    public static String LJIILIIL(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        return Uri.parse(str).buildUpon().appendQueryParameter("city_code", C1606010rmm.LIZIZ.appContext().getNearbyCityCode()).build().toString();
    }

    @Override // X.C0B36
    public final void LIZ(FragmentActivity fragmentActivity) {
        if (fragmentActivity == null) {
            return;
        }
        if (this.LJIIJJI != null) {
            fragmentActivity.getLifecycle().removeObserver(this.LJIIJJI);
            this.LJIIJJI = null;
        }
        this.LIZ = false;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LJ = null;
        this.LIZLLL = null;
        this.LJI = false;
        HashMap<String, Long> map = this.LJIIL;
        if (map != null) {
            map.clear();
            this.LJIIL = null;
        }
        List<Long> list = this.LJIILIIL;
        if (list != null) {
            ((ArrayList) list).clear();
            this.LJIILIIL = null;
        }
    }

    public final Integer LJIILJJIL(long j) {
        C278030AoI c278030AoI;
        int iIntValue = -1;
        if (this.LIZ && (c278030AoI = this.LIZIZ) != null) {
            if (c278030AoI.LIZLLL.get(Long.valueOf(j)) != null) {
                iIntValue = this.LIZIZ.LIZLLL.get(Long.valueOf(j)).intValue();
            }
            return Integer.valueOf(iIntValue);
        }
        return -1;
    }

    public final void LJIJ(FragmentActivity fragmentActivity) {
        if (fragmentActivity != null && fragmentActivity.hashCode() == this.LJII && fragmentActivity.isFinishing()) {
            this.LIZ = false;
            this.LIZIZ = null;
            this.LIZJ = null;
            this.LJ = null;
            this.LIZLLL = null;
            this.LJI = false;
            HashMap<String, Long> map = this.LJIIL;
            if (map != null) {
                map.clear();
                this.LJIIL = null;
            }
            List<Long> list = this.LJIILIIL;
            if (list != null) {
                ((ArrayList) list).clear();
                this.LJIILIIL = null;
            }
        }
    }

    public final void LJIIZILJ(Room room) {
        String string;
        if (room != null && room.tvInfo != null && TextUtils.equals("homepage_fresh", LJIILL().getEnterFromMerge())) {
            C278070AoM c278070AoM = C278070AoM.LIZ;
            if (c278070AoM.getValue() != null) {
                LiveDrawerUrl value = c278070AoM.getValue();
                String string2 = null;
                if (TextUtils.isEmpty(value.getUrl())) {
                    string = null;
                } else {
                    string = Uri.parse(value.getUrl()).buildUpon().appendQueryParameter("city_code", C1606010rmm.LIZIZ.appContext().getNearbyCityCode()).build().toString();
                }
                if (!TextUtils.isEmpty(value.getInnerUrl())) {
                    string2 = Uri.parse(value.getUrl()).buildUpon().appendQueryParameter("city_code", C1606010rmm.LIZIZ.appContext().getNearbyCityCode()).build().toString();
                }
                value.setInnerUrl(string2);
                value.setUrl(string);
                this.LIZIZ = new C278030AoI(this, value);
                return;
            }
        }
        this.LIZIZ = this.LIZJ;
    }

    @Override // X.C0B36
    public final void LJFF(int i, long j) {
        C278030AoI c278030AoI;
        if (this.LIZ && (c278030AoI = this.LIZIZ) != null) {
            c278030AoI.LIZLLL.put(Long.valueOf(j), Integer.valueOf(i));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003b  */
    @Override // X.C0B36
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIIJ(long r8, android.os.Bundle r10) {
        /*
            r7 = this;
            java.util.HashMap<java.lang.String, java.lang.Long> r0 = r7.LJIIL
            if (r0 != 0) goto Lb
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            r7.LJIIL = r0
        Lb:
            java.util.List<java.lang.Long> r0 = r7.LJIILIIL
            if (r0 != 0) goto L16
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r7.LJIILIIL = r0
        L16:
            java.lang.String r6 = "enter_from_effect_ad"
            r3 = 0
            boolean r0 = r10.getBoolean(r6, r3)
            java.lang.String r5 = "enter_from_dou_plus"
            if (r0 != 0) goto L3b
            boolean r0 = r10.getBoolean(r5, r3)
            if (r0 != 0) goto L3b
            android.os.Bundle r2 = com.bytedance.android.livesdk.chatroom.RoomBundleUtilsKt.getEnterLiveExtra(r10)
            java.lang.String r1 = "is_force_ad_live_room"
            boolean r0 = r10.getBoolean(r1, r3)
            if (r0 != 0) goto L3b
            if (r2 == 0) goto Le1
            boolean r0 = r2.getBoolean(r1, r3)
            if (r0 == 0) goto Le1
        L3b:
            r0 = 1
        L3c:
            java.lang.String r4 = ""
            if (r0 == 0) goto L86
            boolean r0 = r10.getBoolean(r6, r3)
            if (r0 == 0) goto Ld0
            java.lang.String r0 = "live_effect_ad_log_extra_map"
            java.io.Serializable r1 = r10.getSerializable(r0)
        L4c:
            boolean r0 = r1 instanceof java.util.HashMap
            if (r0 == 0) goto L5a
            java.util.HashMap r1 = (java.util.HashMap) r1
            java.lang.String r0 = "value"
            java.lang.Object r4 = r1.get(r0)
            java.lang.String r4 = (java.lang.String) r4
        L5a:
            java.lang.String r0 = "enter_from_inner_flow_ad"
            boolean r0 = r10.getBoolean(r0, r3)
            if (r0 == 0) goto L77
            java.util.List<java.lang.Long> r1 = r7.LJIILIIL
            java.lang.Long r0 = java.lang.Long.valueOf(r8)
            boolean r0 = r1.contains(r0)
            if (r0 != 0) goto L77
            java.util.List<java.lang.Long> r1 = r7.LJIILIIL
            java.lang.Long r0 = java.lang.Long.valueOf(r8)
            r1.add(r0)
        L77:
            java.lang.String r1 = "inner_flow_ad_delay_track_seconds"
            r0 = -1
            int r0 = r10.getInt(r1, r0)
            if (r0 < 0) goto L86
            int r0 = r10.getInt(r1)
            r7.LJIIIZ = r0
        L86:
            boolean r0 = android.text.TextUtils.isEmpty(r4)
            if (r0 != 0) goto Lae
            java.util.HashMap<java.lang.String, java.lang.Long> r0 = r7.LJIIL
            boolean r0 = r0.containsKey(r4)
            if (r0 == 0) goto Lae
            java.util.HashMap<java.lang.String, java.lang.Long> r0 = r7.LJIIL
            java.lang.Object r0 = r0.get(r4)
            if (r0 == 0) goto Lae
            java.util.HashMap<java.lang.String, java.lang.Long> r0 = r7.LJIIL
            java.lang.Object r0 = r0.get(r4)
            java.lang.Long r0 = (java.lang.Long) r0
            long r1 = r0.longValue()
        La8:
            int r0 = (r1 > r8 ? 1 : (r1 == r8 ? 0 : -1))
            if (r0 != 0) goto Lad
            r3 = 1
        Lad:
            return r3
        Lae:
            boolean r0 = android.text.TextUtils.isEmpty(r4)
            r1 = 0
            if (r0 != 0) goto Lcd
            java.util.HashMap<java.lang.String, java.lang.Long> r0 = r7.LJIIL
            boolean r0 = r0.containsKey(r4)
            if (r0 != 0) goto Lcd
            int r0 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
            if (r0 == 0) goto Lcd
            java.util.HashMap<java.lang.String, java.lang.Long> r1 = r7.LJIIL
            java.lang.Long r0 = java.lang.Long.valueOf(r8)
            r1.put(r4, r0)
            r1 = r8
            goto La8
        Lcd:
            r1 = 0
            goto La8
        Ld0:
            boolean r0 = r10.getBoolean(r5, r3)
            if (r0 == 0) goto Lde
            java.lang.String r0 = "live_douplus_log_extra"
            java.io.Serializable r1 = r10.getSerializable(r0)
            goto L4c
        Lde:
            r1 = 0
            goto L4c
        Le1:
            r0 = 0
            goto L3c
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C278020AoH.LJIIJ(long, android.os.Bundle):boolean");
    }

    /* JADX WARN: Type inference failed for: r0v21, types: [X.0AlT] */
    public final void LJIILLIIL(FragmentActivity fragmentActivity, Bundle bundle) {
        C278030AoI c278030AoI;
        if (!this.LIZ && fragmentActivity != null) {
            this.LIZ = true;
            LJIIZILJ++;
            if (bundle == null) {
                c278030AoI = null;
            } else {
                Bundle enterLiveExtra = RoomBundleUtilsKt.getEnterLiveExtra(bundle);
                this.LIZLLL = bundle.getString("enter_from_merge");
                this.LJ = bundle.getString("enter_method");
                this.LJI = bundle.getBoolean("live.intent.extra.EXTRA_IS_EMBEDDED_LIVE_ROOM", false);
                if (TextUtils.isEmpty(this.LIZLLL) && enterLiveExtra != null) {
                    this.LIZLLL = enterLiveExtra.getString("enter_from_merge");
                }
                if (TextUtils.isEmpty(this.LJ) && enterLiveExtra != null) {
                    this.LJ = enterLiveExtra.getString("enter_method");
                }
                if (bundle.getInt("live_popup_reward_auth", -1) == -1 && enterLiveExtra != null) {
                    enterLiveExtra.getInt("live_popup_reward_auth", -1);
                }
                this.LJFF = bundle.getLong("live.intent.extra.ROOM_ID");
                c278030AoI = new C278030AoI(this, this.LJIILL);
            }
            this.LIZJ = c278030AoI;
            this.LIZIZ = c278030AoI;
            this.LJII = fragmentActivity.hashCode();
            this.LJIIL = new HashMap<>();
            this.LJIILIIL = new ArrayList();
            this.LJIIJJI = new GenericLifecycleObserver() { // from class: X.0AlT
                /* JADX WARN: Multi-variable type inference failed */
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    C278020AoH c278020AoH = this.a;
                    c278020AoH.getClass();
                    if ((lifecycleOwner instanceof FragmentActivity) && ((Activity) lifecycleOwner).isFinishing() && Lifecycle.Event.ON_DESTROY.equals(event) && lifecycleOwner.hashCode() == c278020AoH.LJII) {
                        c278020AoH.LIZ = false;
                        c278020AoH.LIZIZ = null;
                        c278020AoH.LJI = false;
                        HashMap<String, Long> map = c278020AoH.LJIIL;
                        if (map != null) {
                            map.clear();
                            c278020AoH.LJIIL = null;
                        }
                        List<Long> list = c278020AoH.LJIILIIL;
                        if (list != null) {
                            ((ArrayList) list).clear();
                            c278020AoH.LJIILIIL = null;
                        }
                        lifecycleOwner.getLifecycle().removeObserver(c278020AoH.LJIIJJI);
                    }
                }
            };
            fragmentActivity.getLifecycle().addObserver(this.LJIIJJI);
        }
    }
}
