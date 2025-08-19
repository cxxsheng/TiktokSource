package X;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cSQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1016790cSQ {
    public static final /* synthetic */ int LIZ = 0;

    public static CharSequence LIZ(Context context, AnonymousClass0344 richText, C962400b2h c962400b2h, InterfaceC1016820cST interfaceC1016820cST) {
        String strLIZ;
        String str;
        boolean z;
        String title;
        boolean z2;
        boolean z3;
        boolean z4;
        String str2;
        String str3;
        String strLIZIZ;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        String strLIZIZ2;
        String strLIZIZ3;
        boolean z9;
        boolean z10;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(richText, "richText");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        List<C1016800cSR> listLIZ = richText.LIZ();
        boolean z11 = true;
        if (listLIZ != null) {
            for (C1016800cSR c1016800cSR : listLIZ) {
                if (c1016800cSR.LIZIZ() == null) {
                    title = c1016800cSR.LIZJ();
                } else {
                    C1016810cSS c1016810cSSLIZIZ = c1016800cSR.LIZIZ();
                    if (c1016810cSSLIZIZ != null) {
                        strLIZ = c1016810cSSLIZIZ.LIZ();
                    } else {
                        strLIZ = null;
                    }
                    if (Intrinsics.areEqual(strLIZ, "tab_id")) {
                        C1016810cSS c1016810cSSLIZIZ2 = c1016800cSR.LIZIZ();
                        if (c1016810cSSLIZIZ2 != null) {
                            strLIZIZ = c1016810cSSLIZIZ2.LIZIZ();
                        } else {
                            strLIZIZ = null;
                        }
                        if (strLIZIZ != null && strLIZIZ.length() != 0) {
                            z5 = false;
                        } else {
                            z5 = true;
                        }
                        if (z5) {
                            if (interfaceC1016820cST != null) {
                                interfaceC1016820cST.LIZ(c1016800cSR.LIZJ(), null, "tab_id");
                            }
                        } else {
                            ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
                            if (topTabAbility != null) {
                                C1016810cSS c1016810cSSLIZIZ3 = c1016800cSR.LIZIZ();
                                if (c1016810cSSLIZIZ3 != null) {
                                    strLIZIZ3 = c1016810cSSLIZIZ3.LIZIZ();
                                } else {
                                    strLIZIZ3 = null;
                                }
                                title = topTabAbility.getTitle(strLIZIZ3);
                            } else {
                                title = null;
                            }
                            if (title != null && title.length() != 0) {
                                z6 = false;
                            } else {
                                z6 = true;
                            }
                            if (!(!z6)) {
                                title = null;
                            }
                            if (title == null) {
                                IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
                                if (bottomTabAbility != null) {
                                    C1016810cSS c1016810cSSLIZIZ4 = c1016800cSR.LIZIZ();
                                    if (c1016810cSSLIZIZ4 != null) {
                                        strLIZIZ2 = c1016810cSSLIZIZ4.LIZIZ();
                                    } else {
                                        strLIZIZ2 = null;
                                    }
                                    title = bottomTabAbility.getTitle(strLIZIZ2);
                                } else {
                                    title = null;
                                }
                            }
                            if (title != null && title.length() != 0) {
                                z7 = false;
                            } else {
                                z7 = true;
                            }
                            if (z7) {
                                if (interfaceC1016820cST != null) {
                                    interfaceC1016820cST.LIZ(c1016800cSR.LIZJ(), null, "tab_id");
                                }
                            } else {
                                String strLIZJ = c1016800cSR.LIZJ();
                                if (strLIZJ != null && strLIZJ.length() != 0) {
                                    z8 = false;
                                } else {
                                    z8 = true;
                                }
                                if (!z8 && !Intrinsics.areEqual(c1016800cSR.LIZJ(), title) && interfaceC1016820cST != null) {
                                    interfaceC1016820cST.LIZ(c1016800cSR.LIZJ(), title, "tab_id");
                                }
                            }
                        }
                        title = null;
                    } else {
                        if (Intrinsics.areEqual(strLIZ, "input_tab_id")) {
                            if (c962400b2h != null) {
                                str = c962400b2h.LIZ;
                            } else {
                                str = null;
                            }
                            if (str != null && str.length() != 0) {
                                z = false;
                            } else {
                                z = true;
                            }
                            if (z) {
                                if (interfaceC1016820cST != null) {
                                    interfaceC1016820cST.LIZ(c1016800cSR.LIZJ(), null, "input_tab_id");
                                }
                            } else {
                                ITopTabAbility topTabAbility2 = EzHomePage.getTopTabAbility();
                                if (topTabAbility2 != null) {
                                    if (c962400b2h != null) {
                                        str3 = c962400b2h.LIZ;
                                    } else {
                                        str3 = null;
                                    }
                                    title = topTabAbility2.getTitle(str3);
                                } else {
                                    title = null;
                                }
                                if (title != null && title.length() != 0) {
                                    z2 = false;
                                } else {
                                    z2 = true;
                                }
                                if (!(!z2)) {
                                    title = null;
                                }
                                if (title == null) {
                                    IHomeBottomTabAbility bottomTabAbility2 = EzHomePage.getBottomTabAbility();
                                    if (bottomTabAbility2 != null) {
                                        if (c962400b2h != null) {
                                            str2 = c962400b2h.LIZ;
                                        } else {
                                            str2 = null;
                                        }
                                        title = bottomTabAbility2.getTitle(str2);
                                    } else {
                                        title = null;
                                    }
                                }
                                if (title != null && title.length() != 0) {
                                    z3 = false;
                                } else {
                                    z3 = true;
                                }
                                if (z3) {
                                    if (interfaceC1016820cST != null) {
                                        interfaceC1016820cST.LIZ(c1016800cSR.LIZJ(), null, "input_tab_id");
                                    }
                                } else {
                                    String strLIZJ2 = c1016800cSR.LIZJ();
                                    if (strLIZJ2 != null && strLIZJ2.length() != 0) {
                                        z4 = false;
                                    } else {
                                        z4 = true;
                                    }
                                    if (!z4 && !Intrinsics.areEqual(c1016800cSR.LIZJ(), title) && interfaceC1016820cST != null) {
                                        interfaceC1016820cST.LIZ(c1016800cSR.LIZJ(), title, "input_tab_id");
                                    }
                                }
                            }
                        } else if (interfaceC1016820cST != null) {
                            interfaceC1016820cST.LIZ(c1016800cSR.LIZJ(), null, "no_valid_value");
                        }
                        title = null;
                    }
                }
                if (title != null && title.length() != 0) {
                    z9 = false;
                } else {
                    z9 = true;
                }
                if (!z9) {
                    SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(title);
                    String strLIZ2 = c1016800cSR.LIZ();
                    if (strLIZ2 != null && strLIZ2.length() != 0) {
                        z10 = false;
                    } else {
                        z10 = true;
                    }
                    if (!z10) {
                        try {
                            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(c1016800cSR.LIZ());
                        } catch (IllegalArgumentException e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.api.ric3", "gericte", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextReverse);
                        }
                    } else {
                        iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextReverse);
                    }
                    spannableStringBuilder2.setSpan(new ForegroundColorSpan(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2), 0, spannableStringBuilder2.length(), 33);
                    spannableStringBuilder.append((CharSequence) spannableStringBuilder2);
                }
            }
        }
        if (spannableStringBuilder.length() != 0) {
            z11 = false;
        }
        if (z11) {
            return null;
        }
        return spannableStringBuilder;
    }
}
