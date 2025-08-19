package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19h2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public abstract class AbstractC21647719h2 extends AbstractC21633419ej {
    public static final C565630M0g w = new C565630M0g();
    public InterfaceC1003990c7m p;
    public InterfaceC21647819h3 q;
    public InterfaceC21647819h3 r;
    public InterfaceC202448143f s;
    public final MutableLiveData<C1008700cFN> o = new MutableLiveData<>();

    /* renamed from: t, reason: collision with root package name */
    public final MutableLiveData<C20212813wB> f4538t = new MutableLiveData<>();
    public final MutableLiveData<Boolean> u = new MutableLiveData<>();
    public String v = "";

    @JvmStatic
    public static final AbstractC21647719h2 Ql1(FragmentActivity fragmentActivity) {
        w.getClass();
        return C565630M0g.LIZ(fragmentActivity);
    }

    public abstract Fragment Rl1();

    public abstract Fragment Sl1(boolean z);

    public final boolean Ul1() {
        InterfaceC202448143f interfaceC202448143f = this.s;
        if (interfaceC202448143f == null) {
            return false;
        }
        interfaceC202448143f.LIZ();
        Boolean bool = Boolean.FALSE;
        Intrinsics.checkNotNull(bool);
        return bool.booleanValue();
    }

    public final boolean Vl1() {
        InterfaceC21647819h3 interfaceC21647819h3 = this.q;
        if (interfaceC21647819h3 == null) {
            return false;
        }
        Boolean boolValueOf = Boolean.valueOf(interfaceC21647819h3.LIZ());
        Intrinsics.checkNotNull(boolValueOf);
        return boolValueOf.booleanValue();
    }

    public final boolean Wl1() {
        Boolean boolValueOf;
        if (this.q == null) {
            return false;
        }
        InterfaceC21647819h3 interfaceC21647819h3 = this.r;
        if (interfaceC21647819h3 != null) {
            boolValueOf = Boolean.valueOf(interfaceC21647819h3.LIZ());
        } else {
            boolValueOf = null;
        }
        Intrinsics.checkNotNull(boolValueOf);
        return boolValueOf.booleanValue();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final String Tl1() {
        String strM7;
        String str = this.j;
        if (str != null) {
            switch (str.hashCode()) {
                case -1996153217:
                    if (!str.equals("NEARBY")) {
                        return "";
                    }
                    return "homepage_fresh";
                case -1382453013:
                    if (str.equals("NOTIFICATION")) {
                        return "message";
                    }
                    break;
                case -185686991:
                    if (str.equals("DUOSHAN_DISCOVERY")) {
                        return "homepage_discovery";
                    }
                    break;
                case 2223327:
                    if (str.equals("HOME")) {
                        int iIl1 = il1(al1());
                        if (iIl1 != 1) {
                            if (iIl1 != 7) {
                                if (iIl1 == 0) {
                                    return "homepage_hot";
                                }
                                if (iIl1 == 30) {
                                    return "homepage_xtab";
                                }
                                if (iIl1 == 22) {
                                    return "homepage_familiar";
                                }
                                if (iIl1 == 31) {
                                    return "homepage_learn";
                                }
                                if (iIl1 == 50) {
                                    return "homepage_pad_game";
                                }
                                if (iIl1 == 52) {
                                    return "homepage_ecom_merge";
                                }
                                if (iIl1 == 54) {
                                    return "homepage_trending";
                                }
                                C1BTA c1bta = C1BTA.LIZIZ;
                                strM7 = "homepage_playlet_stream";
                                if (iIl1 != c1bta.LJIJI("homepage_playlet_stream")) {
                                    if (iIl1 == c1bta.LJIJI("homepage_pad_kids_v2")) {
                                        return "homepage_pad_kids";
                                    }
                                    if (iIl1 == c1bta.LJIJI("homepage_mediumvideo_feed")) {
                                        return "homepage_mediumvideo_feed";
                                    }
                                }
                                return strM7;
                            }
                            return "homepage_fresh";
                        }
                        return "homepage_follow";
                    }
                    break;
                case 2614219:
                    if (str.equals("USER")) {
                        return "personal_homepage";
                    }
                    break;
                case 117888373:
                    if (str.equals("FRIENDS")) {
                        return "homepage_friends";
                    }
                    break;
                case 1570034309:
                    if (str.equals("FAMILIAR")) {
                        strM7 = C1BXN.LIZIZ.M7(Yk1());
                        if (strM7 == null) {
                            return "";
                        }
                        return strM7;
                    }
                    break;
                case 2079338417:
                    if (!str.equals("FOLLOW")) {
                        return "";
                    }
                    return "homepage_follow";
            }
        }
        return "";
    }
}
