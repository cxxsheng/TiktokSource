package X;

import O.O;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.profile.cardentry.CardReportEvent;
import com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView;
import com.ss.android.ugc.aweme.profile.experiment.ProfileCloneXCardShowTimesSetting;
import com.ss.android.ugc.aweme.profile.model.CardEntry;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10QT, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10QT implements InterfaceC19407610pb {
    public C779870Ubm a;
    public String b;
    public int c;

    @Override // X.InterfaceC19407610pb
    public final boolean LJIIIIZZ() {
        return !C1AVY.b.LIZ();
    }

    @Override // X.InterfaceC19407610pb
    public final InterfaceC19408910po LIZJ(C19408410pj c19408410pj, IProfileCardEntryView iProfileCardEntryView, final FragmentActivity fragmentActivity) {
        String strLIZ;
        String str;
        String str2;
        if (iProfileCardEntryView != null) {
            iProfileCardEntryView.LIZJ(c19408410pj);
        }
        try {
            CardEntry cardEntry = c19408410pj.LIZLLL;
            if (cardEntry != null && (str2 = cardEntry.cardData) != null) {
                this.a = (C779870Ubm) new Gson().fromJson(str2, C779870Ubm.class);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.clo4.clo83", "incarent1", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(e);
        }
        C779870Ubm c779870Ubm = this.a;
        if (c779870Ubm != null && (strLIZ = c779870Ubm.LIZ()) != null && strLIZ.length() != 0) {
            Keva repo = Keva.getRepo(O.C("clonex_profile_act_", AccountProxyService.userService().getCurUserId()));
            String string = repo.getString("clonex_profile_act_id", "");
            this.b = string;
            if (!Intrinsics.areEqual(string, c779870Ubm.LIZ())) {
                String strLIZ2 = c779870Ubm.LIZ();
                this.b = strLIZ2;
                repo.storeString("clonex_profile_act_id", strLIZ2);
            }
            this.c = repo.getInt(this.b, 0);
            boolean z = repo.getBoolean(O.C("clonex_profile_act_click_", this.b), false);
            String string2 = null;
            if (this.c <= ProfileCloneXCardShowTimesSetting.LIZ() && !z) {
                if (iProfileCardEntryView != null) {
                    String strLIZJ = c779870Ubm.LIZJ();
                    if (strLIZJ == null) {
                        if (fragmentActivity != null) {
                            string2 = fragmentActivity.getString(R.string.__res_0x7f116d92);
                        }
                    } else {
                        string2 = strLIZJ;
                    }
                    iProfileCardEntryView.LJIIIZ(string2);
                }
            } else if (iProfileCardEntryView != null) {
                CardEntry cardEntry2 = c19408410pj.LIZLLL;
                if (cardEntry2 != null && (str = cardEntry2.subtitle) != null) {
                    string2 = str;
                } else if (fragmentActivity != null) {
                    string2 = fragmentActivity.getString(R.string.__res_0x7f116d92);
                }
                iProfileCardEntryView.LJIIIZ(string2);
            }
        }
        return new InterfaceC19408910po() { // from class: X.10QS
            @Override // X.InterfaceC19408910po
            public final /* synthetic */ void LIZ(IProfileCardEntryView iProfileCardEntryView2, boolean z2, boolean z3) {
            }

            @Override // X.InterfaceC19408910po
            public final /* synthetic */ Object LIZLLL(C19408410pj c19408410pj2, CardReportEvent cardReportEvent) {
                return null;
            }

            @Override // X.InterfaceC19408910po
            public final /* synthetic */ void LJ(C19408410pj c19408410pj2, C19411410qD c19411410qD) {
            }

            @Override // X.InterfaceC19408910po
            public final /* synthetic */ void LJI(C19408410pj c19408410pj2, C19411410qD c19411410qD) {
            }

            @Override // X.InterfaceC19408910po
            public final /* synthetic */ void LJII(C19408410pj c19408410pj2, IProfileCardEntryView iProfileCardEntryView2, boolean z2) {
            }

            @Override // X.InterfaceC19408910po
            public final /* synthetic */ void LJIIJ(IProfileCardEntryView iProfileCardEntryView2) {
            }

            @Override // X.InterfaceC19408910po
            public final void LIZIZ(IProfileCardEntryView iProfileCardEntryView2, C19408410pj c19408410pj2) {
                String str3;
                String str4;
                C10QT c10qt = this.a;
                CardEntry cardEntry3 = c19408410pj2.LIZLLL;
                String string3 = null;
                if (cardEntry3 != null && cardEntry3.cardData != null) {
                    if (cardEntry3 != null) {
                        try {
                            String str5 = cardEntry3.cardData;
                            if (str5 != null) {
                                c10qt.a = (C779870Ubm) new Gson().fromJson(str5, C779870Ubm.class);
                            }
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pr.clo4.CloneXProfileCard$initCardEntry$3", "oucarep", "java/lang/Exception", ProfileManager.VERSION);
                            c10qt.a = null;
                            CrashlyticsWrapper.logException(e2);
                        }
                    }
                } else {
                    c10qt.a = null;
                }
                C10QT c10qt2 = this.a;
                C779870Ubm c779870Ubm2 = c10qt2.a;
                if (c779870Ubm2 == null) {
                    c10qt2.b = null;
                    if (iProfileCardEntryView2 != null) {
                        CardEntry cardEntry4 = c19408410pj2.LIZLLL;
                        if (cardEntry4 != null && (str4 = cardEntry4.subtitle) != null) {
                            string3 = str4;
                        } else {
                            FragmentActivity fragmentActivity2 = fragmentActivity;
                            if (fragmentActivity2 != null) {
                                string3 = fragmentActivity2.getString(R.string.__res_0x7f116d92);
                            }
                        }
                        iProfileCardEntryView2.LJIIIZ(string3);
                        return;
                    }
                    return;
                }
                FragmentActivity fragmentActivity3 = fragmentActivity;
                String strLIZ3 = c779870Ubm2.LIZ();
                if (strLIZ3 == null || strLIZ3.length() == 0) {
                    return;
                }
                Keva repo2 = Keva.getRepo(O.C("clonex_profile_act_", AccountProxyService.userService().getCurUserId()));
                String string4 = repo2.getString("clonex_profile_act_id", "");
                c10qt2.b = string4;
                if (!Intrinsics.areEqual(string4, c779870Ubm2.LIZ())) {
                    String strLIZ4 = c779870Ubm2.LIZ();
                    c10qt2.b = strLIZ4;
                    repo2.storeString("clonex_profile_act_id", strLIZ4);
                }
                int i = repo2.getInt(c10qt2.b, 0);
                c10qt2.c = i;
                if (i == 0) {
                    c10qt2.c = 1;
                    repo2.storeInt(c10qt2.b, 1);
                }
                boolean z2 = repo2.getBoolean(O.C("clonex_profile_act_click_", c10qt2.b), false);
                if (c10qt2.c <= ProfileCloneXCardShowTimesSetting.LIZ() && !z2) {
                    if (iProfileCardEntryView2 == null) {
                        return;
                    }
                    String strLIZJ2 = c779870Ubm2.LIZJ();
                    if (strLIZJ2 == null) {
                        if (fragmentActivity3 != null) {
                            string3 = fragmentActivity3.getString(R.string.__res_0x7f116d92);
                        }
                    } else {
                        string3 = strLIZJ2;
                    }
                    iProfileCardEntryView2.LJIIIZ(string3);
                    return;
                }
                if (iProfileCardEntryView2 == null) {
                    return;
                }
                CardEntry cardEntry5 = c19408410pj2.LIZLLL;
                if (cardEntry5 != null && (str3 = cardEntry5.subtitle) != null) {
                    string3 = str3;
                } else if (fragmentActivity3 != null) {
                    string3 = fragmentActivity3.getString(R.string.__res_0x7f116d92);
                }
                iProfileCardEntryView2.LJIIIZ(string3);
            }

            /* JADX WARN: Removed duplicated region for block: B:37:0x009e  */
            /* JADX WARN: Removed duplicated region for block: B:40:0x00a5  */
            /* JADX WARN: Removed duplicated region for block: B:49:0x00e1  */
            /* JADX WARN: Removed duplicated region for block: B:52:0x0106  */
            /* JADX WARN: Removed duplicated region for block: B:56:0x0129  */
            /* JADX WARN: Removed duplicated region for block: B:62:0x0137  */
            /* JADX WARN: Removed duplicated region for block: B:64:0x0143  */
            /* JADX WARN: Removed duplicated region for block: B:72:0x015f  */
            /* JADX WARN: Removed duplicated region for block: B:74:0x0164  */
            @Override // X.InterfaceC19408910po
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean LJFF(X.C19408410pj r16, com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView r17, androidx.fragment.app.FragmentActivity r18) {
                /*
                    Method dump skipped, instructions count: 362
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C10QS.LJFF(X.10pj, com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView, androidx.fragment.app.FragmentActivity):boolean");
            }

            @Override // X.InterfaceC19408910po
            public final void LJIIIZ(C19408410pj c19408410pj2, IProfileCardEntryView iProfileCardEntryView2, boolean z2, boolean z3, int i) {
                boolean z4;
                String string3;
                String string4;
                CardEntry cardEntry3;
                String string5;
                CardEntry cardEntry4;
                String str3 = this.a.b;
                if (str3 != null && str3.length() != 0) {
                    z4 = false;
                } else {
                    z4 = true;
                }
                CharSequence subTitleText = null;
                if (!z4) {
                    String curUserId = AccountProxyService.userService().getCurUserId();
                    StringBuilder sb = new StringBuilder("clonex_profile_act_");
                    this.a.getClass();
                    sb.append(curUserId);
                    Keva repo2 = Keva.getRepo(sb.toString());
                    C10QT c10qt = this.a;
                    c10qt.c = repo2.getInt(c10qt.b, 0);
                    if (z3) {
                        StringBuilder sb2 = new StringBuilder("clonex_profile_act_click_");
                        this.a.getClass();
                        sb2.append(this.a.b);
                        boolean z5 = repo2.getBoolean(sb2.toString(), false);
                        if (this.a.c <= ProfileCloneXCardShowTimesSetting.LIZ() && !z5) {
                            C10QT c10qt2 = this.a;
                            int i2 = c10qt2.c + 1;
                            c10qt2.c = i2;
                            repo2.storeInt(c10qt2.b, i2);
                        } else if (iProfileCardEntryView2 != null) {
                            if (c19408410pj2 == null || (cardEntry4 = c19408410pj2.LIZLLL) == null || (string5 = cardEntry4.subtitle) == null) {
                                FragmentActivity fragmentActivity2 = fragmentActivity;
                                if (fragmentActivity2 != null) {
                                    string5 = fragmentActivity2.getString(R.string.__res_0x7f116d92);
                                } else {
                                    string5 = null;
                                }
                            }
                            iProfileCardEntryView2.LJIIIZ(string5);
                        }
                    } else {
                        if (this.a.c < ProfileCloneXCardShowTimesSetting.LIZ() || iProfileCardEntryView2 == null) {
                            return;
                        }
                        if (c19408410pj2 == null || (cardEntry3 = c19408410pj2.LIZLLL) == null || (string4 = cardEntry3.subtitle) == null) {
                            FragmentActivity fragmentActivity3 = fragmentActivity;
                            if (fragmentActivity3 != null) {
                                string4 = fragmentActivity3.getString(R.string.__res_0x7f116d92);
                            } else {
                                string4 = null;
                            }
                        }
                        iProfileCardEntryView2.LJIIIZ(string4);
                        return;
                    }
                } else if (!z3) {
                    return;
                }
                if (c19408410pj2 != null) {
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(c19408410pj2.LIZIZ);
                    sb3.append('-');
                    sb3.append(c19408410pj2.LIZ + 1);
                    string3 = sb3.toString();
                } else {
                    string3 = "";
                }
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", "personal_homepage");
                if (iProfileCardEntryView2 != null) {
                    subTitleText = iProfileCardEntryView2.getSubTitleText();
                }
                eventMapBuilderNewBuilder.appendParam("sub_content", subTitleText);
                eventMapBuilderNewBuilder.appendParam("index", string3);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("show_avatar_entrance", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.clonex.CloneXProfileCard", "com.ss.android.ugc.aweme.profile.clonex.CloneXProfileCard$initCardEntry$3", "onPageVisibleChanged", "(Lcom/ss/android/ugc/aweme/profile/cardentry/ProfileCardEventParams;Lcom/ss/android/ugc/aweme/profile/cardentry/IProfileCardEntryView;ZZI)V", "0");
            }
        };
    }
}
