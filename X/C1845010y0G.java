package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0y0G, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1845010y0G {
    public static C1844780xzt LIZ() {
        try {
            String string = C1754050vdY.LJ().LIZ.getString("key_recent_share_info", null);
            if (string != null) {
                return (C1844780xzt) GsonUtil.LJ(C1844780xzt.class, string);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.com8.leg3", "gcom14rec5shi", "java/lang/Exception", ProfileManager.VERSION);
        }
        return null;
    }

    public static C1754320vdz LIZIZ() {
        try {
            return (C1754320vdz) GsonUtil.LJ(C1754320vdz.class, C1754050vdY.LJ().LIZ.getString("key_live_pk_share_list", ""));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.com8.leg3", "glivpkfangrli", "java/lang/Exception", ProfileManager.VERSION);
            IMLog.e("getLivePKFansGroupList", e.getMessage());
            return null;
        }
    }

    public static List<C1845030y0I> LIZJ() {
        try {
            String string = C1754050vdY.LJ().LIZ.getString("key_mix_recent_share_info", "");
            if (TextUtils.isEmpty(string)) {
                return new ArrayList();
            }
            return (List) GsonUtil.LJFF(string, new TypeToken<List<C1845030y0I>>() { // from class: X.08Bb
            }.getType());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.com8.leg3", "gmixrec5shinf1", "java/lang/Exception", ProfileManager.VERSION);
            C559630LqQ.LJ(e);
            return new ArrayList();
        }
    }

    public static List<C1845030y0I> LJ() {
        try {
            String string = C1754050vdY.LJ().LIZ.getString("key_single_recent_share_info", "");
            if (string.isEmpty()) {
                return new ArrayList();
            }
            return (List) GsonUtil.LJFF(string, new TypeToken<List<C1845030y0I>>() { // from class: X.08Ba
            }.getType());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.com8.leg3", "gsinrec5shinf1", "java/lang/Exception", ProfileManager.VERSION);
            C559630LqQ.LJ(e);
            return new ArrayList();
        }
    }

    public static void LJI(C1082790eAs c1082790eAs) {
        try {
            C1754050vdY.LJ().LIZ.storeString("key_last_share_target_info", GsonUtil.LJIIJJI(c1082790eAs));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.com8.leg3", "selasshtari", "java/lang/Exception", ProfileManager.VERSION);
            C559630LqQ.LJ(e);
        }
    }

    public static void LJII(List<C1845030y0I> list) {
        try {
            C1754050vdY.LJ().LIZ.storeString("key_mix_recent_share_info", GsonUtil.LJIIJJI(list));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.com8.leg3", "semixrec5shinf1", "java/lang/Exception", ProfileManager.VERSION);
            C559630LqQ.LJ(e);
        }
    }

    public static void LJFF(C1844780xzt c1844780xzt) {
        if (c1844780xzt.LIZIZ() != null) {
            try {
                C1754050vdY.LJ().LIZ.storeString("key_recent_share_info", GsonUtil.LJIIJJI(c1844780xzt));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.com8.leg3", "secom14rec5shi", "java/lang/Exception", ProfileManager.VERSION);
                C559630LqQ.LJ(e);
            }
        }
    }

    public static List<C1845040y0J> LIZLLL(Boolean bool) {
        String str;
        try {
            if (bool.booleanValue()) {
                str = "key_group_recent_contact_list__with_share_days";
            } else {
                str = "key_mix_recent_contact_list_with_share_days";
            }
            String string = C1754050vdY.LJ().LIZ.getString(str, "");
            if (string.isEmpty()) {
                return new ArrayList();
            }
            return (List) GsonUtil.LJFF(string, new TypeToken<List<C1845040y0J>>() { // from class: X.0y0H
            }.getType());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.com8.leg3", "grec5shcon17liwshday1", "java/lang/Exception", ProfileManager.VERSION);
            C559630LqQ.LJ(e);
            return new ArrayList();
        }
    }

    public static void LJIIIIZZ(Boolean bool, List list) {
        String str;
        try {
            String strLJIIJJI = GsonUtil.LJIIJJI(list);
            if (bool.booleanValue()) {
                str = "key_group_recent_contact_list__with_share_days";
            } else {
                str = "key_mix_recent_contact_list_with_share_days";
            }
            C1754050vdY.LJ().LIZ.storeString(str, strLJIIJJI);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.com8.leg3", "serec5shcon17liwshday1", "java/lang/Exception", ProfileManager.VERSION);
            C559630LqQ.LJ(e);
        }
    }
}
