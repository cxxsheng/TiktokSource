package X;

import android.content.Context;
import android.os.Bundle;
import android.view.ViewParent;
import android.widget.ImageView;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.api.tab.IEnterTabPredict;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.experiment.BottomTabClickDelayFixExp;
import com.ss.android.ugc.aweme.familiar.dot.FTDHelper;
import com.ss.android.ugc.aweme.familiar.param.FamiliarDotType;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.familiar.service.IFamiliarCachePreloadService;
import com.ss.android.ugc.aweme.feed.preload.service.FamiliarCachePreloadServiceImpl;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.SocialLog;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1D3r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2253921D3r extends C1BUP implements InterfaceC2210021BUv, IEnterTabPredict {
    public Integer c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public boolean h;

    @Override // X.C1BUP, X.InterfaceC2307941FFl
    public final Double LJIIIIZZ() {
        return Double.valueOf(-5.0d);
    }

    @Override // X.C1BUP, X.InterfaceC2307941FFl
    public final boolean LJIIL() {
        return FamiliarTabService.INSTANCE.dotService().LJIILL();
    }

    @Override // com.ss.android.ugc.aweme.api.tab.IEnterTabPredict
    public final IEnterTabPredict.SCENE[] LJJIIJ() {
        return new IEnterTabPredict.SCENE[]{IEnterTabPredict.SCENE.SCENE_KEY_DOWN};
    }

    @Override // X.C1BUP, X.C1BN7
    public final String title() {
        return C20639115ik.LIZIZ.getFamiliarHomeTabTitle(super.title());
    }

    @Override // X.InterfaceC2210021BUv
    public final void AB0() {
        InterfaceC2210271BVu interfaceC2210271BVu;
        ViewParent viewParentLJJIJIL = LJJIJIL();
        if ((viewParentLJJIJIL instanceof InterfaceC2210271BVu) && (interfaceC2210271BVu = (InterfaceC2210271BVu) viewParentLJJIJIL) != null) {
            interfaceC2210271BVu.LJI(true);
        }
    }

    @Override // X.C1BUP
    public final void LJIILJJIL() {
        IFamiliarCachePreloadService iFamiliarCachePreloadServiceLIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IFamiliarCachePreloadService.class, false);
        if (serviceFromMap != null) {
            iFamiliarCachePreloadServiceLIZ = (IFamiliarCachePreloadService) serviceFromMap;
        } else {
            iFamiliarCachePreloadServiceLIZ = FamiliarCachePreloadServiceImpl.LIZ();
        }
        iFamiliarCachePreloadServiceLIZ.LJI();
        super.LJIILJJIL();
    }

    @Override // X.C1BUP
    public final void LJJIJL() {
        InterfaceC2210561BWx interfaceC2210561BWx;
        ImageView tabDotImage;
        super.LJJIJL();
        ViewParent viewParentLJJIJIL = LJJIJIL();
        if ((viewParentLJJIJIL instanceof InterfaceC2210561BWx) && (interfaceC2210561BWx = (InterfaceC2210561BWx) viewParentLJJIJIL) != null && (tabDotImage = interfaceC2210561BWx.getTabDotImage()) != null) {
            tabDotImage.setImageResource(R.drawable.__res_0x7f08242f);
        }
    }

    @Override // X.C1BUP, X.C1BN7
    public final boolean isDarkMode() {
        if (TiktokSkinHelper.isNightMode()) {
            return true;
        }
        return !C1BXN.LIZIZ.y7(tabId());
    }

    @Override // X.C1BUP, X.InterfaceC2307941FFl
    public final boolean LJJIIZI() {
        boolean z = C00DL.LIZ;
        if (C00DL.LIZ) {
            return false;
        }
        List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(null, FamiliarDotType.TRUE_DOT_UNREAD);
        FamiliarTabService familiarTabService = FamiliarTabService.INSTANCE;
        if (listMutableListOf.contains(familiarTabService.dotService().LJIILLIIL()) || !familiarTabService.dotService().LJIILL()) {
            return false;
        }
        return true;
    }

    public final boolean LJJJLIIL() {
        Boolean boolValueOf;
        InterfaceC2248271CsQ interfaceC2248271CsQLJFF = C1025110cfq.LJFF();
        if (interfaceC2248271CsQLJFF != null) {
            boolValueOf = Boolean.valueOf(((FTDHelper) interfaceC2248271CsQLJFF).LJIIIIZZ());
        } else {
            boolValueOf = null;
        }
        boolean zLIZLLL = C0G0D.LIZLLL(boolValueOf);
        InterfaceC2253951D3u interfaceC2253951D3uLJIJJLI = FamiliarTabService.INSTANCE.dotService().LJIJJLI();
        if ((interfaceC2253951D3uLJIJJLI == null || !interfaceC2253951D3uLJIJJLI.ZU()) && !zLIZLLL) {
            return false;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2253921D3r(C1BNM tabContext) {
        super(tabContext);
        Intrinsics.checkNotNullParameter(tabContext, "tabContext");
    }

    @Override // X.C1BUP, X.C1BN7
    public final void LJIJ(Bundle bundle) {
        this.c = null;
        this.d = false;
        this.e = false;
        super.LJIJ(bundle);
    }

    @Override // X.C1BUP
    public final void LJJIZ(int i) {
        super.LJJIZ(i);
        Context context = this.a.LIZIZ;
        if (context != null) {
            LJJJLL(context);
        }
    }

    @Override // X.C1BUP
    public final void LJJJIL(int i) {
        boolean z;
        super.LJJJIL(i);
        if (i == 1006) {
            z = true;
        } else {
            z = false;
        }
        this.h = z;
        this.f = false;
    }

    @Override // X.C1BUP
    public final void LJJJJJ(C1BMZ c1bmz) {
        C20175513qA.LIZ().LIZIZ(4);
    }

    @Override // com.ss.android.ugc.aweme.api.tab.IEnterTabPredict
    public final void LJJII(IEnterTabPredict.SCENE predictScene) {
        IFamiliarCachePreloadService iFamiliarCachePreloadServiceLIZ;
        Intrinsics.checkNotNullParameter(predictScene, "predictScene");
        if (C2178991A9m.LIZ[predictScene.ordinal()] == 1) {
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IFamiliarCachePreloadService.class, false);
            if (serviceFromMap != null) {
                iFamiliarCachePreloadServiceLIZ = (IFamiliarCachePreloadService) serviceFromMap;
            } else {
                iFamiliarCachePreloadServiceLIZ = FamiliarCachePreloadServiceImpl.LIZ();
            }
            iFamiliarCachePreloadServiceLIZ.LJI();
        }
    }

    public final void LJJJLL(final Context context) {
        if (this.f) {
            return;
        }
        this.f = true;
        C1BSB c1bsb = new C1BSB(this) { // from class: X.1BKO
            public final C1BKP LIZ;

            @Override // X.C1BSB
            public final /* synthetic */ boolean LIZIZ() {
                return false;
            }

            @Override // X.C1BSB
            public final void LIZ() {
                C1BKP c1bkp = this.LIZ;
                if (c1bkp != null) {
                    c1bkp.LJ(context);
                }
            }

            @Override // X.C1BSB
            public final void LIZLLL() {
                C1BKP c1bkp = this.LIZ;
                if (c1bkp != null) {
                    c1bkp.LIZ(context);
                }
            }

            @Override // X.C1BSB
            public final void onLongPress() {
                C1BKP c1bkp = this.LIZ;
                if (c1bkp != null) {
                    c1bkp.LIZIZ(context);
                }
            }

            @Override // X.C1BSB
            public final boolean LIZJ() {
                if (((Boolean) BottomTabClickDelayFixExp.LIZ.getValue()).booleanValue()) {
                    return true;
                }
                return false;
            }

            {
                this.LIZ = C858800Xfn.LIZ(this.tabId());
            }
        };
        C1BNO c1bno = new C1BNO() { // from class: X.1BMg
            @Override // X.C1BNO
            public final boolean onIntercept() {
                if (!Intrinsics.areEqual(this.LIZ.a.LJ, "homepage_familiar")) {
                    return false;
                }
                return true;
            }
        };
        InterfaceC1340580ksf interfaceC1340580ksf = C2209831BUc.LIZ;
        C2209831BUc.LJIILL(tabId(), new ViewOnTouchListenerC2209041BRb(context, c1bsb, c1bno));
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0057  */
    @Override // X.C1BUP, X.C1BN7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILL(android.os.Bundle r7) {
        /*
            r6 = this;
            super.LJIILL(r7)
            com.ss.android.ugc.aweme.homepage.ui.view.MainTab r5 = r6.LJJIJIL()
            boolean r0 = r5 instanceof X.InterfaceC2210271BVu
            r4 = 0
            if (r0 == 0) goto L59
            X.1BVu r5 = (X.InterfaceC2210271BVu) r5
            if (r5 == 0) goto L5a
            com.ss.android.ugc.aweme.message.model.SimpleUser r3 = r5.getCurrentUser()
        L14:
            r2 = 1
            if (r5 == 0) goto L30
            boolean r0 = r5.LJIIJJI()
            if (r0 != r2) goto L30
            if (r3 == 0) goto L30
            com.ss.android.ugc.aweme.familiar.service.FamiliarTabService r0 = com.ss.android.ugc.aweme.familiar.service.FamiliarTabService.INSTANCE
            X.1D3b r1 = r0.getFamiliarTabStatics()
            java.lang.String r0 = r3.getUid()
            if (r0 != 0) goto L2d
            java.lang.String r0 = ""
        L2d:
            r1.LJIIJ(r0)
        L30:
            com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility r1 = com.ss.android.ugc.aweme.ability.EzHomePage.getBottomTabAbility()
            if (r1 == 0) goto L42
            java.lang.String r0 = r6.tabId()
            int r0 = r1.getBadgeStyle(r0)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r0)
        L42:
            r6.c = r4
            boolean r0 = r6.LJJJLIIL()
            r6.d = r0
            if (r5 == 0) goto L57
            boolean r0 = r5.LJIIJJI()
            if (r0 != r2) goto L57
            if (r3 == 0) goto L57
        L54:
            r6.e = r2
            return
        L57:
            r2 = 0
            goto L54
        L59:
            r5 = r4
        L5a:
            r3 = r4
            goto L14
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2253921D3r.LJIILL(android.os.Bundle):void");
    }

    @Override // X.C1BUP
    public final void LJJJJL(Bundle bundle) {
        if (bundle != null && Intrinsics.areEqual(bundle.get("key_tab_change_from"), (Object) 1006)) {
            C788130Up6.LIZ.getClass();
            InterfaceC1232240i3v interfaceC1232240i3v = (InterfaceC1232240i3v) C788130Up6.LJI(InterfaceC1232240i3v.class, "PublishStickerViewAbility");
            if (interfaceC1232240i3v != null) {
                interfaceC1232240i3v.lu0(false);
            }
            InterfaceC1024630cf4 interfaceC1024630cf4LIZLLL = C1025110cfq.LIZLLL();
            if (interfaceC1024630cf4LIZLLL != null) {
                interfaceC1024630cf4LIZLLL.sA0(false);
            }
        }
        C788130Up6.LIZ.getClass();
        C788130Up6.LJIIIIZZ(InterfaceC2210021BUv.class, this);
        EventBusWrapper.post(new Object() { // from class: X.1D3o
        });
        C1BKP c1bkpLIZ = C858800Xfn.LIZ(tabId());
        if (c1bkpLIZ != null) {
            c1bkpLIZ.LIZLLL();
        }
    }

    @Override // X.C1BUP, X.C1BN7
    public final void LIZ(Bundle bundle) {
        JsonElement tabDataExtra;
        JsonObject asJsonObject;
        JsonElement jsonElement;
        int i;
        super.LIZ(bundle);
        Context context = this.a.LIZIZ;
        if (context != null) {
            LJJJLL(context);
        }
        C788130Up6 c788130Up6 = C788130Up6.LIZ;
        Object obj = this.a.LIZIZ;
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        c788130Up6.getClass();
        C788130Up6.LIZ(InterfaceC2210021BUv.class, this, (LifecycleOwner) obj);
        if (bundle != null && bundle.getInt("key_tab_change_from") == 1006) {
            C700290RSe.LIZIZ("bottom tab created");
            InterfaceC2253951D3u interfaceC2253951D3uLJIIZILJ = FamiliarTabService.INSTANCE.dotService().LJIIZILJ(Boolean.TRUE);
            if (interfaceC2253951D3uLJIIZILJ != null) {
                interfaceC2253951D3uLJIIZILJ.f4("familiar_new_update_number_dot", null, false);
                interfaceC2253951D3uLJIIZILJ.sO(false, null, "familiar_new_update_number_dot", null, true);
            }
            C700290RSe.LIZIZ("bottom tab hide top UI");
            Object obj2 = this.a.LIZIZ;
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
            InterfaceC2253771D3c interfaceC2253771D3c = (InterfaceC2253771D3c) C788130Up6.LJFF(InterfaceC2253771D3c.class, (LifecycleOwner) obj2);
            if (interfaceC2253771D3c != null) {
                interfaceC2253771D3c.V61(Boolean.FALSE, "FAMILIAR");
            }
            Object obj3 = this.a.LIZIZ;
            Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
            InterfaceC2253771D3c interfaceC2253771D3c2 = (InterfaceC2253771D3c) C788130Up6.LJFF(InterfaceC2253771D3c.class, (LifecycleOwner) obj3);
            if (interfaceC2253771D3c2 != null) {
                interfaceC2253771D3c2.ph0(false);
            }
        }
        if (!Intrinsics.areEqual(this.a.LJ, "homepage_familiar")) {
            SocialLog.LIZ.LIZLLL("FamiliarHomeTab", "tabId != HomePageTabList.HOMEPAGE_FAMILIAR, return false");
        } else if (this.h) {
            SocialLog.LIZ.LIZLLL("FamiliarHomeTab", "isHotSwitchingByEditing = true, return false");
        } else if (this.g) {
            SocialLog.LIZ.LIZLLL("FamiliarHomeTab", "hasBackToBottomGuideShown = true, return false");
        } else {
            Keva keva = C2253931D3s.LIZ;
            if (keva.getInt(C2253931D3s.LIZ(), 0) < 1) {
                SocialLog socialLog = SocialLog.LIZ;
                socialLog.LIZLLL("FamiliarTabBackToBottomGuideManager", "forceShow");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("force_show_");
                sb.append(AccountProxyService.userService().getCurUserId());
                if (keva.getBoolean(StringBuilderCache.release(sb), false)) {
                    socialLog.LIZLLL("FamiliarHomeTab", "FamiliarTabBackToBottomGuideManager.forceShow(), return true");
                } else {
                    IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
                    if (bottomTabAbility != null) {
                        tabDataExtra = bottomTabAbility.getTabDataExtra(tabId());
                        if (tabDataExtra != null && (asJsonObject = tabDataExtra.getAsJsonObject()) != null && (jsonElement = asJsonObject.get("familiar_tab_back_to_bottom")) != null && jsonElement.getAsInt() == 2) {
                            if (C2253931D3s.LIZIZ != 0) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("getPosition = ");
                                sb2.append(C2253931D3s.LIZIZ);
                                socialLog.LIZLLL("FamiliarTabBackToBottomGuideManager", StringBuilderCache.release(sb2));
                                i = C2253931D3s.LIZIZ;
                            } else {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("position_");
                                sb3.append(AccountProxyService.userService().getCurUserId());
                                i = keva.getInt(StringBuilderCache.release(sb3), 0);
                                C2253931D3s.LIZIZ = i;
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("getPosition = ");
                                sb4.append(C2253931D3s.LIZIZ);
                                socialLog.LIZLLL("FamiliarTabBackToBottomGuideManager", StringBuilderCache.release(sb4));
                            }
                            if (i == 1) {
                                socialLog.LIZLLL("FamiliarHomeTab", "return true, try to show back to bottom guide");
                            } else {
                                socialLog.LIZLLL("FamiliarHomeTab", "!FamiliarTabBackToBottomGuideManager.canShow(), return false");
                                socialLog.LIZLLL("FamiliarTabBackToBottomGuideManager", "foreverGone");
                                keva.storeInt(C2253931D3s.LIZ(), UserPublishActiveness.INVALID_VALUE);
                            }
                        }
                    } else {
                        tabDataExtra = null;
                    }
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("extra = ");
                    sb5.append(tabDataExtra);
                    sb5.append("\r\nget(\"familiar_tab_back_to_bottom\") != 2, return false");
                    socialLog.LIZLLL("FamiliarHomeTab", StringBuilderCache.release(sb5));
                }
                String stringValue = SettingsManager.getInstance().getStringValue("familiar_tab_back_to_bottom_bubble_text", "朋友移到这里了，长按编辑");
                Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
                C1022180cb7 c1022180cb7 = new C1022180cb7("homepage_familiar", stringValue, 5);
                c1022180cb7.LIZJ = 5;
                c1022180cb7.LIZIZ = "familiar_bottom_tab_back_guide_bubble";
                C1D5G mPFHomeTabBubbleAbility = EzHomePage.getMPFHomeTabBubbleAbility();
                if (mPFHomeTabBubbleAbility != null) {
                    mPFHomeTabBubbleAbility.Cb0(c1022180cb7, new InterfaceC1005100c9Z() { // from class: X.1D3t
                        @Override // X.InterfaceC1005100c9Z
                        public final void onDismiss() {
                            SocialLog.LIZ.LIZLLL("FamiliarHomeTab", "guide dismiss");
                        }

                        @Override // X.InterfaceC1005100c9Z
                        public final void LIZ() {
                            SocialLog.LIZ.LIZLLL("FamiliarHomeTab", "guide click");
                            C1D5G mPFHomeTabBubbleAbility2 = EzHomePage.getMPFHomeTabBubbleAbility();
                            if (mPFHomeTabBubbleAbility2 != null) {
                                mPFHomeTabBubbleAbility2.Bh1("homepage_familiar");
                            }
                        }

                        @Override // X.InterfaceC1005100c9Z
                        public final void onShow() {
                            SocialLog socialLog2 = SocialLog.LIZ;
                            socialLog2.LIZLLL("FamiliarHomeTab", "guide show");
                            this.LIZ.g = true;
                            Keva keva2 = C2253931D3s.LIZ;
                            socialLog2.LIZLLL("FamiliarTabBackToBottomGuideManager", "increaseShowCount");
                            Keva keva3 = C2253931D3s.LIZ;
                            int i2 = keva3.getInt(C2253931D3s.LIZ(), 0);
                            if (i2 != Integer.MAX_VALUE) {
                                keva3.storeInt(C2253931D3s.LIZ(), i2 + 1);
                            }
                            C2253931D3s.LIZIZ(false);
                        }

                        @Override // X.InterfaceC1005100c9Z
                        public final void onFail(String failMessage) {
                            Intrinsics.checkNotNullParameter(failMessage, "failMessage");
                            SocialLog socialLog2 = SocialLog.LIZ;
                            StringBuilder sb6 = StringBuilderCache.get();
                            sb6.append("guide fail: ");
                            sb6.append(failMessage);
                            socialLog2.LIZLLL("FamiliarHomeTab", StringBuilderCache.release(sb6));
                            C2253931D3s.LIZIZ(true);
                        }
                    });
                }
            } else {
                SocialLog.LIZ.LIZLLL("FamiliarHomeTab", "!FamiliarBottomTabBackGuideBeat.isAvailable(), return false");
            }
        }
        C2253931D3s.LIZJ(2);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00a7  */
    @Override // X.C1BUP, X.C1BN7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.Map<java.lang.String, java.lang.String> LJLL(com.ss.android.ugc.aweme.homepage.api.constant.MainPageMobEvent r10, X.C1BKW r11) {
        /*
            r9 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r0 = "publicMobParams"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            boolean r0 = r9.d
            if (r0 != 0) goto L14
            boolean r0 = r9.LJJJLIIL()
            r9.d = r0
        L14:
            boolean r0 = r9.e
            r5 = 0
            r7 = 1
            r8 = 0
            if (r0 != 0) goto L36
            com.ss.android.ugc.aweme.homepage.ui.view.MainTab r2 = r9.LJJIJIL()
            boolean r0 = r2 instanceof X.InterfaceC2210271BVu
            if (r0 == 0) goto La7
            X.1BVu r2 = (X.InterfaceC2210271BVu) r2
            if (r2 == 0) goto La7
            com.ss.android.ugc.aweme.message.model.SimpleUser r1 = r2.getCurrentUser()
            boolean r0 = r2.LJIIJJI()
            if (r0 != r7) goto La7
            if (r1 == 0) goto La7
            r0 = 1
        L34:
            r9.e = r0
        L36:
            java.lang.String r1 = r11.LIZIZ
            java.lang.String r0 = "click_mate_bubble"
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            com.ss.android.ugc.aweme.homepage.api.constant.MainPageMobEvent r0 = com.ss.android.ugc.aweme.homepage.api.constant.MainPageMobEvent.EVENT_ENTER_HOMEPAGE_TAB
            if (r10 != r0) goto La5
            r6 = 1
        L43:
            boolean r4 = r11.LIZLLL
            com.ss.android.ugc.aweme.familiar.service.FamiliarTabService r0 = com.ss.android.ugc.aweme.familiar.service.FamiliarTabService.INSTANCE
            X.1D3b r3 = r0.getFamiliarTabStatics()
            X.1D3f r2 = new X.1D3f
            r2.<init>()
            boolean r0 = r9.e
            r2.LJI = r0
            r2.LJFF = r1
            boolean r0 = r9.d
            if (r0 != 0) goto L5d
            if (r1 != 0) goto L5d
            r7 = 0
        L5d:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r7)
            r2.LIZIZ = r0
            java.lang.String r0 = r11.LIZ
            r2.LIZLLL = r0
            java.lang.String r1 = r11.LIZIZ
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            r2.LIZ = r1
            java.lang.Integer r0 = r9.c
            if (r0 != 0) goto L8c
            com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility r1 = com.ss.android.ugc.aweme.ability.EzHomePage.getBottomTabAbility()
            if (r1 == 0) goto L88
            java.lang.String r0 = r9.tabId()
            int r0 = r1.getBadgeStyle(r0)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            if (r0 != 0) goto L8c
        L88:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r8)
        L8c:
            r2.LIZJ = r0
            com.ss.android.ugc.aweme.ability.EzHomePage r0 = com.ss.android.ugc.aweme.ability.EzHomePage.INSTANCE
            X.0fq8 r0 = r0.getHomeRouteAbility()
            if (r0 == 0) goto L9a
            android.os.Bundle r5 = r0.getRouteParams()
        L9a:
            r2.LJ = r5
            r2.LJII = r6
            r2.LJIIIIZZ = r4
            java.util.Map r0 = r3.LJIIIIZZ(r2)
            return r0
        La5:
            r6 = 0
            goto L43
        La7:
            r0 = 0
            goto L34
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2253921D3r.LJLL(com.ss.android.ugc.aweme.homepage.api.constant.MainPageMobEvent, X.1BKW):java.util.Map");
    }
}
