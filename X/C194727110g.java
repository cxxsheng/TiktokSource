package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.110g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C194727110g {
    public final List<InterfaceC2240841CgR> LIZ = CollectionsKt__CollectionsKt.mutableListOf(new InterfaceC2240841CgR() { // from class: X.110f
        public boolean LIZ;

        @Override // X.InterfaceC2240841CgR
        public final void LIZIZ() {
        }

        @Override // X.InterfaceC2240841CgR
        public final List LIZ(int i, List list) {
            if (list == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                BaseNotice baseNotice = (BaseNotice) it.next();
                if (i != 1 && i != 64) {
                    arrayList.add(baseNotice);
                } else if (baseNotice.getType() == 454 && baseNotice.getInteractiveGeneralNoticeStruct() != null) {
                    C2242301Cin c2242301Cin = baseNotice.interactiveGeneralNoticeStruct;
                    if (c2242301Cin != null && c2242301Cin.LJJIIZ() == 1) {
                        LIZJ(arrayList, baseNotice, SettingsManager.getInstance().getIntValue("dismiss_threshold_of_today_in_the_past", 1));
                    } else {
                        C2242301Cin c2242301Cin2 = baseNotice.interactiveGeneralNoticeStruct;
                        if (c2242301Cin2 != null && c2242301Cin2.LJJIIZ() == 2) {
                            LIZJ(arrayList, baseNotice, SettingsManager.getInstance().getIntValue("dismiss_threshold_of_week_in_the_past", 3));
                        }
                    }
                } else {
                    arrayList.add(baseNotice);
                }
            }
            return arrayList;
        }

        /* JADX WARN: Code restructure failed: missing block: B:10:0x0056, code lost:
        
            if (r8 < r5.getTime().getTime()) goto L11;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void LIZJ(java.util.List<com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice> r12, com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice r13, int r14) {
            /*
                r11 = this;
                java.lang.String r0 = "data"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
                java.lang.String r0 = "notice"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
                boolean r0 = r11.LIZ
                java.lang.String r4 = ""
                java.lang.String r10 = "interactive_general_group"
                if (r0 != 0) goto L7f
                java.lang.String r3 = r13.getNid()
                if (r3 != 0) goto L19
                r3 = r4
            L19:
                com.bytedance.keva.Keva r2 = com.bytedance.keva.Keva.getRepo(r10)
                r0 = 0
                long r2 = r2.getLong(r3, r0)
                int r5 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
                r7 = 1
                if (r5 == 0) goto L58
                long r8 = java.lang.System.currentTimeMillis()
                java.util.Calendar r5 = java.util.Calendar.getInstance()
                java.util.Date r6 = new java.util.Date
                r6.<init>(r2)
                r5.setTime(r6)
                r2 = 11
                r3 = 0
                r5.set(r2, r3)
                r2 = 12
                r5.set(r2, r3)
                r2 = 13
                r5.set(r2, r3)
                r2 = 5
                r5.add(r2, r14)
                java.util.Date r2 = r5.getTime()
                long r5 = r2.getTime()
                int r2 = (r8 > r5 ? 1 : (r8 == r5 ? 0 : -1))
                if (r2 >= 0) goto L7f
            L58:
                java.util.ArrayList r12 = (java.util.ArrayList) r12
                r12.add(r13)
                r11.LIZ = r7
                com.bytedance.keva.Keva r3 = com.bytedance.keva.Keva.getRepo(r10)
                java.lang.String r2 = r13.getNid()
                long r3 = r3.getLong(r2, r0)
                int r2 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
                if (r2 != 0) goto L7e
                com.bytedance.keva.Keva r3 = com.bytedance.keva.Keva.getRepo(r10)
                java.lang.String r2 = r13.getNid()
                long r0 = java.lang.System.currentTimeMillis()
                r3.storeLong(r2, r0)
            L7e:
                return
            L7f:
                java.lang.String r0 = r13.getNid()
                if (r0 == 0) goto L86
                r4 = r0
            L86:
                com.bytedance.keva.Keva r0 = com.bytedance.keva.Keva.getRepo(r10)
                r0.erase(r4)
                boolean r0 = X.C205160159n.LIZLLL()
                if (r0 == 0) goto L99
                com.ss.android.ugc.aweme.socialnotice.api.NoticeApi r0 = X.C158T.b
                r0.deleteNotice(r4)
                return
            L99:
                com.ss.android.ugc.aweme.socialnotice.api.NoticeApi r0 = X.C158T.b
                bolts.Task r1 = r0.deleteNotice(r4)
                X.0Jj7<TTaskResult, TContinuationResult> r0 = new bolts.Continuation() { // from class: X.0Jj7
                    static {
                        /*
                            X.0Jj7 r0 = new X.0Jj7
                            r0.<init>()
                            
                            // error: 0x0005: SPUT (r0 I:X.0Jj7<TTaskResult, TContinuationResult>) X.0Jj7.a X.0Jj7
                            return
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C504140Jj7.<clinit>():void");
                    }

                    {
                        /*
                            r0 = this;
                            r0.<init>()
                            return
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C504140Jj7.<init>():void");
                    }

                    @Override // bolts.Continuation
                    public final java.lang.Object then(bolts.Task<com.ss.android.ugc.aweme.base.api.BaseResponse> r2) {
                        /*
                            r1 = this;
                            java.lang.String r0 = "task"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
                            boolean r0 = r2.isCompleted()
                            if (r0 == 0) goto L13
                            X.0Jj5 r0 = new X.0Jj5
                            r0.<init>()
                            com.ss.android.ugc.aweme.utils.EventBusWrapper.post(r0)
                        L13:
                            r0 = 0
                            return r0
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C504140Jj7.then(bolts.Task):java.lang.Object");
                    }
                }
                r1.continueWith(r0)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: X.C194726110f.LIZJ(java.util.List, com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice, int):void");
        }
    });
}
