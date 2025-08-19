package X;

import com.bytedance.android.live.feature.api.IFeatureService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.event.LocateGiftInfo;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftListBusinessState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftVerticalState;
import kotlin.Unit;
import kotlin.jvm.functions.Function8;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0syh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1651840syh {
    public final LocateGiftInfo LIZ;
    public final Function8<C1651970syu<GiftVerticalState>, GiftVerticalState, Integer, Integer, Integer, Integer, String, Boolean, Unit> LIZIZ;
    public C1652450szg LIZJ;
    public int LIZLLL;
    public boolean LJ;
    public int LJFF;
    public final String LJI;

    public static boolean LIZ(C1651970syu c1651970syu, GiftVerticalState state) {
        Intrinsics.checkNotNullParameter(c1651970syu, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        if ((c1651970syu.LJIIJ(state) instanceof GiftListBusinessState.Idle) && ((Number) AbstractC1652570szs.LIZIZ(state.getCurrentPagePosition())).intValue() == 0) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1651840syh(LocateGiftInfo locateGiftInfo, Function8<? super C1651970syu<GiftVerticalState>, ? super GiftVerticalState, ? super Integer, ? super Integer, ? super Integer, ? super Integer, ? super String, ? super Boolean, Unit> selectGiftFun) {
        InterfaceC912590ZkM featureManager;
        String str;
        Intrinsics.checkNotNullParameter(locateGiftInfo, "locateGiftInfo");
        Intrinsics.checkNotNullParameter(selectGiftFun, "selectGiftFun");
        this.LIZ = locateGiftInfo;
        this.LIZIZ = selectGiftFun;
        this.LIZJ = new C1652450szg(0);
        int iLIZIZ = C1646440spz.LJIILIIL().LIZIZ();
        this.LJFF = iLIZIZ;
        String str2 = "";
        this.LJI = "";
        if (iLIZIZ < 0 || iLIZIZ > 12) {
            this.LJFF = 0;
        }
        if (C1646440spz.LJIILIIL().LJI()) {
            IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
            if (iFeatureService != null && (featureManager = iFeatureService.getFeatureManager()) != null && (str = (String) featureManager.getFeature("solaria_features_top1_gift_id_pv", "")) != null) {
                str2 = str;
            }
            this.LJI = str2;
        }
    }

    public static LocateGiftInfo LIZIZ(LocateGiftInfo origin, int i) {
        Intrinsics.checkNotNullParameter(origin, "origin");
        if (origin.getTargetPageType() != 0) {
            return origin.copy(origin.getTargetPageType(), origin.targetGiftId, origin.tipsWhenNotExist, origin.actionWhenNotExist, origin.needAnimWhenLocated, origin.buffLevel, origin.stayWithCurrentPosition, origin.isSecondLocate, origin.cardName, origin.jumpSchema, origin.targetCounterPosition, origin.refId, origin.targetPropDefId);
        }
        return origin.copy(i, origin.targetGiftId, origin.tipsWhenNotExist, origin.actionWhenNotExist, origin.needAnimWhenLocated, origin.buffLevel, origin.stayWithCurrentPosition, origin.isSecondLocate, origin.cardName, origin.jumpSchema, origin.targetCounterPosition, origin.refId, origin.targetPropDefId);
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0136 A[PHI: r11 r12 r13
      0x0136: PHI (r11v2 X.0syh) = (r11v1 X.0syh), (r11v1 X.0syh), (r11v1 X.0syh), (r11v3 X.0syh) binds: [B:36:0x00ff, B:38:0x0105, B:40:0x010d, B:42:0x0131] A[DONT_GENERATE, DONT_INLINE]
      0x0136: PHI (r12v2 X.0syu<com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftVerticalState>) = 
      (r12v1 X.0syu<com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftVerticalState>)
      (r12v1 X.0syu<com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftVerticalState>)
      (r12v1 X.0syu<com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftVerticalState>)
      (r12v3 X.0syu<com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftVerticalState>)
     binds: [B:36:0x00ff, B:38:0x0105, B:40:0x010d, B:42:0x0131] A[DONT_GENERATE, DONT_INLINE]
      0x0136: PHI (r13v2 'state' com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftVerticalState) = 
      (r13v1 'state' com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftVerticalState)
      (r13v1 'state' com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftVerticalState)
      (r13v1 'state' com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftVerticalState)
      (r13v3 'state' com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftVerticalState)
     binds: [B:36:0x00ff, B:38:0x0105, B:40:0x010d, B:42:0x0131] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(X.C1651970syu<com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftVerticalState> r22, com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftVerticalState r23, com.bytedance.android.livesdk.chatroom.event.LocateGiftInfo r24, java.lang.String r25) {
        /*
            Method dump skipped, instructions count: 426
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1651840syh.LIZJ(X.0syu, com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftVerticalState, com.bytedance.android.livesdk.chatroom.event.LocateGiftInfo, java.lang.String):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x00e3, code lost:
    
        if ((!r12.modifiedProperties.isEmpty()) == false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00e5, code lost:
    
        r0 = ((X.C21117817dl) r10).LIZJ();
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00eb, code lost:
    
        ((X.C21120317eA) r0).LJ(r8);
     */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00bc A[Catch: all -> 0x0122, TryCatch #1 {all -> 0x0122, blocks: (B:29:0x00b2, B:31:0x00bc, B:36:0x00db, B:38:0x00e5, B:39:0x00eb, B:33:0x00ca, B:35:0x00d4, B:47:0x010a, B:49:0x0114, B:50:0x011f), top: B:71:0x00b2 }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00c8 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(X.C1651970syu<com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftVerticalState> r19, com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftVerticalState r20, int r21, java.lang.String r22) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 440
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1651840syh.LJ(X.0syu, com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftVerticalState, int, java.lang.String):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:165:0x03ff, code lost:
    
        r11 = r1.getTopicPagerListData();
        r21 = ((X.C21117817dl) r11).LIZJ().iterator();
        r10 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x0415, code lost:
    
        if (r21.hasNext() == false) goto L312;
     */
    /* JADX WARN: Code restructure failed: missing block: B:168:0x0417, code lost:
    
        r7 = r21.next();
        r20 = r10 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:169:0x041d, code lost:
    
        if (r10 >= 0) goto L171;
     */
    /* JADX WARN: Code restructure failed: missing block: B:170:0x041f, code lost:
    
        kotlin.collections.CollectionsKt__CollectionsKt.throwIndexOverflow();
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x0422, code lost:
    
        r7 = (com.bytedance.android.anya.MVIState) r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x0424, code lost:
    
        new X.C1651970syu(0);
        r6 = ((com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.TopicPagerListData) r7).getItemDataList();
        r19 = ((X.C21117817dl) r6).LIZJ().iterator();
        r5 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:174:0x0443, code lost:
    
        if (r19.hasNext() == false) goto L317;
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x0445, code lost:
    
        r4 = r19.next();
        r18 = r5 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x044b, code lost:
    
        if (r5 >= 0) goto L178;
     */
    /* JADX WARN: Code restructure failed: missing block: B:177:0x044d, code lost:
    
        kotlin.collections.CollectionsKt__CollectionsKt.throwIndexOverflow();
     */
    /* JADX WARN: Code restructure failed: missing block: B:178:0x0450, code lost:
    
        r2 = (com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ItemListData) ((com.bytedance.android.anya.MVIState) r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x0459, code lost:
    
        if (r44 <= 0) goto L185;
     */
    /* JADX WARN: Code restructure failed: missing block: B:181:0x0467, code lost:
    
        if (((X.C1651860syj) X.AbstractC1652570szs.LIZIZ(r2.getItemData())).LJ == false) goto L318;
     */
    /* JADX WARN: Code restructure failed: missing block: B:183:0x0477, code lost:
    
        if (((X.C1651860syj) X.AbstractC1652570szs.LIZIZ(r2.getItemData())).LIZIZ != r44) goto L319;
     */
    /* JADX WARN: Code restructure failed: missing block: B:186:0x048c, code lost:
    
        if (((X.C1651860syj) X.AbstractC1652570szs.LIZIZ(r2.getItemData())).LIZ.getId() != r40) goto L320;
     */
    /* JADX WARN: Code restructure failed: missing block: B:188:0x0492, code lost:
    
        if (android.text.TextUtils.isEmpty(r0) != false) goto L256;
     */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x04a6, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r0, ((X.C1651860syj) X.AbstractC1652570szs.LIZIZ(r2.getItemData())).LJI.LJIIL) == false) goto L321;
     */
    /* JADX WARN: Code restructure failed: missing block: B:192:0x04a9, code lost:
    
        r5 = r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:194:0x04b4, code lost:
    
        if ((!r7.modifiedProperties.isEmpty()) == false) goto L316;
     */
    /* JADX WARN: Code restructure failed: missing block: B:195:0x04b6, code lost:
    
        ((X.C21120317eA) ((X.C21117817dl) r11).LIZJ()).LJ(r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:196:0x04c2, code lost:
    
        r10 = r20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:197:0x04c6, code lost:
    
        new X.C1651970syu(0);
        r28.element = r9;
        r12.element = r10;
        r29.element = r5;
        r13.element = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:204:0x04ff, code lost:
    
        r24 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:227:0x0563, code lost:
    
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:229:0x056c, code lost:
    
        if ((!r4.modifiedProperties.isEmpty()) != false) goto L230;
     */
    /* JADX WARN: Code restructure failed: missing block: B:230:0x056e, code lost:
    
        ((X.C21120317eA) ((X.C21117817dl) r6).LIZJ()).LJ(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:231:0x0579, code lost:
    
        throw r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:232:0x057a, code lost:
    
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:234:0x0583, code lost:
    
        if ((!r7.modifiedProperties.isEmpty()) != false) goto L235;
     */
    /* JADX WARN: Code restructure failed: missing block: B:235:0x0585, code lost:
    
        ((X.C21120317eA) ((X.C21117817dl) r11).LIZJ()).LJ(r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:236:0x0590, code lost:
    
        throw r1;
     */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0310 A[Catch: all -> 0x0591, DONT_GENERATE, TryCatch #0 {all -> 0x0591, blocks: (B:108:0x0276, B:109:0x0293, B:111:0x0299, B:113:0x02a1, B:114:0x02a4, B:116:0x02af, B:118:0x02bd, B:128:0x0306, B:130:0x0310, B:211:0x051d, B:213:0x0527, B:214:0x0532, B:121:0x02ce, B:123:0x02e2, B:125:0x02e8, B:132:0x0320, B:133:0x0332, B:135:0x0338, B:137:0x0340, B:138:0x0343, B:127:0x02fc), top: B:254:0x0276, inners: #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:304:0x031c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01f6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZLLL(X.C1651840syh r37, final X.C1651970syu r38, final com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftVerticalState r39, long r40, int r42, java.lang.String r43, long r44, int r46) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1515
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1651840syh.LIZLLL(X.0syh, X.0syu, com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftVerticalState, long, int, java.lang.String, long, int):boolean");
    }
}
