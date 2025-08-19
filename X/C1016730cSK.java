package X;

import android.content.Context;
import com.bytedance.ies.popviewmanager.SimpleCustomPopViewTask;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.homepage.edit.editpanel.experiment.Bottom2TabEditSettings;
import com.ss.android.ugc.aweme.homepage.edit.mob.Bottom2TabReplaceCheckHelper;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0cSK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1016730cSK extends SimpleCustomPopViewTask {
    @Override // X.AbstractC19821912aE, X.C11DT
    public final boolean canShowWithOtherTriggerPop() {
        return true;
    }

    @Override // X.InterfaceC1022400cbT
    public final boolean canShowBySync(C112J context) {
        boolean z;
        Boolean bool;
        Intrinsics.checkNotNullParameter(context, "context");
        String curUserId = AccountProxyService.userService().getCurUserId();
        if (curUserId != null && curUserId.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            C806920VeJ.LIZIZ.LIZLLL("TabEdit", "[HomePageBottom2ReplaceTopTipsTask] canShowBySync uid is null or empty");
        }
        Keva keva = C973060bJt.LIZ;
        Intrinsics.checkNotNull(curUserId);
        C963830b50 c963830b50LIZ = C973060bJt.LIZ(curUserId);
        C806920VeJ c806920VeJ = C806920VeJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[HomePageBottom2ReplaceTopTipsTask] canShowBySync topTipsFlag ");
        sb.append(c963830b50LIZ);
        c806920VeJ.LIZLLL("TabEdit", StringBuilderCache.release(sb));
        if (c963830b50LIZ == null || (bool = c963830b50LIZ.LIZ) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    @Override // X.InterfaceC19820312Zy
    public final void showPopView(C112J context, final C856600XcF wrapper) {
        boolean z;
        String str;
        String title;
        AnonymousClass0344 anonymousClass0344LIZLLL;
        CharSequence charSequenceRelease;
        final String str2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(wrapper, "wrapper");
        String curUserId = AccountProxyService.userService().getCurUserId();
        if (curUserId != null && curUserId.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            C806920VeJ.LIZIZ.LIZLLL("TabEdit", "[HomePageBottom2ReplaceTopTipsTask] showPopView uid is null or empty");
        }
        Keva keva = C973060bJt.LIZ;
        Intrinsics.checkNotNull(curUserId);
        C963830b50 c963830b50LIZ = C973060bJt.LIZ(curUserId);
        C806920VeJ c806920VeJ = C806920VeJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[HomePageBottom2ReplaceTopTipsTask] showPopView topTipsFlag ");
        sb.append(c963830b50LIZ);
        c806920VeJ.LIZLLL("TabEdit", StringBuilderCache.release(sb));
        if (c963830b50LIZ != null && Intrinsics.areEqual(c963830b50LIZ.LIZ, Boolean.TRUE) && (str = c963830b50LIZ.LIZIZ) != null && str.length() != 0) {
            C973060bJt.LIZIZ(Boolean.FALSE, curUserId, null);
            Context context2 = context.LIZ;
            final String tabId = c963830b50LIZ.LIZIZ;
            Intrinsics.checkNotNullParameter(context2, "context");
            Intrinsics.checkNotNullParameter(tabId, "tabId");
            ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
            if (topTabAbility != null) {
                title = topTabAbility.getTitle(tabId);
            } else {
                title = null;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[Bottom2ReplacePopviewHelper] tryShowTopBottomReplaceTopTipsPopView tabId ");
            sb2.append(tabId);
            sb2.append(", tabTitle ");
            sb2.append(title);
            c806920VeJ.LIZLLL("TabEdit", StringBuilderCache.release(sb2));
            if (title != null && title.length() != 0) {
                C1016780cSP c1016780cSP = (C1016780cSP) Bottom2TabEditSettings.LIZIZ.getValue();
                if (c1016780cSP != null) {
                    anonymousClass0344LIZLLL = c1016780cSP.LIZLLL();
                } else {
                    anonymousClass0344LIZLLL = null;
                }
                final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                booleanRef.element = true;
                if (anonymousClass0344LIZLLL != null) {
                    charSequenceRelease = C1016790cSQ.LIZ(context2, anonymousClass0344LIZLLL, new C962400b2h(tabId), new InterfaceC1016820cST() { // from class: X.0cSL
                        @Override // X.InterfaceC1016820cST
                        public final void LIZ(String str3, String str4, String replaceType) {
                            Intrinsics.checkNotNullParameter(replaceType, "replaceType");
                            C806920VeJ c806920VeJ2 = C806920VeJ.LIZIZ;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("[Bottom2ReplacePopviewHelper] tryShowTopBottomReplaceTopTipsPopView onReplaceFail originText ");
                            sb3.append(str3);
                            sb3.append(", replaceText ");
                            sb3.append(str4);
                            sb3.append(", replaceType ");
                            sb3.append(replaceType);
                            c806920VeJ2.LIZLLL("TabEdit", StringBuilderCache.release(sb3));
                            booleanRef.element = false;
                        }
                    });
                } else {
                    charSequenceRelease = null;
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("[Bottom2ReplacePopviewHelper] tryShowTopBottomReplaceTopTipsPopView settingTipsText ");
                sb3.append((Object) charSequenceRelease);
                sb3.append(", canUse ");
                sb3.append(booleanRef.element);
                sb3.append(", settingsConfig ");
                sb3.append(anonymousClass0344LIZLLL);
                c806920VeJ.LIZLLL("TabEdit", StringBuilderCache.release(sb3));
                if (!booleanRef.element || charSequenceRelease == null || charSequenceRelease.length() == 0) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append((char) 8220);
                    sb4.append(title);
                    sb4.append("”被移动到这里了");
                    charSequenceRelease = StringBuilderCache.release(sb4);
                }
                if (Intrinsics.areEqual(tabId, "homepage_familiar")) {
                    str2 = "familiar_tab_exchange_top_bubble";
                } else {
                    str2 = "mall_tab_exchange_top_bubble";
                }
                InterfaceC1005100c9Z interfaceC1005100c9Z = new InterfaceC1005100c9Z() { // from class: X.1BO3
                    @Override // X.InterfaceC1005100c9Z
                    public final void LIZ() {
                        C806920VeJ.LIZIZ.LIZLLL("TabEdit", "[Bottom2ReplacePopviewHelper] onclick ");
                    }

                    @Override // X.InterfaceC1005100c9Z
                    public final void onDismiss() {
                        C806920VeJ.LIZIZ.LIZLLL("TabEdit", "[Bottom2ReplacePopviewHelper] onDismiss ");
                        wrapper.LIZIZ();
                    }

                    @Override // X.InterfaceC1005100c9Z
                    public final void onShow() {
                        C806920VeJ.LIZIZ.LIZLLL("TabEdit", "[Bottom2ReplacePopviewHelper] onShow ");
                        String str3 = tabId;
                        String str4 = str2;
                        Bottom2TabReplaceCheckHelper.Error error = Bottom2TabReplaceCheckHelper.Error.ERROR_BUBBLE_SHOW_SUCCESS;
                        Bottom2TabReplaceCheckHelper.LIZIZ(0, error.getCode(), str3, "top", str4, error.getMessage());
                    }

                    @Override // X.InterfaceC1005100c9Z
                    public final void onFail(String failMessage) {
                        Intrinsics.checkNotNullParameter(failMessage, "failMessage");
                        C806920VeJ c806920VeJ2 = C806920VeJ.LIZIZ;
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("[Bottom2ReplacePopviewHelper] tryShowTopBottomReplaceTopTipsPopView onFail failMessage ");
                        sb5.append(failMessage);
                        c806920VeJ2.LIZLLL("TabEdit", StringBuilderCache.release(sb5));
                        String str3 = tabId;
                        String str4 = str2;
                        Bottom2TabReplaceCheckHelper.Error error = Bottom2TabReplaceCheckHelper.Error.ERROR_BUBBLE_SHOW_FAIL;
                        int code = error.getCode();
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append(error.getMessage());
                        sb6.append(failMessage);
                        Bottom2TabReplaceCheckHelper.LIZIZ(1, code, str3, "top", str4, StringBuilderCache.release(sb6));
                        wrapper.LIZIZ();
                    }
                };
                C1D5G mPFHomeTabBubbleAbility = EzHomePage.getMPFHomeTabBubbleAbility();
                if (mPFHomeTabBubbleAbility != null) {
                    C1022180cb7 c1022180cb7 = new C1022180cb7(tabId, charSequenceRelease.toString(), 5);
                    c1022180cb7.LJFF = tabId;
                    c1022180cb7.LIZIZ = str2;
                    c1022180cb7.LIZJ = 5;
                    c1022180cb7.LIZLLL = true;
                    c1022180cb7.LJIIJ = true;
                    c1022180cb7.LJIIL = null;
                    mPFHomeTabBubbleAbility.Cb0(c1022180cb7, interfaceC1005100c9Z);
                    return;
                }
                return;
            }
            wrapper.LIZIZ();
            return;
        }
        wrapper.LIZIZ();
    }
}
