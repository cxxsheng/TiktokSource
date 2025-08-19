package X;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.profile.cardentry.CardReportEvent;
import com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView;
import com.ss.android.ugc.aweme.profile.model.CardEntry;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Collection;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* renamed from: X.19Cf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21542219Cf implements InterfaceC19407610pb {
    public static final /* synthetic */ int a = 0;

    @Override // X.InterfaceC19407610pb
    public final /* synthetic */ boolean LJIIIIZZ() {
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0091  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView r16, X.C19408410pj r17) {
        /*
            r4 = r17
            com.ss.android.ugc.aweme.profile.model.User r1 = r4.LIZJ
            r14 = 0
            r6 = r16
            if (r1 == 0) goto Le7
            java.lang.String r11 = r1.getUid()
            if (r11 == 0) goto Le7
            int r0 = r11.length()
            r5 = 1
            if (r0 == 0) goto Le7
            boolean r2 = X.C10W6.LJIL(r1)
            r8 = 0
            java.lang.String r9 = "1"
            java.lang.String r7 = "java/lang/Throwable"
            r0 = 0
            if (r2 == 0) goto L3f
            java.lang.String r2 = "vip_card_entry_store"
            com.bytedance.keva.Keva r3 = com.bytedance.keva.Keva.getRepo(r2)
            java.lang.String r2 = X.C20020413Ex.LIZJ()
            long r11 = r3.getLong(r2, r0)
            java.lang.String r10 = "UserLatestInteractMsgSec"
        L33:
            com.ss.android.ugc.aweme.profile.model.CardEntry r3 = r4.LIZLLL
            java.lang.String r2 = "getCardEntry(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r2)
            java.lang.String r2 = r3.cardData
            if (r2 == 0) goto Le7
            goto Lb6
        L3f:
            java.util.List r3 = X.C20020413Ex.LIZIZ()
            boolean r2 = r3.isEmpty()
            if (r2 != 0) goto L91
            java.util.Iterator r3 = r3.iterator()
        L4d:
            boolean r2 = r3.hasNext()
            r10 = 2
            if (r2 == 0) goto L7d
            java.lang.Object r12 = r3.next()
            r2 = r12
            java.lang.String r2 = (java.lang.String) r2
            boolean r2 = kotlin.text.StringsKt.startsWith$default(r2, r11, r14, r10, r8)
            if (r2 == 0) goto L4d
        L61:
            java.lang.String r12 = (java.lang.String) r12
            if (r12 == 0) goto L91
            java.lang.String r2 = "|"
            java.lang.String[] r13 = new java.lang.String[]{r2}
            r16 = 6
            r17 = 0
            r15 = r14
            java.util.List r3 = kotlin.text.StringsKt.split$default(r12, r13, r14, r15, r16, r17)
            if (r3 == 0) goto L91
            int r2 = r3.size()
            if (r2 != r10) goto L91
            goto L7f
        L7d:
            r12 = r8
            goto L61
        L7f:
            java.lang.Object r2 = r3.get(r5)     // Catch: java.lang.Throwable -> L94
            java.lang.String r2 = (java.lang.String) r2     // Catch: java.lang.Throwable -> L94
            long r2 = java.lang.Long.parseLong(r2)     // Catch: java.lang.Throwable -> L94
            java.lang.Long r3 = java.lang.Long.valueOf(r2)     // Catch: java.lang.Throwable -> L94
            kotlin.Result.m1866constructorimpl(r3)     // Catch: java.lang.Throwable -> L94
            goto La3
        L91:
            r11 = 0
            goto Lb2
        L94:
            r10 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.pr.car1.vip7"
            java.lang.String r2 = "finguelastim3"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r10, r3, r2, r7, r9)
            java.lang.Object r3 = kotlin.ResultKt.createFailure(r10)
            kotlin.Result.m1866constructorimpl(r3)
        La3:
            boolean r2 = kotlin.Result.m1872isFailureimpl(r3)
            if (r2 == 0) goto Laa
            r3 = r8
        Laa:
            java.lang.Long r3 = (java.lang.Long) r3
            if (r3 == 0) goto L91
            long r11 = r3.longValue()
        Lb2:
            java.lang.String r10 = "AuthorContentFeedUpdateSec"
            goto L33
        Lb6:
            org.json.JSONObject r3 = new org.json.JSONObject     // Catch: java.lang.Throwable -> Lbf
            r3.<init>(r2)     // Catch: java.lang.Throwable -> Lbf
            kotlin.Result.m1866constructorimpl(r3)     // Catch: java.lang.Throwable -> Lbf
            goto Lce
        Lbf:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.pr.car1.vip8"
            java.lang.String r2 = "ureddot"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r7, r9)
            java.lang.Object r3 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r3)
        Lce:
            boolean r2 = kotlin.Result.m1872isFailureimpl(r3)
            if (r2 != 0) goto Ld5
            r8 = r3
        Ld5:
            org.json.JSONObject r8 = (org.json.JSONObject) r8
            if (r8 == 0) goto Le7
            long r1 = r8.optLong(r10, r0)
            int r0 = (r1 > r11 ? 1 : (r1 == r11 ? 0 : -1))
            if (r0 <= 0) goto Le7
            if (r6 == 0) goto Le6
            r6.LJIILLIIL(r5)
        Le6:
            return
        Le7:
            if (r6 == 0) goto Lec
            r6.LJIILLIIL(r14)
        Lec:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21542219Cf.LIZ(com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView, X.10pj):void");
    }

    @Override // X.InterfaceC19407610pb
    public final InterfaceC19408910po LIZJ(C19408410pj c19408410pj, IProfileCardEntryView iProfileCardEntryView, FragmentActivity fragmentActivity) {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initCardEntry.cardData:");
        CardEntry cardEntry = c19408410pj.LIZLLL;
        if (cardEntry != null) {
            str = cardEntry.cardData;
        } else {
            str = null;
        }
        sb.append(str);
        StringBuilderCache.release(sb);
        if (iProfileCardEntryView != null) {
            iProfileCardEntryView.LIZJ(c19408410pj);
        }
        LIZ(iProfileCardEntryView, c19408410pj);
        final CardEntry cardEntry2 = c19408410pj.LIZLLL;
        return new InterfaceC19408910po(this, cardEntry2) { // from class: X.19Cg
            public final C21542219Cf a;
            public CardEntry b;

            @Override // X.InterfaceC19408910po
            public final /* synthetic */ void LIZ(IProfileCardEntryView iProfileCardEntryView2, boolean z, boolean z2) {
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
            public final /* synthetic */ void LJII(C19408410pj c19408410pj2, IProfileCardEntryView iProfileCardEntryView2, boolean z) {
            }

            @Override // X.InterfaceC19408910po
            public final /* synthetic */ void LJIIIZ(C19408410pj c19408410pj2, IProfileCardEntryView iProfileCardEntryView2, boolean z, boolean z2, int i) {
            }

            @Override // X.InterfaceC19408910po
            public final /* synthetic */ void LJIIJ(IProfileCardEntryView iProfileCardEntryView2) {
            }

            {
                Intrinsics.checkNotNullParameter(this, "service");
                this.a = this;
                this.b = cardEntry2;
            }

            @Override // X.InterfaceC19408910po
            public final void LIZIZ(IProfileCardEntryView iProfileCardEntryView2, C19408410pj c19408410pj2) {
                String str2;
                iProfileCardEntryView2.LIZJ(c19408410pj2);
                this.b = c19408410pj2.LIZLLL;
                iProfileCardEntryView2.LIZJ(c19408410pj2);
                this.a.getClass();
                C21542219Cf.LIZ(iProfileCardEntryView2, c19408410pj2);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Listener.onUpdateCardEventParams.cardData:");
                CardEntry cardEntry3 = c19408410pj2.LIZLLL;
                if (cardEntry3 != null) {
                    str2 = cardEntry3.cardData;
                } else {
                    str2 = null;
                }
                sb2.append(str2);
                StringBuilderCache.release(sb2);
            }

            @Override // X.InterfaceC19408910po
            public final boolean LJFF(C19408410pj c19408410pj2, final IProfileCardEntryView iProfileCardEntryView2, FragmentActivity fragmentActivity2) {
                User user;
                String str2;
                Object objCreateFailure;
                String uid;
                if (c19408410pj2 != null) {
                    user = c19408410pj2.LIZJ;
                } else {
                    user = null;
                }
                CardEntry cardEntry3 = this.b;
                if (cardEntry3 != null && (str2 = cardEntry3.cardData) != null) {
                    try {
                        objCreateFailure = new JSONObject(str2);
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.car1.vip6", "ocarcl", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    if (Result.m1872isFailureimpl(objCreateFailure)) {
                        objCreateFailure = null;
                    }
                    JSONObject jSONObject = (JSONObject) objCreateFailure;
                    if (jSONObject != null) {
                        if (C10W6.LJIL(user)) {
                            Keva.getRepo("vip_card_entry_store").storeLong(C20020413Ex.LIZJ(), jSONObject.optLong("UserLatestInteractMsgSec", 0L));
                        } else {
                            long jOptLong = jSONObject.optLong("AuthorContentFeedUpdateSec", 0L);
                            if (jSONObject.optBoolean("IsSubscribeMember", false)) {
                                if (user == null || (uid = user.getUid()) == null) {
                                    uid = "";
                                }
                                List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) C20020413Ex.LIZIZ());
                                int size = mutableList.size();
                                int i = 0;
                                while (true) {
                                    if (i < size) {
                                        if (StringsKt__StringsJVMKt.startsWith$default((String) mutableList.get(i), uid, false, 2, null)) {
                                            StringBuilder sb2 = StringBuilderCache.get();
                                            sb2.append(uid);
                                            sb2.append('|');
                                            sb2.append(jOptLong);
                                            mutableList.set(i, StringBuilderCache.release(sb2));
                                            break;
                                        }
                                        i++;
                                    } else {
                                        StringBuilder sb3 = StringBuilderCache.get();
                                        sb3.append(uid);
                                        sb3.append('|');
                                        sb3.append(jOptLong);
                                        mutableList.add(StringBuilderCache.release(sb3));
                                        break;
                                    }
                                }
                                Keva.getRepo("vip_card_entry_store").storeStringArray(C20020413Ex.LIZ(), (String[]) mutableList.toArray(new String[0]));
                            }
                        }
                    }
                }
                if (iProfileCardEntryView2 != null) {
                    iProfileCardEntryView2.post(new Runnable() { // from class: X.19Ch
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            iProfileCardEntryView2.LJIILLIIL(false);
                        }
                    });
                }
                return false;
            }
        };
    }
}
