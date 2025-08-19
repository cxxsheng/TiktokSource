package X;

import Y.ACListenerS29S0200000_16;
import Y.AConsumerS119S0100000_32;
import Y.ARunnableS368S0100000_32;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.platform.business.normal.model.NormalGiftMessage;
import com.bytedance.android.livesdk.gift.platform.business.normal.view.v2.GamePlatformGiftCombView;
import com.bytedance.android.livesdk.gift.platform.business.normal.view.v2.NormalGiftCombViewV2;
import com.bytedance.android.livesdk.gift.platform.core.utils.GiftUtilsKt;
import com.bytedance.android.livesdk.message.model.IGiftMessage;
import com.bytedance.android.livesdk.revenue.condition.RevConditionType;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Lists;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS474S0200000_1;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0sdY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1638730sdY {
    public static final String LJJI = C1638730sdY.class.getName();
    public NormalGiftMessage LIZ;
    public boolean LIZIZ = true;
    public boolean LIZJ;
    public final FrameLayout LIZLLL;
    public AbstractC1638090scW LJ;
    public final int LJFF;
    public int LJI;
    public int LJII;
    public final Context LJIIIIZZ;
    public InterfaceC1637940scH LJIIIZ;
    public InterfaceC674670QRq LJIIJ;
    public int LJIIJJI;
    public final Map<String, Object> LJIIL;
    public final List<Integer> LJIILIIL;
    public Disposable LJIILJJIL;
    public Disposable LJIILL;
    public final InterfaceC1637790sc2 LJIILLIIL;
    public boolean LJIIZILJ;
    public boolean LJIJ;
    public boolean LJIJI;
    public ViewGroup LJIJJ;
    public final boolean LJIJJLI;
    public int LJIL;
    public final C1638740sdZ LJJ;

    public final void LIZJ() {
        AbstractC1638090scW abstractC1638090scW = this.LJ;
        if (abstractC1638090scW != null) {
            abstractC1638090scW.LJFF();
        }
    }

    public final boolean LIZIZ() {
        NormalGiftMessage normalGiftMessage;
        if (this.LJ != null && (normalGiftMessage = this.LIZ) != null && normalGiftMessage.n > 0) {
            normalGiftMessage.LJFF();
            this.LJ.LJIIIIZZ();
            LIZ();
            this.LIZJ = false;
            return true;
        }
        this.LIZJ = true;
        return false;
    }

    public final Boolean LIZLLL() {
        if (!LJ() && C1408780mef.LIZ.getValue().booleanValue()) {
            ALogger.d("degrade_opt", "normal gift degrade");
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }

    public final boolean LJ() {
        if (this.LJIIIIZZ.getResources() == null || this.LJIIIIZZ.getResources().getConfiguration() == null || this.LJIIIIZZ.getResources().getConfiguration().orientation != 1) {
            return false;
        }
        return true;
    }

    public final void LJII() {
        AbstractC1638090scW abstractC1638090scW = this.LJ;
        if (abstractC1638090scW != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.LIZLLL, abstractC1638090scW);
            this.LJ.LJIIIZ();
            this.LJ = null;
        }
        Disposable disposable = this.LJIILJJIL;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = this.LJIILL;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        this.LJIILL = null;
        this.LJIILJJIL = null;
        this.LIZIZ = true;
    }

    public static boolean LJIIJ() {
        DataCenter dataCenter;
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        if (interfaceC1642330sjM != null) {
            dataCenter = interfaceC1642330sjM.getDataCenter();
        } else {
            dataCenter = null;
        }
        if (dataCenter == null || !((Boolean) C1643510slG.LJIIL.getValue(null, C1643510slG.LIZ[11])).booleanValue() || ((Integer) dataCenter.get("cast_game_panel_height_change", (String) 0)).intValue() <= 0) {
            return false;
        }
        return true;
    }

    public final void LIZ() {
        boolean z;
        NormalGiftMessage normalGiftMessage = this.LIZ;
        String str = LJJI;
        if (normalGiftMessage != null && !(normalGiftMessage instanceof C1638530sdE)) {
            IGiftMessage iGiftMessageLJIILLIIL = normalGiftMessage.LJIILLIIL();
            if (iGiftMessageLJIILLIIL != null && iGiftMessageLJIILLIIL.isLocal()) {
                z = true;
            } else {
                z = false;
            }
            NormalGiftMessage normalGiftMessage2 = this.LIZ;
            Map<String, Long> map = normalGiftMessage2.s;
            long j = normalGiftMessage2.f6519m * normalGiftMessage2.k;
            if (z && map != null) {
                Set<String> setKeySet = map.keySet();
                ArrayList arrayList = new ArrayList();
                for (String str2 : setKeySet) {
                    try {
                        arrayList.add(Integer.valueOf(Integer.parseInt(str2)));
                    } catch (NumberFormatException e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.bu.nor.con2.gif23", "chspeef", "java/lang/NumberFormatException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        C1638910sdq.LIZIZ(str, "checkSpecialEffect parseInt " + str2 + " err ");
                    }
                }
                Collections.sort(arrayList);
                Iterator it = arrayList.iterator();
                long jLongValue = -1;
                while (it.hasNext()) {
                    int iIntValue = ((Integer) it.next()).intValue();
                    Iterator it2 = ((ArrayList) this.LJIILIIL).iterator();
                    boolean z2 = false;
                    while (it2.hasNext()) {
                        if (((Integer) it2.next()).intValue() == iIntValue) {
                            z2 = true;
                        }
                    }
                    if (j >= iIntValue && !z2) {
                        ((ArrayList) this.LJIILIIL).add(Integer.valueOf(iIntValue));
                        Long l = map.get(String.valueOf(iIntValue));
                        if (l != null) {
                            jLongValue = l.longValue();
                        } else {
                            jLongValue = 0;
                        }
                    }
                }
                if (jLongValue != -1) {
                    C21223317um.LIZLLL(str, "触发连发特效， 原giftId=" + this.LIZ.b + ", 触发giftId=" + jLongValue);
                    IGiftMessage iGiftMessage = (IGiftMessage) C21248617yr.LIZLLL(IGiftMessage.class);
                    iGiftMessage.setCommonData(this.LIZ.LJIILLIIL().getCommonData());
                    iGiftMessage.setFromUser(this.LIZ.LJIILLIIL().getFromUser());
                    iGiftMessage.setToUser(this.LIZ.LJIILLIIL().getToUser());
                    iGiftMessage.setGiftId(jLongValue);
                    iGiftMessage.setGroupId(this.LIZ.l);
                    iGiftMessage.setGroupCount(1L);
                    iGiftMessage.setTrayInfo(this.LIZ.LJIILLIIL().getTrayInfo());
                    iGiftMessage.setComboCount(1L);
                    InterfaceC674670QRq interfaceC674670QRq = this.LJIIJ;
                    if (interfaceC674670QRq != null) {
                        interfaceC674670QRq.onSpecialEffectEvent(iGiftMessage);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        C1638910sdq.LIZJ(str, "checkSpecialEffect mGiftMsg is " + this.LIZ + "  or  mGiftMsg is BigGiftTrayMessage");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(com.bytedance.android.livesdk.gift.platform.business.normal.model.NormalGiftMessage r6) {
        /*
            r5 = this;
            com.bytedance.android.livesdk.gift.platform.business.normal.model.NormalGiftMessage r1 = r5.LIZ
            if (r1 == 0) goto L45
            boolean r0 = r1.p
            if (r0 != 0) goto L45
            if (r6 == 0) goto L4c
            long r3 = r1.l
            long r1 = r6.l
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto L45
            kotlin.reflect.KProperty<java.lang.Object>[] r0 = X.C1641900sif.LIZ
            com.bytedance.android.livesdk.gift.platform.core.scope.GiftScope r2 = X.C1650630swk.LIZIZ()
            r3 = 0
            if (r2 == 0) goto L4c
            com.bytedance.android.scope.ScopeManager r1 = com.bytedance.android.scope.ScopeManager.LIZ
            java.lang.Class<X.0srU> r0 = X.C1647370srU.class
            r1.getClass()
            java.lang.Object r0 = com.bytedance.android.scope.ScopeManager.LJFF(r2, r0)
            if (r0 == 0) goto L4c
            com.bytedance.android.livesdk.gift.platform.core.scope.GiftScope r2 = X.C1650630swk.LIZIZ()
            if (r2 == 0) goto L39
            com.bytedance.android.scope.ScopeManager r1 = com.bytedance.android.scope.ScopeManager.LIZ
            java.lang.Class<X.0srU> r0 = X.C1647370srU.class
            r1.getClass()
            java.lang.Object r3 = com.bytedance.android.scope.ScopeManager.LJFF(r2, r0)
        L39:
            X.0srU r3 = (X.C1647370srU) r3
            boolean r0 = r3.LJIIIIZZ()
            if (r0 == 0) goto L4c
            boolean r0 = r6.v
            if (r0 == 0) goto L4c
        L45:
            java.util.List<java.lang.Integer> r0 = r5.LJIILIIL
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r0.clear()
        L4c:
            X.0se8 r0 = X.C1639090se8.LJ
            X.0se3 r4 = r0.LIZIZ
            long r0 = r6.a
            java.lang.Long r3 = java.lang.Long.valueOf(r0)
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "play..."
            r2.append(r0)
            long r0 = r6.b
            r2.append(r0)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            Y.AObjectS125S0000000_32 r1 = new Y.AObjectS125S0000000_32
            r0 = 6
            r1.<init>(r0)
            r4.LIZJ(r3, r2, r1)
            r5.LIZ = r6
            java.lang.Boolean r0 = r5.LIZLLL()
            boolean r0 = r0.booleanValue()
            r5.LJI(r0)
            com.bytedance.android.livesdk.gift.platform.business.normal.model.NormalGiftMessage r0 = r5.LIZ
            if (r0 == 0) goto La2
            java.util.Map<java.lang.String, java.lang.Object> r2 = r5.LJIIL
            long r0 = r0.a
            java.lang.String r1 = java.lang.String.valueOf(r0)
            java.util.HashMap r2 = (java.util.HashMap) r2
            java.lang.String r0 = "gift_msg_id"
            r2.put(r0, r1)
            java.util.Map<java.lang.String, java.lang.Object> r2 = r5.LJIIL
            com.bytedance.android.livesdk.gift.platform.business.normal.model.NormalGiftMessage r0 = r5.LIZ
            long r0 = r0.b
            java.lang.String r1 = java.lang.String.valueOf(r0)
            java.util.HashMap r2 = (java.util.HashMap) r2
            java.lang.String r0 = "gift_id"
            r2.put(r0, r1)
        La2:
            java.util.Map<java.lang.String, java.lang.Object> r0 = r5.LJIIL
            java.lang.String r1 = r0.toString()
            java.lang.String r0 = "ttlive_gift"
            X.C21223317um.LIZLLL(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1638730sdY.LJFF(com.bytedance.android.livesdk.gift.platform.business.normal.model.NormalGiftMessage):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIIIIZZ(com.bytedance.android.livesdk.gift.platform.business.normal.model.NormalGiftMessage r12) {
        /*
            Method dump skipped, instructions count: 274
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1638730sdY.LJIIIIZZ(com.bytedance.android.livesdk.gift.platform.business.normal.model.NormalGiftMessage):boolean");
    }

    public final void LJIIIZ(Context context) throws Resources.NotFoundException {
        boolean z;
        if (this.LJIJ && C671070QDu.LIZ(this.LJIIZILJ, this.LJIJI)) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            float dimension = context.getResources().getDimension(R.dimen.__res_0x7f070b9e);
            int iLIZ = C20866216eH.LIZ();
            InterfaceC1644660sn7 interfaceC1644660sn7DO0 = ((InterfaceC20938116ps) C1486680ogJ.LIZ(InterfaceC20938116ps.class)).dO0();
            interfaceC1644660sn7DO0.LIZ();
            if (interfaceC1644660sn7DO0.LIZIZ(iLIZ, 4)) {
                this.LJI = (int) (context.getResources().getDimension(R.dimen.__res_0x7f070b94) + dimension);
                this.LJII = (int) context.getResources().getDimension(R.dimen.__res_0x7f070ba1);
            } else {
                interfaceC1644660sn7DO0.LJFF();
                if (interfaceC1644660sn7DO0.LIZIZ(iLIZ, 64)) {
                    this.LJI = (int) (context.getResources().getDimension(R.dimen.__res_0x7f070b94) + dimension);
                    this.LJII = (int) context.getResources().getDimension(R.dimen.__res_0x7f070ba1);
                } else if (LJIIJ()) {
                    this.LJI = (int) (context.getResources().getDimension(R.dimen.__res_0x7f070bc3) + dimension);
                    this.LJII = (int) context.getResources().getDimension(R.dimen.__res_0x7f070b9e);
                } else {
                    InterfaceC15980067j.LJJLIL.getClass();
                    InterfaceC1640640sgd interfaceC1640640sgd = (InterfaceC1640640sgd) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1640640sgd.class);
                    if (interfaceC1640640sgd != null && interfaceC1640640sgd.tg(null)) {
                        this.LJI = 0;
                        this.LJII = (int) (this.LIZLLL.getHeight() - dimension);
                    } else if (GiftUtilsKt.LJIIJJI()) {
                        this.LJI = (int) (context.getResources().getDimension(R.dimen.__res_0x7f070b94) + dimension);
                        this.LJII = (int) context.getResources().getDimension(R.dimen.__res_0x7f070ba1);
                    } else {
                        this.LJI = (int) (context.getResources().getDimension(R.dimen.__res_0x7f070b95) + dimension);
                        this.LJII = (int) context.getResources().getDimension(R.dimen.__res_0x7f070b9e);
                    }
                }
            }
            this.LJII = (int) (this.LJII + dimension);
            return;
        }
        float dimension2 = this.LJIIIIZZ.getResources().getDimension(R.dimen.__res_0x7f070b9e);
        this.LJI = (int) (this.LJIIIIZZ.getResources().getDimension(R.dimen.__res_0x7f070b97) + dimension2);
        this.LJII = (int) (0 + dimension2);
    }

    public final void LJI(boolean z) {
        boolean z2;
        float f;
        NormalGiftMessage normalGiftMessage;
        IGift iGiftLJI;
        boolean z3;
        final boolean z4;
        boolean z5 = true;
        int i = 0;
        if (!z && !C1637980scL.LIZ()) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (((InterfaceC1636390sZm) C1486650ogG.LIZJ(InterfaceC1636390sZm.class)).getGiftTraySwitch() && ((InterfaceC1636390sZm) C1486650ogG.LIZJ(InterfaceC1636390sZm.class)).getNeedShowGiftEffectSwitch()) {
            this.LIZIZ = false;
            this.LIZJ = false;
            AbstractC1638090scW abstractC1638090scW = this.LJ;
            if (abstractC1638090scW == null) {
                if (LJIIJ()) {
                    this.LJ = new GamePlatformGiftCombView(this.LJIIIIZZ);
                } else if (this.LIZ instanceof C1638570sdI) {
                    final Context context = this.LJIIIIZZ;
                    if (this.LJIJ && C671070QDu.LIZ(this.LJIIZILJ, this.LJIJI)) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    this.LJ = new NormalGiftCombViewV2(context, z4) { // from class: X.0sc3
                        public final AbstractC955140aqz H0;
                        public Map<Integer, View> L0;
                        public final boolean W;

                        @Override // com.bytedance.android.livesdk.gift.platform.business.normal.view.v2.NormalGiftCombViewV2, X.InterfaceC955150ar0
                        public AbstractC955140aqz getPreviewData() {
                            return this.H0;
                        }

                        @Override // com.bytedance.android.livesdk.gift.platform.business.normal.view.v2.NormalGiftCombViewV2
                        public final void LJJI(NormalGiftMessage msg) {
                            Intrinsics.checkNotNullParameter(msg, "msg");
                            if (!(msg instanceof C1638570sdI)) {
                                super.LJJI(msg);
                            } else {
                                LJJIFFI(msg.o, true, new ALambdaS916S0100000_32((NormalGiftCombViewV2) this, 389));
                            }
                        }

                        @Override // com.bytedance.android.livesdk.gift.platform.business.normal.view.v2.NormalGiftCombViewV2
                        public void setDuration(NormalGiftMessage msg) {
                            Intrinsics.checkNotNullParameter(msg, "msg");
                            if (!(msg instanceof C1638570sdI)) {
                                super.setDuration(msg);
                            } else {
                                setDuration(((C1638570sdI) msg).V);
                            }
                        }

                        @Override // com.bytedance.android.livesdk.gift.platform.business.normal.view.v2.NormalGiftCombViewV2
                        public final View LJIILJJIL(int i2) {
                            if (this.L0 == null) {
                                this.L0 = new LinkedHashMap();
                            }
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.L0.get(Integer.valueOf(i2));
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i2);
                                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                                    this.L0.put(Integer.valueOf(i2), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                                } else {
                                    return null;
                                }
                            }
                            return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                        }

                        @Override // com.bytedance.android.livesdk.gift.platform.business.normal.view.v2.NormalGiftCombViewV2
                        public final void LJJIII(NormalGiftMessage msg) {
                            Intrinsics.checkNotNullParameter(msg, "msg");
                            if (!(msg instanceof C1638570sdI)) {
                                super.LJJIII(msg);
                                return;
                            }
                            View viewLJIILJJIL = LJIILJJIL(R.id.j90);
                            if (viewLJIILJJIL != null) {
                                viewLJIILJJIL.setVisibility(8);
                            }
                            View viewLJIILJJIL2 = LJIILJJIL(R.id.d8y);
                            if (viewLJIILJJIL2 != null) {
                                viewLJIILJJIL2.setVisibility(0);
                            }
                            TextView textView = (TextView) LJIILJJIL(R.id.d83);
                            if (textView != null) {
                                textView.setText(String.valueOf(((C1638570sdI) msg).W));
                            }
                        }

                        @Override // com.bytedance.android.livesdk.gift.platform.business.normal.view.v2.NormalGiftCombViewV2
                        public final void LJJIIJ(NormalGiftMessage msg) {
                            Intrinsics.checkNotNullParameter(msg, "msg");
                            if (!(msg instanceof C1638570sdI)) {
                                super.LJJIIJ(msg);
                                return;
                            }
                            TextView textView = (TextView) LJIILJJIL(R.id._32p_res_0x7f0ac2e2);
                            if (textView != null) {
                                textView.setText(((C1638570sdI) msg).T);
                            }
                            TextView textView2 = (TextView) LJIILJJIL(R.id.jzb);
                            if (textView2 != null) {
                                textView2.setText(((C1638570sdI) msg).U);
                            }
                            LJIILL();
                        }

                        @Override // com.bytedance.android.livesdk.gift.platform.business.normal.view.v2.NormalGiftCombViewV2, X.AbstractC1638090scW, android.view.View
                        public final boolean onTouchEvent(MotionEvent motionEvent) {
                            Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                            if (boolValueOf != null) {
                                boolean zBooleanValue = boolValueOf.booleanValue();
                                try {
                                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                        v2.LIZJ(zBooleanValue, motionEvent, this);
                                        return zBooleanValue;
                                    }
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.bu.nor.v.v2.TogetherComboView", "com_bytedance_android_livesdk_gift_platform_business_normal_view_v2_TogetherComboView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                                }
                                return zBooleanValue;
                            }
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                        }

                        @Override // com.bytedance.android.livesdk.gift.platform.business.normal.view.v2.NormalGiftCombViewV2
                        public final void LJJII(NormalGiftMessage msg) {
                            C1638570sdI c1638570sdI;
                            IImageModel iImageModel;
                            String str;
                            List<String> urls;
                            Intrinsics.checkNotNullParameter(msg, "msg");
                            if ((msg instanceof C1638570sdI) && (iImageModel = (c1638570sdI = (C1638570sdI) msg).f3524X) != null && !Lists.isEmpty(iImageModel.getUrls())) {
                                IImageModel iImageModel2 = c1638570sdI.f3524X;
                                if (iImageModel2 != null && (urls = iImageModel2.getUrls()) != null) {
                                    str = urls.get(0);
                                } else {
                                    str = null;
                                }
                                if (!TextUtils.isEmpty(str)) {
                                    LJIJ((ImageView) LJIILJJIL(R.id.r_p_res_0x7f0a78e3), c1638570sdI.f3524X, false);
                                    return;
                                }
                            }
                            super.LJJII(msg);
                        }

                        @Override // com.bytedance.android.livesdk.gift.platform.business.normal.view.v2.NormalGiftCombViewV2
                        public final void LJJIIJZLJL(NormalGiftMessage msg) {
                            boolean z6;
                            View viewLJIILJJIL;
                            Intrinsics.checkNotNullParameter(msg, "msg");
                            if (!(msg instanceof C1638570sdI)) {
                                super.LJJIIJZLJL(msg);
                                return;
                            }
                            ImageView imageView = (ImageView) LJIILJJIL(R.id.mlo);
                            if (imageView != null) {
                                imageView.setVisibility(8);
                            }
                            ImageView imageView2 = (ImageView) LJIILJJIL(R.id._3z2_res_0x7f0ac277);
                            if (imageView2 != null) {
                                imageView2.setVisibility(8);
                            }
                            C1638570sdI c1638570sdI = (C1638570sdI) msg;
                            if (c1638570sdI.S != null) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            if (z6) {
                                ImageView imageView3 = (ImageView) LJIILJJIL(R.id._3z5_res_0x7f0ac27a);
                                if (imageView3 != null) {
                                    imageView3.setVisibility(4);
                                }
                                View viewLJIILJJIL2 = LJIILJJIL(R.id.rpg);
                                if (viewLJIILJJIL2 != null) {
                                    viewLJIILJJIL2.setVisibility(0);
                                }
                                IImageModel iImageModel = c1638570sdI.Q;
                                if (iImageModel != null) {
                                    LJIJ((ImageView) LJIILJJIL(R.id.rph), iImageModel, true);
                                }
                                IImageModel iImageModel2 = c1638570sdI.S;
                                if (iImageModel2 != null) {
                                    ImageView imageView4 = (ImageView) LJIILJJIL(R.id.rpf);
                                    Observable<Bitmap> observableLJIIJ = LiveImageUtils.LJIIJ(iImageModel2);
                                    C1637570sbg c1637570sbg = RxUtil.LIZ;
                                    observableLJIIJ.compose(new C945080aal()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS474S0200000_1(imageView4, this, 0), 213));
                                }
                                if (!this.W && (viewLJIILJJIL = LJIILJJIL(R.id.rpg)) != null) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLJIILJJIL, new ACListenerS29S0200000_16(this, msg, 18));
                                    return;
                                }
                                return;
                            }
                            ImageView imageView5 = (ImageView) LJIILJJIL(R.id._3z5_res_0x7f0ac27a);
                            if (imageView5 != null) {
                                imageView5.setVisibility(0);
                            }
                            View viewLJIILJJIL3 = LJIILJJIL(R.id.rpg);
                            if (viewLJIILJJIL3 != null) {
                                viewLJIILJJIL3.setVisibility(8);
                            }
                            IImageModel iImageModel3 = c1638570sdI.Q;
                            if (iImageModel3 == null) {
                                return;
                            }
                            LJIJ((ImageView) LJIILJJIL(R.id._3z5_res_0x7f0ac27a), iImageModel3, true);
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(context, null, 0, z4, null);
                            Intrinsics.checkNotNullParameter(context, "context");
                            this.W = z4;
                            this.H0 = null;
                            this.L0 = new LinkedHashMap();
                        }
                    };
                } else {
                    Context context2 = this.LJIIIIZZ;
                    if (this.LJIJ && C671070QDu.LIZ(this.LJIIZILJ, this.LJIJI)) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    Intrinsics.checkNotNullParameter(context2, "context");
                    this.LJ = new NormalGiftCombViewV2(context2, z3, null, 16);
                }
            } else {
                abstractC1638090scW.LJIIJ();
            }
            LJIIIZ(this.LJIIIIZZ);
            if (this.LJ.getParent() != null && (this.LJ.getParent() instanceof ViewGroup)) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) this.LJ.getParent(), this.LJ);
            }
            NormalGiftMessage normalGiftMessage2 = this.LIZ;
            if (normalGiftMessage2 != null && !C1638080scV.LIZIZ(normalGiftMessage2) && (iGiftLJI = GiftUtilsKt.LJI(this.LIZ.LJIILLIIL())) != null && (iGiftLJI.getType() == 11 || iGiftLJI.getType() == 2 || iGiftLJI.getType() == 8)) {
                z5 = false;
            }
            this.LJ.setShowCombo(z5);
            this.LJ.setRoomOrientation(this.LJIIJJI);
            NormalGiftMessage normalGiftMessage3 = this.LIZ;
            if (normalGiftMessage3 != null) {
                normalGiftMessage3.M = this.LJIIZILJ;
                this.LJ.LJIIL(normalGiftMessage3);
            }
            if (this.LIZ.LJIILLIIL() != null && this.LIZ.LJIILLIIL().getTrayInfo() != null && this.LIZ.LJIILLIIL().getTrayInfo() != null && this.LIZ.LJIILLIIL().getTrayInfo().getTrayPreEffect() != null && this.LIZ.LJIILLIIL().getTrayInfo().getTrayPreEffect().getPreEffectImg() != null && this.LIZ.LJIILLIIL().getTrayInfo().getTrayPreEffect().getPreEffectImg().isValid() && C1637980scL.LJFF(Integer.valueOf(this.LIZ.LJIILLIIL().getTrayInfo().getTrayPreEffect().getPreEffectSource()))) {
                this.LJ.LJIILIIL((int) this.LIZLLL.getX(), (this.LIZLLL.getHeight() - this.LJII) - (this.LJFF * this.LJI));
            } else {
                AbstractC1638090scW abstractC1638090scW2 = this.LJ;
                if (z2) {
                    f = 0.0f;
                } else {
                    f = 1.0f;
                }
                abstractC1638090scW2.setAlpha(f);
                AbstractC1638090scW abstractC1638090scW3 = this.LJ;
                if (!z2) {
                    i = -this.LIZLLL.getWidth();
                }
                abstractC1638090scW3.LJIILIIL(i, (this.LIZLLL.getHeight() - this.LJII) - (this.LJFF * this.LJI));
            }
            this.LJ.setClickListener(this.LJIIJ);
            this.LJ.setGiftControllerCallback(this.LJIIIZ);
            AbstractC1638090scW abstractC1638090scW4 = this.LJ;
            if (abstractC1638090scW4 != null && !(abstractC1638090scW4 instanceof GamePlatformGiftCombView) && this.LIZLLL != null) {
                if ((!C1637980scL.LIZLLL(this.LJIIZILJ) || this.LJIJJ == null || (normalGiftMessage = this.LIZ) == null || normalGiftMessage.LJIILLIIL() == null || this.LIZ.LJIILLIIL().getTrayInfo() == null || !this.LIZ.LJIILLIIL().getTrayInfo().getUserHighLayer()) && !C1637980scL.LJ(this.LIZ)) {
                    this.LIZLLL.addView(this.LJ);
                } else {
                    this.LJ.LIZLLL(this.LJIJJ);
                }
            }
            this.LJ.LJII(this.LJJ, z2);
            LIZ();
            ((InterfaceC1605860rmX) C1486680ogJ.LIZ(InterfaceC1605860rmX.class)).bA0(RevConditionType.SHOW_GIFT_EFFECT);
            if (this.LIZ != null) {
                TimonTransmit.android_view_View_post(this.LJ, new ARunnableS368S0100000_32(this, 9));
                return;
            }
            return;
        }
        this.LIZIZ = true;
        this.LIZJ = true;
    }

    public C1638730sdY(Context context, FrameLayout frameLayout, int i) throws Resources.NotFoundException {
        HashMap map = new HashMap();
        this.LJIIL = map;
        this.LJIILIIL = new ArrayList();
        this.LJIILLIIL = C1638780sdd.LIZ();
        this.LJIIZILJ = false;
        this.LJIJI = false;
        this.LJIJJLI = false;
        this.LJIL = -1;
        this.LJJ = new C1638740sdZ(this);
        this.LJIIIIZZ = context;
        this.LIZLLL = frameLayout;
        this.LJFF = i;
        this.LJIJ = !LJ();
        map.put("desc", "播放小礼物动画");
        this.LJIJJLI = ((Boolean) C1640800sgt.LJIJJLI.getValue(null, C1640800sgt.LIZ[20])).booleanValue();
        LJIIIZ(context);
    }
}
