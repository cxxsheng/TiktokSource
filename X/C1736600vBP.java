package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.im.abtest.SpecialEmojiSwitchSettings;
import com.ss.android.ugc.aweme.im.sdk.abtest.InteractiveEmojiSwitchSettings;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.utils.specialemoji.check.SpecialEmojiType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vBP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1736600vBP implements InterfaceC1736660vBV, ByteXGenericLifecycleObserver {
    public final LifecycleOwner a;
    public final C1736590vBO b;
    public final List<InterfaceC1736660vBV> c;
    public final List<InterfaceC1736610vBQ> d;
    public final C1736650vBU e;

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_STOP) {
            onStop();
            return;
        }
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        } else if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        } else if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() {
        LIZJ();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        this.a.getLifecycle().removeObserver(this);
    }

    @Override // X.InterfaceC1736660vBV
    public final void LIZIZ() {
        Iterator it = ((ArrayList) this.c).iterator();
        while (it.hasNext()) {
            ((InterfaceC1736660vBV) it.next()).LIZIZ();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public final void onStop() {
        Iterator<InterfaceC1736610vBQ> it = this.d.iterator();
        while (it.hasNext()) {
            it.next().release();
        }
    }

    public final void LIZJ() {
        C1736590vBO c1736590vBO = this.e.LIZ;
        if (c1736590vBO != null) {
            c1736590vBO.LIZJ(true);
        }
        Iterator it = ((ArrayList) this.d).iterator();
        while (it.hasNext()) {
            ((InterfaceC1736610vBQ) it.next()).release();
        }
    }

    @Override // X.InterfaceC1736660vBV
    public final void LIZ(boolean z) {
        Iterator it = ((ArrayList) this.c).iterator();
        while (it.hasNext()) {
            ((InterfaceC1736660vBV) it.next()).LIZ(z);
        }
        Iterator it2 = ((ArrayList) this.d).iterator();
        while (it2.hasNext()) {
            ((InterfaceC1736610vBQ) it2.next()).LIZ();
        }
    }

    public C1736600vBP(LifecycleOwner lifecycleOwner, C1736590vBO c1736590vBO) {
        boolean z;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.a = lifecycleOwner;
        this.b = c1736590vBO;
        this.c = new ArrayList();
        ArrayList arrayList = new ArrayList();
        this.d = arrayList;
        C1736650vBU c1736650vBU = new C1736650vBU(c1736590vBO);
        this.e = c1736650vBU;
        Lazy lazy = SpecialEmojiSwitchSettings.LIZ;
        if (((Number) lazy.getValue()).intValue() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            IMLog.i("XrInteractiveManager", "isCloseAllAnim");
        } else {
            final C1736570vBM c1736570vBM = new C1736570vBM(c1736590vBO, c1736650vBU);
            if ((((Number) lazy.getValue()).intValue() & 1) == 1) {
                arrayList.add(new InterfaceC1736610vBQ(c1736570vBM) { // from class: X.0vBB
                    public final C1736570vBM LIZ;

                    @Override // X.InterfaceC1736610vBQ
                    public final void LIZ() {
                    }

                    @Override // X.InterfaceC1736610vBQ
                    public final void release() {
                        C1736590vBO c1736590vBO2 = this.LIZ.LIZ;
                        if (c1736590vBO2 != null) {
                            c1736590vBO2.LIZJ(true);
                        }
                    }

                    {
                        Intrinsics.checkNotNullParameter(c1736570vBM, "specialEmojiDataWrapper");
                        this.LIZ = c1736570vBM;
                    }

                    @Override // X.InterfaceC1736610vBQ
                    public final boolean LJ(Message message) {
                        Intrinsics.checkNotNullParameter(message, "message");
                        if (((Number) InteractiveEmojiSwitchSettings.LIZ.getValue()).intValue() == 0) {
                            return false;
                        }
                        return C1735950vAM.LIZIZ(message);
                    }

                    @Override // X.InterfaceC1736610vBQ
                    public final C1736510vBG LIZLLL(Message message) {
                        Intrinsics.checkNotNullParameter(message, "message");
                        try {
                            return LJFF(message);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.se.sub.xrt.xri1", "trichspeem", "java/lang/Exception", ProfileManager.VERSION);
                            IMLog.i("crash " + e);
                            C1736510vBG c1736510vBG = C1736510vBG.LJ;
                            C1736510vBG c1736510vBG2 = C1736510vBG.LJ;
                            C1736510vBG c1736510vBG3 = C1736510vBG.LJ;
                            c1736510vBG3.LIZJ = message;
                            return c1736510vBG3;
                        }
                    }

                    public static C1736510vBG LJFF(Message message) {
                        if (((Number) InteractiveEmojiSwitchSettings.LIZ.getValue()).intValue() == 0) {
                            IMLog.i("!isInteractiveSwitch()");
                            return C1736510vBG.LJ;
                        }
                        System.currentTimeMillis();
                        C1736450vBA c1736450vBA = new C1736450vBA();
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(new InterfaceC1736540vBJ<Message>() { // from class: X.0vBE
                            @Override // X.InterfaceC1736540vBJ
                            public final boolean LIZ(SpecialEmojiType specialEmojiType, List mutableList) {
                                Intrinsics.checkNotNullParameter(mutableList, "mutableList");
                                Intrinsics.checkNotNullParameter(specialEmojiType, "specialEmojiType");
                                int i = C1736480vBD.LIZ[specialEmojiType.ordinal()];
                                if (i != 1) {
                                    if (i != 2 && i != 3) {
                                        if (i != 4) {
                                            return true;
                                        }
                                        return InteractiveEmojiSwitchSettings.LIZ(4);
                                    }
                                    return InteractiveEmojiSwitchSettings.LIZ(2);
                                }
                                return InteractiveEmojiSwitchSettings.LIZ(1);
                            }
                        });
                        arrayList2.add(new InterfaceC1736540vBJ<Message>() { // from class: X.0vAo
                            @Override // X.InterfaceC1736540vBJ
                            public final boolean LIZ(SpecialEmojiType specialEmojiType, List mutableList) {
                                Intrinsics.checkNotNullParameter(mutableList, "mutableList");
                                Intrinsics.checkNotNullParameter(specialEmojiType, "specialEmojiType");
                                Iterator it = mutableList.iterator();
                                while (it.hasNext()) {
                                    if (!C1735950vAM.LIZIZ((Message) it.next())) {
                                        return false;
                                    }
                                }
                                return true;
                            }
                        });
                        arrayList2.add(c1736450vBA);
                        C1736520vBH c1736520vBH = new C1736520vBH(arrayList2);
                        ArrayList arrayList3 = new ArrayList();
                        arrayList3.add(message);
                        SpecialEmojiType specialEmojiType = SpecialEmojiType.SINGLE;
                        Intrinsics.checkNotNullParameter(specialEmojiType, "specialEmojiType");
                        Iterator<T> it = c1736520vBH.LIZ.iterator();
                        while (it.hasNext()) {
                            if (!((InterfaceC1736540vBJ) it.next()).LIZ(specialEmojiType, arrayList3)) {
                                C1736510vBG c1736510vBG = C1736510vBG.LJ;
                                c1736510vBG.LIZJ = message;
                                return c1736510vBG;
                            }
                        }
                        C1736510vBG c1736510vBG2 = new C1736510vBG(6, true);
                        c1736510vBG2.LIZIZ = c1736450vBA.LIZ;
                        c1736510vBG2.LIZJ = message;
                        C1736530vBI c1736530vBI = new C1736530vBI();
                        c1736530vBI.LIZ = SpecialEmojiType.SINGLE;
                        c1736530vBI.LIZIZ = c1736450vBA.LIZIZ;
                        c1736510vBG2.LIZLLL = c1736530vBI;
                        return c1736510vBG2;
                    }

                    /* JADX WARN: Removed duplicated region for block: B:47:0x00bd  */
                    /* JADX WARN: Removed duplicated region for block: B:49:0x00d1  */
                    @Override // X.InterfaceC1736610vBQ
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void LIZIZ(X.C1736510vBG r15) {
                        /*
                            r14 = this;
                            java.lang.String r0 = "checkSpecialEmojiResult"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r15, r0)
                            X.0vBI r0 = r15.LIZLLL
                            if (r0 == 0) goto La3
                            com.ss.android.ugc.aweme.im.utils.specialemoji.check.SpecialEmojiType r6 = r0.LIZ
                            com.bytedance.im.core.model.Message r4 = r15.LIZJ
                            java.lang.String r9 = r0.LIZIZ
                            r3 = 0
                            if (r4 == 0) goto Ld6
                            boolean r12 = X.C1736080vAZ.LIZ(r4)
                        L16:
                            com.bytedance.im.core.model.Message r0 = r15.LIZJ
                            r5 = 1
                            if (r0 == 0) goto Ld3
                            kotlin.reflect.KProperty<java.lang.Object>[] r0 = X.C1736080vAZ.LIZ
                            X.0vBR r2 = X.C1736080vAZ.LIZJ
                            kotlin.reflect.KProperty<java.lang.Object>[] r0 = X.C1736080vAZ.LIZ
                            r1 = r0[r5]
                            r2.getClass()
                            java.lang.String r0 = "property"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
                            boolean r0 = r2.a
                            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                            boolean r13 = r0.booleanValue()
                        L35:
                            r2 = 0
                            if (r4 == 0) goto L56
                            if (r6 == 0) goto L56
                            X.0vAN r0 = X.C1735950vAM.LIZ(r4)
                            if (r0 == 0) goto L44
                            java.lang.String r7 = r0.LIZ
                            if (r7 != 0) goto L46
                        L44:
                            java.lang.String r7 = ""
                        L46:
                            int[] r1 = X.C1736470vBC.LIZ
                            int r0 = r6.ordinal()
                            r1 = r1[r0]
                            if (r1 == r5) goto Lb7
                            r3 = 2
                            if (r1 == r3) goto Lb6
                            r0 = 3
                            if (r1 == r0) goto Lb7
                        L56:
                            com.bytedance.im.core.model.Message r6 = r15.LIZJ
                            if (r6 == 0) goto La3
                            X.0vBI r0 = r15.LIZLLL
                            if (r0 == 0) goto La3
                            com.ss.android.ugc.aweme.im.utils.specialemoji.check.SpecialEmojiType r5 = r0.LIZ
                            if (r5 == 0) goto La3
                            java.lang.String r3 = r6.getConversationId()
                            boolean r1 = r15.LIZ
                            X.14qf r0 = X.C1723450uqC.LIZ()
                            com.bytedance.im.core.model.Conversation r4 = r0.LJII(r3)
                            if (r4 == 0) goto La3
                            java.util.Map r3 = r4.getLocalExt()
                            if (r3 != 0) goto L7d
                            java.util.LinkedHashMap r3 = new java.util.LinkedHashMap
                            r3.<init>()
                        L7d:
                            if (r1 == 0) goto L90
                            com.ss.android.ugc.aweme.im.utils.specialemoji.check.SpecialEmojiType r0 = com.ss.android.ugc.aweme.im.utils.specialemoji.check.SpecialEmojiType.CONTINUOUS
                            if (r5 != r0) goto La4
                            long r0 = r6.getOrderIndex()
                            java.lang.String r1 = java.lang.String.valueOf(r0)
                            java.lang.String r0 = "a:last_show_continuous_combine_emoji_index"
                            r3.put(r0, r1)
                        L90:
                            r4.setLocalExt(r3)
                            java.lang.String r1 = r4.getConversationId()
                            java.lang.String r0 = "getConversationId(...)"
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                            com.bytedance.ies.im.core.client.ConversationModelImpl r0 = X.C1754620veT.LIZ(r1)
                            r0.LJJ(r3, r2)
                        La3:
                            return
                        La4:
                            com.ss.android.ugc.aweme.im.utils.specialemoji.check.SpecialEmojiType r0 = com.ss.android.ugc.aweme.im.utils.specialemoji.check.SpecialEmojiType.COMBINE
                            if (r5 != r0) goto L90
                            long r0 = r6.getOrderIndex()
                            java.lang.String r1 = java.lang.String.valueOf(r0)
                            java.lang.String r0 = "a:last_show_two_combine_emoji_index"
                            r3.put(r0, r1)
                            goto L90
                        Lb6:
                            r3 = 1
                        Lb7:
                            com.ss.android.ugc.aweme.profile.model.User r0 = X.C0FQE.LIZIZ()
                            if (r0 == 0) goto Ld1
                            java.lang.String r6 = r0.getUid()
                        Lc1:
                            boolean r11 = X.C20456814uR.LIZIZ(r4)
                            java.lang.String r8 = r4.getConversationId()
                            java.lang.String r10 = java.lang.String.valueOf(r3)
                            X.C1848800y6N.LJJLIIIJLJLI(r6, r7, r8, r9, r10, r11, r12, r13)
                            goto L56
                        Ld1:
                            r6 = r2
                            goto Lc1
                        Ld3:
                            r13 = 0
                            goto L35
                        Ld6:
                            r12 = 0
                            goto L16
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C1736460vBB.LIZIZ(X.0vBG):void");
                    }

                    @Override // X.InterfaceC1736610vBQ
                    public final void LIZJ(C1736510vBG checkSpecialEmojiResult, Function1<? super Boolean, Unit> callback) {
                        String str;
                        Intrinsics.checkNotNullParameter(checkSpecialEmojiResult, "checkSpecialEmojiResult");
                        Intrinsics.checkNotNullParameter(callback, "callback");
                        EmojiServiceProxy.get().LJJIL();
                        C1737240vCR c1737240vCR = C1737240vCR.LIZ;
                        C1736530vBI c1736530vBI = checkSpecialEmojiResult.LIZLLL;
                        if (c1736530vBI != null) {
                            str = c1736530vBI.LIZIZ;
                        } else {
                            str = null;
                        }
                        c1737240vCR.LIZ(str, callback);
                    }
                });
            } else {
                IMLog.i("XrInteractiveManager", "!isEnableInteractiveEmoji");
            }
        }
        lifecycleOwner.getLifecycle().addObserver(this);
        Set<InterfaceC1736660vBV> set = c1736590vBO.e;
        if (set != null) {
            set.add(this);
        }
    }
}
