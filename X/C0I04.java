package X;

import com.bytedance.user.engagement.common.service.SettingsServiceImpl;
import com.bytedance.user.engagement.sys.suggestion.helper.UgEvent;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0I04, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0I04 {
    public static volatile boolean LIZIZ;
    public static long LIZLLL;
    public static long LJ;
    public static long LJFF;
    public static final C0I04 LIZ = new C0I04();
    public static final Set<C0I0I> LIZJ = new LinkedHashSet();

    public static void LIZIZ(String str) {
        if (str == null) {
            str = "";
        }
        C463080Hz5.LIZ("SysSuggestionChannelManagerServiceImpl", Intrinsics.stringPlus("set latest secUid ", str));
        SettingsServiceImpl.LIZ.LIZ().LJJLIIIJJIZ(str);
    }

    public final void LIZ(C0I0I listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        LIZJ.add(listener);
        synchronized (this) {
            if (!LIZIZ) {
                LIZIZ = true;
                C0I1Q.LIZIZ(null, new InterfaceC453850HkC<C449250Hcm>() { // from class: X.0I05
                    @Override // X.InterfaceC453850HkC
                    public final void onCall(C449250Hcm c449250Hcm) {
                        String str;
                        String str2;
                        String str3;
                        C449250Hcm c449250Hcm2 = c449250Hcm;
                        if (c449250Hcm2 == null) {
                            str = null;
                        } else {
                            str = c449250Hcm2.LIZ;
                        }
                        C463080Hz5.LIZ("SysSuggestionChannelManagerServiceImpl", Intrinsics.stringPlus("on account switch,secUid:", str));
                        C0I04 c0i04 = C0I04.LIZ;
                        if (System.currentTimeMillis() - C0I04.LIZLLL > 1000) {
                            if (c449250Hcm2 == null) {
                                str2 = null;
                            } else {
                                str2 = c449250Hcm2.LIZ;
                            }
                            C0I04.LIZIZ(str2);
                            C0I04.LIZLLL = System.currentTimeMillis();
                            for (C0I0I c0i0i : C0I04.LIZJ) {
                                UgEvent ugEvent = UgEvent.SwitchAccount;
                                if (c449250Hcm2 == null) {
                                    str3 = null;
                                } else {
                                    str3 = c449250Hcm2.LIZ;
                                }
                                c0i0i.onEvent(ugEvent, str3);
                            }
                            return;
                        }
                        C463080Hz5.LIZ("SysSuggestionChannelManagerServiceImpl", "repeat event, do nothing");
                    }
                });
                C0I1Q.LIZIZ(null, new InterfaceC453850HkC<C449240Hcl>() { // from class: X.0I06
                    @Override // X.InterfaceC453850HkC
                    public final void onCall(C449240Hcl c449240Hcl) {
                        String str;
                        String str2;
                        String str3;
                        C449240Hcl c449240Hcl2 = c449240Hcl;
                        if (c449240Hcl2 == null) {
                            str = null;
                        } else {
                            str = c449240Hcl2.LIZ;
                        }
                        C463080Hz5.LIZ("SysSuggestionChannelManagerServiceImpl", Intrinsics.stringPlus("on account login,secUid:", str));
                        C0I04 c0i04 = C0I04.LIZ;
                        if (System.currentTimeMillis() - C0I04.LJ > 1000) {
                            if (c449240Hcl2 == null) {
                                str2 = null;
                            } else {
                                str2 = c449240Hcl2.LIZ;
                            }
                            C0I04.LIZIZ(str2);
                            C0I04.LJ = System.currentTimeMillis();
                            for (C0I0I c0i0i : C0I04.LIZJ) {
                                UgEvent ugEvent = UgEvent.Login;
                                if (c449240Hcl2 == null) {
                                    str3 = null;
                                } else {
                                    str3 = c449240Hcl2.LIZ;
                                }
                                c0i0i.onEvent(ugEvent, str3);
                            }
                            return;
                        }
                        C463080Hz5.LIZ("SysSuggestionChannelManagerServiceImpl", "repeat event, do nothing");
                    }
                });
                C0I1Q.LIZIZ(null, new InterfaceC453850HkC<C804050VZg>() { // from class: X.0I07
                    @Override // X.InterfaceC453850HkC
                    public final void onCall(C804050VZg c804050VZg) {
                        C463080Hz5.LIZ("SysSuggestionChannelManagerServiceImpl", "on account logout");
                        C0I04 c0i04 = C0I04.LIZ;
                        if (System.currentTimeMillis() - C0I04.LJFF > 1000) {
                            C0I04.LIZIZ("");
                            C0I04.LJFF = System.currentTimeMillis();
                            Iterator<C0I0I> it = C0I04.LIZJ.iterator();
                            while (it.hasNext()) {
                                it.next().onEvent(UgEvent.Logout, null);
                            }
                            return;
                        }
                        C463080Hz5.LIZ("SysSuggestionChannelManagerServiceImpl", "repeat event, do nothing");
                    }
                });
            }
        }
    }
}
