package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GES, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GES implements C1DBD {
    public static final C0GES LIZ = new C0GES();
    public static final Keva LIZIZ;

    public static String LJIIIIZZ() {
        C0TIK currentUser = C2317371Fga.LJIJI.getCurrentUser();
        if (currentUser != null) {
            return currentUser.getUid();
        }
        return null;
    }

    static {
        Keva repo = Keva.getRepo("privacy_settings_keva");
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        LIZIZ = repo;
    }

    public static boolean LJII() {
        Keva keva = LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LJIIIIZZ());
        sb.append("exclude_user_setting");
        return keva.getBoolean(StringBuilderCache.release(sb), false);
    }

    public static List LJI() {
        String string = LIZIZ.getString(LJIIIIZZ() + "exclude_user_list_json", "");
        C1G59.LJIILJJIL(C0GHI.LIZIZ, "HLY -> ", "getExcludeUserListJson: json = " + string);
        try {
            List list = (List) new Gson().fromJson(string, new TypeToken<List<User>>() { // from class: X.08Bk
            }.getType());
            if (list != null) {
                return LJIIIZ(list);
            }
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.pri9", "gexc6uslij", "java/lang/Exception", ProfileManager.VERSION);
            C1G59.LJIILJJIL(C0GHI.LIZIZ, "HLY -> ", "getExcludeUserListJson: error = " + e);
            return null;
        }
    }

    @Override // X.C1DBD
    public final List<User> LJ() {
        String string = LIZIZ.getString(LJIIIIZZ() + "part_see_user_list_json", "");
        C1G59.LJIILJJIL(C0GHI.LIZIZ, "HLY -> ", "getPartSeeUserListJson: json = " + string);
        try {
            return (List) new Gson().fromJson(string, new TypeToken<List<User>>() { // from class: X.08Bl
            }.getType());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.pri9", "gpar9see2uslij", "java/lang/Exception", ProfileManager.VERSION);
            C1G59.LJIILJJIL(C0GHI.LIZIZ, "HLY -> ", "getPartSeeUserListJson: error = " + e);
            return null;
        }
    }

    @Override // X.C1DBD
    public final void LIZ(int i) {
        Keva keva = LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LJIIIIZZ());
        sb.append("last_select_permission");
        keva.storeInt(StringBuilderCache.release(sb), i);
    }

    @Override // X.C1DBD
    public final void LIZJ(boolean z) {
        Keva keva = LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LJIIIIZZ());
        sb.append("exclude_user_setting");
        keva.storeBoolean(StringBuilderCache.release(sb), z);
    }

    @Override // X.C1DBD
    public final void LIZIZ(List<String> list) {
        String json = GsonProtectorUtils.toJson(new Gson(), list);
        Keva keva = LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LJIIIIZZ());
        sb.append("dont_share_user_list_json");
        keva.storeString(StringBuilderCache.release(sb), json);
    }

    @Override // X.C1DBD
    public final void LIZLLL(List<User> list) {
        List listLJIIIZ;
        Gson gson = new Gson();
        if (list != null) {
            listLJIIIZ = LJIIIZ(list);
        } else {
            listLJIIIZ = null;
        }
        String json = GsonProtectorUtils.toJson(gson, listLJIIIZ);
        Keva keva = LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LJIIIIZZ());
        sb.append("exclude_user_list_json");
        keva.storeString(StringBuilderCache.release(sb), json);
    }

    @Override // X.C1DBD
    public final void LJFF(List<User> list) {
        String json = GsonProtectorUtils.toJson(new Gson(), list);
        Keva keva = LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LJIIIIZZ());
        sb.append("part_see_user_list_json");
        keva.storeString(StringBuilderCache.release(sb), json);
    }

    public static List LJIIIZ(List list) {
        String currentUserID;
        String uid;
        String currentSecUserID;
        InterfaceC497690JWy interfaceC497690JWy = C2317371Fga.LJIJI;
        String str = "";
        if (interfaceC497690JWy == null || (currentUserID = interfaceC497690JWy.getCurrentUserID()) == null) {
            currentUserID = "";
        }
        InterfaceC497690JWy interfaceC497690JWy2 = C2317371Fga.LJIJI;
        if (interfaceC497690JWy2 != null && (currentSecUserID = interfaceC497690JWy2.getCurrentSecUserID()) != null) {
            str = currentSecUserID;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            User user = (User) obj;
            String secUid = null;
            if (user != null) {
                uid = user.getUid();
            } else {
                uid = null;
            }
            if (Intrinsics.areEqual(uid, currentUserID)) {
                if (user != null) {
                    secUid = user.getSecUid();
                }
                if (!Intrinsics.areEqual(secUid, str)) {
                }
            }
            arrayList.add(obj);
        }
        return CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
    }
}
